package student;

public class regularStudent extends Student {
int attend_per;
String class_room;

public regularStudent(int rollno,String name,String Department,char section,int attend_per,String class_room)
{
	super(rollno,name,Department,section);
	this.attend_per=attend_per;
	this.class_room=class_room;
}
public void submit() {
	System.out.println("The Student has submitted the assignment in hard copy");
}
public void payfee() {
	System.out.println("The Student with in classroom "+class_room+" has submitted his tuition fee");
}
public void displayInfo(){
    System.out.println("The name of the student is "+Name+ " The college name is "+collegeName);
    System.out.println("The department is "+Department+" and section is "+Section);
    System.out.println("The roll no is "+RollNo+" and Attend percentage is "+attend_per+" and class room is "+class_room+"");
    
}
}