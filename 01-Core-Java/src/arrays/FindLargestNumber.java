package arrays;

public class FindLargestNumber {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		
		int[] arr = {25, 10, 85, 40, 60};

		int large = arr[0];
		
		for(int i=1;i<arr.length;i++)
		{
			
			 
			if(arr[i]>large)
			{
			large = arr[i];
			}
		}
		System.out.println("large amount is "+large);
	}	
	}

