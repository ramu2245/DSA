package com.codegnan.strings;

public class BufferDemo {
	public static void main(String[] args) {
		StringBuffer sb = new StringBuffer("capgemini");
		StringBuffer sb1 =new StringBuffer("capgemini");
		System.out.println(sb.compareTo(sb1));
		System.out.println(sb.hashCode());
		System.out.println(sb.indexOf("gem", 1));
	}

}
