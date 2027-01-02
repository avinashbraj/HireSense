package in.hiresense.dbutils;

import jakarta.servlet.ServletContext;
import jakarta.servlet.ServletContextEvent;
import jakarta.servlet.ServletContextListener;

public class AppInitializer implements ServletContextListener {

	@Override
	public void contextInitialized(ServletContextEvent sce) {
		ServletContext sc = sce.getServletContext();

		// Environment variables take precedence; web.xml remains a local fallback.
		String url = envOrContext(sc, "DB_URL", "url");
		String username = envOrContext(sc, "DB_USERNAME", "username");
		String password = envOrContext(sc, "DB_PASSWORD", "password");

		//Connect with the database
		DBConnection.openConnection(url,username,password);

		//Set application name
		String appName = envOrContext(sc, "APP_NAME", "appName");
		sc.setAttribute("appName", appName);

	}

	private static String envOrContext(ServletContext context, String envName, String paramName) {
		String value = System.getenv(envName);
		return value != null && !value.isBlank() ? value : context.getInitParameter(paramName);
	}

	@Override
	public void contextDestroyed(ServletContextEvent sce) {
		DBConnection.closeConnection();
	}

}
