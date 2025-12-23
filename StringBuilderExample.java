public class StringBuilderExample {
    public static void main(String[] args) {
        StringBuilder sb = new StringBuilder("Hello");
        sb.append(" World"); // Adds to end
        sb.insert(5, ","); // Inserts at position 5
        sb.delete(12, 13); // Removes space
        sb.reverse(); // Reverses entire string
        System.out.println(sb); // Output: dlroW ,olleH
    }

}
