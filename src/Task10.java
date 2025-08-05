import java.util.TreeSet;

public class Task10 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		TreeSet <Integer>t= new TreeSet();
		t.add(10);
		t.add(22);
		t.add(36);
		t.add(25);
		t.add(16);
		t.add(70);
		t.add(82);
		t.add(89);
		t.add(14);
		System.out.println("Test input:");
		for(int a : t){
			System.out.print(a+" ");
		}
		System.out.println("\n");
		System.out.println("\nSample Output:Tree set data: ");
		 int c1 = 86;
	     int c2 = 29;
	        Integer r1 = t.floor(c1);
	        Integer r2 = t.floor(c2);
	        System.out.println("Less than or equal to "+c1+":"+r1);
	        System.out.println("Less than or equal to "+c2+":"+r2);
	}

}
