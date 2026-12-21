/**
 * Don't change the class name or method name.
 * Write only the logic inside the class and methods.
 * No need to write the main method, as your code will be tested internally.
 */
class ExamResult {

    /**
     * Create variables named studentId,
     * name, subject, marks, and result.
     */
  public  String studentId;
   public  String name;
   public   String subject;
   public  int marks;
     public String result;

    /**
     * Hint:
     * Create a parameterized constructor to initialize all variables.
     */
     public  ExamResult(String studentId,
     String name,String subject,int  marks, String result){
       this.studentId=  studentId;
     this.name=name;this.subject= subject;this.marks= marks;
     this.result=result;
     }

    /**
     * Hint:
     * Create a method to print the result card details.
     */
    public void printResultCard(){
         System.out.println("Student ID: "+studentId);
         System.out.println("Name: "+name);
         System.out.println("Subject: "+subject);
         System.out.println("Marks: "+marks);
         System.out.println("Result: "+result);
        
     }
}


class StudentGradeProcessor extends ExamResult {

    /**
     * Hint:
     * Create a parameterized constructor and call the superclass constructor.
     */
  public StudentGradeProcessor(String studentId,
     String name,String subject,int  marks, String result){
      super(studentId,name, subject, marks,result);
  }
  @Override
  public void printResultCard(){
      super.printResultCard();
      if(marks>=90){
          System.out.println("Grade: A");
          
      }else if(marks>=80){
          System.out.println("Grade: B");
      }else if(marks>=70){
          System.out.println("Grade: C");
      }else if(marks>=60){
          System.out.println("Grade: D");
      }else if(marks<60){
          System.out.println("Grade: F");
      }
  }

    /**
     * Hint:
     * Override the method and print the result with proper formatting.
     */
}
