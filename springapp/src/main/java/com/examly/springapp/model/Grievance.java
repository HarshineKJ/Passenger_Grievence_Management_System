// package com.examly.springapp.model;

// import jakarta.persistence.Column;
// import jakarta.persistence.Entity;
// import jakarta.persistence.GeneratedValue;
// import jakarta.persistence.GenerationType;
// import jakarta.persistence.Id;
// import jakarta.persistence.JoinColumn;
// import jakarta.persistence.ManyToOne;

// @Entity
// public class Grievance {
//     @Id
//     @GeneratedValue(strategy=GenerationType.IDENTITY)
//     private long grievanceId;
//     @Column
//     private String title;
//     @Column
//     private String description;
//     @Column
//     private String priority; 

//     @ManyToOne
//     @JoinColumn(name="complaint_id")
//     private User complainant;

//     @ManyToOne
//     @JoinColumn(name="category_id")
//     private GrievanceCategory grievanceCategory;

//     public Grievance(){
//     }
//     public Grievance(String title,String description,String priority)
//     {
//         this.title=title;
//         this.description=description;
//         this.priority=priority;
//     }
//     public long getGrievanceId()
//     {
//         return grievanceId;
//     }
//     public String getTitle()
//     {
//         return title;
//     }
//     public String getDescription()
//     {
//         return description;
//     }
//     public String getPriority()
//     {
//         return priority;
//     }
//     public void setGrievanceId(long grievanceId)
//     {
//         this.grievanceId=grievanceId;
//     }
//     public void setTitle(String title)
//     {
//         this.title=title;
//     }
//     public void setDescription(String description)
//     {
//         this.description=description;
//     }
//     public void setPriority(String priority)
//     {
//         this.priority=priority;
//     }
//     public User getComplainant() {
//         return complainant;
//     }
//     public void setComplainant(User complainant) {
//         this.complainant = complainant;
//     }
//     public GrievanceCategory getGrievanceCategory() {
//         return grievanceCategory;
//     }
//     public void setGrievanceCategory(GrievanceCategory grievanceCategory) {
//         this.grievanceCategory = grievanceCategory;
//     }





    

// }

package com.examly.springapp.model;

import org.hibernate.annotations.Cascade;
import org.hibernate.annotations.CascadeType;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;

@Entity
public class Grievance {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long grievanceId;

    @Column
    private String title;

    @Column
    private String description;

    @Column
    private String priority;

    @ManyToOne
    @JoinColumn(name = "user_id")  // Fixed column name
    @Cascade(value=CascadeType.REFRESH)
    private User complainant;

    @ManyToOne
    @JoinColumn(name = "category_id")
    private GrievanceCategory grievanceCategory;

    public Grievance() {}

    public Grievance(String title, String description, String priority) {
        this.title = title;
        this.description = description;
        this.priority = priority;
    }

    // Standard getters and setters
    public long getGrievanceId() {
        return grievanceId;
    }

    public void setGrievanceId(long grievanceId) {
        this.grievanceId = grievanceId;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getPriority() {
        return priority;
    }

    public void setPriority(String priority) {
        this.priority = priority;
    }

    public User getComplainant() {
        return complainant;
    }

    public void setComplainant(User complainant) {
        this.complainant = complainant;
    }

    public GrievanceCategory getGrievanceCategory() {
        return grievanceCategory;
    }

    public void setGrievanceCategory(GrievanceCategory grievanceCategory) {
        this.grievanceCategory = grievanceCategory;
    }
}
