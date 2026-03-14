package org.IntRev;

public class fibonaaciSeries {
public static void main(String[] args) {
	//fibonacci series=0,1,1,2,3,5,8,13,21
	int a=0;
	int b=1;
	System.out.println("Fibonacci series"+a);
	System.out.println(b);
	for(int i=0;i<7;i++)
	{
		int c=a+b;
		a=b;
		b=c;
		System.out.println(c);
	}
}
}
