package genericUtility;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.util.Properties;

public class PropertiesUtility {
	/**
	 * This is an utility method to fetch data from properties file
	 * @throws Exception 
	 * 
	 */
	public String getDataFromREGProperties(String key) throws Exception {
		FileInputStream fis=new FileInputStream(IpathUtility.REGpropertiesPath);
		Properties prop =new Properties();
		prop .load(fis);
		String value=prop.getProperty(key);
		return value;
	}
	
	public String getDataFromLGNProperties(String key) throws Exception {
		FileInputStream fis=new FileInputStream(IpathUtility.LGNpropertiesPath);
		Properties prop =new Properties();
		prop .load(fis);
		String value=prop.getProperty(key);
		return value;
	}
	
	public String getDataFromLSTProperties(String key) throws Exception {
		FileInputStream fis=new FileInputStream(IpathUtility.LSTpropertiesPath);
		Properties prop =new Properties();
		prop .load(fis);
		String value=prop.getProperty(key);
		return value;
	}
	
	
	
}
