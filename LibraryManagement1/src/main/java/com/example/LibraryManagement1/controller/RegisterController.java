package com.example.LibraryManagement1.controller;

import com.example.LibraryManagement1.dto.RegisterDTO;
import com.example.LibraryManagement1.entity.Registration;
import com.example.LibraryManagement1.service.RegisterService;
import jakarta.validation.Valid;
import jdk.jfr.Registered;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpRequest;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping
public class RegisterController {

    @Autowired
    RegisterService service;

    @GetMapping("/getRegisteredUserDetails")
    public List<Registration> getRegisteredUserDetails(){
        return service.getAll();
    }

    @PostMapping("/userRegistration")
    public ResponseEntity<?> userRegistration(@RequestBody RegisterDTO registerDTO) throws Exception  {
        service.userRegistration(registerDTO);
        try {
            return ResponseEntity.ok().body("register successfully");
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }








//    @PutMapping("/Register/{id}")
//    public Registration updateDetails(@PathVariable Long id,@RequestBody Registration registers){
//        return service.updateDetails(id,registers);
//    }

//    @DeleteMapping("/Register/{id}")
//    public void deleteDetails(@PathVariable Long id){
//        service.deleteDetails(id);
//    }

//    @GetMapping("/Register/search")
//    public List<Registration> search(@RequestParam String userName){
//        return service.search(userName);
//    }


}
