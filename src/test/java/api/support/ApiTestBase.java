package api.support;

import io.restassured.RestAssured;
import org.testng.annotations.BeforeClass;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

public abstract class ApiTestBase {

    @BeforeClass
    public void setBaseUrl() throws IOException {
        Properties props = new Properties();
        try (InputStream in = getClass().getClassLoader().getResourceAsStream("config.properties")) {
            if (in == null) {
                throw new IllegalStateException("config.properties is not on the classpath");
            }
            props.load(in);
        }
        RestAssured.baseURI = props.getProperty("baseUrl");
    }
}
