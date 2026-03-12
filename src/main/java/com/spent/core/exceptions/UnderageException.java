/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Exception.java to edit this template
 */
package com.spent.core.exceptions;

/**
 *
 * @author Lab Informatika
 */
public class UnderageException extends Exception {

	/**
	 * Creates a new instance of <code>UnderageException</code> without
	 * detail message.
	 */
	public UnderageException() {
	}

	/**
	 * Constructs an instance of <code>UnderageException</code> with the
	 * specified detail message.
	 *
	 * @param msg the detail message.
	 */
	public UnderageException(String msg) {
		super(msg);
	}
	
}
