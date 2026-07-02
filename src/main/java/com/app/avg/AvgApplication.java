package com.app.avg;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Spring Boot entry point for the AVG bookstore application.
 *
 * <p>Placed in the root package {@code com.app.avg} so that Boot's default
 * component scan covers every module (users, inventory, salestransaction,
 * purchase, jasperreports) and the {@code entity} package, replacing the old
 * {@code <context:component-scan base-package="com.app.avg"/>} in the XML config.
 *
 * <p>PHASE 1 (unverified): this only bootstraps Boot. Datasource / Hibernate /
 * MVC beans are still defined in the legacy Spring XML files and are wired in
 * during Phase 3 (XML -> application.properties + @Configuration).
 */
@SpringBootApplication
public class AvgApplication {

	public static void main(String[] args) {
		SpringApplication.run(AvgApplication.class, args);
	}
}
