package com.example.Relation1_ex.Service;

import com.example.Relation1_ex.Api.ApiException;
import com.example.Relation1_ex.DTO.In.AddressDtoIn;
import com.example.Relation1_ex.DTO.Out.AddressDtoOut;
import com.example.Relation1_ex.Model.Address;
import com.example.Relation1_ex.Model.Teacher;
import com.example.Relation1_ex.Repository.AddressRepository;
import com.example.Relation1_ex.Repository.TeacherRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class AddressService {

    private final AddressRepository addressRepository;
    private final TeacherRepository teacherRepository;

    public List<AddressDtoOut> getAddress(){

        List<AddressDtoOut> addresses = new ArrayList<>();

        for(Address address : addressRepository.findAll()){
            addresses.add(convertToDto(address));
        }
        return addresses;
    }

    public AddressDtoOut addAddress(AddressDtoIn addressDtoIn){

        Address address = convertToEntity(addressDtoIn);

        Address addedAddress = addressRepository.save(address);

        return convertToDto(addedAddress);
    }

    public AddressDtoOut updateAddress(Integer addressId, AddressDtoIn addressDtoIn) {

        Address oldAddress = addressRepository.findAddressById(addressId);

        if(oldAddress == null){
            throw new ApiException("Address not found");
        }

        Teacher teacher = teacherRepository.findTeacherById(addressDtoIn.getTeacherId());

        if(teacher == null){
            throw new ApiException("Teacher not found");
        }

        oldAddress.setArea(addressDtoIn.getArea());
        oldAddress.setStreet(addressDtoIn.getStreet());
        oldAddress.setBuildingNum(addressDtoIn.getBuildingNum());
        oldAddress.setTeacher(teacher);

        Address updatedAddress = addressRepository.save(oldAddress);

        return convertToDto(updatedAddress);
    }


    public void deleteAddress(Integer addressId){

        Address address = addressRepository.findAddressById(addressId);

        if(address == null){
            throw new ApiException("Address not found");
        }

        addressRepository.delete(address);
    }

    public AddressDtoOut convertToDto(Address address){
        return new AddressDtoOut(address.getId(),address.getArea(),address.getStreet(),address.getBuildingNum());
    }

    public Address convertToEntity(AddressDtoIn addressDtoIn){

       Teacher teacher = teacherRepository.findTeacherById(addressDtoIn.getTeacherId());

       if(teacher == null){
           throw new ApiException("Teacher not found");
       }

       Address address = new Address();

       address.setArea(addressDtoIn.getArea());
       address.setStreet(addressDtoIn.getStreet());
       address.setBuildingNum(addressDtoIn.getBuildingNum());

       address.setTeacher(teacher);

       return address;

    }
}
