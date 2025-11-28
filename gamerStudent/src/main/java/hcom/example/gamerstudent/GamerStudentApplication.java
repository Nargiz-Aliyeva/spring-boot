package hcom.example.gamerstudent;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cache.annotation.EnableCaching;

@SpringBootApplication
@EnableCaching
public class GamerStudentApplication {

    public static void main(String[] args) {
        SpringApplication.run(GamerStudentApplication.class, args);
    }

}
