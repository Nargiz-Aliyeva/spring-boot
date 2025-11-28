package hcom.example.car_story.dao.entity;

import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.FieldDefaults;

import java.util.List;

@Entity
@Table
@AllArgsConstructor
@NoArgsConstructor
@Data
@Builder
@FieldDefaults(level = AccessLevel.PRIVATE)
public class MarkaEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)

    Long id;
    String name;
    @Builder.Default
    Integer CarCount = 0;
    @OneToMany
    @JoinColumn(name = "marka")
    List<ModelEntity>modelEntities;
}
