package com.example.demo.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.entity.Form;
import com.example.demo.repo.FormRepo;

@Service
public class FormService {
	@Autowired
	private FormRepo formRepo;
	
	
	public Form addData(Form form) {
		return formRepo.save(form);
	}


	public List<Form> allData() {
		
		return formRepo.findAll();
	}

}
