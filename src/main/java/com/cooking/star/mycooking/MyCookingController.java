package com.cooking.star.mycooking;

import java.security.Principal;
import java.util.List;
import com.cooking.star.search.SearchController;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.cooking.star.cookinggood.CookingGoodDTO;
import com.cooking.star.cookinggood.CookingGoodService;
import com.cooking.star.pager.Pager;

@Controller
@RequestMapping("/mycooking/*")
public class MyCookingController {

	private final SearchController searchController;

	@Autowired
	private MyCookingService myCookingService;

	@Autowired
	private CookingGoodService cookingGoodService;

	@Value("${app.mycooking}")
	private String name;

	MyCookingController(SearchController searchController) {
		this.searchController = searchController;
	}

	@ModelAttribute("name")
	public String getName() {

		return this.name;
	}

	@GetMapping("myList")
	public void myList(Principal principal, Model model, Pager pager) throws Exception {
		String username = principal.getName();
		List<MyCookingDTO> ar = myCookingService.myList(username, pager);
		model.addAttribute("myList", ar);

	}

	@GetMapping
	public void allList(Model model, Pager pager) throws Exception {
		List<MyCookingDTO> ar = myCookingService.allList2(pager);
		model.addAttribute("allList", ar);
	}

	@GetMapping("create")
	public void create() throws Exception {

	}

	@PostMapping("create")
	public String create(MyCookingDTO myCookingDTO, Principal principal,
			@RequestParam(name = "attach", required = false) MultipartFile[] attach,
			RedirectAttributes redirectAttributes) throws Exception {
		String username = principal.getName();
		myCookingDTO.setUsername(username);

		try {
			myCookingService.create(myCookingDTO, attach);
		} catch (IllegalArgumentException e) {
			redirectAttributes.addFlashAttribute("errorMessage", e.getMessage());
			redirectAttributes.addFlashAttribute("dto", myCookingDTO);

			return "redirect:./create";
		}

		return "redirect:/mycooking/allList";
	}

	@GetMapping("list")
	public void list(Model model) throws Exception {

		List<MyCookingDTO> ar = myCookingService.list();

		model.addAttribute("list", ar);
	}

	@GetMapping("detail")
	public void detail(MyCookingDTO myCookingDTO, Model model, Principal principal, CookingGoodDTO cookingGoodDTO)
			throws Exception {

		myCookingDTO = myCookingService.detail(myCookingDTO);
		model.addAttribute("dto", myCookingDTO);

		boolean isGood = false;
		if (principal != null) {
			cookingGoodDTO.setUsername(principal.getName());

			isGood = cookingGoodService.count(cookingGoodDTO) > 0;
		}

		model.addAttribute("isGood", isGood);
	}

	@GetMapping("update")
	public String update(MyCookingDTO myCookingDTO, Model model, Principal principal) throws Exception {

		myCookingDTO.setUsername(principal.getName());

		MyCookingDTO dto = myCookingService.detail(myCookingDTO);

		model.addAttribute("dto", dto);
		model.addAttribute("name", "mycooking");

		return "mycooking/update";
	}

	@PostMapping("update")
	public String update(MyCookingDTO myCookingDTO,
			@RequestParam(name = "attach", required = false) MultipartFile[] attach,
			@RequestParam(name = "deleteFileNums", required = false) List<Long> deleteFileNums, Principal principal,
			RedirectAttributes redirectAttributes) throws Exception {

		myCookingDTO.setUsername(principal.getName());

		try {
			myCookingService.update(myCookingDTO, attach, deleteFileNums);
		} catch (IllegalArgumentException e) {

			redirectAttributes.addFlashAttribute("errorMessage", e.getMessage());

			return "redirect:./update?cookingNum=" + myCookingDTO.getCookingNum();
		}

		return "redirect:./detail?cookingNum=" + myCookingDTO.getCookingNum();
	}

	@PostMapping("delete")
	public String delete(MyCookingDTO myCookingDTO, Principal principal) throws Exception {

		myCookingDTO.setUsername(principal.getName());

		myCookingService.delete(myCookingDTO);

		return "redirect:/mycooking/myList";

	}

}
