// ****************************************************************
// Strings.java
//
// Demonstrates insertionSort on an array of Strings.
// ****************************************************************

public class Strings{
    public static void main (String[] args){
        String[] words = {"Apel", "Pisang", "Nanas", "Anggur", "Jeruk", "Kelapa"};
        
        System.out.println ("Sebelum sorting:");
        for (String word : words)
            System.out.print (word + " ");
        System.out.println();
        
        Sorting.insertionSort(words);
        
        System.out.println ("Setelah sorting:");
        for (String word : words)
            System.out.print (word + " ");
        System.out.println();
    }
}
