package blip.io.refactoring;

import blip.io.refactoring.model.BlipDivisionDto;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface BlipRepository extends JpaRepository<BlipDivisionDto, Long> {
}
