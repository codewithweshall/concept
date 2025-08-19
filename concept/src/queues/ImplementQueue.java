package queues;

import java.util.Stack;

public class ImplementQueue {
    static Stack<Integer> s1 = new Stack<>();
   static Stack<Integer> s2 = new Stack<>();
     static int size;
    public static void  add(Integer value){
        s1.add(value);
        size++;
    }

    public static Integer remove(){
        if(isEmpty()){
            throw new NullPointerException();
        }
       while(!s1.isEmpty()){
           s2.push(s1.pop());
       }
        size--;
       return s2.pop();

    }

    public static Integer peek(){
        while(!s1.isEmpty()){
            s2.push(s1.pop());
        }
        return s2.pop();
    }

    public static boolean isEmpty(){
        return size== 0;
    }
    public static int size(){
        return size;
    }

    public static void main(String[] args) {
        ImplementQueue queue = new ImplementQueue();
        queue.add(1);
        queue.add(2);
        queue.add(3);
        queue.add(4);

        System.out.println("Removed element: "+ queue.remove());

        System.out.println("Peek element : "+ queue.peek());

        System.out.println("Size : "+ queue.size());
    }
}
