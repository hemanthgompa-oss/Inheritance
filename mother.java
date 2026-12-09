package Com.Oops;
 class dad {
	void land() {
		System.out.println("mother has a land");
	}
}
 class Son extends dad{
	 void car() {
		 System.out.println("son has a car");
	 }
 }
 class daughter extends dad{
	 void scooty() {
		 System.out.println("daughter has a scooty");
	 }
 }
 public class mother{
 
	public static void main(String[] args) {
		daughter d = new daughter();
		d.scooty();
		d.land();
		

	}
 } 


