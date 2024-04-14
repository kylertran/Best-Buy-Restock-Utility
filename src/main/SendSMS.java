package main;

import com.twilio.Twilio;
import com.twilio.rest.api.v2010.account.Message;
import com.twilio.type.PhoneNumber;

public class SendSMS
{
	public static final String ACCOUNT_SID = "REDACTED";
	public static final String AUTH_TOKEN = "REDACTED";
	
	public static void Main(String[] args)
	
	{
		sendSMS("", "Test");
	}
	
	public static void sendSMS(String url, String name)
	{
		Twilio.init(ACCOUNT_SID, AUTH_TOKEN);
		
		Message message = Message.creator(
				new PhoneNumber("+10000000000"),
				new PhoneNumber("+10000000000"),
				name + " (IN STOCK) " + url
		).create();
		
		/*Message message2 = Message.creator(
				new PhoneNumber("+10000000000"),
				new PhoneNumber("+10000000000"),
				name + " (IN STOCK) " + url
		).create();*/
		
		System.out.println(message.getSid());
	}
}
