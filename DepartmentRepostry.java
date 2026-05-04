package isgb.lig.miniprojet.Repostry;

import isgb.lig.miniprojet.Model.Department;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface DepartmentRepostry  extends JpaRepository<Department, Integer> {
}
