package com.spring.repo;

import org.springframework.data.repository.PagingAndSortingRepository;
import org.springframework.stereotype.Repository;

import com.spring.entity.Cars;

@Repository
public interface IPageandSort extends PagingAndSortingRepository<Cars, Integer> {

}
