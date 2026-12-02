package es.ingsoft.merger;

import java.util.ArrayList;
import java.util.List;

public class Merger {

    public List<Integer> mergeSorted(List<Integer> list1, List<Integer> list2)
            throws IllegalArgumentException {
        checkStrictlyIncreasing(list1, "list1");
        checkStrictlyIncreasing(list2, "list2");

        List<Integer> result = new ArrayList<>(list1.size() + list2.size());
        int i = 0;
        int j = 0;
        while (i < list1.size() && j < list2.size()) {
            int a = list1.get(i);
            int b = list2.get(j);
            if (a < b) {
                result.add(a);
                i++;
            } else if (b < a) {
                result.add(b);
                j++;
            } else {
                result.add(a);
                i++;
                j++;
            }
        }
        while (i < list1.size()) {
            result.add(list1.get(i++));
        }
        while (j < list2.size()) {
            result.add(list2.get(j++));
        }
        return result;
    }

    private static void checkStrictlyIncreasing(List<Integer> list, String name) {
        if (list == null) {
            throw new IllegalArgumentException(name + " cannot be null");
        }
        for (int k = 0; k < list.size(); k++) {
            if (list.get(k) == null) {
                throw new IllegalArgumentException(name + " contains null");
            }
            if (k > 0 && list.get(k - 1) >= list.get(k)) {
                throw new IllegalArgumentException(
                        name + " is not sorted increasingly without repetitions");
            }
        }
    }
}
