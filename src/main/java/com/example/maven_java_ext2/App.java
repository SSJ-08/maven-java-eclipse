package com.example.maven_java_practice;

/**
 * Hello world!
 */
import java.util.*;
public class App {
    public static void main(String[] args) {
       Scanner sc = new Scanner(System.in);
       double a,b,result=0;
       char op;
       System.out.println("Enter first number: ");
       a = sc.nextDouble();
       System.out.println("Enter second number: ");
       b = sc.nextDouble();
       System.out.println("Enter operation: ");
       op = sc.next().charAt(0);
       switch(op) {
       case '+':
    	   result = a+b;
    	   break;
       
       case '-':
    	   result=a-b;
    	   break;
       case '*':
    	   result = a*b;
    	   break;
       case '/':
    	  result =(b!=0)?a/b:Double.NaN;
    	  break;
       
      }
       System.out.println(result);
       sc.close();
   }
}
