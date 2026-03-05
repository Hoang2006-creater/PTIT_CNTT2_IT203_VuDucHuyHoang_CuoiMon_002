import java.util.*;

public class Bai2 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.print("Moi ban nhap van ban: ");
        String str = sc.nextLine();
        str = str.toLowerCase();

        str = str.replace(".", "");
        str = str.replace(",", "");

        String[] words = str.split(" ");
        Map<Integer, List<String>> map = new TreeMap<>();
        for (String word : words) {
            if (word.equals("")) continue;
            int length = word.length();
            if (!map.containsKey(length)) {
                map.put(length, new ArrayList<>());
            }
            if (!map.get(length).contains(word)) {
                map.get(length).add(word);
            }
        }
        System.out.println("Ket qua:");
        for (Integer key : map.keySet()) {
            System.out.println("Do dai " + key + ": " + map.get(key));
        }
    }
}