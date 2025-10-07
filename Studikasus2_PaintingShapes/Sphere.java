//********************************************************************
//  Sphere.java       Author: Naufal Alfa
//
//  Representasi Lingkaran
//********************************************************************

public class Sphere extends Shape
{
   private double radius;  // radius Jari-jari

   //  Mempersiapkan lingkaran dengan mendefinisikan Radiusnya.
   public Sphere(double r)
   {
      radius = r;
      shapeName = "Sphere";
   }

   //  Mengembalikan area permukaan dari sebuah lingkaran.
   public double area()
   {
      return 4 * Math.PI * radius * radius;
   }
}
