package com.cooking.star.log;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class LogService {

	@Autowired
	private LogMapper logMapper;

	public int insertLog(LogDTO logDTO) throws Exception {

		if (logDTO.getUsername() == null || logDTO.getUsername().isEmpty()) {
			return 0;
		}
		return logMapper.insertLog(logDTO);
	}

	public List<Map<String, Object>> logRanking() throws Exception {
		return logMapper.logRanking();
	}

}
