package org.IntRev;

public class primee {
public static void main(String[] args) {
	int a=3;
	boolean isprime=true;
	for(int i=2;i<a;i++)
	{
		if(a%i==0)
		{
			System.out.println(a);	
			isprime=false;
			System.out.println("Its not a prime");			
			break;
		}
		
	}
	if(isprime==true)
	{
		System.out.println("its Prime number");
	}
}
}
