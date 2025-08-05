import java.util.TreeSet;

public class Task6 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		TreeSet <String>t= new TreeSet();
		t.add("Black");
		t.add("Green");
		t.add("Orange");
		t.add("Red");
		t.add("White");
		
		System.out.println(t);
		System.out.println("\n");
		System.out.println(t);
		System.out.println("\n");
		System.out.println("Sample Output:Original tree set\n"+t);
		t.clone();
		System.out.println("Cloned tree list: \n"+t);
		
	}

}
