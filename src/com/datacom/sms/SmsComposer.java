package com.datacom.sms;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.DialogInterface;
import android.telephony.gsm.SmsManager;

public class SmsComposer  {

	public boolean isSmsSent = false;

	public boolean sendSMS( String text, String destination )
	{     
		try
		{
			SmsManager m = SmsManager.getDefault();
			//System.out.println("text : "+text);
			//System.out.println("destination : "+destination);
			m.sendTextMessage(destination, null, text, null, null);
			isSmsSent = true;
		}
		catch( Exception e)
		{
			isSmsSent = false;
			e.printStackTrace();
		}
		return isSmsSent;
    }
	
	public void showSendSMSDialogue(String strText,final Activity a,final String phoneNo,final String smsMSg)
	{
    	final String str1 = strText;
		AlertDialog alertDialog = new AlertDialog.Builder( a ).create();
		alertDialog.setTitle("MM-PC");
		//alertDialog.setIcon(R.drawable.icon);
		alertDialog.setMessage("SMS will be sent");			
		alertDialog.setButton("Yes", new DialogInterface.OnClickListener() {
		      public void onClick(DialogInterface dialog, int which) {
		    	  //Toast.makeText( a, "Clicked Yes", Toast.LENGTH_LONG).show();
		    	  boolean smsSentStatus = sendSmsViaSmsComposer(str1,phoneNo);
		    	  if( smsSentStatus )
		    	  {
		    		//  System.out.println("Your sms sent successfully");
		    		  showAlert(smsMSg,a);
		    	  }
		    	  else
		    	  {
		    		//  System.out.println("Your sms not sent");
		    		  showAlert(smsMSg,a);
		    	  }
		      } 
		});
		alertDialog.setButton2("No", new DialogInterface.OnClickListener() {
		      public void onClick(DialogInterface dialog, int which) {
		    	  //Toast.makeText(getBaseContext(), "Clicked No", Toast.LENGTH_LONG).show();
		       //here you can add functions
		    } 
		});
		alertDialog.show();
	}
    
    private boolean sendSmsViaSmsComposer(String txt,String phoneNo)
    {
    	boolean smsSentStatus = false;
    	smsSentStatus = sendSMS( txt, phoneNo );
   	  	return smsSentStatus;
    }
    
    private void showAlert(String message,Activity a)
    {
    	AlertDialog alertDialog = new AlertDialog.Builder( a ).create();
		alertDialog.setTitle("MM-PC");
		//alertDialog.setIcon(R.drawable.icon);
		alertDialog.setMessage(message);			
		alertDialog.setButton("Ok", new DialogInterface.OnClickListener() {
		      public void onClick(DialogInterface dialog, int which) {
		    	  //Toast.makeText( a, "Clicked Yes", Toast.LENGTH_LONG).show();
		    	  dialog.dismiss();
		    	  } 
		});
		alertDialog.show();
    }
}
