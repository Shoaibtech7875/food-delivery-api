package com.food_delivery_app.implementation;

import com.food_delivery_app.entity.Address;
import com.food_delivery_app.exception.ResourceNotFoundException;
import com.food_delivery_app.repository.AddressRepository;
import com.food_delivery_app.repository.UserRepository;
import com.food_delivery_app.service.AddressService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AddressServiceImple implements AddressService {

    @Autowired
    private AddressRepository addressRepository;

    @Autowired
    private UserRepository userRepository;

    @Override
    public Address createAddress(Address address) {
       return addressRepository.save(address);
    }

    @Override
    public List<Address> getAllAddress() {
        return addressRepository.findAll();
    }

    @Override
    public Address getAddressById(Long id) {
       return addressRepository.findById(id).orElseThrow(() ->
               new ResourceNotFoundException(
                       "Id not found" + id));

    }

    @Override
    public Address updateAddress(Address address, Long id) {

        Address existingAddress = addressRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Address not found with id : " + id));

        existingAddress.setFullName(address.getFullName());
        existingAddress.setPhoneNumber(address.getPhoneNumber());
        existingAddress.setStreet(address.getStreet());
        existingAddress.setCity(address.getCity());
        existingAddress.setState(address.getState());
        existingAddress.setCountry(address.getCountry());
        existingAddress.setPincode(address.getPincode());
        existingAddress.setLandmark(address.getLandmark());

        return addressRepository.save(existingAddress);
    }

    @Override
    public void deleteAddress(Long id) {
        Address address = addressRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Address not found with id : " + id));

        addressRepository.delete(address);
    }

    @Override
    public List<Address> getAddressByUserId(Long userId) {
        return addressRepository.findByUserId(userId);
    }
}
