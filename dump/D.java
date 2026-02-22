
class Array<T> {
private T[] array;
Array(int size) {
@SuppressWarnings("unchecked")
T[] a = (T[]) new Object[size];
this.array = a;
}
public void set(int index, T item) {
this.array[index] = item;
}
public T get(int index) {
return this.array[index];
}
}

class D {
public static void main(String[] args) {
Array s = new Array(1);
s.set(0, "hello");
Array o = s;
o.set(0, 1);
}
}
