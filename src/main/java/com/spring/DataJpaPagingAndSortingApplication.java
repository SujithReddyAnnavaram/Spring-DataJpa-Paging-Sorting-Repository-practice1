package com.spring;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;

import com.spring.service.Service;

@SpringBootApplication
public class DataJpaPagingAndSortingApplication {

	public static void main(String[] args) {
		ConfigurableApplicationContext container = 
				SpringApplication.run(DataJpaPagingAndSortingApplication.class, args);
		Service service=container.getBean(Service.class);
		
//		service.fetchALlBySortedName(true,"carName").forEach(e->System.out.println(e));
//		service.fetchAllByPageAndSortStatic(1, 5, false,"carName").forEach(e->System.out.println(e));
		service.fetchALLByPageAndSortDynamic(3);
	}

}
