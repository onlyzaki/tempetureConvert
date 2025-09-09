import java.util.HashMap;
import java.util.HashSet;
import java.util.Set;
import java.util.Scanner;
public class Main {
    public static void main(String[]args) {
        Scanner scanner = new Scanner(System.in);
        HashMap<String, String> map = new HashMap<>();
        map.put("f", "C");
        map.put("c", "F");
        Set<String> set = new HashSet<>();
        set.add("break");
        set.add("stop");
        String temperature;
        int spaceIndex;
        String temp;
        double numTemp;
        double newTemp;
        String unit;
        while (true) {
            System.out.print("enter the temperature in F/C: ");
            temperature = scanner.nextLine().toLowerCase().trim();
            if (set.contains(temperature)){
                break;
            }
            if(!temperature.contains(" ")){
                System.out.println("Invalid input, please leave a space");
                continue;
            }

            spaceIndex = temperature.indexOf(" ");
            temp = temperature.substring(0, spaceIndex);
            unit = temperature.substring(spaceIndex + 1, spaceIndex + 2);
            numTemp = Double.parseDouble(temp);
            newTemp = (unit.equals("c")) ? (numTemp * 9 / 5) + 32 : (numTemp - 32) * 5 / 9;
            unit = map.get(unit);
            System.out.printf("new temp is %.1f°%s\n", newTemp, unit);
        }
    }
}