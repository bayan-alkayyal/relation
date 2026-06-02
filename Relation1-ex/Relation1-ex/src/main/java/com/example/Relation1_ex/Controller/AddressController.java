package com.example.Relation1_ex.Controller;

import com.example.Relation1_ex.Api.ApiResponse;
import com.example.Relation1_ex.DTO.In.AddressDtoIn;
import com.example.Relation1_ex.Model.Address;
import com.example.Relation1_ex.Repository.AddressRepository;
import com.example.Relation1_ex.Service.AddressService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/address")
@RequiredArgsConstructor
public class AddressController {

    private final AddressService addressService;

    @GetMapping("/get")
    public ResponseEntity<?> getAddress(){
        return ResponseEntity.status(200).body(addressService.getAddress());
    }

    @PostMapping("/add")
    public ResponseEntity<?> addAddress(@RequestBody @Valid AddressDtoIn addressDtoIn){

        addressService.addAddress(addressDtoIn);
        return ResponseEntity.status(200).body(new ApiResponse("Address added successfully"));
    }

    @PutMapping("/update/{addressId}")
    public ResponseEntity<?> updateAddress(@PathVariable Integer addressId , @RequestBody @Valid AddressDtoIn addressDtoIn){

        addressService.updateAddress(addressId, addressDtoIn);
        return ResponseEntity.status(200).body(new ApiResponse("Address updated successfully"));
    }

    @DeleteMapping("/delete/{addressId}")
    public ResponseEntity<?> deleteAddress(@PathVariable Integer addressId){

        addressService.deleteAddress(addressId);
        return ResponseEntity.status(200).body(new ApiResponse("Address deleted successfully"));
    }
}
