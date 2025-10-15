package com.BWorkConnect.BackEnd.service;

import java.util.List;

import com.BWorkConnect.BackEnd.model.Admin;


public interface AdminService {
	Admin insert(Admin a);
	void delete(int adminid);
	Admin update(int adminid,Admin a);
	Admin search(int adminid) ;
	List<Admin>getAll() ;
	List<Admin>login(String email,String passsword );
}
