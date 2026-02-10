package com.spring.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.domain.Sort.Direction;
import com.spring.DataJpaPagingAndSortingApplication;
import com.spring.entity.Cars;
import com.spring.repo.IPageandSort;

@org.springframework.stereotype.Service
public class Service implements IService {


	
	@Autowired
	private IPageandSort repo;


	@Override
	public Iterable<Cars> fetchALlBySortedName(boolean status,String carName) {
		
		Sort sort=Sort.by(status?Direction.ASC:Direction.DESC,carName);
		
		return repo.findAll(sort);
	}

	@Override
	public Iterable<Cars> fetchAllByPageAndSortStatic(int pageNo, int pageSize,boolean status,String carName) {
		
		PageRequest pg=PageRequest.of(pageNo, pageSize,status?Direction.ASC:Direction.DESC, carName);
		return repo.findAll(pg);
		
	
	}

	@Override
	public void fetchALLByPageAndSortDynamic(int pageSize) {
		
		int records=10;
		int pageCount=records/pageSize;
		pageCount=records%pageSize==0?pageCount:++pageCount;
		
		for(int i=1;i<pageCount;i++) {
	        PageRequest pr=PageRequest.of(i, pageSize);
	        Page pg=repo.findAll(pr);
	        List<Cars> list=pg.getContent();
	        list.forEach(e->System.out.println(e));
	        System.out.println("++++++++++ "+i+"+++++++++++");
		}
		
		
	}

}
