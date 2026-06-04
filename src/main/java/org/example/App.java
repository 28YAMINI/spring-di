package org.example;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

/**
 * Hello world!
 *
 */
public class App 
{
    public static void main( String[] args )
    {
        ApplicationContext context = new ClassPathXmlApplicationContext("beans.xml");
        Customer customer1 = context.getBean("customer1", Customer.class);
//        Customer customer2 = context.getBean("customer2", Customer.class);
        System.out.println(customer1);
        Address shippingAddress = context.getBean("shippingAddress", Address.class);
        System.out.println(shippingAddress);
        System.out.println( "Hello World!" );
    }
}
