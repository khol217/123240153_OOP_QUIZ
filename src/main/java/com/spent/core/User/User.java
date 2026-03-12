/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.spent.core.User;
import com.spent.core.exceptions.UnderageException;
/**
 *
 * @author Lab Informatika
 */
public class User {
	public String nama;
	public int usia;
	protected int deposit;
	
	public User(String nama,int usia,int deposit) throws UnderageException{
		this.nama=nama;
		this.usia=usia;
		if(usia <17){
			throw UnderageException("your underage");
		}
		
	}
	public void depositSaving(int nominal){
		if(nominal < )
	}
	
	public void depositInvest(){
		
	}
	
	public void depositFx(){
		
	}
}
