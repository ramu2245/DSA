package com.codegnan.sorting;

public class StudentSortBasedOnmarks {
	public static void main(String[] args) {
		
		
	
		Student s1 = new Student("ramu", 90);
		Student s2 = new Student("raju", 70);
		Student s3 = new Student("ramesh", 60);
		Student s4 = new Student("rajesh", 78);
		Student s5 = new Student("rajani", 56);
		
		Student arr[] = {s1, s2,s3,s4,s5};
		
		
		for(int i =0; i<arr.length; i++) {
			for (int j = 0; j< arr.length-1-i; j++) {
				if(arr[j].marks> arr[j+1].marks) {
					Student temp = arr[j];
					arr[j] = arr[j+1];
					arr[j+1]= temp;					
				}
				
			}
		}
		
		for(Student s:arr)
		{
			s.display();
		}
	}
}

