package com.app.avg.config;

import org.hibernate.SessionFactory;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.LocaleResolver;
import org.springframework.web.servlet.i18n.SessionLocaleResolver;

import jakarta.persistence.EntityManagerFactory;

/**
 * Beans that the legacy Spring XML declared but Boot auto-configuration does not
 * provide out of the box. PHASE 3 (unverified).
 */
@Configuration
public class PersistenceConfig {

	/**
	 * Every DAO does {@code @Autowired private SessionFactory sessionFactory;} and
	 * then {@code sessionFactory.openSession()}. Boot's JPA starter builds an
	 * {@link EntityManagerFactory} (Hibernate's implementation), not a
	 * {@link SessionFactory} bean, so we expose the underlying SessionFactory here
	 * to keep that DAO pattern working unchanged. Replaces the old
	 * {@code LocalSessionFactoryBean} in spring-db-config.xml.
	 */
	@Bean
	public SessionFactory sessionFactory(EntityManagerFactory entityManagerFactory) {
		return entityManagerFactory.unwrap(SessionFactory.class);
	}

	/** Was {@code <bean id="localeResolver" class="...SessionLocaleResolver"/>}. */
	@Bean
	public LocaleResolver localeResolver() {
		return new SessionLocaleResolver();
	}
}
