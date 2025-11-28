package hcom.example.car_story.dao.repository;

import hcom.example.car_story.dao.entity.MarkaEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MarkaRepository  extends JpaRepository<MarkaEntity,Long> {
}
