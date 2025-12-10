package Package_method;

public class METHOD_3 {
	void METH3(String fname,String lname) {
System.out.println(fname+lname);

	}
	public static void main(String[] args) {
		METHOD_3 obj=new METHOD_3();
		obj.METH3("THASLIMA","PARVEEN");
		METHOD_3 n=new METHOD_3();
		n.METH3 ("THAMIMA","PARVEEN");
		METHOD_3 g=new METHOD_3();
		g.METH3(null, null);

	}

}
