package com.tka;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class MyController {

	@GetMapping("/addtocart")
	String addToCart() {
		return "add to cart api hit ";
	}
}
