package com.klu.cicd.controller;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/")
@CrossOrigin("*")

public class ArthCalc {
	@GetMapping("add/{A}/{B}")
	public String add(@PathVariable("A") int a, @PathVariable("B") int b) {
		return "Addition of 2 numbers = " +(a+b);
		
	}

}
