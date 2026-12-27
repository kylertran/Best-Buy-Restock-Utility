package main;

import com.twilio.Twilio;
import com.twilio.rest.api.v2010.account.Message;
import com.twilio.type.PhoneNumber;

public class SendSMS
{
	public static final String ACCOUNT_SID = System.getenv("TWILIO_ACCOUNT_SID");
	public static final String AUTH_TOKEN = System.getenv("TWILIO_AUTH_TOKEN");
	
	public static void Main(String[] args)
	
	{
		sendSMS("", "Test");
	}
	
	public static void sendSMS(String url, String name)
	{
		Twilio.init(ACCOUNT_SID, AUTH_TOKEN);
		
		Message message = Message.creator(
				new PhoneNumber(System.getenv("SMS_TO")),
				new PhoneNumber(System.getenv("SMS_FROM")),
				name + " (IN STOCK) " + url
		).create();
		
		/*Message message2 = Message.creator(
				new PhoneNumber(System.getenv("SMS_TO")),
				new PhoneNumber(System.getenv("SMS_FROM")),
				name + " (IN STOCK) " + url
		).create();*/
		
		System.out.println(message.getSid());
	}
}
