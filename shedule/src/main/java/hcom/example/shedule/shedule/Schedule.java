package hcom.example.shedule.shedule;

import hcom.example.shedule.dao.entity.UserEntity;
import hcom.example.shedule.service.UserService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.scheduling.annotation.EnableScheduling;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

@Slf4j
@RequiredArgsConstructor
@Component
public class Schedule {
    private final UserService userService;
    @Scheduled(cron = "30 40 13 * * *")

    public void happyBirthDayMessage(){
        var entity = userService.getbDayList();
        for (UserEntity e :entity){

            String text = "hormetli "+e.getFullName() +"ad gunun mubarek";
            log.info(text);
            System.out.println(text);
        }

    }
}
