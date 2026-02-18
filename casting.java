
class Triangle {
    
}
    
class Table {
    
}

class CastingTest {
    public static void main(String[] args) {
        Triangle t1 = new Triangle();
        // Table t2 = (Table) t1;
        testFunction(t1);
    }

    public static void testFunction(Object o) {
        try {
            Table t2 = (Table) o; 
        } catch(ClassCastException e) {
            System.err.println("i caught the exception " + e);
        }
    }
}
