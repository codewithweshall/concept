package stacks;

// input a)bc(d)
// output 1 if we removed ) string become valid abc(d)

// input (ab(c)d
// output 1 we can removed either ( -> ab(c)d or (abc)d

//input ))((
// output 4 if we removed all then only string is valid


import java.util.Stack;

public class MinimumBracketsToRemove {


    public static int minBracketToRemove(String str) {
        Stack<Character> stack = new Stack<Character>();
        for(char ch : str.toCharArray()) {
            if(ch == '(' || ch == '[' || ch == '{'
            || ch == ')' || ch == ']' || ch == '}'
            ) {
                if(!stack.isEmpty() && isMatching(stack.peek(), ch)) {
                    stack.pop();
                }else{
                    stack.push(ch);
                }
            }
        }
        return stack.size();
    }

    public static boolean isMatching(char i , char j ){
        return  i == '{' && j == '}'
                || i == '[' && j == ']'
                || i == '(' && j == ')';
    }

    public static void main(String[] args) {
        String str = "))((";
        System.out.println(minBracketToRemove(str));
    }
}
