package spring.bookstore.springbootintro.repository.category;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import spring.bookstore.springbootintro.model.Category;

@Repository
public interface CategoryRepository extends JpaRepository<Category, Long> {}
