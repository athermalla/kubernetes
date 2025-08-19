# Get familarity with K8S

### Reference Documentation
This app has 3 containers
* Java corretto + Springboot app


### build the java code in any IDE at root folder, 
`mvn clean install` , after the jar is created.
`docker-compose up`
#### There are two endpoints i can try after app successfully launches, port: 8080 , http://localhost:8080/


    @GetMapping("/")
    public String greet() {
        return "<h1>Hello this is K8s! </h1> \n <p>Try sending /errer </p> ";
    }

    @GetMapping("/errer")
    public void checkError() {
        System.out.println("Exited");
        System.exit(101);
    }