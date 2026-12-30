package com.ms.user.controller;

import org.springframework.beans.BeanUtils;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.ms.user.dtos.UserRecordDto;
import com.ms.user.models.UserModel;
import com.ms.user.services.UserService;

import jakarta.validation.Valid;
import lombok.Builder;

@Builder
@RestController //  Anotação que indica que será um bean gerenciado pelo Spring
public class UserController {

    final UserService userService;

    @PostMapping("/users")
    public ResponseEntity<UserModel> saveUser(
        @RequestBody @Valid UserRecordDto userRecordDto) {
            var userModel = new UserModel();
            BeanUtils.copyProperties(userRecordDto, userModel);
            System.out.println("DTO: " + userRecordDto);
            System.out.println("Model: " + userModel);
            return ResponseEntity.status(HttpStatus.CREATED).body(userService.save(userModel));
        
    }
    
}
