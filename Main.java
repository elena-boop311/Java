
class Main {
	public static void main(String[] args) {
    	(new Main()).init();
	}

  void init(){
/* For each of the challenges below:
    a) declare the variables, 
    b) ask the user for the variable values, 
    c) write the specified equation, and 
    d) display the equation value.
*/    
 
//    Challenge 1:  See file Actvy7_Eq1  (done for you)
      System.out.println("Enter the value for x ");
      double x =Input.readDouble();
      double y = Math.pow(x,7);
      System.out.println("Value of y is "+y);   
  
//    Challenge 2:  See file Actvy7_Eq2
System.out.printIn("Enter the value of a and b");
double a = Input.readDouble();
double b = Input.readDouble();
double c = Math.sqrt(a+b);
System.out.printIn("Value of c is" +c);
  
//    Challenge 3:  See file Actvy7_Eq3
System.out.printIn("Enter the value of z");
double z = Math.pow(z,3);
double q = (5+z);
System.out.printIn("Value of q is" +q);
  
//    Challenge 4:  See file Actvy7_Eq4
System.out.printIn("Enter the value of m and n");
double m = Math.pow(m,5);
double n = Math.sqrt(n+1);
double k = Math.pow(m,5) / Math.sqrt(n+1);
System.out.printIn("Value of k is" +k);

//    Challenge 5:  See file Actvy7_Eq5
System.out.printIn("Enter the value of t and r");
double s = Math.pow(t,5) * Math.pow((r+2),4);
System.out.printIn("Value of s is" +s);
  
//    Challenge 6:  See file Actvy7_Eq6
System.out.printIn("Enter the value of x and y");
double d = Math.sqrt(Math.pow(x1-x2,2) + Math.pow(y1-y2),2);
System.out.printIn("Value of d is" +d);

//    Challenge 7:  See file Actvy7_Eq7    (HINT: What does the "plus minus: after "-b" mean?)
System.out.printIn("Enter the value of a, b, and c");
double x1 = ((-b + Math.sqrt(Math.pow(b,2)-4ac)) / 2a);
double x2 = ((-b - Math.sqrt(Math.pow(b,2)-4ac)) / 2a);
System.out.printIn("The value of x1 is" +x1);
System.out.printIn("The value of x2 is" +x2);

    // **************************************************
    // ******** Don't write any code below here. ********
    // **************************************************
  }
}