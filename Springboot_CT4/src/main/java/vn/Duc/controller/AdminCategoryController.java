package vn.Duc.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import vn.Duc.entity.Category;
import vn.Duc.services.CategoryService;

@Controller
@RequestMapping("/admin/categories")
public class AdminCategoryController {

    @Autowired
    private CategoryService categoryService;

    @GetMapping
    public String listCategories(@RequestParam(name = "keyword", required = false) String keyword,
                                 Model model) {

        List<Category> categories;
        if (keyword != null && !keyword.isBlank()) {
            categories = categoryService.findByCategoryNameContaining(keyword.trim());
        } else {
            categories = categoryService.findAll();
        }

        model.addAttribute("categories", categories);
        model.addAttribute("keyword", keyword);
        return "admin/categories";
    }
}


