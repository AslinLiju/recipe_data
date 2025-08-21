package com.example.demo.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.dao.RecipiesDAO;
import com.example.demo.model.RecipiesModel;

@Service
public class RecipiesService {

    @Autowired
    private RecipiesDAO recipiesDAO;

    public List<RecipiesModel> getAllRecipies() {
        return recipiesDAO.findAll();
    }
}
