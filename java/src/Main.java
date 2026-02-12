import java.io.InputStreamReader;
import java.sql.SQLOutput;
import java.util.*;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
        // to see how IntelliJ IDEA suggests fixing it.
        System.out.printf("Hello and welcome!");
        Stack<Character> stack=new Stack();  // time complexity O(1)
        // stack.push("hi");
//stack.pop();
        Deque asStack=new LinkedList(); // time complexity O(1)
        asStack.push(2);
        asStack.push(5);
        asStack.push(3);
        System.out.println(asStack);
        asStack.pop();
        System.out.println(asStack);
        System.out.println("stack peek "+asStack.peek());
        asStack.remove();
        System.out.println(asStack);
        System.out.println("stack after remove peek "+asStack.peek());

        Deque queue=new LinkedList(); // time complexity O(1)
        queue.add(2);
        queue.add(5);
        queue.add(3);

        System.out.println(queue);
        System.out.println("queue peek "+queue.peek());
        queue.remove();
        System.out.println(queue);
        System.out.println("queue after remove peek "+queue.peek());

        System.out.println("read value:");
        String s= new Scanner(System.in).nextLine();

        char[] ch=s.toCharArray();
        boolean flag=true;
        for(char c:ch){
            if(c=='{' || c=='['){
                stack.push(c);
            }else if((c==']' || c=='}') && !stack.isEmpty()){
                char top=stack.pop();
                if((top!='[' && c==']') || ( top!='{' && c=='}')){
                    flag=false;
                    break;
                }
            }else{
                flag=false;
                break;
            }
        }
        if(s.length()==stack.size()){
            flag=false;
        }

        System.out.println("is valid structure :"+flag);

        for (int i = 1; i <= 5; i++) {
            //TIP Press <shortcut actionId="Debug"/> to start debugging your code. We have set one <icon src="AllIcons.Debugger.Db_set_breakpoint"/> breakpoint
            // for you, but you can always add more by pressing <shortcut actionId="ToggleLineBreakpoint"/>.
            System.out.println("i = " + i);


        }
    }
}