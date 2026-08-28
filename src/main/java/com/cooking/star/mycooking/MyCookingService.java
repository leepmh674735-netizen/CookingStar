package com.cooking.star.mycooking;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.web.session.HttpSessionEventPublisher;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;
import com.cooking.star.buylist.BuyListController;
import com.cooking.star.file.FileManager;
import com.cooking.star.pager.Pager;

@Service
public class MyCookingService {

	private final HttpSessionEventPublisher sessionEventPublisher;

	private final BuyListController buyListController;

	@Autowired
	private MyCookingMapper myCookingMapper;

	@Autowired
	private FileManager fileManager;

	@Value("${app.mycooking}")
	private String name;

	MyCookingService(BuyListController buyListController, HttpSessionEventPublisher sessionEventPublisher) {
		this.buyListController = buyListController;
		this.sessionEventPublisher = sessionEventPublisher;
	}

	public List<MyCookingDTO> myList(String username, Pager pager) throws Exception {

		pager.makeBlock(myCookingMapper.getCount(username));
		pager.makeStartNum();

		return myCookingMapper.myList(username, pager);
	}

	public int delete(MyCookingDTO cookingDTO) throws Exception {

		List<MyCookingFIleDTO> fileList = myCookingMapper.fileList(cookingDTO.getCookingNum());

		myCookingMapper.deleteFileAll(cookingDTO.getCookingNum());

		int result = myCookingMapper.delete(cookingDTO);
		if (result > 0 && fileList != null && !fileList.isEmpty()) {
			for (MyCookingFIleDTO fileDTO : fileList) {
				fileManager.fileDelete(name, fileDTO);
			}
		}

		return result;
	}

	public int update(MyCookingDTO myCookingDTO, MultipartFile[] attach, List<Long> deleteFileNums) throws Exception {

		int maxFileCount = 5;

		int existingFileCount = myCookingMapper.fileCount(myCookingDTO.getCookingNum());

		int deleteFileCount = 0;
		if (deleteFileNums != null) {
			deleteFileCount = deleteFileNums.size();
		}

		int newFileCount = 0;
		if (attach != null) {
			for (MultipartFile multipartFile : attach) {
				if (multipartFile != null && !multipartFile.isEmpty()) {
					newFileCount++;
				}
			}
		}

		int finalFileCount = existingFileCount - deleteFileCount + newFileCount;

		if (finalFileCount > maxFileCount) {
			throw new IllegalArgumentException("이미지는 최대 5장까지만 등록할 수 있습니다.");
		}

		int result = myCookingMapper.update(myCookingDTO);

		if (deleteFileNums != null && !deleteFileNums.isEmpty()) {

			for (Long fileNum : deleteFileNums) {

				MyCookingFIleDTO fileDTO = myCookingMapper.fileDetail(fileNum);

				if (fileDTO == null) {
					continue;
				}

				int deleteResult = myCookingMapper.deleteFile(fileNum);

				if (deleteResult > 0) {
					fileManager.fileDelete(name, fileDTO);
				}
			}
		}

		if (attach != null && attach.length > 0) {

			for (MultipartFile multipartFile : attach) {

				if (multipartFile == null || multipartFile.isEmpty()) {
					continue;
				}

				String fileName = fileManager.fileSave(name, multipartFile);

				MyCookingFIleDTO myCookingFileDTO = new MyCookingFIleDTO();

				myCookingFileDTO.setCookingNum(myCookingDTO.getCookingNum());
				myCookingFileDTO.setOriName(multipartFile.getOriginalFilename());
				myCookingFileDTO.setFileName(fileName);

				myCookingMapper.addFile(myCookingFileDTO);
			}
		}

		return result;
	}

	public MyCookingDTO detail(MyCookingDTO myCookingDTO) throws Exception {

		myCookingMapper.updateHit(myCookingDTO);
		return myCookingMapper.detail(myCookingDTO);
	}

	public List<MyCookingDTO> list() throws Exception {

		return myCookingMapper.list();
	}

	public List<MyCookingDTO> allList(Pager pager) throws Exception {

		pager.makeBlock(myCookingMapper.getAllCount(pager));
		pager.makeStartNum();

		return myCookingMapper.allList(pager);
	}

	public int create(MyCookingDTO myCookingDTO, MultipartFile[] attach) throws Exception {

		boolean hasFile = false;

		if (attach != null) {
			for (MultipartFile multipartFile : attach) {

				if (multipartFile != null && !multipartFile.isEmpty()) {

					hasFile = true;
					break;

				}
			}
		}

		if (!hasFile) {
			throw new IllegalArgumentException("사진은 최소 1장 이상 등록해야 합니다.");

		}

		int result = myCookingMapper.create(myCookingDTO);

		if (attach == null) {

			return result;
		}

		for (MultipartFile f : attach) {

			if (f.isEmpty() || f == null) {
				continue;
			}

			String fileName = fileManager.fileSave(name, f);

			MyCookingFIleDTO myCookingFIleDTO = new MyCookingFIleDTO();
			myCookingFIleDTO.setCookingNum(myCookingDTO.getCookingNum());
			myCookingFIleDTO.setOriName(f.getOriginalFilename());
			myCookingFIleDTO.setFileName(fileName);

			result = myCookingMapper.addFile(myCookingFIleDTO);

		}

		return result;

	}

	public List<MyCookingDTO> allList2(Pager pager) throws Exception {

		pager.makeBlock(myCookingMapper.getAllCount(pager));
		pager.makeStartNum();

		return myCookingMapper.allList2(pager);
	}

}
