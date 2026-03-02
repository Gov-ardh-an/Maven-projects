package multilevelinheritance;

public class son extends father {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		son s = new son();
		s.getName("appu");
		s.getAge(28);
		s.getId(3509);
	}
	public void getId(int id) {
		System.out.println(id);
	}
}
