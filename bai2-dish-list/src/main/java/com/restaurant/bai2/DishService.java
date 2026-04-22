package com.restaurant.bai2;

import com.restaurant.common.Dish;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class DishService {

    public List<Dish> findAll() {
        List<Dish> dishes = new ArrayList<>();
        dishes.add(new Dish(1, "Com ga Hoi An", 55000, true));
        dishes.add(new Dish(2, "Pho bo tai", 65000, true));
        dishes.add(new Dish(3, "Bun cha Ha Noi", 60000, false));
        dishes.add(new Dish(4, "Goi cuon tom thit", 45000, true));
        return dishes;
    }
}
