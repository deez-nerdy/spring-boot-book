package spring.bookstore.springbootintro.repository.status;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import spring.bookstore.springbootintro.model.Status;
import spring.bookstore.springbootintro.model.StatusName;

@Repository
public interface StatusRepository extends JpaRepository<Status, Long> {
    Status findByStatusName(StatusName name);
}
