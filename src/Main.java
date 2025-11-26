//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        StringBuilder sb=new StringBuilder();

        String[] items = sb.toString().split(" ");

        String longest = items[0];

        for (String item : items) {
            if (item.length() > longest.length()) {
                longest = item;
            }
        }
        System.out.println("En uzun mehsul: " + longest);
    }
}