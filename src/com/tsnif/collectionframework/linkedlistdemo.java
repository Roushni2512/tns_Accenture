package com.tsnif.collectionframework;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;

public class linkedlistdemo {
	public static void main(String[] args) {
		
	
	List<String> f=new LinkedList<String>();
	f.add("banglore");
	f.add("tumkur");
	f.add("nelmangla");
	f.add("delhi");
System.out.println(f);
	
	f.set(1, "patna");
	System.out.println(f);
	
	for(String g:f) {
		System.out.println(g);
	}
	
	System.out.println(f.remove(2));
	System.out.println(f);
	}
	
	

}
