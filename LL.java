import java.util.LinkedList;
public class LL {
    public static void main(String[] args) {
        LinkedList<Integer> head= new LinkedList<>();
        head.add(10);
        head.add(20);
        int l = head.size();
        int[] arr= new int[l];
        for(int i=0; i<l; i++)
        {
            arr[i]=head.get(i);
        }
        int[] arr2= new int[l];
        for(int i=0; i<l; i++)
        {
            arr2[i]=head.get(i);
        }
    }
}
