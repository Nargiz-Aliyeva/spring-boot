package com.example.usermapper.dao.entiti;

import com.example.usermapper.utill.Gender;
import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.FieldDefaults;

@Entity
@AllArgsConstructor
@NoArgsConstructor
@Data
@Builder
@FieldDefaults(level = AccessLevel.PRIVATE)
@Table(name = "usermapper")
public class UserEntiti {
@Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    Long id;
String userName;
String userSurname;
Integer age;
Gender gender;
}
