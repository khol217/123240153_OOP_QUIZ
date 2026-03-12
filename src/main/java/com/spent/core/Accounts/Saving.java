/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.spent.core.Accounts;
import com.spent.core.Accounts.Valas;
import com.spent.core.Accounts.Investment;
import com.spent.core.exceptions.InsufficientDepositException;
/**
 *
 * @author Lab Informatika
 */
public class Saving extends Account implements Transaction{
	public Saving(int saldoAwal, String nama,String no_rek){
		super(saldoAwal,nama,no_rek);
	}
	
	public void cekSaldo(){
		System.out.println("halo "+ nama +", saldo anda: ");
	}

	@Override
	public void cashWithdrawal(int nominal) {
		saldo=saldo-nominal;
		System.out.println("berhasil menarik");
	}

	public void interBankTransfer(String bankName,int nominal){
		System.out.print("transfer ke bank " + bankName + " dengan nomial RP."+nominal+" berhasil");
	}

	public void transferToAccount(String no_rek, int nominal) {
		saldoAwal=saldoAwal+nominal;
	}
	
	public void depositSaving(int nominal) throws InsufficientDepositException{
		if(nominal < 50000){
			throw new InsufficientDepositException("saldo minimum 50.000");
		}
	}
	
	
	
}
