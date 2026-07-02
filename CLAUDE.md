# CLAUDE.md

This file provides guidance to Claude Code (claude.ai/code) when working with code in this repository.

## What this is

AVG is a bookstore ERP: a Spring MVC 4 + Hibernate 4 web application packaged as a WAR, backed by MySQL, targeting Java 7. It covers inventory/masters management, purchase transactions, sales transactions, and Jasper-based invoice/report generation. There is no README; this file and the source are the only documentation.

## Build & run

Maven project (`pom.xml`, `<packaging>war</packaging>`, `finalName` = `AVG`).

```powershell
mvn clean package        # builds target/AVG.war
mvn test                 # runs JUnit tests via surefire (testFailureIgnore=true — build stays green even on failures)
mvn tomcat7:run          # run via the tomcat7-maven-plugin (deploys to /AVG)
```

- **Run a single test:** `mvn test "-Dtest=ClassName#methodName"`. Note there is currently **no `src/test` directory** — test scaffolding (JUnit 4.11, Mockito, spring-test) is wired in `pom.xml` but no tests exist yet.
- Plugin versions are declared under `<pluginManagement>` only, so a plain `mvn tomcat7:run` may need the plugin coords or a `<build><plugins>` promotion depending on your Maven setup.
- Deployment target servlet path is `/app/*` (see `web.xml`), so a running app lives at e.g. `http://localhost:8080/AVG/app/...`.

## Configuration (must set before running)

- **`src/main/resources/config.properties`** — JDBC URL/credentials (defaults to `jdbc:mysql://localhost:3306/avg_bookstore`, user/pass `root`/`root`), Hibernate dialect/show_sql, and **absolute filesystem upload paths** for sales/purchase Excel imports (default `/opt/tomcat/webapps/AVG/assets/...`). These upload paths are OS-absolute and must be edited for local Windows dev (commented-out Windows examples are in the file).
- **Database schema:** import `avgdbn.sql` (or the dated `avg_27052020.sql`) into the `avg_bookstore` MySQL database. There are no migrations — the `.sql` dumps are the source of truth for the schema.
- MySQL connector is old (5.1.6); the app also ships a copy in `src/main/webapp/WEB-INF/lib/`.

## Architecture

### Request → response flow
`DispatcherServlet` (mapped at `/app/*`) loads `classpath:spring/dispatcher-servlet.xml`, which component-scans `com.app.avg`, sets up the JSP `InternalResourceViewResolver` (`/WEB-INF/views/*.jsp`), and imports `spring-db-config.xml` (datasource/Hibernate/tx) and `spring-mvc-config.xml` (Jackson, AOP, multipart, explicit controller beans).

### Layering (strict, per feature module)
Every feature follows the same **Controller → Service (interface + `impl`) → DAO (interface + `impl`) → entity** stack, grouped by package under `com.app.avg`:

- `users`, `inventory`, `salestransaction`, `purchase`, `jasperreports` — each has `controller/`, `service/` + `service/impl/`, `dao/` + `dao/impl/`, `model/` (VOs), and `dao/constant/` (SQL constants).
- `entity/` — shared Hibernate `@Entity` classes (Inventory, Publisher, SalesTransactionDetails, PurchaseTransaction*, Users, Metadata, etc.), scanned via `packagesToScan`.
- `MainController` — generic view dispatcher: `GET /main/showpage/{page}` returns JSP `{page}`; `/main/admin/showpage/{page}` returns `admin/{page}`.
- `utility/` — `IConstants`, `SystemProperties`, `PropertyFileReader`, `DigitToWordUtil` (number-to-words for invoices), `SystemUtils`.
- `common/EmailConfig` — javax.mail email notifications.

### Beans are declared twice
Controllers/services/DAOs use annotations (`@Controller`, `@Service`/`@Repository`, `@Autowired @Qualifier`) **and** are *also* declared as explicit `<bean>` entries in `spring-mvc-config.xml` (controllers) and `spring-db-config.xml` (services + DAOs). When adding a new feature module, wire the bean in BOTH the annotation and the matching XML file, or AOP advice / autowiring can fail.

### Data access conventions (important — deviates from typical Hibernate)
- DAOs are `@Repository @Transactional` and inject `SessionFactory`, but **open sessions manually** with `sessionFactory.openSession()` and manage `Transaction tx = session.beginTransaction(); ... tx.commit()/tx.rollback()` by hand inside try/catch — they do **not** rely on the `@Transactional` proxy for the actual work. Follow this existing pattern rather than introducing `getCurrentSession()`.
- Queries are almost entirely **native SQL** (`session.createSQLQuery(...)`), not HQL. Read/select queries use `Transformers.aliasToBean(Entity.class)` with column aliases matching bean property names. SQL strings live as constants in each module's `dao/constant/*Constant.java` interface (see `InventoryConstant`); inline SQL is also common for writes/updates.
- Update flow frequently snapshots the row into a `*_history` table before updating (e.g. `insert into inventory_history select * from Inventory where Item_ID=:id` then `update Inventory ...`).
- `Company_Code` is hard-coded to `"001"` throughout (single-tenant assumption).

### Controller/response conventions
- REST-ish endpoints return `@ResponseBody` VO objects (Jackson-serialized JSON). Every VO carries `valid`/`errorMsg`/`responseMsg` fields; DAOs set `valid=false` + `errorMsg` on caught exceptions rather than throwing.
- **Errors are swallowed and logged, not propagated:** controllers wrap service calls in try/catch and only `logger.info(...)` the message, returning a possibly-empty VO. Preserve this defensive style when editing existing endpoints.
- Two logging frameworks coexist: controllers use `java.util.logging.Logger`; DAOs use `org.apache.log4j.Logger` (`log4j.properties` in `WEB-INF/classes`). Auth/session state (e.g. `userName`) is read from `HttpSession` attributes.

### Views & front-end
- JSPs in `src/main/webapp/WEB-INF/views/` (e.g. `avg_landing.jsp`, `inventorymaintenance.jsp`, `salesmgmt.jsp`). Welcome file is `avghome.jsp`.
- Static assets under `src/main/webapp/`: `assets/` (js/images/fonts), `CSS/`, `library_Asset/` (font-awesome, tableexport.js). Page JS like `assets/js/inventory.js`, `salesTransaction.js` call the controller JSON endpoints.
- Reporting: Jasper templates (`.jrxml` source + compiled `.jasper`) in `WEB-INF/classes/jasper/` (invoices, purchase order, closing stock). `jasperreports` module + POI/iText handle report and Excel export.
- javamelody monitoring filter is enabled on `/*` (console at `/AVG/app/monitoring` typically).

## Gotchas

- `pom.xml` has **duplicate dependency declarations** (jasperreports 5.5.0 & 5.6.0 twice, poi 3.9 & 3.10, multiple servlet-api versions). Be careful when touching versions — resolution is order/nearest-wins and fragile.
- Java 7 source/target — avoid Java 8+ language features (lambdas, streams) in `src/main/java`.
- Credentials and absolute paths are committed in `config.properties`; keep environment-specific values out of any code you add and prefer the existing property-placeholder mechanism.

## Modernization approach (recommended order)

The stack is end-of-life (Java 7, Spring 4, Hibernate 4, MySQL connector 5.1). Prefer
deliberate, shippable slices over a big-bang rewrite — the app handles money (invoices,
stock, purchases) and currently has no tests or version control to catch regressions.

1. **Establish a safety net first.** Init git and commit the current state as a known-good
   baseline. Add characterization tests around money-critical flows (sales invoice
   generation, stock/closing-stock calculation, purchase → GRN) so later changes are
   verifiable.
2. **Low-risk fixes without upgrading anything:** externalize the `root`/`root` DB
   credentials out of `config.properties`; de-duplicate the JasperReports/POI/servlet-api
   dependencies in `pom.xml`; decide whether to keep the swallow-and-log error style
   (it's a convention here — see Gotchas — but hides failures).
3. **Staged version upgrades, each independently shippable:** Java 7→8→11→17/21;
   Spring 4→5 (still `javax`) → 6/Boot 3 (isolate the `javax`→`jakarta` namespace jump as
   its own step); Hibernate 4→5→6; MySQL connector 5.1→8.
4. **Optional larger bets (only if justified by real pain):** Spring Boot + embedded
   Tomcat (removes the external-Tomcat/WAR friction); JSP → Thymeleaf or a modern frontend.

Do NOT attempt Java, Spring, Hibernate, and the `javax`→`jakarta` migration simultaneously
— they are interacting breaking changes and should be sequenced.
