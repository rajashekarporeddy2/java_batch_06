public class ArraysExample {
    public static void main(String[] args) {
        String[] names={"Name 1", "Name 2", "Name 3", "Name 4", "Name 5", "Name 6", "Name 7", "Name 8", "Name 9", "Name 10"};
        System.out.println("Current first name: ");
        System.out.println(names[0]);
        System.out.println("Updating first name: ");
        names[0]="New Name 1";
        System.out.println(names[0]);

        int[] multiples=new int[100];
        for(int i=1; i<=multiples.length; i++)
        {
            multiples[i-1]=2*i;
        } // assigning the values
        for (int i=0; i<multiples.length; i++)
        {
            System.out.print(multiples[i] + " ");
        } // printing the values
    }
}
