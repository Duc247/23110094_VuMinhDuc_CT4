package vn.Duc.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import jakarta.validation.Valid;
import vn.Duc.entity.User;
import vn.Duc.model.UserModel;
import vn.Duc.services.UserService;

@Controller
@RequestMapping("/manager/users")
public class ManagerUserController {

    @Autowired
    private UserService userService;

    @GetMapping
    public String listUsers(@RequestParam(name = "keyword", required = false) String keyword, Model model) {
        List<User> users = userService.searchByKeyword(keyword);
        model.addAttribute("users", users);
        model.addAttribute("keyword", keyword);
        return "manager/users/list";
    }

    @GetMapping("/create")
    public String createForm(Model model) {
        UserModel userModel = new UserModel();
        userModel.setIsEdit(false);
        userModel.setAdmin(false);
        model.addAttribute("userModel", userModel);
        return "manager/users/form";
    }

    @GetMapping("/edit/{id}")
    public String editForm(@PathVariable("id") Integer id, Model model, RedirectAttributes redirectAttributes) {
        Optional<User> optionalUser = userService.findById(id);
        if (optionalUser.isEmpty()) {
            redirectAttributes.addFlashAttribute("message", "Không tìm thấy người dùng.");
            return "redirect:/manager/users";
        }

        UserModel userModel = new UserModel();
        BeanUtils.copyProperties(optionalUser.get(), userModel);
        userModel.setIsEdit(true);
        model.addAttribute("userModel", userModel);
        return "manager/users/form";
    }

    @PostMapping("/save")
    public String saveUser(@Valid @ModelAttribute("userModel") UserModel userModel,
                           BindingResult result,
                           RedirectAttributes redirectAttributes) {

        if (result.hasErrors()) {
            return "manager/users/form";
        }

        boolean isEdit = Boolean.TRUE.equals(userModel.getIsEdit());

        if (!isEdit && (userModel.getPassword() == null || userModel.getPassword().isBlank())) {
            result.rejectValue("password", "password.empty", "Password không được để trống");
            return "manager/users/form";
        }

        if (!isEdit && userService.existsByUsername(userModel.getUsername())) {
            result.rejectValue("username", "user.exists", "Username đã tồn tại");
            return "manager/users/form";
        }

        if (isEdit) {
            Optional<User> optionalUser = userService.findById(userModel.getId());
            if (optionalUser.isEmpty()) {
                result.rejectValue("id", "user.notFound", "Không tìm thấy người dùng.");
                return "manager/users/form";
            }

            User user = optionalUser.get();
            user.setFullname(userModel.getFullname());
            user.setEmail(userModel.getEmail());
            user.setImages(userModel.getImages());
            user.setAdmin(Boolean.TRUE.equals(userModel.getAdmin()));

            if (userModel.getPassword() != null && !userModel.getPassword().isBlank()) {
                user.setPassword(userModel.getPassword());
            }

            userService.save(user);
        } else {
            User user = new User();
            BeanUtils.copyProperties(userModel, user, "id", "isEdit");
            user.setAdmin(Boolean.TRUE.equals(userModel.getAdmin()));
            userService.save(user);
        }

        redirectAttributes.addFlashAttribute("message", isEdit ? "Cập nhật người dùng thành công!" : "Tạo người dùng thành công!");
        return "redirect:/manager/users";
    }

    @PostMapping("/delete/{id}")
    public String deleteUser(@PathVariable("id") Integer id, RedirectAttributes redirectAttributes) {
        userService.deleteById(id);
        redirectAttributes.addFlashAttribute("message", "Đã xóa người dùng.");
        return "redirect:/manager/users";
    }
}


