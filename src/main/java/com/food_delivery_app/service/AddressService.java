package com.food_delivery_app.service;

import com.food_delivery_app.entity.Address;

import java.util.List;

public interface AddressService {

    Address createAddress(Address address);

    List<Address> getAllAddress();

    Address getAddressById(Long id);

    Address updateAddress(Address address, Long id);

    void deleteAddress(Long id);

    List<Address> getAddressByUserId(Long userId);
}
