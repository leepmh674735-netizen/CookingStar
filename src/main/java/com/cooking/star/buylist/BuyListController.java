package com.cooking.star.buylist;

import java.security.Principal;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/buylist/*")
public class BuyListController {

	@Autowired
	private BuyListService buyListService;

	@GetMapping
	public String orderComplete(Principal principal, RedirectAttributes allot) throws Exception {

		if (principal == null) {
			return "redirect:/member/login";
		}

		String username = principal.getName();
		BuyListDTO buyListDTO = new BuyListDTO();
		buyListDTO.setUsername(username);

		int result = buyListService.setBuyList(buyListDTO);

		if (result > 0) {

			allot.addFlashAttribute("msg", result + "건의 주문이 완료되었습니다.");
			return "redirect:/buylist/list";
		} else {
			allot.addFlashAttribute("msg", "결제할 상품이 없거나 처리에 실패했습니다.");
			return "redirect:/cart/list";
		}
	}

	@GetMapping("list")
	public String getBuyList(Principal principal, Model model) throws Exception {
		if (principal == null) {
			return "redirect:/member/login";
		}

		BuyListDTO buyListDTO = new BuyListDTO();
		buyListDTO.setUsername(principal.getName());

		List<BuyListDTO> list = buyListService.getBuyList(buyListDTO);
		model.addAttribute("list", list);

		return "buylist/list";
	}

}
