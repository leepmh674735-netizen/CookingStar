package com.cooking.star.follow;

import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface FollowMapper {

	public int follow(FollowDTO followDTO) throws Exception;

	public int unfollow(FollowDTO followDTO) throws Exception;

	public int check(FollowDTO followDTO) throws Exception;
}
