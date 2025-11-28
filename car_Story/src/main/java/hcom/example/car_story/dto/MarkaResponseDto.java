package hcom.example.car_story.dto;

import lombok.*;
import lombok.experimental.FieldDefaults;

import java.util.List;

@AllArgsConstructor
@NoArgsConstructor
@Data
@Builder
@FieldDefaults(level = AccessLevel.PRIVATE)
public class MarkaResponseDto {
    String name;
    Integer carCount;
    List<ModelResponseDto>models;
}
