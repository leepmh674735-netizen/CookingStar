package com.cooking.star.myrecipe;

import java.security.Principal;
import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.cooking.star.bookmark.BookmarkDTO;
import com.cooking.star.bookmark.BookmarkService;
import com.cooking.star.comment.CommentDTO;
import com.cooking.star.comment.CommentMapper;
import com.cooking.star.good.GoodDTO;
import com.cooking.star.good.GoodService;
import com.cooking.star.member.MemberDTO;
import com.cooking.star.pager.Pager;

@Controller
@RequestMapping("/myrecipe/*")
public class MyRecipeController {

	@Autowired
	private GoodService goodService;

	@Autowired
	private BookmarkService bookmarkService;

	@Autowired
	private MyRecipeService myRecipeService;

	@Value("${app.myrecipe}")
	private String name;

	@ModelAttribute("name")
	public String getName() {
		return this.name;
	}

	@Autowired
	private CommentMapper commentMapper;

	@GetMapping("create")
	public void create() throws Exception {
	}

	@PostMapping("create")
	public String create(MemberDTO memberDTO, MyRecipeDTO myRecipeDTO, Principal principal,
			@RequestParam(name = "attach", required = false) MultipartFile[] attach,
			RedirectAttributes redirectAttributes, Model model) throws Exception {

		if (principal == null) {
			return "redirect:/member/login";
		}

		if (myRecipeDTO.getRecipeTitle() == null || myRecipeDTO.getRecipeTitle().trim().isEmpty()) {

			model.addAttribute("dto", myRecipeDTO);
			model.addAttribute("message", "레시피 제목은 필수 입력 사항입니다.");

			return "myrecipe/create";
		}

		myRecipeDTO.setUsername(principal.getName());
		int resut = myRecipeService.create(myRecipeDTO, attach);

		return "redirect/myrecipe/allList";
	}

	@GetMapping("allList")
	public void allList(Pager pager, Model model) throws Exception {
		List<MyRecipeDTO> ar = myRecipeService.allList(pager);
		model.addAttribute("dto", ar);
	}

	@GetMapping("myList")
	public String myList(Pager pager, Principal principal, Model model) throws Exception {
		if (principal == null) {
			return "redirect:/member/login";
		}

		MyRecipeDTO myRecipeDTO = new MyRecipeDTO();
		myRecipeDTO.setUsername(principal.getName());
		List<MyRecipeDTO> ar =myRecipeService.myList(pager, myRecipeDTO);
		model.addAttribute("dto", ar);

		return "myrecipe/myList";
	}

	@GetMapping("detail")
	public void detail(MyRecipeDTO myRecipeDTO, Model model, Principal principal) throws Exception {
		myRecipeService.updateHit(myRecipeDTO);
		myRecipeDTO = myRecipeService.detail(myRecipeDTO);
		model.addAttribute("dto", myRecipeDTO);

		boolean isGood = false;
		boolean isBookmark = false;

		if (principal != null) {
			GoodDTO goodDTO = new GoodDTO();
			goodDTO.setRecipeNum(myRecipeDTO.getRecipeNum());
			goodDTO.setUsername(principal.getName());

			isGood = goodService.isGood(goodDTO);

			BookmarkDTO bookmarkDTO = new BookmarkDTO();
			bookmarkDTO.setRecipeNum(myRecipeDTO.getRecipeNum());
			bookmarkDTO.setUsername(principal.getName());
			isBookmark = bookmarkService.bookmarkCheck(bookmarkDTO) > 0;
		}

		List<CommentDTO> comment = commentMapper.getCommentList(myRecipeDTO.getRecipeNum());
		model.addAttribute("comment", comment);

		model.addAttribute("isGood", isGood);
		model.addAttribute("isBookmark", isBookmark);
	}

	@GetMapping("update")
	public String update(MyRecipeDTO myRecipeDTO, Model model, @AuthenticationPrincipal MemberDTO memberDTO)
			throws Exception {
		myRecipeDTO = myRecipeService.detail(myRecipeDTO);

		if (!myRecipeDTO.getUsername().equals(memberDTO.getUsername())) {

			return "redirect/:myrecipe/allList";
		}

		model.addAttribute("dto", myRecipeDTO);

		return "myrecipe/update";
	}

	@PostMapping("update")
	public String update(@RequestParam(name = "attach", required = false) MultipartFile[] attach,
			@RequestParam(name = "deleteFiles", required = false) List<Long> deleteFiles, MyRecipeDTO myRecipeDTO,
			@AuthenticationPrincipal MemberDTO memberDTO) throws Exception {
		MyRecipeDTO checkDTO = myRecipeService.detail(myRecipeDTO);

		if (!checkDTO.getUsername().equals(memberDTO.getUsername())) {

			return "redirect:/myrecipe/allList";
		}

		int result = myRecipeService.update(myRecipeDTO, attach, deleteFiles);
		return "redirect:/myrecipe/detail?recipeNum=" + myRecipeDTO.getRecipeNum();
	}

	@PostMapping("delete")
	@ResponseBody
	public int delete(MyRecipeDTO myRecipeDTO, Principal principal) throws Exception {

		if (principal == null) {
			return -1;
		}

		myRecipeDTO.setUsername(principal.getName());

		int result = myRecipeService.delete(myRecipeDTO);

		return result;
	}

	@PostMapping("comment")
	public String addComment(CommentDTO commentDTO, Principal principal) throws Exception {

		if (principal == null) {
			return "redirect:/member/login";
		}

		commentDTO.setUsername(principal.getName());
		commentMapper.addComment(commentDTO);

		return "redirect:/myrecipe/detail?recipeNum=" + commentDTO.getRecipeNum();
	}

	@PostMapping("commentDTO")
	public String deleteComment(CommentDTO commentDTO, Principal principal) throws Exception {

		if (principal == null) {
			return "redirect:/member/login";
		}

		commentDTO.setUsername(principal.getName());
		commentMapper.deleteComment(commentDTO);

		return "redirect:/myrecipe/detail?recipeNum=" + commentDTO.getRecipeNum();
	}

	@PostMapping("deleteM")
	@ResponseBody
	public int deleteByManager(MyRecipeDTO myRecipeDTO, Principal principal) throws Exception {
		if (principal == null) {
			return -1;
		}

		String username = principal.getName();

		myRecipeDTO.setUsername(username);

		int result = myRecipeService.deleteByManager(myRecipeDTO);

		return result;
	}

	@PostMapping("recentList")
	@ResponseBody
	public List<MyRecipeDTO> getRecentList(@RequestParam(name = "recipeNums", required = false) List<Long> recipeNums)
			throws Exception {

		if (recipeNums == null || recipeNums.isEmpty()) {
			return new ArrayList<>();
		}

		return myRecipeService.fileListByNums(recipeNums);
	}

}
