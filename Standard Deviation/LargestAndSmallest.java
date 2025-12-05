import java.util.Arrays;

public class LargestAndSmallest{

	public static void main(String... args){


	int[] input = {48,36,10,19,12,17};

	int[] output = new int[2];

	int largest = input[0];
	int smallest = input[0];
	int largestIndex = 0;
	int smallestIndex = 0;
	int sum = 0;

	for(int count = 0; count < input.length; count++){

		if(input[count] >= largest){

			largest = input[count];
			largestIndex = count;

		}

		if(input[count] <= smallest){

			smallest = input[count];
			smallestIndex = count;

		}



	}


		output[0] = largestIndex;
		output[1] = smallestIndex;

		sum = largest - smallest;

		System.out.println(Arrays.toString(output));
		System.out.println(sum);


	}



}