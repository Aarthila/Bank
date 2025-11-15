package com.Customer.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpMethod;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestTemplate;

import com.Customer.Entity.CustomerEntity;
import com.Customer.Repository.CustomerRepository;

@RestController
@RequestMapping("/cus/api")
public class CustomerController {
	@Autowired
	RestTemplate rt;
	@Autowired
	CustomerRepository cr;
	
	@PostMapping("/postquery")
	public List<CustomerEntity> post(@RequestBody List<CustomerEntity> a)
	{
		a.forEach(y->{
			String url="http://localhost:8088/bank/api/getifsc/";

			String check=rt.exchange(url+y.getIfsc(),HttpMethod.GET,null,String.class).getBody();
			y.setBranch(check);
			});
		return cr.saveAll(a);
}
}
