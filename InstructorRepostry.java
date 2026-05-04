package isgb.lig.miniprojet.Repostry;

import isgb.lig.miniprojet.Model.Instructor;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface InstructorRepostry extends JpaRepository<Instructor, Integer> {
    List<Instructor> findByName(String name);
}
