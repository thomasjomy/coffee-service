package in.jt.kaizen.coffee.repository;

import java.util.List;

import in.jt.kaizen.coffee.model.Coffee;

import org.springframework.data.jpa.repository.JpaRepository;

public interface CoffeeRepository extends JpaRepository<Coffee, Long> {
    List<Coffee> findByName(String name);
}
