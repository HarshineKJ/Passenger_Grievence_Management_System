package com.examly.springapp.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import com.examly.springapp.model.Department;
import com.examly.springapp.model.User;
import com.examly.springapp.repository.DepartmentRepository;
import com.examly.springapp.repository.UserRepository;

@Service
public class UserService {
    @Autowired
    private UserRepository userRepository;
    @Autowired
    private DepartmentRepository departmentRepository;

    public User saveUser(User user){
        if(user.getDepartment()!=null&&user.getDepartment().getDepartmentId()!=null){
               Department dept=departmentRepository.findById(user.getDepartment().getDepartmentId()).orElse(null);
               user.setDepartment(dept);
        }
        return userRepository.save(user);
    }
    public  Page<User> getAllUsers(Pageable pageable){
        return userRepository.findAll(pageable);
    }
    public List<User> getAllUserWithoutPaginationList(){
        return userRepository.findAll();
    }
    public User getUserById(Long id){
        return userRepository.findById(id).orElse(null);
    }
    public User updateUser(Long id,User user){
       User existingUser=userRepository.findById(id).orElse(null);

       if(existingUser != null){
        existingUser.setUsername(user.getUsername());
        existingUser.setEmail(user.getEmail());
        existingUser.setRole(user.getRole());
        existingUser.setPhoneNumber(user.getPhoneNumber());
        return userRepository.save(existingUser);
       }
       return null;
    }

    
}
