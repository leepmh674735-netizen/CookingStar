package com.cooking.star.pager;

import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@ToString
public class Pager {

	private Long page;

	private Long perPage;

	private Long startNum;

	private boolean pre = true;

	private boolean next = true;

	private String search = "";

	private String kind;

	private Long start;

	private Long end;

	public Long getPage() {
		if (this.page == null || this.page < 1) {
			this.page = 1L;
		}
		return page;
	}

	public Long getPerPage() {
		if (this.perPage == null || this.perPage < 1) {
			this.perPage = 5L;
		}
		return perPage;
	}

	public void makeStartNum() {
		this.startNum = (this.getPage() - 1) * this.getPerPage();
	}

	public void makeBlock(Long totalCount) {

		Long perBlock = 5L;

		if (totalCount == 0) {
			perBlock = 1L;
			next = false;
			pre = false;
		}

		Long totalPage = totalCount / this.getPerPage();
		if (totalCount % getPerPage() != 0) {
			totalPage++;
		}

		Long totalBlock = totalPage / perBlock;
		if (totalPage % perBlock != 0) {
			totalBlock++;
		}

		Long curBlock = this.getPage() / perBlock;
		if (getPage() % perBlock != 0) {
			curBlock++;
		}

		start = (curBlock - 1) * perBlock + 1;
		end = curBlock * perBlock;

		if (curBlock == totalBlock) {
			end = totalPage;
			next = false;
		}
		if (curBlock < 2) {
			pre = false;
		}
	}
}
