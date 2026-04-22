package com.restaurant.bai2;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class DishController {
    private final DishService dishService;

    public DishController(DishService dishService) {
        this.dishService = dishService;
    }

    @GetMapping("/bai2/dishes")
    public String showDishes(Model model) {
        model.addAttribute("dishes", dishService.findAll());
        return "bai2/dish-list";
    }
}
