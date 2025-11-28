package hcom.example.book_store.dto;

import hcom.example.book_store.dao.Entiti.BookEntiti;
import hcom.example.book_store.dao.Entiti.StudentEntiti;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class StudetDto {
    String sName;
    String sSurName;
    List<BookEntiti> bookEntitis;
    List<StudentEntiti>studentEntitis;
}
