package com.cooking.star.buylist;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.cooking.star.cart.CartDTO;
import com.cooking.star.cart.CartMapper;

@Service
public class BuyListService {

	@Autowired
	private BuyListMapper buyListMapper;

	@Autowired
	private CartMapper cartMapper;

	@Transactional
	public int setBuyList(BuyListDTO buyListDTO) throws Exception {
		String username = buyListDTO.getUsername();
		CartDTO cartDTO = new CartDTO();
		cartDTO.setUsername(username);

		List<CartDTO> ar = cartMapper.list(cartDTO);

		int result = 0;

		if (ar != null && !ar.isEmpty()) {
			for (CartDTO cart : ar) {
				BuyListDTO buy = new BuyListDTO();
				buy.setUsername(username);
				buy.setProductName(cart.getProductName());
				buy.setProductPrice(cart.getProductPrice());
				buy.setPrductEa(cart.getProductEa());

				buy.setBuyPrice(cart.getProductPrice() * cart.getProductEa());

				result += buyListMapper.setBuyList(buy);
			}

			cartMapper.buyDelete(cartDTO);
		}

		return result;
	}

	public List<BuyListDTO> getBuyList(BuyListDTO buyListDTO) throws Exception {
		return buyListMapper.getBuyList(buyListDTO);
	}

}
