import java.util.TreeSet;

public class Task9 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		TreeSet <String>t= new TreeSet();
		t.add("1");
		t.add("2");
		t.add("3");
		t.add("5");
		t.add("6");
		
		System.out.println("Test input:");
		for(String a : t){
			System.out.print(a+" ");
		}
		System.out.println("\n");
		System.out.println("\nSample Output:Tree set data: ");
		for(String a:t){
			System.out.println(a+" ");
		}
	}

}
