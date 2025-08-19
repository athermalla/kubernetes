package com.docker.k8s;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class K8sController {



    @GetMapping("/")
    public String greet() {

        return "<h1>Hello this is K8s! </h1> \n <p>Try sending /errer </p> ";


    }

    @GetMapping("/errer")
    public void checkError() {

        System.out.println("Exited");
        System.exit(101);


    }

}
