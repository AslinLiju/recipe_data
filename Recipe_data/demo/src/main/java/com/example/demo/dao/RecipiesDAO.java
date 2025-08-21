package com.example.demo.dao;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.example.demo.model.RecipiesModel;

@Repository
public interface RecipiesDAO extends JpaRepository<RecipiesModel, Long> {
    @Query("SELECT r FROM RecipiesModel r WHERE " +
            "(:cuisine IS NULL OR r.cuisine = :cuisine) AND " +
            "(:title IS NULL OR r.title LIKE %:title%) AND " +
            "(:prepTime IS NULL OR r.prepTime <= :prepTime) AND " +
            "(:cookTime IS NULL OR r.cookTime <= :cookTime) AND " +
            "(:rating IS NULL OR r.rating >= :rating) AND " +
            "(:serves IS NULL OR r.serves <= :serves)")
    List<RecipiesModel> searchRecipies(@Param("cuisine") String cuisine,
                                     @Param("title") String title,
                                     @Param("prepTime") Integer prepTime,
                                     @Param("cookTime") Integer cookTime,
                                     @Param("rating") Double rating,
                                     @Param("serves") Integer serves);
}
