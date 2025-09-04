package com.example.demo.service;

import com.example.demo.dto.UserDto;
import com.example.demo.entity.User;
import com.example.demo.exception.UserNotFoundException;
import com.example.demo.mapper.DtoMapper;
import com.example.demo.repository.UserRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@AllArgsConstructor
public class UserService {

    private final UserRepository repo;

    public UserDto createUser(UserDto userDto){
        User user = DtoMapper.mapToUser(userDto);
        User savedUser = repo.save(user);
        return DtoMapper.mapToUserDto(savedUser);
    }

    public UserDto getUserById(Long id){
        User user = repo.findById(id)
                .orElseThrow(() -> new UserNotFoundException(id));
        return DtoMapper.mapToUserDto(user);
    }

    public List<UserDto> getAllUsers(){
        List<User> users = repo.findAll();
        return users.stream()
                .map(user -> DtoMapper.mapToUserDto(user))
                .collect(Collectors.toList());
    }

    public UserDto updateUser(Long id, UserDto userDto){
        User existingUser = repo.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found with given id"));

        existingUser.setName(userDto.getName());
        existingUser.setEmail(userDto.getEmail());
        User savedUser = repo.save(existingUser);

        return DtoMapper.mapToUserDto(savedUser);
    }

    public void deleteUser(Long id){
        User user = repo.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found with given id"));

        repo.delete(user);
    }
}
