package onetomany;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.ComponentScan;


@SpringBootApplication
@ComponentScan(basePackages = {"com.example.demo.websocket"})
class Main {

    public static void main(String[] args) {
        SpringApplication.run(Main.class, args);
    }
}
