package p1;

import java.util.Arrays;
import java.util.Random;

public class P1_main {
public static void main(String[]args) {
 
	int x = 8;
	
	randomArray(x);
	randomArray2(x);
	randomArray3();
	
	
	
	
}

public static int[] randomArray(int x) {
	int [] a = new int[x];
	Random r = new Random();
	for(int i=0; i<x;i++) {
	a[i] = r.nextInt();
	}
	System.out.println(Arrays.toString(a));
	return a;
}

public static int[] randomArray2(int x) {
	int [] a = new int[x];
	Random r = new Random();
	for(int i=0; i<x;i++) {
	a[i] = r.nextInt(x);
	}
	System.out.println(Arrays.toString(a));
	return a;	
}

public static int[] randomArray3() {
	int x = 6;
	int [] a = new int[x];
	Random r = new Random();
	for(int i=0; i<x;i++) {
	a[i] = r.nextInt(55,76);
	}
	System.out.println(Arrays.toString(a));
	return a;	
}

//public static int[] randomArray4(int n) {
	
	
	
//}


}
