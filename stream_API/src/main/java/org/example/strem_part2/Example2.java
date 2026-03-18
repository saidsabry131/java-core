package org.example.strem_part2;

import java.util.Arrays;
import java.util.List;

public class Example2 {
    public static void main(String[] args) {
        List<List<Integer>> lst = List.of(
                List.of(1,2,3,4,5,6),
                List.of(4,5,6),
                List.of(1,3)
        );

        List<Integer> lst2 = List.of(1,2,3,5,6);

//        lst2.stream()
//              .flatMap(x->x) error
//              .forEach(System.out::println);
//        lst.stream()// // List<Integer> [1,2,3,4,5], [4,5,6], [1,3]
//
//                .flatMap(x->x.stream()) // Integers [1,2,3,4,5,4,5,6,1,3]
//                .forEach(System.out::println);




        List<String> list = List.of("ab4n3kdk4", "2n3n2nnm", "mko","145502a");
        // 9 digits

        String digits = "0123456789";

        var res =
                list.stream() // "a4bn3kdk4", "2n3n2nnm", "mko","102a"
                        .flatMap(s -> Arrays.stream(s.split("")))  // "a", "b", "4", "n", "3" ...
                        .filter(s -> digits.contains(s)) // "4", "3"
                        .count(); // long

        System.out.println(res);

        int xx = 0;

        for (int i = 0; i < list.size(); i++) {
            for (int j = 0; j < list.get(i).length(); j++) {
                for (int k = 0; k < digits.length(); k++) {
                    if (digits.charAt(k) == (list.get(i).charAt(j))) {
                        xx++;
                    }
                }
                System.out.println(digits.contains(list.get(i)));
            }
        }

        System.out.println("xx : "+xx);
    }
}
