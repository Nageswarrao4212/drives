package DataDrivenTesting;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.util.Collection;
import java.util.Properties;
import java.util.Set;

public class ReadingPropertiesFile {

	public static void main(String[] args) throws Exception {
		// TODO Auto-generated method stub
		//location of properties file
		FileInputStream file = new FileInputStream(System.getProperty("user.dir")+"\\testdata\\config.properties");
         //loading properties file
         Properties propobj=new Properties();
         propobj.load(file);
         //reading data from properties file
         String url=propobj.getProperty("appurl");
         String email=propobj.getProperty("email");
         String password=propobj.getProperty("password");
         String orid=propobj.getProperty("orderid");
         String cusid=propobj.getProperty("customerid");
         System.out.println(url+" "+email+" "+password+" "+orid+" "+cusid);
       //Reading all the keys from properties file
        // Set<String> keys=propobj.stringPropertyNames();
         Set<Object> keys=propobj.keySet();//Reading all teh values from properties file
         System.out.println(keys);
         //Reading all the values from properties file
         Collection<Object> values=propobj.values();
         System.out.println(values);
         file.close();
	}

}
