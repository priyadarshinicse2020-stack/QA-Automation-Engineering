package arrays;

public class ArrayBasics {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		int[] arr = {10, 20, 30, 40, 50};
		int sum =0;
		double avg ;
		System.out.println("Array elements :");
	for(int i=0;i<arr.length;i++)
	{
		 sum+=arr[i];
		
		 System.out.println(arr[i]);
	}
		
	avg = (double) sum/arr.length;
	
	System.out.println("Sum =  "+sum);
	System.out.println("Average = "+avg);
	
	
		
	}

}
