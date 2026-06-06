package com.example.demo;

import org.springframework.stereotype.Component;

import java.awt.*;

@Component("MyBean")
public class GreetingService {
public void sayHello(){
    System.out.print("Hello Spring How Are you");
}
}
