public class ex10enhancedloop { // find sum min max and average of arry 15 19 29 10
	public static void main(String[] args) {
		int[] numbers = {15, 19, 29, 10, 28}; 
		int sum = 0;
		int min = numbers[0]; 
		int max = numbers[0];

		for (int number : numbers) {
			sum += number;
			if (number < min) {
				min = number;
			}
			if (number > max) {
				max = number;
			}
		}

		double average = (double) sum / numbers.length;
		System.out.println("Sum: " + sum);
		System.out.println("Average: " + average);
		System.out.println("Minimum: " + min);
		System.out.println("Maximum: " + max);
	}
}
