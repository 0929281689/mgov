package com.tist.util;

import java.security.MessageDigest;

public class StringHelper {

	public static void main(String[] args) {
		System.out.println("Encrypted: " + encode("a123456"));
	}

	public static <T> boolean isEmpty(T value) {
		if (null == value) return true;
		if (value.getClass().isArray()) {
			return ((((String []) value).length == 0) || (value.toString().trim().isEmpty()));
		}
		return ((value.toString().trim().isEmpty()));
	}
	
	public static boolean validateTaiwanId(String id) {
		id = id.toUpperCase();
		char first = id.charAt(0);

		/* A-Z的對應數字 */
		int idum[] = { 
			10, 11, 12, 13, 14, 15, 16, 17, 34, 18, 19, 20, 21, 22,
			35, 23, 24, 25, 26, 27, 28, 29, 32, 30, 31, 33 
		};

		/* 轉成11碼的字串,'A'=65；substring:從index:1開始取String */
		id = idum[first - 'A'] + id.substring(1);

		/* 把第一碼放到sum中,'0'=48 */
		int sum = id.charAt(0) - '0';

		/* 取2-10的總合 */
		for (int i = 1; i < 10; i++)
			sum += id.charAt(i) * (10 - i);

		/* 10-加總的尾數 = 第11碼 */
		int checksum = (10 - (sum % 10)) % 10;
		return (checksum == id.charAt(10) - '0');

	}
	
	public static String encode(String original) {
		
		byte[] unencoded = original.getBytes();
		MessageDigest md = null;

		try {
			
			md = MessageDigest.getInstance("MD5");
			md.reset();
			md.update(unencoded);
			byte[] encoded = md.digest();
			StringBuffer buffer = new StringBuffer();
			
			for (int i = 0; i < encoded.length; i++) {
				if ((encoded[i] & 0xff) < 0x10) {
					buffer.append("0");
				}
				buffer.append(Long.toString(encoded[i] & 0xff, 16));
			}
			
			return buffer.toString();
			
		} 
		catch (Exception e) {
			e.printStackTrace();
			return null;
		}
		
	}
	
	public static int removeLeadingZero(String numberWithLeadingZero) {
		try {
			return Integer.valueOf(numberWithLeadingZero.replaceFirst("^0+(?!$)", ""));
		}
		catch (Exception e) {
			return 0;
		}
	}
	
}
