package com.FreshCart.FreshCart.repository;

import com.FreshCart.FreshCart.entity.Category;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface CategoryRepository extends JpaRepository<Category, Long> {
Optional<Category> findById(long id);
}
