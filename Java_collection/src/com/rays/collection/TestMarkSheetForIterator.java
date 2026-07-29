package com.rays.collection;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class TestMarkSheetForIterator {
	public static void main(String[] args) {
				
			MarkSheet m1 = new MarkSheet("ram", 101, 90, "Hindi");
			MarkSheet m2 = new MarkSheet("shyam", 103, 65, "English");
			MarkSheet m3 = new MarkSheet("raman", 104, 70, "Maths");
			MarkSheet m4 = new MarkSheet("naman", 102, 50, "Scince");
			MarkSheet m5 = new MarkSheet("aman", 105, 80, "SoScince");
			
			List<MarkSheet> list = new ArrayList<MarkSheet>();
			
			list.add(m1);
			list.add(m2);
			list.add(m3);
			list.add(m4);
			list.add(m5);
			
	      
			Iterator<MarkSheet> it = list.iterator();
			
			while(it.hasNext()) {
			MarkSheet s = it.next();
			System.out.println(s);
			}
	}

}
