package Practice;
import java.util.*;
class Student implements Comparable<Student>{
	String name;
	int age;
	Student(String name,int age){
		this.name=name;
		this.age=age;
	}
	public int compareTo(Student s) {
		return this.age-s.age;
	}
}

public class comparable {

	public static void main(String[] args) {
		List<Student> list=new ArrayList<>();
		Student s1=new Student("Naveen",21);
		Student s2=new Student("vidya",25);
		Student s3=new Student("vaisu",19);
		list.add(s1);
		list.add(s2);
		list.add(s3);

		Collections.sort(list);
		for(Student s:list) {
			System.out.println(s.name+" "+s.age);
		}
		

	}

}
