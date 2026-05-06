package com.madhu.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class TestController {

	@RequestMapping("/hello1")
	public String show1()
	{
		return "Java application development";
	}
	
	@RequestMapping("/hello2")
	public String show2()
	{
		return "Java full stack application development";
	}
	
	@RequestMapping("/hello3")
	public String show3()
	{
		return "MERN application development";
	}
	
	@RequestMapping("/hello4")
	public String show4()
	{
		return "Spring boot application development";
	}
}
