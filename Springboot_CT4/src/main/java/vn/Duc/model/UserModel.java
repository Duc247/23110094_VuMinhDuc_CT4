package vn.Duc.model;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class UserModel {

    private Integer id;

    @NotBlank(message = "Username không được để trống")
    private String username;

    private String password;

    @NotBlank(message = "Họ tên không được để trống")
    private String fullname;

    @NotBlank(message = "Email không được để trống")
    @Email(message = "Email không hợp lệ")
    private String email;

    private Boolean admin;
    private String images;
    private Boolean isEdit; // nếu bạn dùng chung model cho EDIT thông tin người dùng
}
