package isgb.lig.miniprojet.Repostry;

import isgb.lig.miniprojet.Model.School;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface SchoolRepostry extends JpaRepository<School, Integer> {
}
