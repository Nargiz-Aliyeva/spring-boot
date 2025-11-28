package hcom.example.car_story;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;

@SpringBootApplication
@EnableFeignClients
public class CarStoryApplication {

    public static void main(String[] args) {
        SpringApplication.run(CarStoryApplication.class, args);
    }

}
