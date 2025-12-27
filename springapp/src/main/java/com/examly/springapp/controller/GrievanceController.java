package com.examly.springapp.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.examly.springapp.model.Grievance;
import com.examly.springapp.service.GrievanceService;


@RestController
@RequestMapping("/api/grievances")
public class GrievanceController {
    @Autowired
    private GrievanceService grievanceService;

    @PostMapping
    public ResponseEntity<Grievance> createGrievance(@RequestBody Grievance grievance)
    {
        if(grievance==null){
            return ResponseEntity.badRequest().build();
        }
        Grievance saved = grievanceService.saveGrievance(grievance);
        return new  ResponseEntity<>(saved,HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<Grievance>> getAllGrievance(){
        List<Grievance> grievance=grievanceService.getAllGrievance();
        if(grievance.isEmpty()){
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.ok(grievance);
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getGrievanceById(@PathVariable Long id) {
        Grievance grievance = grievanceService.getGrievanceById(id);

        if (grievance == null) {
            return new ResponseEntity<>("Grievance not found", HttpStatus.NOT_FOUND);
        }

        return new ResponseEntity<>(grievance, HttpStatus.OK);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Grievance> updateGrievance(@PathVariable Long id,@RequestBody Grievance grievance)
    {
       Grievance updated = grievanceService.updateGrievance(id,grievance);
       return ResponseEntity.ok(updated);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletegrievance(@PathVariable Long id)
    {
        grievanceService.deleteGrievance(id);
       return ResponseEntity.noContent().build();
    }
    
}
