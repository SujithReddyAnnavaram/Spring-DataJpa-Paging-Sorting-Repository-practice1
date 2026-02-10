package com.spring.service;

import com.spring.entity.Cars;

public interface IService {
public Iterable<Cars> fetchALlBySortedName(boolean status,String carName);
public Iterable<Cars> fetchAllByPageAndSortStatic(int pageNo,int pageSize,boolean status,String carName);
public void fetchALLByPageAndSortDynamic(int pageSize);
}
