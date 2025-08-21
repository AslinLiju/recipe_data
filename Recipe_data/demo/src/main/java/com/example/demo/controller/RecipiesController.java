package com.example.demo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.model.RecipiesModel;
import com.example.demo.service.RecipiesService;

@RestController
@RequestMapping("/api/recipes")
public class RecipiesController {

    @Autowired
    private RecipiesService recipiesService;

    @GetMapping("/all")
    public List<RecipiesModel> getAllRecipies() {
        return recipiesService.getAllRecipies();
    }
}
