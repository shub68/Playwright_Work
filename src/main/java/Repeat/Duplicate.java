package Repeat;

public class Duplicate {
	
	public static void main(String arg[]) {
		int arr[]= {1,2,3,2,2,5,5};
		for(int i=0;i<arr.length;i++) {
			for(int j=i+1;j<arr.length;j++) {
				if(arr[i]==arr[j]&&i!=j) {
					System.out.println(arr[i]);
				}
			}
		}
	}

}
