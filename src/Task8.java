import java.util.TreeSet;

public class Task8 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		TreeSet <String>t= new TreeSet();
		t.add("Black");
		t.add("Green");
		t.add("Red");
		t.add("White");
		System.out.println(t+"\n");
		TreeSet <String>t1= new TreeSet();
		t1.add("Black");
		t1.add("Orange");
		t1.add("Pink");
		t1.add("Red");
		System.out.println(t1+"\n");
		System.out.println("Sample Output:Free Tree set:\n"+t);
		System.out.println("Second Tree set:\n"+t1);
		for (String a : t) {
            if (t1.contains(a)) {
                System.out.println("Yes");
            } else {
                System.out.println("No");
            }
        }
	}

}
