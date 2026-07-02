package com.food_delivery_app.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

@Entity
@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
public class FoodItem {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;

    private  String name;

    private String description;

    private Double price;

    private String category;

    private String imageUrl;

    private Boolean available;

    @OneToMany(mappedBy = "foodItem")
    @JsonIgnore
    private List<OrderItem> orderItem;

    @OneToMany(mappedBy = "foodItem")
    @JsonIgnore
    private List<Review> reviews;
}
