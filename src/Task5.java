import java.util.TreeSet;

public class Task5 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		TreeSet <String>t= new TreeSet();
		t.add("Black");
		t.add("Green");
		t.add("Orange");
		t.add("Red");
		t.add("White");
		
		System.out.println("Test input:");
		for(String a : t){
			System.out.print(a+" ");
		}
		System.out.println("\n");
		System.out.println("Sample Output:Tree set:\n"+t);
		System.out.println("First Element is: "+t.first());
		System.out.println("Last Element is: "+t.last());
		
	}

}
