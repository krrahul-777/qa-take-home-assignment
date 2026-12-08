package testbase;

import java.io.FileReader;
import java.io.IOException;
import java.util.Properties;

import org.testng.annotations.BeforeClass;

import io.restassured.RestAssured;

public class ApiBaseTest {

    protected Properties prop;

    @BeforeClass
    public void setupApi() throws IOException 
    {
        FileReader reader = new FileReader("./src/test/resources/config.properties");
        prop = new Properties();
        prop.load(reader);

        RestAssured.baseURI = prop.getProperty("baseURI").trim();
    }
}