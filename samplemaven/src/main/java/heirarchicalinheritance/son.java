package heirarchicalinheritance;

public class son extends father{                      // son inherits father 

	public static void main(String[] args) {
		// TODO Auto-generated method stub
son s = new son();  // object created for son(child class 
s.getName("Appu");  // calling father method in son class 
s.getAddress("my home");
	}
public void getAddress(String address) {  // creating instance method 
	System.out.println(address); 
}
}
