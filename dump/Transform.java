
interface Transformer<T, R> {
    R transform(T t);
}


class Transform {
    public static void main(String[] args) {
        Transformer<Integer, Transformer<Integer, Integer>> add = x -> y -> (x + y);
        System.out.println(add.transform(1).transform(2));
    }
}
