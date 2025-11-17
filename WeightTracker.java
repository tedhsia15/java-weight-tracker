
public class WeightTracker {
	private double initialWeight;
	private double finalWeight;
	private double weightLossRate = 0.02;
	private double weightGainRate = 0.02;

	/* Method to create the monthly weight program using weights and the weight
	 change rate */
	public String createMonthlyWeightProgram(double initialWeight, double finalWeight) {
		int monthCounter = 0;
		double weightDifference = finalWeight - initialWeight;

		/* if weight  loss, calculate program using a negative rate and continue
		to print out each month of weight change given global weight loss rate variable
		*/
		if (weightDifference < 0) {
			while(initialWeight > finalWeight) {
				System.out.println("Month " + monthCounter + ": " + initialWeight + " lbs");
				initialWeight = round(initialWeight * (1.0 - weightLossRate), 2);
				monthCounter++;
			}
			// print out last month weight
			System.out.println("Month " + monthCounter + ": " + initialWeight + " lbs");
		}
		/* if weight  gain, calculate program using a positive rate and continue
		to print out each month of weight change given global weight gain rate variable
		*/
		else if(weightDifference > 0) {
			while(initialWeight < finalWeight) {
				System.out.println("Month " + monthCounter + ": " + initialWeight + " lbs");
				initialWeight = round(initialWeight * (1.0 + weightGainRate), 2);
				monthCounter++;
			}
			// print out last month weight
			System.out.println("Month " + monthCounter + ": " + initialWeight + " lbs");
		}
		// if weights are the same, print out that they are
		else if(initialWeight == finalWeight) {
			return "The starting and final weights are the same.";
		}
		// else, return an error
		else {
			return "There was an error.";
		}

		return "Program Complete";
	}

	/*function to round weights down to two decimal places*/
	public static double round(double value, int places) {
		if (places < 0) throw new IllegalArgumentException();

		//set scaling factor based on the number of places given
		long factor = (long) Math.pow(10, places);

		// multiply value by factor to shift decimal, then round that whole number
		value = value * factor;
		long tmp = Math.round(value);

		// shift decimal back by dividing by factor
		return (double) tmp / factor;
	}
}