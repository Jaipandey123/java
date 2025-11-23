import java.util.*;
public class CollectionCRUDEExanmple {
    public static void main(String[] args) {
        ArrayList <String> fruits = new ArrayList<>();
        //add element
        fruits.add("apple");
        fruits.add("banana");
        fruits.add("Mango");
        fruits.add("orange");
        System.out.println("Original fruits list: "+ fruits);
        //access element
        System.out.println("Element at Index 2 : "+ fruits.get(1));
        //modify element
        fruits.set(1, "kiwi");
        System.out.println("Update list of fruits: "+fruits);
        fruits.add(2, "pineapple");
        System.out.println("List of fruits after adding/insert"+ fruits);
        fruits.remove(3);
        System.out.println("After removing 3rd index element"+ fruits);
        fruits.remove("apple");
        System.out.println("After removing Apple"+ fruits);
        System.out.println("Checking kiwi :" + fruits.contains("kiwi"));
        System.out.println("Size of the list" + fruits.size());
        //sort arraylist
        Collections.sort(fruits);
        System.out.println("sorted List" +fruits);
        //Iterate in ArrayList - 1
        for (String string : fruits) {
            System.out.println(string);
            
        }
        //Iterate in ArrayList -2
        System.out.println("Iterating using iterator method");
        Iterator <String> it = fruits.iterator();
        while(it.hasNext()){
            System.out.println(it.next());

        }
        //clear all elements from list
        fruits.clear();
        System.out.println("List after clearing element" + fruits);
        System.out.println("is list empty : "+ fruits.isEmpty());


    }
}
