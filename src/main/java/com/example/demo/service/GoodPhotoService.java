package com.example.demo.service;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import com.example.demo.model.GoodPhoto;
import com.example.demo.model.GoodPhotoRepository;

@Service
public class GoodPhotoService {
	
	@Autowired
	private GoodPhotoRepository gpRepo;
	
	public GoodPhoto addGoodPhoto(String photoName, byte[] photoFile) {
		GoodPhoto gp = new GoodPhoto();
		gp.setPhotoName(photoName);
		gp.setPhotoFile(photoFile);
		
		return gpRepo.save(gp);
	}
	
	public Optional<GoodPhoto> findGoodPhotoById(Integer id){
		return gpRepo.findById(id);
	}
	
	public Page<GoodPhoto> findGoodPhotoByPage(Integer pageNum){	
		PageRequest pgb = PageRequest.of(pageNum-1, 3, Sort.Direction.ASC, "id");
		
		return gpRepo.findAll(pgb);	
	}

}
