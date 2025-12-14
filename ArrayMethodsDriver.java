import java.util.Arrays;
/**
 * ArrayMethodsDriver does the following: 
 * 1) Prints a message to the user and a line of formatting, letting them 
 * know that this is part two of lab 7.
 * Then calls methods from ArrayMethods to do the following:
 * 2) Prints to the user the index (location) of the last occurence (right 
 * most) of an element in myArray with the value 8 and 2. Prints -1 if no 
 * occurences are found.
 * 3) Prints to the user the indices of 8s in myArray.
 * 4) Prints myArray.
 * 5) Prints a copy of myArray.
 * 6) Prints whether or not myArray and copyOfMyArray are the same.
 * 7) Prints a reversed version of copyOfMyArray.
 * 8) Prints whether or not myArray and the reversed version of 
 * copyOfMyArray are equivalent.
 *
 * @author Callahan Armstrong, carmstrong002@student.sdccd.edu 
 * @version v1.0
 * @since 11/24/2025
 */
public class ArrayMethodsDriver
{
    public static void main (String[] args){
        ArrayMethods test = new ArrayMethods();
        // System.out.println("Lab7 Pt1 - Let's get ready to rumble :-)"); //lol
        // System.out.println("========================================");
        // System.out.println("myArray[] has " + test.count() + " elements");
        // System.out.println("The sum of all elements in myArray[] is: " + test.sum());
        // System.out.printf("The avg of all elements in myArray[] is: %.2f\n", test.average());
        // System.out.println("The largest number in myArray[] is: " + test.findMax());
        // System.out.println("The index of the largest number in myArray[] is: " + test.findIndexOfMax());
        // Part 2
        System.out.println("Lab7 Pt2 - Let's continue to rumble :-)");
        System.out.println("=======================================");
        System.out.println("The last (or right most) index of 8 is: " + test.findLast(8));
        System.out.println("The last (or right most) index of 2 is: " + test.findLast(2));
        int[] findAll8s = test.findAll(8);
        System.out.print("8s were located in the following indices ");
        test.print(findAll8s);
        int[] myArray = test.copyArray();
        System.out.print("myArray[] is: ");
        test.print(myArray);
        int[] copyOfMyArray = test.copyArray();
        System.out.print("copyOfMyArray[] is: ");
        test.print(copyOfMyArray);
        System.out.println("myArray[] and copyOfMyArray[] are equal: " + Arrays.equals(test.getArray(),copyOfMyArray));
        copyOfMyArray = test.reverseArray(copyOfMyArray);
        System.out.print("copyOfMyArray[] reversed is: ");
        test.print(copyOfMyArray);
        System.out.println("myArray[] and copyOfMyArray[] are equal: " + Arrays.equals(test.getArray(),copyOfMyArray));
    }
}