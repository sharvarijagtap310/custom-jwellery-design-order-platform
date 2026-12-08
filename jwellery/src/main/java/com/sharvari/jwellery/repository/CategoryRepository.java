
package com.sharvari.jwellery.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.sharvari.jwellery.entity.Category;

public interface CategoryRepository extends JpaRepository<Category, Long> {

    boolean existsByNameIgnoreCase(String name);

}
