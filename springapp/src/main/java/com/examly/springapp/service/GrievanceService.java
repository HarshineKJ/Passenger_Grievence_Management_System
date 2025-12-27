package com.examly.springapp.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.examly.springapp.model.Grievance;
import com.examly.springapp.repository.GrievanceRepository;

@Service
public class GrievanceService {
    @Autowired
    private GrievanceRepository grievanceRepository;

    public Grievance saveGrievance(Grievance grievance){
             return grievanceRepository.save(grievance);
    }
    public List<Grievance> getAllGrievance(){
        return grievanceRepository.findAll();
    }
    public Grievance updateGrievance(Long id,Grievance grievance){
       Grievance ex=grievanceRepository.findById(id).orElse(null);
       if(ex!=null)
       {
        ex.setTitle(grievance.getTitle());
        ex.setDescription(grievance.getDescription());
        ex.setPriority(grievance.getPriority());
        ex.setComplainant(grievance.getComplainant());
        ex.setGrievanceCategory(grievance.getGrievanceCategory());
        return grievanceRepository.save(ex);
       }
       return null;
    }
    public Grievance getGrievanceById(Long id){
       return grievanceRepository.findById(id).orElse(null);
    }
    public void deleteGrievance(Long id){
        grievanceRepository.deleteById(id);
    }

    
}
