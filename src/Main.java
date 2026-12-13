public class Main{
    static Student getTopStudent(Student[] arr){
        Student top=null;
        for(int i=0;i<arr.length;i++){
            if(top==null||arr[i].getGpa()>top.getGpa()){
                top=arr[i];
            }
        }
        return top;
    }
    static int countHonors(Student[] arr){
        int count=0;
        for(int i=0;i<arr.length;i++){
            if(arr[i].isHonors()){
                count++;
            }
        }
        return count;
    }
    static int totalCredits(Student[] arr){
        int total=0;
        for(int i=0;i<arr.length;i++){
            total=total+arr[i].getCredits();
        }
        return total;
    }
    public static void main(String[] args){
        Student[] all={ //create Students
                new Student("Aigerim","S001","Computer Science"),
                new Student("Daniyar","S002","Software Engineering"),
                new Student("Madina","S003","Data Science"),
                new Student("Timur","S004","Computer Science"),
                new Student("Aruzhan","S005","Cybersecurity")
        };
        all[0].updateGPA(3.8); all[0].addCredits(60);
        all[1].updateGPA(3.2); all[1].addCredits(45);
        all[2].updateGPA(3.6); all[2].addCredits(72);
        all[3].updateGPA(2.9); all[3].addCredits(30);
        all[4].updateGPA(3.5); all[4].addCredits(54);
        for(int i=0;i<all.length;i++){
            System.out.println(all[i]);
        }
        //create course and add students
        Course course=new Course("Programming","Dr. Smith",5);
        for(int i=0;i<all.length;i++){
            course.addStudent(all[i],i);
        }
        System.out.println(course);
        System.out.println("Highest credit student: "+course.highestCreditStudent());
        System.out.println("Average GPA: "+course.courseAverageGPA());
        System.out.println("Top student: "+getTopStudent(all));
        System.out.println("Honors students: "+countHonors(all));
        System.out.println("Total credits: "+totalCredits(all));
        course.addStudent(all[0],10);
        all[0].updateGPA(5.0);
        all[0].addCredits(-5);
    }
}