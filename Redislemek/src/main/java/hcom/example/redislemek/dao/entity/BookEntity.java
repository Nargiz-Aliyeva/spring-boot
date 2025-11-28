package hcom.example.redislemek.dao.entity;

import hcom.example.redislemek.Utill.enums.Category;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.*;
import lombok.experimental.FieldDefaults;

@Entity
@AllArgsConstructor
@NoArgsConstructor
@Data
@Builder
@FieldDefaults(level = AccessLevel.PRIVATE)
public class BookEntity {
    @Id
    @GeneratedValue (strategy = GenerationType.IDENTITY)
    Long id;
    String title;
    String author;
    Double price;
    Category category;
}
