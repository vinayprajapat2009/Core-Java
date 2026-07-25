package com.rays.collection.queue;

import java.util.ArrayDeque;
import java.util.Queue;

public class TestQueue {
	public static void main(String[] args) {
		
		Queue q = new ArrayDeque();
		
		for(char c = 'a'; c <= 'z'; c++) {
			q.offer(c);
			
		}
		System.err.println("q: " + q);
		
		while(!q.isEmpty()) {
			System.out.println(q.poll());
		}
		
		System.out.println("q: " + q);
		
	}

}
