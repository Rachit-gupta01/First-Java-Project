package student;

public class OnlineStudent extends Student{
	String Platform;
	String internetspeed;
	public OnlineStudent(int RollNo, String Name, String Department, char section, String Platform, String internetspeed) {
		super(RollNo, Name, Department, section);
		this.Platform=Platform;
		this.internetspeed=internetspeed;
		
	}
	public void payFee() {
		super.payFee();
		System.out.println("He can now Attend classes");
	}

}
