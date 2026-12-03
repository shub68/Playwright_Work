package Java_Practice;

public class shiftZeros {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int arr[]=new int[]{1,0,2,3,0};
		int temp[] = new int[arr.length];
		int k=0;
		
		for(int i=0;i<arr.length;i++) {
			if(arr[i]!=0) {
				temp[k]=arr[i];
				k++;
			}
		}
		
		for(int j=0;j<temp.length;j++) {
			System.out.println(temp[j]);
		}
	}

}
