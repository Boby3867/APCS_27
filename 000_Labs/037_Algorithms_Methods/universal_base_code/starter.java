/*
 *	Author:  
 *  Date: 
*/

import pkg.*;
import java.util.Scanner;
import java.util.Random;


class starter {
	
	public static void main(String args[]) {
		int [] arr = new int [100];
		int len = arr.length;
		for(int i = 0; i < len; i++){
		arr[i] = (int)(Math.random() * 100)+1;
		}
		toStringArray(arr);
		System.out.println("The maximum of " + len + " random numbers is: " + getArrayMax(arr));
		System.out.println("The minumum of " + len + " random numbers is: " + getArrayMin(arr));
		System.out.println("The average of " + len + " random numbers is: " + getArrayAverage(arr));
	}
	
	public static void toStringArray(int[] num){
	int a = 0;
	int len = num.length;
	for(int i = 0; i < len; i++){
	System.out.println(num[a]);
	a++;
	}
	}

	public static int getArrayAverage(int[] num){
		int a = 0;
		int len = num.length;
		int b = 0;
		for(int i = 0; i < len; i++){
		b = b + num[a];
		a++;
		}
		return (b/len);
	}

	public static int getArrayMin(int[] num){
	int a = 0;
	int len = num.length;
	int min = Integer.MAX_VALUE;
	for(int i = 0; i < len; i++){
	if(num[i] < min) min = num[a];
	a++;
	}
	return min;
	}

	public static int getArrayMax(int[] num){
	int a = 0;
	int len = num.length;
	int max = Integer.MIN_VALUE;
	for(int i = 0; i < len; i++){
	if(num[a] > max) max = num[a];
	a++;
	}
	return max;
	}
}
