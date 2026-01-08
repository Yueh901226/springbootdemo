package com.example.demo.controller;

import java.io.IOException;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;

import com.example.demo.model.GoodPhoto;
import com.example.demo.service.GoodPhotoService;



@Controller
public class GoodPhotoController {
	
	private static final List<String> contentTypes = Arrays.asList("image/jpeg","image/png","image/gif");
	
	@Autowired
	private GoodPhotoService gpService;
	
	@GetMapping("/goodphoto/add")
	public String upload() {
		return "photos/uploadView";
	}
	
	@PostMapping("/goodphoto/addPost")
	public String uploadPhoto(
			@RequestParam String photoName, 
			@RequestParam MultipartFile file,
			Model model) throws IOException {
		
		if(contentTypes.contains(file.getContentType())) {
			gpService.addGoodPhoto(photoName, file.getBytes());
			model.addAttribute("okMsg", "成功上傳");
		}else {
			model.addAttribute("errorMsg", "檔案格式錯誤請使用 jpeg, png, gif");
		}
				
		return "photos/uploadView";
	}
	
	@GetMapping("/goodphoto/download")
	public ResponseEntity<byte[]> downloadImage(@RequestParam Integer id) {
		
		Optional<GoodPhoto> optional = gpService.findGoodPhotoById(id);
		
		if(optional.isPresent()) {
			GoodPhoto goodphoto = optional.get();
			byte[] photoByte = goodphoto.getPhotoFile();
			
			HttpHeaders headers = new HttpHeaders();
			headers.setContentType(MediaType.IMAGE_JPEG);
			                                // 回傳資料, response header, status code
			return new ResponseEntity<byte[]>(photoByte, headers, HttpStatus.OK);
		}

		return new ResponseEntity<>(HttpStatus.NOT_FOUND);
	}
	
	@GetMapping("/goodphoto/show")
	public String showPhotos(@RequestParam(value="p", defaultValue = "1") Integer pageNum, Model model) {
		
		Page<GoodPhoto> page = gpService.findGoodPhotoByPage(pageNum);
		
		model.addAttribute("page", page);
		
		return "photos/showPhotosView";
	}
	
	

}
