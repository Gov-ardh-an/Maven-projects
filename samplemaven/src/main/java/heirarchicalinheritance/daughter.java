package heirarchicalinheritance;

public class daughter extends father {   // daughter inherits father 

	public static void main(String[] args) {
		// TODO Auto-generated method stub
daughter d = new daughter();
d.getName("appu");   // calling father's method 
d.getAge(28);       // calling daughters method
	}
public void getAge(int age) {  // creating a a method 
	System.out.println(age);
}
}
