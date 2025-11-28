package hcom.example.car_story.dao.repository;

import hcom.example.car_story.dao.entity.ModelEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ModelRepository extends JpaRepository<ModelEntity , Long> {
}
