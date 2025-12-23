import java.util.ArrayList;

class MyStack {
    ArrayList<Integer> list = new ArrayList<>();

    public int peek(){
        return list.get(list.size()-1);
    }

    public void push(int newData)
    {
        list.add(newData);
    }

    public int pop()
    {
        int temp = list.get(list.size()-1);
        list.remove(list.size()-1);
        return temp;
    }

}

public class StackDemo {
    public static void main(String[] args) {

        MyStack stack = new MyStack();
        stack.push(10);
        stack.push(15);
        stack.push(58);
        stack.push(72);
        stack.push(19);

        System.out.print("Topmost element: ");
        System.out.println(stack.peek());

        stack.pop();
        System.out.print("New topmost element: ");
        System.out.println(stack.peek());


    }
}
