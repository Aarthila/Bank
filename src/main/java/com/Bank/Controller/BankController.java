package com.Bank.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.Bank.Entity.BankEntity;
import com.Bank.Service.BankService;

@RestController
@RequestMapping("/bank/api")
public class BankController {
	@Autowired
	BankService bs;
	
	@PostMapping("/postvalue")
	public String getPost(@RequestBody List<BankEntity> a)
	{
		return bs.getPost(a);
	}
	@GetMapping("/getvalue")
	public List<BankEntity> getAll()
	{
		return bs.getAll();
	}
	@GetMapping("/getifsc/{a}")
	public String getIf(@PathVariable String a)
	{
		return bs.getIf(a);
	}
}
