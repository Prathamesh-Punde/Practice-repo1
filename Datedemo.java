public class Datedemo{
	public static void main(String [] args){
		Date d1=new Date();
		d1.display();
		if(d1.isLeap()){
			System.out.println("is leap year");
		}
		else{
			System.out.println("is not a leap year");
		}
	
	}


}