import java.util.Arrays;
/**
 * ArrayMethods (part 2) works with ArrayMethodsDriver to: 
 * 1) Create arrary with predetermined elements (numbers).
 * 2) Count the number of elements in the created array. 
 * 3) The sum of all the elements.
 * 4) The average of all the elements.
 * 5) The element with the largest value.
 * 6) The index (location) of the element above.
 * 7) Prints an integer array with proper formatting. 
 * 8) Finds the last occurence of a numerical value among myArray's elements (starts 
 * from the right).
 * 9) Find the locations of all occurences of a numerical value among myArray's elements.
 * 10) Returns myArray.
 * 11) Creates a copy of myArray.
 * 12) Reverses an array and reassigns the inputted array with the reversed one.
 *
 * @author Callahan Armstrong, carmstrong002@student.sdccd.edu 
 * @version v1.0
 * @since 11/25/2025
 */
public class ArrayMethods
{
    private int[] myArray = {7, 8, 8, 3, 4, 9, 8, 7};
    /**
     * Using a for each loop, counts the number of elements within myArray
     * and returns this value.
     * 
     * @return          the number of elements in myArray.
     */
    public int count(){
        int count=0;
        for(int value:myArray){
            count++;
        }
        return count;
    }
    /**
     * Using a for each loop, calculates the sum of all the numerical 
     * elements of myArray and returns it.
     * 
     * @return          the sum of each of the numerical elements of myArray.
     */
    public int sum(){
        int accumulator=0;
        for(int value:myArray){
            accumulator+=value;
        }
        return accumulator;
    }
    /**
     * Using the above methods (integers), this calculates the average of 
     * all of myArray's numerical elements and formats it as a decimal
     * and returns it.
     * 
     * @return          the average of all the numerical elements of myArray.
     */
    public double average(){
        return (double) sum()/count(); //we already have sum and count so can do this
    }
    /**
     * Using an if statement inside a for each loop, finds the value of 
     * the element with the larget number inside myArray and returns it.
     * 
     * @return          the value of the element with the largest number in myArray.
     */
    public int findMax(){
        int max;
        max = myArray[0];
        for(int value:myArray){
            if(value>max){
                max=value;
            } 
        }
        return max;
    }
    /**
     * Using an if statement inside a for each loop, finds the index of 
     * the element with the larget number inside myArray and returns it.
     * 
     * @return          the index of the element with the largest number in myArray.
     */ 
    public int findIndexOfMax(){
        int max;
        int index=0;
        max = myArray[0];
        for(int i = 0;i<myArray.length;i++){
            if(myArray[i]>max){
                max=myArray[i];
                index = i;
            }
        }
        return index;
    }
    
    //Part 2:
    
    /**
     * prints an int array, nicely formatted
     * 
     * @param inArray   int array to print.
     */
    public void print(int[ ] inArray)
    {
        System.out.print("{");
        int i;
        // print elements before the last, separated by commas
        for (i = 0; i < inArray.length - 1; i++)
            System.out.print(inArray[i] + ", ");
        // print last element. Careful here to handle length 0
        if (inArray.length > 0)
            System.out.print(inArray[i]);
        System.out.println("}");
    }
    /**
     * Searches for the farthest right occurence of the given value (key) using
     * a for loop with an if statement embedded. Works from right to left so 
     * when the first occurence is found, the index (location) is returned thus
     * ending the loop. Applies only to myArray.
     *      
     * @param key       the numerical element the method will search for starting from the right.   
     * @return          the index of the farthest right occurence of the key.
     */
    public int findLast(int key){
        int index = -1;
        for(int i = myArray.length-1;i>=0;i--){
            if(myArray[i]==key){
                index=i;
                return index;
            }
        }
        return index;
    }
    /**
     * Searches myArray and counts how many times the key (numerical value) is
     * found among the elements. Based on this, creates an array with the same length
     * as the number of occurences. Then, searches through myArray to find the indices
     * of the key and holds it in indicesArray. Returns an array where each of the 
     * numerical elements represent the index of the key's occurence.
     * 
     * @param key       the numerical element the method will search for.
     * @return          an array of all the indices of the key's occurences. 
     */
    public int[] findAll(int key){ //two loops for this
        int occurence = 0;
        for(int i=0;i<myArray.length;i++){
            if(myArray[i]==key){
                occurence++;
            }
        }
        int element = 0;
        int[] indicesArray = new int[occurence];
        for(int i=0;i<myArray.length;i++){
            if(myArray[i]==key){
                indicesArray[element]=i;
                element++;
            }
        }
        return indicesArray;
    }
    /**
     * Returns myArray to the method calling it.
     * 
     * @return          integer array of myArray (defined earlier).
     */
    public int[] getArray(){
        return myArray;
    }
    /**
     * Returns a copy of myArray to the method calling it. The new array is the
     * same length and has the same numerical elements as myArray.
     * 
     * @return          copy of the integer array myArray (defined earlier).
     */
    public int[] copyArray(){
        return Arrays.copyOf(myArray,myArray.length);
    }
    /**
     * Using the integer array provided by the code calling it, reverses it with 
     * a for loop (the end elements are now the beginning and vice versa). It does
     * this by swapping the elements on the left and right and stops when left and
     * right values are equal or the right value becomes larger than the left. Returns
     * the given array reversed and reassigns it. The old array becomes reversed and is 
     * no longer the original array.
     * 
     * @param inArray   takes in an integer array to reverse it.        
     * @return          the above integer reversed. 
     */
    public int[] reverseArray(int[] inArray){ //multiple ways to do this one
        for(int left=0, right=inArray.length-1;left<right;left++,right--){
            int hold = inArray[left];
            inArray[left]=inArray[right];
            inArray[right]=hold;
        }
        return inArray;
    }
}