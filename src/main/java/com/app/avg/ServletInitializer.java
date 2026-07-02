package com.app.avg;

import org.springframework.boot.builder.SpringApplicationBuilder;
import org.springframework.boot.web.servlet.support.SpringBootServletInitializer;

/**
 * Enables WAR deployment to an external/embedded servlet container.
 *
 * <p>Because packaging stays {@code war} (the JSP views require it), Boot needs
 * this initializer so a traditional container can boot the application the same
 * way {@code main()} does for an executable jar.
 *
 * <p>PHASE 1 (unverified).
 */
public class ServletInitializer extends SpringBootServletInitializer {

	@Override
	protected SpringApplicationBuilder configure(SpringApplicationBuilder application) {
		return application.sources(AvgApplication.class);
	}
}
