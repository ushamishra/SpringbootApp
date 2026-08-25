package com.abc.socialnetwork.controller;


import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import static org.yaml.snakeyaml.nodes.Tag.STR;


@RestController
public class HelloController {

    private Logger logger = LoggerFactory.getLogger(HelloController.class);


    @GetMapping("/hello/{name}")
    public String sayHelloPath(@PathVariable String name){

        logger.debug("Sayhello PathVariable method called");
        logger.info("Sayhello PathVariable method called"+ name);

        return "Hello ,Welcome " + name ;
    }

    @GetMapping("/hello")
    public String sayHelloPaam(@RequestParam String name){

        try {
            logger.debug("Sayhello RequestParam method called");
            logger.info("Sayhello RequestParam method called" + name);

            return "Hello welcome " + name;

        }catch(Exception e){

            return "Sorry some exeption occured " + e.getMessage();
        }
    }


}
