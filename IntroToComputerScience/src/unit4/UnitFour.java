package unit4;

public class UnitFour 
{
	
	public static void main(String[] args) 
	{
		//Boolean Logic 4.2
		
		//AND is &&
		//OR is ||
		//NOT is !
		
		//Control Structures
		/*
		 * Three main types: Sequential, Selection, Repetition
		 * 
		 *  Sequential - line by line(STEP by STEP)
		 *  
		 *  Selection - if, if..else, switch
		 *  
		 *  Repetition - while, do..while, for
		 * 
		 */
		
		boolean b = false;
		System.out.println(b);
		
		System.out.println(!b);
		
		b = true;
		System.out.println(b);
		System.out.println(!b);
		
		boolean c = false;
		System.out.println(b && c);
		System.out.println(b || c);
		
		b = 10 > 10;
		c = 6 < 5;
	
		System.out.println(b && c);
		System.out.println(b || c);
		
		
		int x = 8, y = 10;
		b = x >= y;
		c = y <= x;
		System.out.println(b == c);
		System.out.println(b != c);
		
		// --
		
		// 4.3
		
		/*
		 * DeMorgan's Laws
		 * 
		 * !(p && q) == !p || !q
		 * !(p || q) = !p && !q
		 * 
		 * Factor Out a NOT
		 * 	1. !A && !B = !(A || B)
		 * 	2. A && !B = !(!A || B)
		 * 	3. !A || B = !(A || B)
		 * 	4. A || !B = !(!A && B)
		 * 
		 * Distribute a NOT
		 * 	1. !(A || B) = !A && !B
		 * 	2. !(!A && !B) = A || B
		 * 	3. !(A || B) = !A && !B
		 * 	4. !(A || !B) = !A && B
		 * 
		 */
		
		b = true;
		c = true;
		System.out.println("Factored ! with AND:" + !(b && c));
		System.out.println("Distributed ! with AND: " + (!b || !c));
		
		System.out.println();
		
		System.out.println("Factored ! with OR: " + !(b || c));
		System.out.println("Distributed ! with OR: " + (!b && !c));
		
		/* Exercises - Write the equivalent expression
		 * !b ** !c = !(b || c)
		 * b && !c = 
		 * b || !c = 
		 * !b || !c = 
		 * !(!b && c) =
		 * !(b || !c) = 
		 * !(!b || !c) = 
		 * 
		 * !(x > y && w > x) =
		 * x <= z || y > m =
		 * 
		 */
		
		/*
		 * x > y
		 * !(x > y) = x <= y
		 * 
		 * x < y
		 * !(x < y) = x >= y
		 * 
		 * !((x > y) ** (w < x)) = (x <= y || w >= x)
		 */

	}
	
}