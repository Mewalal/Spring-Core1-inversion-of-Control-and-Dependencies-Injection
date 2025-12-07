package com.CodingWithInfiniteTech;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class App {
    public static void main(String[] args) {
       ApplicationContext AppCont = new ClassPathXmlApplicationContext("applicationContext.xml");
        BulbService bs =(BulbService) AppCont.getBean("bs");
         System.out.println(bs.askBulb());
    }
}
