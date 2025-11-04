package test;

import java.util.*;

public class Problem4 {
 public static void main(String[] args) {
     Scanner sc = new Scanner(System.in);
     try {
         System.out.println("Enter integers separated by spaces or commas (single line):");
         String line = sc.nextLine().trim();
         if (line.isEmpty()) {
             System.out.println("{1: 0, 2: 0, 3: 0, 4: 0, 5: 0, 6: 0, 7: 0, 8: 0, 9: 0}");
             return;
         }
         // normalize to spaces
         line = line.replace(",", " ");
         String[] tokens = line.split("\\s+");
         List<Integer> numbers = new ArrayList<>();
         for (String t : tokens) {
             try {
                 numbers.add(Integer.parseInt(t));
             } catch (NumberFormatException e) {
                 // ignore invalid tokens
             }
         }

         Map<Integer, Integer> counts = new LinkedHashMap<>();
         for (int d = 1; d <= 9; d++) counts.put(d, 0);

         for (int num : numbers) {
             for (int d = 1; d <= 9; d++) {
                 if (num % d == 0) counts.put(d, counts.get(d) + 1);
             }
         }

         StringBuilder out = new StringBuilder("{");
         boolean first = true;
         for (int d = 1; d <= 9; d++) {
             if (!first) out.append(", ");
             out.append(d).append(": ").append(counts.get(d));
             first = false;
         }
         out.append("}");
         System.out.println(out.toString());
     } finally {
         sc.close();
     }
 }
}

