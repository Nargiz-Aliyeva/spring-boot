package hcom.example.shedule;

import jakarta.persistence.Enumerated;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;

@EnableScheduling
@SpringBootApplication
public class SheduleApplication {

    public static void main(String[] args) {
        SpringApplication.run(SheduleApplication.class, args);
    }

}
