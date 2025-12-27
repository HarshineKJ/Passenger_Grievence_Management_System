package com.examly.springapp.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.examly.springapp.model.Department;
import com.examly.springapp.model.GrievanceCategory;
import com.examly.springapp.repository.DepartmentRepository;
import com.examly.springapp.repository.GrievanceCategoryRepository;

@Service
public class GrievanceCategoryService {
    @Autowired
    private GrievanceCategoryRepository repository;
    @Autowired
    private DepartmentRepository departmentRepository;

    public GrievanceCategory save(GrievanceCategory category){
        if(category.getDepartment()!=null&&category.getDepartment().getDepartmentId()!=null){
            Department dept=departmentRepository.findById(category.getDepartment().getDepartmentId()).orElse(null);
            category.setDepartment(dept);
        }
        return repository.save(category);
    }
    public List<GrievanceCategory> getAll(){
        return repository.findAll();
    }
    public GrievanceCategory getById(Long id){
        return repository.findById(id).orElse(null);
    }
    public GrievanceCategory update(Long id,GrievanceCategory updatedCategory){
        GrievanceCategory existing=repository.findById(id).orElse(null);

        if(existing != null){
            existing.setCategoryName(updatedCategory.getCategoryName());
            existing.setDescription(updatedCategory.getDescription());
            return repository.save(existing);
        }
        return null;
    }
    public List<GrievanceCategory> searchByKeyword(String keyword){
        return repository
          .findByCategoryNameContainingIgnoreCaseOrDescriptionContainingIgnoreCase(keyword, keyword);
    }
    
    
}
