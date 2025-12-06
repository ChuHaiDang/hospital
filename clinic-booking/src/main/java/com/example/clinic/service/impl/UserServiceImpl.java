package com.example.clinic.service.impl;

import com.example.clinic.dto.AccountRequest;
import com.example.clinic.dto.DoctorDto;
import com.example.clinic.dto.UserDto;
import com.example.clinic.mapper.UserMapper;
import com.example.clinic.model.User;
import com.example.clinic.model.enums.RoleName;
import com.example.clinic.repository.UserRepository;
import com.example.clinic.service.DoctorService;
import com.example.clinic.service.UserService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
@Transactional
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;
    private final DoctorService doctorService;

    public UserServiceImpl(UserRepository userRepository, DoctorService doctorService) {
        this.userRepository = userRepository;
        this.doctorService = doctorService;
    }

    @Override
    public UserDto create(AccountRequest request) {
        Optional<User> existing = userRepository.findByEmail(request.getEmail());
        if (existing.isPresent()) {
            throw new IllegalArgumentException("Email đã tồn tại");
        }

        User user = User.builder()
            .fullName(request.getFullName())
            .email(request.getEmail())
            .password(request.getPassword())
            .phone(request.getPhone())
            .address(request.getAddress())
            .role(request.getRole())
            .build();
        UserDto userDto = UserMapper.toDto(userRepository.save(user));
        if(request.getRole() == RoleName.DOCTOR){
            DoctorDto doctorDto = DoctorDto.builder()
                    .fullName(request.getFullName())
                    .email(request.getEmail())
                    .phone(request.getPhone())
                    .userId(userDto.getId())
                    .build();
            doctorService.create(doctorDto);
        }
        return userDto;
    }

    @Override
    public UserDto update(Long id, AccountRequest request) {
        User user = userRepository.findById(id)
            .orElseThrow(() -> new IllegalArgumentException("Không tìm thấy tài khoản"));

        if (!user.getEmail().equals(request.getEmail())) {
            userRepository.findByEmail(request.getEmail()).ifPresent(u -> {
                if (!u.getId().equals(id)) {
                    throw new IllegalArgumentException("Email đã được sử dụng bởi tài khoản khác");
                }
            });
        }

        user.setFullName(request.getFullName());
        user.setEmail(request.getEmail());
        user.setPhone(request.getPhone());
        user.setAddress(request.getAddress());
        user.setRole(request.getRole());

        if (request.getPassword() != null && !request.getPassword().isBlank()) {
            user.setPassword(request.getPassword());
        }

        return UserMapper.toDto(userRepository.save(user));
    }

    @Override
    public UserDto getById(Long id) {
        return userRepository.findById(id)
            .map(UserMapper::toDto)
            .orElseThrow(() -> new IllegalArgumentException("Không tìm thấy tài khoản"));
    }

    @Override
    public List<UserDto> getAll() {
        return userRepository.findAll().stream()
            .map(UserMapper::toDto)
            .collect(Collectors.toList());
    }

    @Override
    public List<UserDto> getByRole(RoleName role) {
        return userRepository.findByRole(role).stream()
            .map(UserMapper::toDto)
            .collect(Collectors.toList());
    }

    @Override
    public void delete(Long id) {
        if (!userRepository.existsById(id)) {
            throw new IllegalArgumentException("Không tìm thấy tài khoản");
        }
        doctorService.deleteByUserId(userRepository.findById(id).get().getId());
        userRepository.deleteById(id);
    }
}
