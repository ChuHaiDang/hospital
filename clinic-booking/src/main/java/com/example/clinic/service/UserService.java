package com.example.clinic.service;

import com.example.clinic.dto.AccountRequest;
import com.example.clinic.dto.UserDto;
import com.example.clinic.model.enums.RoleName;

import java.util.List;

public interface UserService {

    UserDto create(AccountRequest request);

    UserDto update(Long id, AccountRequest request);

    UserDto getById(Long id);

    List<UserDto> getAll();

    List<UserDto> getByRole(RoleName role);

    void delete(Long id);
}
