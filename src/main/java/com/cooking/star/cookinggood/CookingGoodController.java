package com.cooking.star.cookinggood;

import java.security.Principal;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

@Controller
@RequestMapping("/mycooking/*")
public class CookingGoodController {
	
	@Autowired
	private CookingGoodService cookingGoodService;
	
	@PostMapping
	@ResponseBody
	public CookingGoodResponseDTO good(CookingGoodDTO cookingGoodDTO, Principal principal) throws Exception {

		String username = principal.getName();
		
		cookingGoodDTO.setUsername(username);
		
		return cookingGoodService.toggleGood(cookingGoodDTO);
	}

}
