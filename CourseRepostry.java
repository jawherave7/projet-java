package isgb.lig.miniprojet.Repostry;

import isgb.lig.miniprojet.Model.Course;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CourseRepostry extends JpaRepository<Course, Integer> {
}
