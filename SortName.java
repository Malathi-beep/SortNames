import java.util.Arrays;

public class SortNames {
    public static void main(String[] args) {
        String[] names = {"kavi", "malathi", "Ananaya", "Kayal"};
        Arrays.sort(names);
        System.out.println("Sorted Names:");
        for (String name : names) {
            System.out.println(name);
        }
    }
}
