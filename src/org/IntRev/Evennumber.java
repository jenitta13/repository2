package org.IntRev;

public class Evennumber {
public static void main(String[] args) {
	System.out.println("Even numbers between 1-100");
	int count=0;
	for(int i=1;i<=100;i++)
	{
		if(i%2==0 && count<10)
		{
			System.out.println(i);
			count++;
		}
		
	}
}
}
