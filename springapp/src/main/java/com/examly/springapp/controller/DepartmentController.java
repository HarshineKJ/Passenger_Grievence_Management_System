package com.examly.springapp.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.examly.springapp.model.Department;
import com.examly.springapp.service.DepartmentService;

@RestController
@RequestMapping("/api/departments")
public class DepartmentController {
   @Autowired
   private DepartmentService departmentService;
    
   @PostMapping
   public ResponseEntity<Department> addDepartment(@RequestBody Department department){
      Department saved=departmentService.addDepartment(department);
      return new ResponseEntity<>(saved,HttpStatus.CREATED);
   }

   @GetMapping

   public ResponseEntity<List<Department>>getAllDepartment()
   {

      return ResponseEntity.ok(departmentService.getAllDepartments());
   }
   @GetMapping("/{id}")
   public ResponseEntity<Department> getDepartmentById(@PathVariable Long id){
      return  ResponseEntity.ok(departmentService.getDepartmentById(id));
   }
   @PutMapping("/{id}")
      public ResponseEntity<Department> updateDepartment(
         @PathVariable Long id,
         @RequestBody Department department){
            return ResponseEntity.ok(departmentService.updateDepartment(id,department));
     }
   @GetMapping("/page/{pageNumber}/{pageSize}")
   public ResponseEntity<Page<Department>> getDepartment(
      @PathVariable int pageNumber,
      @PathVariable int pageSize){
           Page<Department> page = departmentService.getDepartments(pageNumber,pageSize);
           return ResponseEntity.ok(page);
      }


}


