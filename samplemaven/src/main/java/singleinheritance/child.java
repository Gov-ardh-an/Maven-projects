package singleinheritance;

public class child extends parent {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		child c = new child();
		System.out.println(c.getName("appu"));
		c.getId(28);
	}
public void getId(int id) {
	System.out.println(id);
}
}
