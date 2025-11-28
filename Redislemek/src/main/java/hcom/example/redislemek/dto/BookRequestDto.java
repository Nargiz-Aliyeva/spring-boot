package hcom.example.redislemek.dto;

import hcom.example.redislemek.Utill.enums.Category;
import lombok.*;
import lombok.experimental.FieldDefaults;

@AllArgsConstructor
@NoArgsConstructor
@Data
@Builder
@FieldDefaults(level = AccessLevel.PRIVATE)
public class BookRequestDto {
    String title;
    String author;
    Double price;
    Category category;
}
