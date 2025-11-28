package hcom.example.gamerstudent.dao.entiti;

import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import lombok.*;


import lombok.experimental.FieldDefaults;

@Entity
@Table(name="Auth-Jet")
@AllArgsConstructor
@NoArgsConstructor
@Data
@Builder
@FieldDefaults(level = AccessLevel.PRIVATE)
public class AuthEntitiy {
    @Id
    @GeneratedValue (strategy = GenerationType.IDENTITY)
    Long id;
    @Column(unique = true)
    String userName;
    @Email
    String email;
    String password;
}
