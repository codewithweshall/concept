package stacks;

import java.util.Stack;

public class BalanceParentheses {

    public static boolean isBalance(String string) {
    Stack<Character> stack = new Stack<Character>();
        for(char c : string.toCharArray()) {
            if(!stack.isEmpty() && isMatching(stack.peek(), c)){
                stack.pop();
            }else{
                stack.push(c);
            }
        }

        return stack.isEmpty();
    }


    public static boolean isMatching(char i, char j) {
        return (i == '{' && j =='}'
        || i == '[' && j ==']'
        || i == '(' && j ==')');
    }

    public static void main(String[] args) {
      //  String string = "{([])}";
      //  String string = "{()[]}";
        String string = "";
        System.out.println(isBalance(string));
    }
}
