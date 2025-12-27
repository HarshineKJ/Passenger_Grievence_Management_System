package com.examly.springapp.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.examly.springapp.model.Comment;
import com.examly.springapp.model.Grievance;
import com.examly.springapp.model.User;
import com.examly.springapp.repository.CommentRepository;
import com.examly.springapp.repository.GrievanceRepository;
import com.examly.springapp.repository.UserRepository;

@Service
public class CommentServiceImpl implements CommentService {

     @Autowired
     private CommentRepository commentRepository; 
     @Autowired
     private UserRepository userRepository; 
     @Autowired
     private GrievanceRepository grievanceRepository; 
     public Comment addComment(Comment comment) { 
        Long userId = comment.getUser().getUserId(); 
        Long grievanceId = comment.getGrievance().getGrievanceId(); 
        User user = userRepository.findById(userId) .orElseThrow(() -> new RuntimeException("User not found")); 
        Grievance grievance = grievanceRepository.findById(grievanceId) .orElseThrow(() -> new RuntimeException("Grievance not found"));
        comment.setUser(user); comment.setGrievance(grievance); 
        return commentRepository.save(comment); 
    }

     
    @Override
    public List<Comment> getAllComments() {
        return commentRepository.findAll();
    }

    @Override
    public Comment getCommentById(Long id) {
        return commentRepository.findById(id).orElse(null);
    }

    @Override
    public Comment updateComment(Long id, Comment comment) {
        Comment existing = commentRepository.findById(id).orElse(null);
        if (existing != null) {
            existing.setContent(comment.getContent());
            existing.setIsInternal(comment.getIsInternal());
            return commentRepository.saveAndFlush(existing);
        }
        return null;
    }
}
