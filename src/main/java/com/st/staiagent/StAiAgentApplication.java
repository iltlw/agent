package com.st.staiagent;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class StAiAgentApplication {
//springboot版本太高了，不适配ai
    public static void main(String[] args) {
        SpringApplication.run(StAiAgentApplication.class, args);
    }

}
