package isgb.lig.miniprojet.Repostry;

import isgb.lig.miniprojet.Model.Address;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface AddressRepostry  extends JpaRepository<Address, Integer> {
}
