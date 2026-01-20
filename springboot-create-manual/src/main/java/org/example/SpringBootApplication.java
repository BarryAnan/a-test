package org.example;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.context.ApplicationContext;

/**
 * Hello world!
 *
 */
@org.springframework.boot.autoconfigure.SpringBootApplication
@MapperScan("org.example.mapper")
public class SpringBootApplication {
    public static void main( String[] args ) {

//        SpringApplication.run(SpringBootApplication.class, args);
        ApplicationContext context = SpringApplication.run(SpringBootApplication.class, args);
        System.out.println(context.getBean("dispatcherServlet"));
    }
}
