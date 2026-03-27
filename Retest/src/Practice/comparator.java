package Practice;

import java.util.*;

class Student{
	String name;
	int age;
	Student(String name,int age){
		this.name=name;
		this.age=age;
	}
}

public class comparator {

	public static void main(String[] args) {
		List<Student> arr=new ArrayList<>();
		arr.add(new Student("Naveen",21));
		arr.add(new Student("vaisu",19));
		arr.add(new Student("vidya",25));
		comparatorclass cc=new comparatorclass();
		Collections.sort(arr,cc);
		for(Student s:arr) {
			System.out.println(s.name+" "+s.age);
		}

	}

}




class comparatorclass implements Comparator<Student>{
	public int compare(Student s1,Student s2) {
		return s1.age-s2.age;
	}
}


