package com.mai.codegengood;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.EnableAspectJAutoProxy;

@SpringBootApplication
@EnableAspectJAutoProxy(exposeProxy = true)
public class CodeGenGoodApplication {

    public static void main(String[] args) {
        SpringApplication.run(CodeGenGoodApplication.class, args);
    }

}
