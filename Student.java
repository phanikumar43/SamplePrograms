//Write a program to find the total students marks and average marks of all the students

/*class Student
{
	public static void main(String args[])
	 {
	   int[] marks={87,89,85,81,65};
	   int total=0;
	   int avg=0;
	   for(int i=0;i<5;i++)
		{
		  total+=marks[i];
		  System.out.println("Total Marks:" +total);
		}
	   avg=total/marks.length;
	   System.out.println("Average Marks: " +avg);
	}
}*/

class Student
{
	public static void main(String args[])
	 {
		int[] marks={56,87,12,65,98};
		int total=0;
		int avg=0;
		//for-each loop
		for(int i:marks)
			{
			  total=total+i;
			  System.out.println("Total Marks: "+total);
			}
		avg=total/marks.length;
		System.out.println("Average Marks: "+avg);
	 }
}

	    