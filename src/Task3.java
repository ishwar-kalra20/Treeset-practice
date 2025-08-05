import java.util.TreeSet;

public class Task3 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		TreeSet <String>t= new TreeSet();
		t.add("Green");
		t.add("Orange");
		t.add("Red");
		System.out.println(t);
		TreeSet <String>t1= new TreeSet();
		t1.add("Black");
		t1.add("Pink");
		t1.add("White");
		System.out.println(t1);
	    t.addAll(t1);
		System.out.println(t);
		 System.out.println("Tree set1:\n[Green, Orange, Red]");
		System.out.println("Tree set2: \n"+t1);
		System.out.println("Tree set1: \n"+t);
		
		
	}

}
