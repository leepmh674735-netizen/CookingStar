package com.cooking.star.myrecipe;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import com.cooking.star.file.FileManager;
import com.cooking.star.pager.Pager;

import lombok.extern.slf4j.Slf4j;

@Service
@Slf4j
public class MyRecipeService {

	@Value("${app.myrecipe}")
	private String name;

	@Autowired
	private MyRecipeMapper myRecipeMapper;

	@Autowired
	private FileManager fileManager;

	public int deleteByManager(MyRecipeDTO myRecipeDTO) throws Exception {

		return myRecipeMapper.deleteByManager(myRecipeDTO);

	}

	public int create(MyRecipeDTO myRecipeDTO, MultipartFile[] attach) throws Exception {

		int result = myRecipeMapper.create(myRecipeDTO);

		if (attach != null && attach.length > 0) {

			for (MultipartFile attachs : attach) {

				if (attachs != null && !attachs.isEmpty()) {
					String fileName = fileManager.fileSave(name, attachs);
					RecipeFileDTO recipeFileDTO = new RecipeFileDTO();
					recipeFileDTO.setFileName(fileName);
					recipeFileDTO.setOriName(attachs.getOriginalFilename());

					recipeFileDTO.setRecipNum(myRecipeDTO.getRecipeNum());
					myRecipeMapper.addRecipeimg(recipeFileDTO);
				}
			}
		}
		return result;
	}

	public List<MyRecipeDTO> myList(Pager pager, MyRecipeDTO myRecipeDTO) throws Exception {

		Long totalCount = myRecipeMapper.getMyCount(pager, myRecipeDTO);
		if (totalCount == null || totalCount == 0) {

			totalCount = 0L;
		}

		if (totalCount == 0) {

			pager.makeBlock(0L);
			pager.makeStartNum();

		} else {

			pager.makeBlock(totalCount);
			pager.makeStartNum();
		}

		return myRecipeMapper.myList(pager, myRecipeDTO);
	}

	public List<MyRecipeDTO> allList(Pager pager) throws Exception {

		pager.makeStartNum();

		pager.makeBlock(myRecipeMapper.getCount(pager));
		return myRecipeMapper.allList(pager);
	}

	public MyRecipeDTO detail(MyRecipeDTO myRecipeDTO) throws Exception {

		return myRecipeMapper.detail(myRecipeDTO);
	}

	public int update(MyRecipeDTO myRecipeDTO, MultipartFile[] attach, List<Long> deleteFiles) throws Exception {

		if (deleteFiles != null && !deleteFiles.isEmpty()) {

			List<RecipeFileDTO> ar = myRecipeMapper.fileList(deleteFiles);

			if (ar != null) {
				for (RecipeFileDTO files : ar) {
					fileManager.fileDelete(name, files);
				}
			}

			myRecipeMapper.deleteFiles(deleteFiles);
		}

		if (attach != null && attach.length > 0) {

			for (MultipartFile file : attach) {

				if (file != null && !file.isEmpty()) {

					String savename = fileManager.fileSave("myrecipe", file);

					RecipeFileDTO recipeFileDTO = new RecipeFileDTO();
					recipeFileDTO.setRecipNum(myRecipeDTO.getRecipeNum());
					recipeFileDTO.setFileName(savename);
					recipeFileDTO.setOriName(file.getOriginalFilename());

					myRecipeMapper.addRecipeimg(recipeFileDTO);
				}
			}
		}

		return myRecipeMapper.update(myRecipeDTO);
	}

	public int updateHit(MyRecipeDTO myRecipeDTO) throws Exception {

		return myRecipeMapper.updateHit(myRecipeDTO);
	}

	@Transactional
	public int delete(MyRecipeDTO myRecipeDTO) throws Exception {

		MyRecipeDTO detail = myRecipeMapper.detail(myRecipeDTO);

		List<RecipeFileDTO> targetFile = null;
		if (detail != null && detail.getRecipeFileDTO() != null) {
			targetFile = detail.getRecipeFileDTO();
		}

		int result = myRecipeMapper.delete(myRecipeDTO);

		if (result > 0 && targetFile != null) {
			for (RecipeFileDTO fileDTO : targetFile) {

				if (fileDTO != null && fileDTO.getFileName() != null && !fileDTO.getFileName().isEmpty()) {

					fileManager.fileDelete("myrecipe", fileDTO);
				}
			}
		}
		return result;
	}

	public List<MyRecipeDTO> fileListByNums(List<Long> recipeNums) throws Exception {
		return myRecipeMapper.fileListByNums(recipeNums);
	}

}
