package com.utilities;

import java.io.File;
import java.io.FileInputStream;
import java.util.Properties;

public class ReadConfig {
        public Properties pro;



        public ReadConfig() {
            File src = new File("./Configuration/config.properties");

            try {
                FileInputStream fis = new FileInputStream(src);
                pro = new Properties();
                pro.load(fis);
            } catch (Exception e) {
                System.out.println("Exceptios is " + e.getMessage());
            }
        }



        public String getApplicationURL() {
            String URL = pro.getProperty("loginURL");
            return URL;
        }
    public String getUserName() {
        String uname = pro.getProperty("webUser");
        return uname;
    }
        public String getPassword() {
        String pass = pro.getProperty("webPassword");
        return pass;
    }








    }
