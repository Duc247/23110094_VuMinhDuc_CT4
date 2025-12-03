package vn.Duc.entity;

import java.io.Serializable;
import java.util.List;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
@Getter
@Setter
@ToString
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "users")
public class User implements Serializable {
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int id;
	
	 @Column(name = "Username", columnDefinition = "NVARCHAR(255)", length = 100)
	 private String username;
	 @Column(name = "Password", columnDefinition = "NVARCHAR(255)",  length = 100)
	 private String password;
	 @Column(name = "Email",columnDefinition = "NVARCHAR(255)",  length = 100)
	 private String email;
	 @Column(name = "Fullname",columnDefinition = "NVARCHAR(255)",  length = 100)
	 private String fullname;
	 @Column(name = "Admin", columnDefinition = "NVARCHAR(255)", length = 100)
	 private boolean admin;

	 @Column(name = "Images",columnDefinition = "NVARCHAR(255)",  length = 100)
	 private String images;
	    // Một User có nhiều Category
	  @OneToMany(mappedBy = "user")
	  private List<Category> categories; 


}
