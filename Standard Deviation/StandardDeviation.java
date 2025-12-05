import java.util.Arrays;

public class StandardDeviation{


public static void main(String... args){

int [] set = {0,2,-3,4,5};
System.out.println(Arrays.toString(arrayModifier(set)));


}



// Sum of Numbers
	public static int sumOfNumbers(int[] arr){

		int total = 0;
		for(int count = 0; count < arr.length; count++){

			total += arr[count];

		}
		
		return total;

	}




//Length of the Array

	public static int lengthOfArray(int[] arr){

		int length = 0;
		for(int count = 0; count < arr.length; count++){

			length += 1;
		}

		return length;
	}




//Mean(Average)

 
	public static double meanOfArray(int[] arr){

		double mean = sumOfNumbers(arr) / lengthOfArray(arr);

		return mean;

	}




//Deviation


	public static double[] deviation(int[] arr){

		double [] deviationArray = new double[lengthOfArray(arr)];

		double difference = 0;
		for(int count = 0; count < arr.length; count++){

			difference = arr[count] - meanOfArray(arr);
			deviationArray[count] = difference;
			difference = 0;
		}
		
		return deviationArray;

	}



//Deviation Square

	
	public static double[] squareOfDeviation(int[] arr){

		double[] sqrDeviation = deviation(arr);

		for(int index = 0; index < arr.length; index++){
			
			sqrDeviation[index] = sqrDeviation[index] * sqrDeviation[index];

		}
		
		return sqrDeviation;

	}





//Sum of Square of Deviation


	public static double sumOfDeviationSquares(int[] arr){

		double sum = 0;
		double[] deviationsSquared = squareOfDeviation(arr);

		for(int count = 0; count < arr.length; count++){

			sum += deviationsSquared[count];
		}

		return sum;


	}





//Variance


	public static double varianceOfArray(int[] arr){

		return sumOfDeviationSquares(arr) / lengthOfArray(arr);


	}



//Standard Deviation


	public static double calculateStandardDeviationOf(int[] arr){

		return Math.sqrt(varianceOfArray(arr));


	}


//Random Task



	public static int[] arrayModifier(int[] arr){

		int[] newArray = new int[arr.length];

		for(int count = 0; count < arr.length; count++){

			if(arr[count] % 2 == 0){

				newArray[count] = arr[count] * arr[count];

			}else {

				newArray[count] = arr[count] + 1;

			}

		}

		return newArray;

	}








}