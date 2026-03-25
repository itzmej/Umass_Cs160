package app;
import java.util.ArrayList;
import java.util.HashSet;

/**
 *  This class provides methods that perform operations on a list of generic objects.
 *  The Objects are assumed to have an appropriate implementation of the equals method.
 */
public class ArrayListServices <T> {

   /**
    * This method takes an ArrayList as a parameter and returns a new ArrayList that 
    * does not contain any duplicate data. For example, if this list was passed in: 
    * [A, B, D, A, A, E, B], the method would return a list containing: [A, B, D, E]. 
    * The ordering of the data does not matter. 
    * Assume that the parameter is not null, but it may be an empty ArrayList, in which case 
    * your method returns a new, empty ArrayList.
    * Also note that the ArrayList that is returned must be a new ArrayList which is not the 
    * same as the ArrayList passed in. In other words, the parameter must not be changed by your method code.
    */
   public ArrayList<T> deDuplicate(ArrayList<T> inputList){
      //Write your comments on how you implemented the method.
      /**
       Created a new ArrayList which stored the elements, i use a loop that iterate over each elements 
       inside the loop i check if the elements is not already in the lists using  the contains method 
       so if the elment is not duplicate add the to the new list return the new list 
      **/
      
      //TODO: Implement this method.

      ArrayList<T> noduplicate = new ArrayList<>();

      for(int i = 0; i < inputList.size(); i++){

         if (!noduplicate.contains(inputList.get(i))){
            noduplicate.add(inputList.get(i));
         }
      }
      return noduplicate;
   }

   /**
    * This method takes two ArrayLists as parameters and returns a new ArrayList that 
    * contains the intersection of the data in the ArrayLists passed in. The intersection 
    * contains the elements that occur in both lists.
    * For example, if these lists were passed in: [A, B, D, A, A, E, B], [B, E, C], the method 
    * would return a list containing: [B, E]. The ordering of the data does not matter. Note that 
    * the result does not contain any duplicates.
    * Assume that the parameters are not null, but one or both may be an empty ArrayList, in which 
    * case your method returns a new, empty ArrayList.
    * Also note that the ArrayList that is returned must be a new ArrayList which is not the same as 
    * the ArrayList passed in. In other words, the parameter must not be changed by your method code.
    */
   public ArrayList<T> getSetIntersection(ArrayList<T> listA, ArrayList<T> listB){
      //Write your comments on how you implemented the method.
      /**
       * Create a new Arraway called intersection use a loop to iterate through
       * the ListA add all the elements that it shares with 
       * the listB ArrayList to the intersecton ArrayList use the deduplicate method the 
       
      **/
      
      //TODO: Implement this method.

      ArrayList<T> intersection = new ArrayList<>();
      for (int i = 0; i < listA.size(); i++){
         if(listB.contains(listA.get(i))){
            intersection.add(listA.get(i));
         }
      }

      return deDuplicate(intersection);
   }

   /**
    *  This method takes two ArrayLists as parameters and returns a new ArrayList that 
    * contains the set difference of the data in the ArrayLists passed in. The set difference 
    * contains the elements that occur only in one or the other list, but not in both.
    * For example, if these lists were passed in: [A, B, D, A, A, E, B], [B, E, C], the method 
    * would return a list containing: [A, D, C]. The ordering of the data does not matter. Note 
    * that the result does not contain any duplicates.
    * Assume that the parameters are not null, but one or both may be an empty ArrayList. In the 
    * case where one list is empty, your method returns a new ArrayList that contains all of the 
    * elements on the other list- with no duplicates. In the case where both lists are empty, your 
    * method returns a new, empty ArrayList.
    * Also note that the ArrayList that is returned must be a new ArrayList which is not the same 
    * as the ArrayList passed in. In other words, the parameter must not be changed by your method code.
    */
   public ArrayList<T> getSetDifference(ArrayList<T> listA, ArrayList<T> listB){
      //Write your comments on how you implemented the method.
      /**
       created an ArrayList called getdifference.  
       i use a loop ot iterate through listA & listB and add elements 
       that was not  in the other to the getdifference. 
      run getdifference through deDuplicate to remove any ducplicate elements. and return it 
       .
      **/
      
      //TODO: Implement this method.

      ArrayList<T> getdifference = new ArrayList<>();
      for (int i = 0; i < listA.size(); i++){
         if (!listB.contains(listA.get(i))){
            getdifference.add(listA.get(i));
         }
      }
      for (int i = 0; i < listB.size(); i++){
         if (!listA.contains(listB.get(i))){
            getdifference.add(listB.get(i));
         }
      }
      return deDuplicate(getdifference);
   }

}