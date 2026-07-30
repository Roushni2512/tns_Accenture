package com.tsnif.collectionframework;
import java.util.LinkedList;
import java.util.List;
import java.util.Vector;

public class vectordemo {
	public static void main(String[] args) {
		
		
		List<String> f=new Vector<String>();
		f.add("45");
		f.add("65");
		f.add("75");
		f.add("100");
	System.out.println(f);
		
		f.set(1, "50");
		System.out.println(f);
		
		for(String g:f) {
			System.out.println(g);
		}
		
		System.out.println(f.remove(2));
		System.out.println(f);
		}
		
		

	}



