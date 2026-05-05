package org.ninzacrm.genericutility;

import java.time.LocalDateTime;
import java.util.UUID;

public class JavaUtility {

	
	/**
	 * This method is used to capture current system time.
	 * @return
	 */
	public String timeStamp(){
		String time= LocalDateTime.now().toString().replace(":", "_");
		return time;
	}
	
	/**
	 * This method is used to generate random String type data.
	 * @return
	 */
	public String toGenerateRandomData() {
	String randomdata = UUID.randomUUID().toString().replaceAll("[^a-zA-Z]", "");
	return randomdata;
 }
	public String generateRandom10DigitNumber() {
		
		return String.valueOf(System.currentTimeMillis()).substring(0, 9);
	}
 }
