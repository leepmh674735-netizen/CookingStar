package com.cooking.star.buylist;

import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@ToString
public class BuyListDTO {
	
	private Long buyNum;
	private String username;
	private String productName;
	private Long productPrice;
	private Long prductEa;
	private Long buyPrice;

}
