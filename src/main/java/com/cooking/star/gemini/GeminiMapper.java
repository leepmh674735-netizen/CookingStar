package com.cooking.star.gemini;

import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface GeminiMapper {

	public String getMenu() throws Exception;

	public int updateMenu(GeminiDTO geminiDTO) throws Exception;
	
	
}
