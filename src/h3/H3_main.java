package h3;

public class H3_main {
	public static void main(String[] args) {
		
		int[] u = {1,2,3};
		int[] v = {1,2,4};
		int[] w = {1,3,2};
		int[] x = {1,2};
		int[] y = {1,2,3};
		int[] z = {1,1,2};
		
		System.out.println(compareArraysVal(u,w));	
	}
	
	public static boolean compareArraysVal(int[] a, int[] b) {
		
		if (a.length != b.length) {
			return false;
		}
		int m = 0;
		int n = 0;
		for (int i = 0; i < a.length; i++) {
			int h = a[i];
			for (int j = 0; j < a.length; j++) {
				if (h == a[j]) {
					m++;
				}
				if (h == b[j]) {
					n++;
				}
			}
			if (m == n) {
				continue;
			} else {
				return false;
			}
		}
		return true;
		
	}
	
}
