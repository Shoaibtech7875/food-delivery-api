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
    public class Address {

        @Id
        @GeneratedValue(strategy = GenerationType.IDENTITY)
        private Long id;

        private String fullName;

        private String phoneNumber;

        private String street;

        private String city;

        private String state;

        private String country;

        private String pincode;

        private String landmark;

        @ManyToOne
        @JsonIgnore
        @JoinColumn(name = "user_id")
        private User user;

    @OneToMany(mappedBy = "address")
    @JsonIgnore
    private List<Order> orders;
    }

