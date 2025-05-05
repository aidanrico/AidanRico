package unit9;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;

public class Main {
	
	//9.5 - creating references using inheritance hierarchies
	
	@SuppressWarnings("unused")
	public static void main(String[] args) {
		String from_address = "RPS, 1345 Easton Avenue, Somerset NJ 08873";
		String to_address = "John Smith, PO Box 999, Medford MA 02155";
		
		Object object = new Object();
		
		//Mail mail = new Mail(); - cannot instantiate an object from an abstract class
		
		// RegularMail reg = new RegularMail(); - cannot instantiate an object from an abstract class
		
		Mail m1 = new RegularEnvelope(4.0, from_address, to_address);
		
		Mail m2 = new PriorityBox(3.0, from_address, to_address);
		
		
		Mail m3 = new RegularEnvelope(2.0, from_address,to_address); //RegularEnvelope is a Mail
		//RegularEnvelope r = new Mail();
		
		Mail m4 = new PriorityBox(1.0, from_address, to_address);
		
		//9.6 - Polymorphism
		//Manual
		System.out.println(m1.calculatePostage());
		System.out.println(m2.calculatePostage());
		System.out.println(m3.calculatePostage());
		System.out.println(m4.calculatePostage());
		
		Mail mails[] = {m1,m2,m3,m4};
		// For-each loop (enhanced loop)
		for(Mail mail : mails)
			System.out.println(mail.calculateTotal(true));
		
		ArrayList<Mail> mailList = new ArrayList<Mail>();
		mailList.add(m1);
		mailList.add(m2);
		mailList.add(m3);
		mailList.add(m4);
		System.out.println(mailList);
		
		Collections.sort(mailList);
		Arrays.sort(mails);
		
		// Another way - indexed loop
		for(int i = 0; i<mails.length; i++)
			System.out.println(mails[i].calculateInsurance());
		
		//Important issue - calling non-polymorphic methods
		// Kids can do what parents can do but parents cannot do what kids do - progressive
		System.out.println(((PriorityBox)m4).calculateInsurance(true));
		
		// Object - toString
		System.out.println(m4);
		System.out.println();
		System.out.println(m4.toString());
		
		System.out.println(m1.equals(m3));
		
		Arrays.sort(mails);
		
	}

}
