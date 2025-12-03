package vn.Duc.entity;
import java.io.Serializable;
import java.util.List;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.NamedQuery;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Data
@Entity
@Table(name = "categories")
@NamedQuery(name = "Category.findAll", query = "SELECT c FROM Category c")
public class Category implements Serializable {
	private static final long serialVersionUID = 1L;
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer  id;
	@Column(name = "categoryName", columnDefinition = "NVARCHAR(255)")
	private String categoryName;
	@Column(columnDefinition = "NVARCHAR(255)")
	private String images;
	@ManyToOne
	@JoinColumn(name = "user_id") // trỏ đúng cột user_id bên DB
	private User user; // tên biến tùy thích
	@Column(name = "categorycode", length = 50)
	private String categoryCode;
	@Column
	private Boolean status;
	// 1 Category -> N Videos
	@OneToMany(mappedBy = "category")
	private List<Video> videos;

}
