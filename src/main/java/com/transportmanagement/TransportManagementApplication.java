package com.transportmanagement;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

@SpringBootApplication
public class TransportManagementApplication {

    public static void main(String[] args) {

        ApplicationContext context =
                SpringApplication.run(
                        TransportManagementApplication.class,
                        args
                );

        displayLoadedBeans(context);
    }

    private static void displayLoadedBeans(
            ApplicationContext context) {

        String[] beanNames = context.getBeanDefinitionNames();

        System.out.println("===== Loaded Spring Beans =====");

        for (String beanName : beanNames) {
            System.out.println(beanName);
        }

        System.out.println("===== Application Started Successfully =====");
    }
}
