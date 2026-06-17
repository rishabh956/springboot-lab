package com.springbootec2.demo.controllers;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/name")
public class NameController {

	
	@Value("${app.file.path}")
	String path ;
	
	@GetMapping
	public String getName()
	{
		String ans = "";
		 try (BufferedReader reader =
                 new BufferedReader(new FileReader(path))) {
			 String line ;

        while ((line = reader.readLine()) != null) {
            ans = line;
        }

	    } catch (IOException e) {
	        e.printStackTrace();
	    }
		 return ans ;
	}
	
	@PostMapping("/{name}")
	public void addName(@PathVariable String name)
	{
		try (BufferedWriter writer =
                new BufferedWriter(new FileWriter(path))) {

       writer.write(name);
	   } catch (IOException e) {
	       e.printStackTrace();
	   }
		
	}
}
