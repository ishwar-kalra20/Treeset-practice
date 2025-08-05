import java.util.TreeSet;

public class Task4 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		TreeSet <String>t= new TreeSet();
		t.add("Black");
		t.add("Green");
		t.add("Pink");
		t.add("Red");
		t.add("Orange");
		System.out.println("Test input:");
		for(String a : t){
			System.out.print(a+" ");
		}
		System.out.println("\n");
		System.out.println("\nOutput:Original tree set:\n"+t);
		for (String b : t.descendingSet()) {
            System.out.println(b);
        }
	}
}
