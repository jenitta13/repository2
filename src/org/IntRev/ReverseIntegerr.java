package org.IntRev;

public class ReverseIntegerr {
public static void main(String[] args) {
	int a=568;//865
	int rev=0;
	while(a>0)
	{
		int rem=a%10;
		a=a/10;
		rev=rev*10+rem;
		
	}
	System.out.println(rev);
}
}
