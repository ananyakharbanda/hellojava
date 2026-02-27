import java.util.*;

class Wildcards {
    public static void main(String[] args) {
        List<Integer> ints = new ArrayList<>();
        List<? extends Number> nums = ints;
        nums.add(3);
        Number n = nums.get(0);
    }
}
