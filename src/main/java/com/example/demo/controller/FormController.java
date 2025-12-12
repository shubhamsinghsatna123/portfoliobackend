package com.example.demo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.entity.Form;
import com.example.demo.service.FormService;

@RestController
@RequestMapping("/form")
public class FormController {
	
	@Autowired
	private FormService formService;
	
	@PostMapping("/save")
	public Form saveData(@RequestBody Form form) {
		return formService.addData(form);
	}
	
	@GetMapping("/get")
	public List<Form> getData() {
		return formService.allData();
	}

}
