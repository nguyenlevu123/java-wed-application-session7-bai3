package com.re.restaurant.controller;

import com.re.restaurant.model.Food;
import com.re.restaurant.store.FoodStore;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.util.List;
import java.util.Locale;

@Controller
@RequestMapping("/foods")
public class FoodController {
    private static final String UPLOAD_DIR = "C:/RikkeiFood_Temp/";

    @ModelAttribute("categories")
    public List<String> categories() {
        return List.of("Khai vi", "Mon chinh", "Do uong", "Trang mieng", "Topping");
    }

    @GetMapping("/new")
    public String showForm(Model model) {
        if (!model.containsAttribute("food")) {
            model.addAttribute("food", new Food());
        }
        return "food-form";
    }

    @PostMapping
    public String createFood(@ModelAttribute("food") Food food,
                             @RequestParam("image") MultipartFile file,
                             Model model) {
        String validationError = validate(file, food.getPrice());
        if (validationError != null) {
            model.addAttribute("error", validationError);
            model.addAttribute("food", food);
            return "food-form";
        }

        try {
            File uploadDir = new File(UPLOAD_DIR);
            if (!uploadDir.exists() && !uploadDir.mkdirs()) {
                throw new IOException("Khong the tao thu muc upload");
            }

            String originalName = file.getOriginalFilename();
            String storedName = originalName;
            File targetFile = new File(uploadDir, storedName);
            file.transferTo(targetFile);

            food.setImageOriginalName(originalName);
            food.setImageStoredName(storedName);
            food.setImagePath(targetFile.getAbsolutePath());

            Food savedFood = FoodStore.save(food);

            System.out.println("Mon vua them: " + savedFood.getName() + " | " + savedFood.getCategory()
                    + " | " + savedFood.getPrice() + " | " + savedFood.getImagePath());
            System.out.println("Tong so mon hien tai: " + FoodStore.size());

            model.addAttribute("food", savedFood);
            model.addAttribute("message", "Them mon an thanh cong");
            model.addAttribute("totalFoods", FoodStore.size());
            return "food-result";
        } catch (IOException ex) {
            model.addAttribute("error", "Luu file that bai: " + ex.getMessage());
            model.addAttribute("food", food);
            return "food-form";
        }
    }

    private String validate(MultipartFile file, double price) {
        if (file == null || file.isEmpty()) {
            return "Ban phai chon anh truoc khi submit";
        }

        String originalName = file.getOriginalFilename();
        if (originalName == null) {
            return "Ten file khong hop le";
        }

        String lowerName = originalName.toLowerCase(Locale.ROOT);
        if (!(lowerName.endsWith(".jpg") || lowerName.endsWith(".jpeg") || lowerName.endsWith(".png"))) {
            return "Chi chap nhan file .jpg, .jpeg, .png";
        }

        if (price < 0) {
            return "Gia mon an phai >= 0";
        }

        return null;
    }
}
