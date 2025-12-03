package vn.Duc.entity;

import java.io.Serializable;
import jakarta.persistence.*;
import lombok.*;
@Entity
@Table(name = "videos")
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Video implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer videoId;

	private String title;
	private String poster;
	private Integer views;
	private String description;
	private Boolean active;

	@ManyToOne
	@JoinColumn(name = "categoryId")
	private Category category;
}
