/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.spent.core.Accounts;

/**
 *
 * @author Lab Informatika
 */
public class Investment extends Account{
	public Investment(int saldoAwal, String nama,String no_rek){
		super(saldoAwal,nama,no_rek);
	}
	
	void Invest(int nominal){
		System.out.println("Ingin investasi brp dari saldo anda? ");
		if(saldo<nominal){
			System.out.println("saldo tidak cukup");
		}saldo = saldo-nominal;
		System.out.println("Investasi berhasil, sisa saldo anda: "+saldo);
	}
}
