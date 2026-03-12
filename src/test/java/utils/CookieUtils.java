package utils;

import org.openqa.selenium.Cookie;
import org.openqa.selenium.WebDriver;

import java.io.*;
import java.util.Set;

public class CookieUtils {

    private static final String COOKIE_FILE = "cookies.txt";

    public static boolean cookiesExist(){

        return new File(COOKIE_FILE).exists();
    }

    public static void saveCookies(WebDriver driver){

        try{

            FileWriter writer = new FileWriter(COOKIE_FILE);

            Set<Cookie> cookies = driver.manage().getCookies();

            for(Cookie cookie : cookies){

                writer.write(cookie.getName()+";"
                        +cookie.getValue()+";"
                        +cookie.getDomain()+";"
                        +cookie.getPath()+";"
                        +cookie.isSecure()+"\n");
            }

            writer.close();

            System.out.println("Cookies saved.");

        }catch(Exception e){

            e.printStackTrace();
        }
    }

    public static void loadCookies(WebDriver driver){

        try{

            BufferedReader reader =
                    new BufferedReader(new FileReader(COOKIE_FILE));

            String line;

            while((line=reader.readLine())!=null){

                String[] data = line.split(";");

                Cookie cookie = new Cookie.Builder(data[0],data[1])
                        .domain(data[2])
                        .path(data[3])
                        .isSecure(Boolean.parseBoolean(data[4]))
                        .build();

                driver.manage().addCookie(cookie);
            }

            reader.close();

            System.out.println("Cookies loaded.");

        }catch(Exception e){

            e.printStackTrace();
        }
    }
}