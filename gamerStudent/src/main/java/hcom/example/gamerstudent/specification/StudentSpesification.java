package hcom.example.gamerstudent.specification;

import hcom.example.gamerstudent.dao.entiti.StudentEntity;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Component;

@Component

public class StudentSpesification {
public static Specification<StudentEntity> hasName(String name) {
    return (root,query,criteriaBuilder) ->
            name == null ? criteriaBuilder.conjunction(): criteriaBuilder.like( root.get(name),"%"+name+"%");
}
}



































