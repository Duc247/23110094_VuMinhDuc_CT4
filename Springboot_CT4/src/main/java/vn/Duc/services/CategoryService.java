package vn.Duc.services;

import java.util.List;
import java.util.Optional;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import vn.Duc.entity.Category;

public interface CategoryService {

	<S extends Category> S save(S entity);

	Optional<Category> findById(Integer id);

	Page<Category> findByCategoryNameContaining(String name, Pageable pageable);

	List<Category> findByCategoryNameContaining(String name);

	Page<Category> findAll(Pageable pageable);

	List<Category> findAll();

	void deleteById(Integer id);

}
