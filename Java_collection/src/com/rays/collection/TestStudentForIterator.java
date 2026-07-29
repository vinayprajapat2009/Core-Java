package com.rays.collection;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class TestStudentForIterator {
	public static void main(String[] args) {
		Student s1 = new Student("ram", 101, "maths");
		Student s2 = new Student("shyam", 103, "Hindi");
		Student s3 = new Student("aman", 105, "English");
		Student s4 = new Student("raman", 107, "phy");
		Student s5 = new Student("raju", 104, "chm");
		Student s6 = new Student("naman", 102, "bio");
		Student s7 = new Student("vinay", 106, "bs");
	     
        List<Student> list = new ArrayList<Student>();
         
        list.add(s1);
        list.add(s2);
        list.add(s3);
        list.add(s4);
        list.add(s5);
        list.add(s6);
        list.add(s7);
        
        Iterator<Student> it = list.iterator();
        
        while(it.hasNext()) {
        Student s = it.next();
        System.out.println(s);
        
        
        }
	}

}
