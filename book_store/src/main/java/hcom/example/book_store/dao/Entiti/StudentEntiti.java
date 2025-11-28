package hcom.example.book_store.dao.Entiti;

import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.FieldDefaults;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Table(name = "student")
@FieldDefaults(level = AccessLevel.PRIVATE)
@Entity
public class StudentEntiti {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    Long id;
    String sName;
    String sSurName;
    @ManyToMany
    @JoinTable(
            name = "student_library",
            joinColumns = @JoinColumn(name = "student_id"),
            inverseJoinColumns = @JoinColumn(name = "book_id")
    )
    List<BookEntiti>bookEntitis;


}
//telebe elave ele ele etki telebe kitabi icareye getire bilsin

