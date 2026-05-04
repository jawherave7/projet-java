package isgb.lig.miniprojet.Repostry;

import isgb.lig.miniprojet.Model.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface StudentRepostry extends JpaRepository<Student, Integer> {
}
