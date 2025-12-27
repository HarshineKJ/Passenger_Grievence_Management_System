// package com.examly.springapp.repository;

// import java.util.List;

// import org.springframework.data.jpa.repository.*;
// import org.springframework.data.repository.query.Param;
// import org.springframework.stereotype.Repository;

// import com.examly.springapp.model.Comment;

// @Repository
// public interface CommentRepository extends JpaRepository<Comment, Long> {


//     @Query("SELECT c FROM Comment c")
//     List<Comment> getAllCommentsJPQL();

//     @Query("SELECT c FROM Comment c WHERE c.commentId = :id")
//     Comment getCommentByIdJPQL(@Param("id") Long id);
// }

package com.examly.springapp.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.examly.springapp.model.Comment;

@Repository
public interface CommentRepository extends JpaRepository<Comment, Long> {
}


