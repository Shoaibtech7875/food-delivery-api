package com.food_delivery_app.entity;



import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.*;

import java.util.List;

@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class DeliveryBoy {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    private String phoneNumber;

    private String email;

    private String vehicleNumber;

    private Double latitude;

    private Double longitude;

    private Boolean available;

    @OneToMany(mappedBy = "deliveryBoy")
    @JsonIgnore
    private List<Order> orders;
}
