/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.spent.core.Accounts;
import com.spent.core.User.User;
/**
 *
 * @author Lab Informatika
 */
//public abstract class Account extends User{
//	public Account (String nama,String no_rek,int saldo){
//		nama=nama;
//	}
//}

public abstract class Account{
	public String nama;
	private String no_rek;
	protected int saldo;
	
	public Account(int saldoAwal,String nama,String no_rek){
		this.saldo=saldoAwal;
		this.no_rek=no_rek;
		this.nama=nama;
	}
	
	public String getNoRek(){
		return no_rek + " : adalah nomor rekening anda";
	}
	
}
