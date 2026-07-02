package com.food_delivery_app.response;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import org.springframework.http.HttpStatus;


@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
public class ApiResponse {
     private String massage;

     private Object data;

     private HttpStatus status;

}
