package com.cooking.star.log;

import java.util.List;
import java.util.Map;

import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface LogMapper {

	public int insertLog(LogDTO logDTO) throws Exception;

	public List<Map<String, Object>> logRanking() throws Exception;
	
}
