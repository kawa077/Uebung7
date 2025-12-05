package h2;

import java.util.Arrays;

public class H2_main {
	public static void main (String[]args) {
		int[] a= {2,7,1,9};
		int[] b= {2,7,1,9};
		
		int[] test;
		test = change(a,b,0,4);
		System.out.println(Arrays.toString(test));
	}
		public static int[] change(int[] a, int[] b, int start, int end) {
			
				if (end <= start){
				return new int [0];
				}
				if (Arrays.compare(a, b) != 0){
					int[] copy = new int[a.length];
					for (int i=0; i<a.length;i++) {
						copy[i]=a[i];
					}
					return copy;
				} else {
					int[] sortedA=new int[a.length];
					for (int i=0; i< a.length;i++) {
						sortedA[i]=a[i];
					}
					Arrays.sort(sortedA);
					return Arrays.copyOfRange(sortedA, start, end);
				}
				
			
	}

}
