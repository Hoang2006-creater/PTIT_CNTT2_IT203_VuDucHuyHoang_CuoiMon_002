import java.util.*;

public class Bai1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Moi ban nhap so hoc sinh: ");
        int total = sc.nextInt();
        sc.nextLine();
        List<String> list = new ArrayList<>();
        for (int i = 0; i < total; i++) {
            System.out.print("Moi ban nhap ma hoc sinh: ");
            String ma = sc.nextLine();
            list.add(ma);
        }
        Set<String> set = new HashSet<>(list);
        List<String> sortedList = new ArrayList<>(set);
        Collections.sort(sortedList);
        System.out.println("So hoc sinh nhan hoc bong: " + sortedList.size());
        System.out.println("Danh sach da sap xep:");
        for (String ma : sortedList) {
            System.out.println(ma);
        }
    }
}