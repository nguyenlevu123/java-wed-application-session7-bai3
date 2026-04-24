package com.re.restaurant.store;

import com.re.restaurant.model.Food;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

public final class FoodStore {
    private static final List<Food> FOODS = new ArrayList<>();
    private static final AtomicInteger ID_SEQUENCE = new AtomicInteger(1);

    private FoodStore() {
    }

    public static synchronized Food save(Food food) {
        food.setId(ID_SEQUENCE.getAndIncrement());
        FOODS.add(food);
        return food;
    }

    public static synchronized Food findById(int id) {
        return FOODS.stream()
                .filter(food -> food.getId() == id)
                .findFirst()
                .orElse(null);
    }

    public static synchronized int size() {
        return FOODS.size();
    }
}
