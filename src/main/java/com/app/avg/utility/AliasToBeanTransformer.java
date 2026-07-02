package com.app.avg.utility;

import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.HashMap;
import java.util.Map;

import org.hibernate.query.TupleTransformer;

/**
 * Hibernate 6 replacement for the removed
 * {@code org.hibernate.transform.Transformers.aliasToBean(Class)}.
 *
 * <p>Maps each native-SQL result column (by its alias) onto a matching JavaBean
 * property of {@code targetClass}, using a setter when available and falling back
 * to direct field access. Unlike the old Hibernate 4 transformer, this version
 * performs light numeric/string/boolean coercion, because Hibernate 6 frequently
 * returns different JDBC-derived Java types for native queries (e.g. {@code Long}
 * instead of {@code BigInteger} for {@code COUNT(*)}, {@code Boolean} for
 * tinyint, etc.). That coercion is the main safeguard against runtime
 * {@code ClassCastException}s after the upgrade.
 *
 * <p>Usage (replaces {@code setTupleTransformer(new com.app.avg.utility.AliasToBeanTransformer<>(X.class))}):
 * <pre>
 *   session.createNativeQuery(sql)
 *          .setParameter(...)
 *          .setTupleTransformer(new AliasToBeanTransformer&lt;&gt;(X.class))
 *          .list();
 * </pre>
 *
 * PHASE 2 (unverified): reflection logic mirrors the original semantics but must
 * be exercised against a live DB. Watch for aliases that do not match any bean
 * property (silently ignored, as the original did).
 */
public class AliasToBeanTransformer<T> implements TupleTransformer<T> {

	private final Class<T> targetClass;
	private final Map<String, Method> setterCache = new HashMap<>();
	private final Map<String, Field> fieldCache = new HashMap<>();

	public AliasToBeanTransformer(Class<T> targetClass) {
		this.targetClass = targetClass;
		index(targetClass);
	}

	private void index(Class<?> clazz) {
		for (Method m : clazz.getMethods()) {
			if (m.getName().startsWith("set") && m.getName().length() > 3
					&& m.getParameterCount() == 1) {
				String prop = m.getName().substring(3);
				setterCache.putIfAbsent(prop.toLowerCase(), m);
			}
		}
		Class<?> c = clazz;
		while (c != null && c != Object.class) {
			for (Field f : c.getDeclaredFields()) {
				fieldCache.putIfAbsent(f.getName().toLowerCase(), f);
			}
			c = c.getSuperclass();
		}
	}

	@Override
	public T transformTuple(Object[] tuple, String[] aliases) {
		try {
			T result = targetClass.getDeclaredConstructor().newInstance();
			for (int i = 0; i < aliases.length; i++) {
				String alias = aliases[i];
				if (alias == null) {
					continue;
				}
				Object value = tuple[i];
				String key = alias.toLowerCase();

				Method setter = setterCache.get(key);
				if (setter != null) {
					setter.invoke(result, coerce(value, setter.getParameterTypes()[0]));
					continue;
				}
				Field field = fieldCache.get(key);
				if (field != null) {
					field.setAccessible(true);
					field.set(result, coerce(value, field.getType()));
				}
				// alias with no matching property is ignored (original behaviour)
			}
			return result;
		} catch (Exception e) {
			throw new RuntimeException(
					"AliasToBeanTransformer failed to map result onto " + targetClass.getName(), e);
		}
	}

	/** Coerce a JDBC-derived value to the property's declared type. */
	private Object coerce(Object value, Class<?> target) {
		if (value == null) {
			return null;
		}
		if (target.isInstance(value)) {
			return value;
		}
		if (value instanceof Number) {
			Number n = (Number) value;
			if (target == int.class || target == Integer.class) return n.intValue();
			if (target == long.class || target == Long.class) return n.longValue();
			if (target == double.class || target == Double.class) return n.doubleValue();
			if (target == float.class || target == Float.class) return n.floatValue();
			if (target == short.class || target == Short.class) return n.shortValue();
			if (target == byte.class || target == Byte.class) return n.byteValue();
			if (target == BigDecimal.class) return new BigDecimal(n.toString());
			if (target == BigInteger.class) return BigInteger.valueOf(n.longValue());
			if (target == boolean.class || target == Boolean.class) return n.intValue() != 0;
			if (target == String.class) return n.toString();
		}
		if (target == boolean.class || target == Boolean.class) {
			String s = value.toString().trim();
			return "1".equals(s) || "true".equalsIgnoreCase(s) || "y".equalsIgnoreCase(s);
		}
		if (target == String.class) {
			return value.toString();
		}
		// Last resort: hand the value over unchanged and let the JVM decide.
		return value;
	}
}
