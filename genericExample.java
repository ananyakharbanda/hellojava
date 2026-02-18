
class Pair<T> implements Comparable<Pair<T>> {
    @Override
    public int compareTo(Pair<T> p) {
        return 0;
    }
}

class GenericExample<T extends Comparable> {
    
}

class C<T> { 
  private  static T x;

  public  static void setX(T x) { 
    C.x = x; 
  }

  public static T getX() { 
    return C.x; 
  }
}

class GenericExampleMain {
    public static void main(String[] args) {
        GenericExample<Pair<Integer>> g1 = new GenericExample<>();
        GenericExample<Integer> g2 = new GenericExample<>();
    }

    //String s = C.getX();
}
