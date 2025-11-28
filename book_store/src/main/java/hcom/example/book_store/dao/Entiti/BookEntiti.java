package hcom.example.book_store.dao.Entiti;

import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.FieldDefaults;

import java.util.List;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Table(name = "BOOK")
@FieldDefaults(level = AccessLevel.PRIVATE)
public class BookEntiti {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
     Long id;
    String name;
    String auth ;
    String price;
    @ManyToMany
    List<StudentEntiti> studentEntitis;



}
