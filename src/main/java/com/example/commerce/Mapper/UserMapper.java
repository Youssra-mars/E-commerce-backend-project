package com.example.commerce.Mapper;

import com.example.commerce.Dtos.RegisterUserRequest;
import com.example.commerce.Dtos.UpdateUserRequest;
import com.example.commerce.Dtos.UserDto;
import com.example.commerce.Entities.User;
import java.util.ArrayList;
import java.util.List;

public class UserMapper {

    public UserDto toDto(User user) {
        if (user == null) return null;

        UserDto dto = new UserDto();
        dto.setId(user.getId());
        dto.setName(user.getName());
        dto.setEmail(user.getEmail());
        return dto;
    }

    public List<UserDto> toDtoList(Iterable<User> users) {
        List<UserDto> dtos = new ArrayList<>();
        for (User user : users) {
            dtos.add(toDto(user));
        }
        return dtos;
    }

    public User toEntity(RegisterUserRequest request) {
        if (request == null) return null;

        User user = new User();
        user.setName(request.getName());
        user.setEmail(request.getEmail());
        user.setPassword(request.getPassword());
        return user;
    }

    public void update(UpdateUserRequest request, User user) {
        if (request == null || user == null) return;

        if (request.getName() != null) user.setName(request.getName());
        if (request.getEmail() != null) user.setEmail(request.getEmail());
    }
}
