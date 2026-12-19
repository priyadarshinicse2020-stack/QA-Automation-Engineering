package arrays;

public class SecondLargestNumber {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		
		int[] arr = {25, 10, 85, 40, 60};

		int large = arr[0];
		int secondlargest = arr[1];
		for(int i=1;i<arr.length;i++)
		{
			
			 
			if(arr[i]>large)
			{
				secondlargest = large;
			large = arr[i];
			}
			else if(arr[i] > secondlargest)
			{
				secondlargest = arr[i];
			}
		}
		System.out.println("large amount is "+secondlargest);
		
	
	}	
	}

