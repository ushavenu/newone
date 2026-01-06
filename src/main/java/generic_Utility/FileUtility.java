package generic_Utility;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

import org.testng.annotations.Test;

public class FileUtility {
	FileInputStream fis;
	Properties prop;
	
	@Test
	public String getBrowser() throws IOException
	{
		fis=new FileInputStream("./src/test/resources/TestData/Commonproperties.properties");
	    prop=new Properties();
		prop.load(fis);
		return(prop.getProperty("browser"));
		
	}
	@Test
	public String geturl() throws IOException
	{
		fis=new FileInputStream("./src/test/resources/TestData/Commonproperties.properties");
	    prop=new Properties();
		prop.load(fis);
		return(prop.getProperty("url"));
		
	}
	
	@Test
	public String getusername() throws IOException
	{
		fis=new FileInputStream("./src/test/resources/TestData/commonproperties.properties");
	    prop=new Properties();
		prop.load(fis);
		return(prop.getProperty("username"));
		
	}
	
	@Test
	public String getpassword() throws IOException
	{
		fis=new FileInputStream("./src/test/resources/TestData/commonproperties.properties");
	    prop=new Properties();
		prop.load(fis);
		return(prop.getProperty("password"));
		
	}
		
}

