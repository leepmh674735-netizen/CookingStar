package com.cooking.star.gemini;

import com.cooking.star.advice.Advice;

import java.time.LocalDateTime;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

@Component
public class GeminiScheduler {

	private final Advice advice;

	@Autowired
	private GeminiService geminiService;

	@Autowired
	private GeminiMapper geminiMapper;

	GeminiScheduler(Advice advice) {
		this.advice = advice;
	}

	public void init() throws Exception {
		updateGemini();
	}

	@Scheduled(cron = "0 0 6,11,17 * * *")
	public void updateGemini() throws Exception {
		int hour = LocalDateTime.now().getHour();
		String mealTime = (hour < 11) ? "아침" : (hour < 17 ? "점심" : "저녁");

		String newMenu = geminiService.menu(mealTime);

		GeminiDTO geminiDTO = new GeminiDTO();
		geminiDTO.setGeminiContents(newMenu);
		geminiDTO.setMealTime(mealTime);
		geminiMapper.updateMenu(geminiDTO);
	}

}
