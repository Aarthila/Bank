package com.Bank.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.Bank.Entity.BankEntity;

public interface BankRepository extends JpaRepository<BankEntity,Integer>{
	
	@Query(value="SELECT branch FROM bankdb.banktable WHERE ifsc=?1",nativeQuery=true)
	public String getIf(String a);

}
