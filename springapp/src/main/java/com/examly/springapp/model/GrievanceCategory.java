package com.examly.springapp.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;

@Entity
public class GrievanceCategory {
    @Id
    @GeneratedValue(strategy=GenerationType.IDENTITY)
    private Long categoryId;
    @Column
    private String categoryName;
    @Column
    private String description;

    @ManyToOne
    @JoinColumn
    private Department department;
    public GrievanceCategory()
    {

    }
    public GrievanceCategory(String categoryName,String description)
    {
        this.categoryName=categoryName;
        this.description=description;
    }
    public Long getCategoryId()
    {
        return categoryId;
    }
    public String getCategoryName()
    {
        return categoryName;
    }
    public String getDescription()
    {
        return description;
    }
    public void setCategoryId(long categoryId)
    {
        this.categoryId=categoryId;
    }
    public void setCategoryName(String categoryName)
    {
        this.categoryName=categoryName;
    }
    public void setDescription(String description)
    {
        this.description=description;
    }
    public Department getDepartment(){
        return department;
    }
    public void setDepartment(Department department){
        this.department=department;
    }
     
}
