package vn.Duc.model;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
@Data
@AllArgsConstructor
@NoArgsConstructor
public class CategoryModel {
	private Integer id;
	private String categoryName;
	private String images;
	private String categoryCode;
	private Boolean status;
	private Boolean isEdit;
	
}
