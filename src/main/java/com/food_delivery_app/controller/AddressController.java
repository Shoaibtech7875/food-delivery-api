package com.food_delivery_app.controller;

import com.food_delivery_app.entity.Address;
import com.food_delivery_app.implementation.AddressServiceImple;
import com.food_delivery_app.response.ApiResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/address/api")
public class AddressController {

    @Autowired
    private AddressServiceImple addressServiceImple;

    @PostMapping("/create")
    public ResponseEntity<ApiResponse> createAddress(@RequestBody Address address){
        Address addressCreate = addressServiceImple.createAddress(address);

        ApiResponse response= new ApiResponse(
                "Address Add Successfully"
                ,addressCreate
                , HttpStatus.CREATED);
        return new ResponseEntity<>(response,HttpStatus.CREATED);

    }
    @GetMapping("/getAll")
    public ResponseEntity<ApiResponse> fetchAllAddress(){
        List<Address> allAddress = addressServiceImple.getAllAddress();
        ApiResponse response=new ApiResponse(
                "Get All Address Successfully"
                ,allAddress
                ,HttpStatus.ACCEPTED);
        return new ResponseEntity<>(response,HttpStatus.ACCEPTED);

    }
    @GetMapping("/getById/{id}")
    public ResponseEntity<ApiResponse> getById(@PathVariable Long id){
        Address addressById = addressServiceImple.getAddressById(id);
        ApiResponse response=new ApiResponse(
                "Get Address By id Successfully"
                ,addressById
                ,HttpStatus.ACCEPTED);

        return new ResponseEntity<>(response,HttpStatus.ACCEPTED);

    }
    @PutMapping("/update/{id}")
    public ResponseEntity<ApiResponse> updateAddress(@RequestBody Address address,@PathVariable Long id){
        Address addressUpdate = addressServiceImple.updateAddress(address, id);

        ApiResponse response=new ApiResponse(
                "Update Successfully"
                ,addressUpdate
                ,HttpStatus.ACCEPTED);
        return new ResponseEntity<>(response,HttpStatus.ACCEPTED);
    }
    @DeleteMapping("/delete/{id}")
    public ResponseEntity<ApiResponse> deleteById(@PathVariable Long id){

          addressServiceImple.deleteAddress(id);
          ApiResponse response=new ApiResponse(
                "delete address successfully",null,HttpStatus.ACCEPTED);
        return  new ResponseEntity<>(response,HttpStatus.ACCEPTED);
    }
    @GetMapping("/getByUserId/{userId}")
    public ResponseEntity<ApiResponse> getAddressByUserId(@PathVariable Long userId){

        List<Address> addressByUserId = addressServiceImple.getAddressByUserId(userId);

        ApiResponse response=new ApiResponse(
                "getAddressByUserId SuccessFully"
                ,addressByUserId
                ,HttpStatus.ACCEPTED);
        return new ResponseEntity<>(response,HttpStatus.ACCEPTED);
    }
}
