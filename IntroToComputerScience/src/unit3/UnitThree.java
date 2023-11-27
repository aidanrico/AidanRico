package unit3;
@SuppressWarnings("unused")

public class UnitThree {

	public static void main(String[] args) {
		//Variables - 3.1
		
			//Declarations of Variables
				//Two Main Types - Primitives & Objects
				//Primitives are simple data types
				//Objects are complex data types
		
			// Primitives
				int value;							//declaring an integer (size = 4 bytes)
				double cost;						//declaring a double (size = 8 bytes) - decimal value
				boolean isFull; 					//declaring a boolean (size = 1 bit) - true or false
				char character; 					//declaring a char
		
			// Objects
				Integer valueObject; 				//wrapper classes
				Double costObject;
				Boolean isFullObject;
				Character characterObject;
		
				String name;
		
		//---
		
		//Variable Assignment - 3.2
		
			//Primitive Assignment
				value = 10;		// the assignment itself
				cost = 4.38;
				isFull = true;
				character = 'c';
		
			//Object Assignment
				valueObject = 10;					//valueObject = new Integer(10); - these are the same
				valueObject = new Integer(10);		//costObject = new Double(4.38);
				isFullObject = true;				//isFullObject = new Boolean(true);
				characterObject = 'c'; 				//characterObject = new Character('c');
		
				name = "Lake"; //String literal
				name = new String("Lake");
		
		//---
				
		//Type Conversions - 3.3
			
			//Casting - converting from one type to another
				cost = (double)value;				// automatic cast - turns integer into a double cost = 10.0
				
				value = (int)cost; 					//4.38 turns into 4 - truncating (shorten)
				
				String input = "25";
				int inputInt = Integer.parseInt(input);
				double inputDouble = Double.parseDouble(input);
				
				input = String.valueOf(inputInt);
				
				System.out.println(cost);
				System.out.println(value);
				
		//---
				
		//Variable Calculations - 3.4
			
			//Order of Operations
				//Parentheses, Exponent {Multiply, Divide, Modulus}, {Add, Subtract}
				
				//Example 1
					// value = 10 / 3 * 2 % (8 % 4);
					// System.out.println(value);
					
				//Example 2
					// value = ((6-2) / (6/3) % (2%5) / (9/3));
					// System.out.println(value);
				
				//Example 3 - Mixing Types
					int n = 6;
					double result;
				
					result = (n + 2) * n / 2; // 24.0
					System.out.println(result);
					
					result = (n / 2) * (n - 1); // 15.0
					System.out.println(result);
				
					result = (n / 7) * n * (n + 2); // 0.0
					System.out.println(result);
				
				//Example 4
					int a  = 2, b = 3;
					double ratio;
				
					ratio = (double)a / b; // 2.0/3.0 = 0.6666666667
					System.out.println(ratio);
				
					ratio = (double)(b / a);
					System.out.println(ratio);
				
				//Example 5
					a += 4; //a = 6
					b += a; //b = 9
					a *= 3; //a = 18
					b %= a; //b = 9
					a -= b; //a = 9
					
					System.out.println(a + " " + b + 10 + true + new Integer(11)); // concatenating of string wiht numbers
				
				//Example 6
					a = 2;
					b = 4;
					int c = 6;
					a -= b + c; //a = -8
					b *= a + c; //b = -8
					c += a + b; //c = -10
					
					System.out.println(a + "\n" + b + c);
					
				//Pre/Post Incrementing and Decrementing - ONLY 1
				//Example 7
					System.out.println(++a);
					System.out.println(--a);
					System.out.println(b++);
					System.out.println(b--);
					a += b++;
					b -= ++a;
					System.out.println(a + " " + b);
					
		//---
					
		//Strings - 3.5
				//All About Strings
			
				//Strings are immutable (unchangeable)
				//Strings are immutable sequences of characters
				
				//Create a String
				String classDescription = "Geometry is a good class"; //literal
				String classDescription2 = new String("Geometry is a good class");//constructor
				
				
	}

}
