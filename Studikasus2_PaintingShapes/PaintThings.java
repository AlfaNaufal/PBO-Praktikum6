//********************************************************************
//  PaintThings.java       Author: Lewis/Loftus
//
//  Demonstrates the use of an abstract class.
//********************************************************************

import java.text.DecimalFormat;

public class PaintThings
{
   //-----------------------------------------------
   //  Creates some shapes and a Paint object and
   //  determines how much paint is needed to paint
   //  each shape.
   //-----------------------------------------------
   public static void main (String[] args)
   {
      final double COVERAGE = 350;
      Paint paint = new Paint(COVERAGE);

      // Instantiate the three shapes to paint
      Sphere bigBall = new Sphere(15);
      Rectangle deck = new Rectangle(20, 35);
      Cylinder tank = new Cylinder(10, 30);

      double ballAmount, deckAmount, tankAmount;

      // Compute the amount of paint needed for each shape
      ballAmount = paint.amount(bigBall);
      deckAmount = paint.amount(deck);
      tankAmount = paint.amount(tank);

      // Print the amount of paint needed for each shape
      DecimalFormat fmt = new DecimalFormat("0.#");
      System.out.println("\nNumber of gallons of paint needed...");
      System.out.println("Big Ball: " + fmt.format(ballAmount));
      System.out.println("Deck: " + fmt.format(deckAmount));
      System.out.println("Tank: " + fmt.format(tankAmount));
   }
}
