package com.cooking.star.cookinggood;

import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface CookingGoodMapper {

	public int count(CookingGoodDTO cookingGoodDTO) throws Exception;

	public int good(CookingGoodDTO cookingGoodDTO) throws Exception;

	public int goodDelete(CookingGoodDTO cookingGoodDTO) throws Exception;

	public int goodUp(CookingGoodDTO cookingGoodDTO) throws Exception;

	public int goodDown(CookingGoodDTO cookingGoodDTO) throws Exception;

	public int getGoodCount(CookingGoodDTO cookingGoodDTO) throws Exception;

}
