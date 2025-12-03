package vn.Duc.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import vn.Duc.entity.User;

public interface UserRepository  extends JpaRepository<User, Integer > {
	 User findByUsername(String username);

	 User findByUsernameAndPassword(String username, String password);

	 User findByUsernameAndEmail(String username, String email);

	 boolean existsByUsername(String username);
	 
}

//@Query(value = "SELECT * FROM categories c WHERE c.name LIKE %?1%", nativeQuery = true)
//List<Category> searchWithNativeSQL(String name);
//dung ten entity thay vi ten bang trong db
//khac voi query native sql