
abstract class A {
   abstract int getNum();
}

class B extends A {
   @Override
   public int getNum() {
      return 0;
   }
}

class week3Main {
    public static void main(String[] args) {
        A a = new B();
        a.getNum();
    }
}
