package h1;

public class H1_main {
	public static void main(String[] args) {

		int[] x = {1,2,3,4};
		int[] y = {4,3,2,1};
		int[] z = {2,4,6};
		int[] u = {6,4,9};
		
		System.out.println(isMirrorArray(y,x));
	}

	public static boolean isMirrorArray(int[] a, int[] b) {
		if (a.length != b.length) {
			return false;
		} 
		boolean r = false;
		for (int i = 1; i < a.length; i++) {
			if (a[i - 1] == b[a.length - i]) {
				r = true;
			} else {
				return false;
			}
		}
		return r;
	}
	
}
