package com.cooking.star.gemini;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import com.cooking.star.log.LogService;
import com.cooking.star.mycooking.MyCookingService;
import com.cooking.star.visit.VisitService;

@Controller
public class GeminiController {

	@Autowired
	private GeminiService geminiService;

	@Autowired
	private GeminiMapper geminiMapper;

	@Autowired
	private MyCookingService myCookingService;

	@Autowired
	private VisitService visitService;

	@Autowired
	private LogService logService;

	@GetMapping("/")
	public String index(Model model) throws Exception {
		
		String menuDB=geminiMapper.getMenu();
		
		model.addAttribute("gemini", menuDB);
		
		List<Map<String, Object>> ar = logService.logRanking();
		model.addAttribute("ranking", ar);
		
		Long totalMemberCount = visitService.getTotalMemberCount();
		Long totalVisitCount = visitService.getTodayVisitCount();
		
		return "index";
	}

}
