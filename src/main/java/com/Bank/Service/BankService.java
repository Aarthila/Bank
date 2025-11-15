package com.Bank.Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.Bank.Dao.BankDao;
import com.Bank.Entity.BankEntity;

@Service
public class BankService {
	@Autowired
	BankDao bd;
	
	public String getPost(List<BankEntity> a)
	{
		return bd.getPost(a);
	}
	public List<BankEntity> getAll()
	{
		return bd.getAll();
	}
	public String getIf(String a)
	{
		return bd.getIf(a);
	}

}
