/******************************************************************************

Welcome to GDB Online.
  GDB online is an online compiler and debugger tool for C, C++, Python, PHP, Ruby,
  C#, OCaml, VB, Perl, Swift, Prolog, Javascript, Pascal, COBOL, HTML, CSS, JS
  Code, Compile, Run and Debug online from anywhere in world.

*******************************************************************************/

import java.util.Scanner;

public class Main
{
	public static void main(String args[])
	{
	    //scanner to gather user input for initial and final weight
		Scanner scanner = new Scanner(System.in);
		float initialWeight = 0;
		float finalWeight = 0;
		try {
			System.out.println("Please enter initial weight: ");
			initialWeight = scanner.nextFloat();

			System.out.println("Please enter final weight: ");
			finalWeight = scanner.nextFloat();
		} catch (Exception ex) {
		    System.out.println("Error: "+ ex);
		} finally {
		    scanner.close();
		}

        // weight tracker program takes in initial and final weight and prints program
		WeightTracker weightTracker = new WeightTracker();
		System.out.println(weightTracker.createMonthlyWeightProgram(initialWeight, finalWeight));

		return;
	}
}