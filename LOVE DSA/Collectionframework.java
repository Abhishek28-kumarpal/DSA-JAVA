import java.util.*;
// import java.util.ArrayList;
public class Collectionframework{

    public static void main(String [] args){
     // List orr collection --> Interface
     // ArrayList --> concrete class


//                            ArrayList

ArrayList<Integer> arr= new ArrayList<>();//this is a way to create the ListArray

//add
      arr.add(100);
      arr.add(50);
      arr.add(30);
    
      System.out.println(arr);
      arr.add(50);
      System.out.println(arr);
//  remove the element from the ArrayList element
      arr.remove(1);
      System.out.println(arr);

// addAll
ArrayList<Integer> list2= new ArrayList<>();
 list2.add(101); 
 list2.add(102);

 arr.addAll(list2);
 System.out.println(arr);
 arr.removeAll(list2); //remove all the element of the list2 from arr
 

 System.out.println(arr);
 System.out.println(arr.size());

//  arr.clear();
//  System.out.println(arr);
//  System.out.println(arr.size());


// I want to traverse Arraylist using iterator function 
Iterator<Integer> iterator= arr.iterator();

while(iterator.hasNext()){  
    System.out.println("Element: "+ iterator.next());
}

ArrayList<Integer> list3 =new ArrayList<>();

list3.add (10);
list3.add (20);
list3.add (30);

System.out.println(list3.get(2));
list3.set(2,100);
System.out.println(list3); 

// toArray

Object[] arr1 =list3.toArray();
for (Object obj: arr){
    System.out.println(obj); 
}

System.out.println(list3.contains(10));

arr.add(200);
System.out.println(arr);
Collections.sort(arr);
System.out.println("oldlist: "+arr);

ArrayList<Integer> newList=(ArrayList<Integer>)arr.clone(); // this is the casting of arraylist
System.out.println("cloned list: "+newList);

ArrayList<Integer> marks= new ArrayList<>();

marks.ensureCapacity(100);

System.out.println(marks.isEmpty());
System.out.println(newList.indexOf(100));


//                        Linked List

Deque<Integer> list5= new LinkedList<>();

list5.add(20);
System.out.println(list5);

list5.addFirst(1);
System.out.println(list5);

list5.addLast(90);
System.out.println(list5);

// list5.removeLast();
// System.out.println(list5);

// list5.removeFirst();
// System.out.println(list5);


System.out.println(list5.getFirst());
// System.out.println(list5.getLast());

// System.out.println(list5.peek());

System.out.println(list5);

System.out.println(list5.poll());

System.out.println(list5);

System.out.println(list5.offer(40));// add the element from the last of the LinkedList

System.out.println(list5);


//                       VECTOR CREATION 
Vector<Integer> vector= new Vector<>();

vector.add(2);
System.out.println(vector);

//                        STACK CREATIONS

Stack<Integer> stack=new Stack<>();

stack.push(10);
stack.push(20);
stack.push(30);
System.out.println(stack);

stack.pop();
System.out.println(stack);

stack.peek();
System.out.println(stack);

System.out.println(stack.search(10));
System.out.println(stack.empty());


}
}