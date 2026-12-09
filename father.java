package Com.Oops;

interface father {
	void land();
}
interface mother1{
	void gold();
}
class son implements father,mother1{
public void land() {
	System.out.println("father has a land");
 
}
	public void gold() {
		System.out.println("mother has a gold");
	}
public class father1{
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		father f= new son();
		f.land();
		

	}

}
}
