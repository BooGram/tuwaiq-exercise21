package com.example.tuwaiqexercise21.Service;

import com.example.tuwaiqexercise21.Api.ApiException;
import com.example.tuwaiqexercise21.DTO.IN.AddressDTOIN;
import com.example.tuwaiqexercise21.Model.Address;
import com.example.tuwaiqexercise21.Model.Teacher;
import com.example.tuwaiqexercise21.Repository.AddressRepository;
import com.example.tuwaiqexercise21.Repository.TeacherRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AddressService {

    private final AddressRepository addressRepository;
    private final TeacherRepository teacherRepository;

    public void addAddress(Integer teacherId, AddressDTOIN addressDTOIN) {
        Teacher teacher = teacherRepository.findTeacherById(teacherId);

        if (teacher == null) {
            throw new ApiException("Teacher not found");
        }

        if (addressRepository.findAddressById(teacherId) != null) {
            throw new ApiException("Teacher already has an address");
        }

        Address address = new Address();
        address.setArea(addressDTOIN.getArea());
        address.setStreet(addressDTOIN.getStreet());
        address.setBuildingNumber(addressDTOIN.getBuildingNumber());
        address.setTeacher(teacher);

        addressRepository.save(address);
    }

    public void updateAddress(Integer teacherId, AddressDTOIN addressDTOIN) {
        Address oldAddress = addressRepository.findAddressById(teacherId);

        if (oldAddress == null) {
            throw new ApiException("Address not found");
        }

        Teacher teacher = teacherRepository.findTeacherById(teacherId);

        if (teacher == null) {
            throw new ApiException("Teacher not found");
        }

        oldAddress.setArea(addressDTOIN.getArea());
        oldAddress.setStreet(addressDTOIN.getStreet());
        oldAddress.setBuildingNumber(addressDTOIN.getBuildingNumber());
        oldAddress.setTeacher(teacher);

        addressRepository.save(oldAddress);
    }

    public void deleteAddress(Integer teacherId) {
        Address address = addressRepository.findAddressById(teacherId);

        if (address == null) {
            throw new ApiException("Address not found");
        }

        addressRepository.delete(address);
    }
}