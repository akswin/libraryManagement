package com.example.LibraryManagement1.service;

import com.example.LibraryManagement1.dto.RegisterDTO;
import com.example.LibraryManagement1.entity.Registration;
import com.example.LibraryManagement1.mapper.RegisterMapper;
import com.example.LibraryManagement1.repository.RegisterRepository;
import com.example.LibraryManagement1.validation.RegisterValidation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class RegisterService {

    @Autowired
    private RegisterRepository registerRepo;

    @Autowired
    private RegisterMapper mapper;

    @Autowired
    private RegisterValidation validation;

    public List<Registration> getAll() {
        return registerRepo.findAll();
    }

    public RegisterDTO userRegistration(RegisterDTO reg)throws Exception {
        validation.validate(reg);
        Registration regEntity = mapper.toEntity(reg);
        return mapper.toDTO(registerRepo.save(regEntity));
    }

//    public Registration updateDetails(Long id,Registration registers) {
//        registers.setId(id);
//        return registerRepo.save(registers);
//    }

//    public void deleteDetails(Long id) {
//        registerRepo.deleteById(id);
//    }


//    public List<Registration> search(String userName) {
//        return registerRepo.findByUserNameContainingIgnoreCase(userName);
//    }

}
