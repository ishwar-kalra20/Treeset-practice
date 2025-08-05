import java.util.TreeSet;

public class Task12 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		TreeSet <Integer>t= new TreeSet();
		int []r = {10, 14, 16, 22, 25, 36, 70, 82, 89};
		 for (int a : r) {
	            t.add(a);
	        }
		 System.out.println("Test Input : \n"+t);
		 System.out.println();
		 System.out.println();
		System.out.println("Original TreeSet: \n" + t);
		System.out.println("Removes 70 from the list:"+t.remove(70));
		System.out.println("Tree set after removing last element: \n"+t);
	}

}
