package com.in28minutes.restfull_web.restful_web_services.filtering;

import java.util.Arrays;
import java.util.List;

import org.springframework.http.converter.json.MappingJacksonValue;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import com.fasterxml.jackson.databind.ser.FilterProvider;
import com.fasterxml.jackson.databind.ser.impl.SimpleBeanPropertyFilter;
import com.fasterxml.jackson.databind.ser.impl.SimpleFilterProvider;

@RestController
public class FilteringController {

	@GetMapping(path="/filtering")
	public MappingJacksonValue filttering() {
		SomeBean someBean = new SomeBean("value1", "value2", "value3");

		MappingJacksonValue mappingJacksonValue = new MappingJacksonValue(someBean);
		SimpleBeanPropertyFilter filter= SimpleBeanPropertyFilter.filterOutAllExcept("filed2","filed1");
		FilterProvider filters = new SimpleFilterProvider().addFilter("SomeBeanFilter", filter);
		mappingJacksonValue.setFilters(filters);
		return mappingJacksonValue;
	}
	
	@GetMapping(path = "/filtering-list")
	public MappingJacksonValue filteringList() {
	    List<SomeBean> lists = Arrays.asList(
	            new SomeBean("value4", "value5", "value6"),
	            new SomeBean("value1", "value3", "value7")
	    );

	    MappingJacksonValue mappingJacksonValue = new MappingJacksonValue(lists);

	    // Use the actual field names from SomeBean class
	    SimpleBeanPropertyFilter filter =
	            SimpleBeanPropertyFilter.filterOutAllExcept("filed2", "filed1");

	    FilterProvider filterProvider =
	            new SimpleFilterProvider().addFilter("SomeBeanFilter", filter);

	    mappingJacksonValue.setFilters(filterProvider);

	    return mappingJacksonValue;
	}

}
