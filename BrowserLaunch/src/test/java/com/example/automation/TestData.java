package com.example.automation;

import java.util.HashMap;
import java.util.Map;

public class TestData {

    public static Map<String, String> contactsTestData(){
        Map<String, String> contactData = new HashMap<>();
        contactData.put("firstName", "Laxmi");
        contactData.put("lastName", "Devaraj");
        contactData.put("email", "laxmi.devaraj@example.com");
        contactData.put("message", "Hello Selenium!");
        return contactData;
    }
    
}