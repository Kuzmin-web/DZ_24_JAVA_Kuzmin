//        На входе имеется файл (file_l3.txt), заполненный словами. Необходимо считать все слова из файла, отсортировать их в алфавитном порядке и вывести на экран.
//        Посчитать, сколько раз встречается в файле каждое из слов и вывести статистику на экран.
//        Найти слово, встречающееся максимальное число раз в файле и его частоту и вывести на экран.
//        Замечания:
//        В случае нескольких слов с максимальной частотой выводить необходимо все.
//        Предусмотреть, что слова могут быть разделены не только пробелами, но и знаками препинания, табуляции и переноса строки, все эти символы не должны учитываться.

import java.io.File;
import java.util.*;

public class Main {
    public static void main(String[] args) throws Exception {
        File f = new File("file_l3.txt");
        Scanner s = new Scanner(f);

        Map<String, Integer> map = new TreeMap<>();
        int total = 0;

        while (s.hasNext()) {
            String w = s.next().toLowerCase().replaceAll("[^a-zA-Z]", "");

            if (!w.isEmpty()) {
                if (map.containsKey(w)) {
                    map.put(w, map.get(w) + 1);
                } else {
                    map.put(w, 1);
                }
                total++;
            }
        }
        s.close();

        if (total == 0) return;

        int max = 0;
        for (Integer count : map.values()) {
            if (count > max) {
                max = count;
            }
        }

        System.out.println("Статистика:");
        for (String key : map.keySet()) {
            int count = map.get(key);
            double pct = (double) count * 100 / total;
            System.out.printf("%s - %d (%.2f%%)\n", key, count, pct);
        }

        System.out.println("\nСамые частые:");
        for (Map.Entry<String, Integer> e : map.entrySet()) {
            if (e.getValue() == max) {
                double pct = (double) max * 100 / total;
                System.out.printf("%s - %d (%.2f%%)\n", e.getKey(), max, pct);
            }
        }
    }
}