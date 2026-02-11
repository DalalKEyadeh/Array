
public class Array {
	
	private static int [] A;
	
	public Array() 
	{
		A = new int [10];
	
	}// Array
	
	public void setArray(int [] v)
	{
		A = v;
	}// setArray
	
	public int OCCUR (int key)
	{
		int count = 0;
		for(int i = 0 ; i < A.length-1 ; i++)
			if(A[i] == key) count++;
		return count;
	}// OCCUR

	public static void main(String[] args) {
		// TODO Auto-generated method stub

	}// end main

}// End
