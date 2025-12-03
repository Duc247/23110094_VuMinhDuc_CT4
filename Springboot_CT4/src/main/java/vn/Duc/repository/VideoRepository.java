package vn.Duc.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import vn.Duc.entity.Video;

public interface VideoRepository  extends JpaRepository<Video, Integer > {
	 // Tìm kiếm theo tên video
    @Query("SELECT v FROM Video v WHERE v.title LIKE %?1%")
    List<Video> searchByTitle(String keyword);

    // Lọc theo Category
    @Query("SELECT v FROM Video v WHERE v.category.id = ?1")
    List<Video> findByCategoryId(Integer categoryId);
}
