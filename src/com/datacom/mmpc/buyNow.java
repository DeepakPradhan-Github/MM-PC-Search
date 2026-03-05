package com.datacom.mmpc;

import java.text.NumberFormat;
import java.util.Locale;
import com.datacom.mmpc.R;
import android.app.Activity;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.View.OnClickListener;
import android.widget.Button;
import android.widget.Spinner;
//Changed by Pawan to implement sendSms.
import com.datacom.sms.SmsComposer;

public class buyNow extends Activity {
	boolean isDismiss = false;
	String fieldDataPayment;
	String phoneNo = "09230534959";
	String text = "";
	SmsComposer smsComposer = null;
	@Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.buynow);
        
       //Changed by Pawan on 30-12-11 to calculate commission.start
       
        
        Button buyNowBtn = (Button)findViewById(R.id.buyNowBtn);
        buyNowBtn.setOnClickListener(new OnClickListener() {
 		
 		@Override
 		public void onClick(View v) 
 		{
 			try
 			{
 				//System.out.println("buy click");
 				selectSpinner();
 			}
 			catch(Exception e){
 				e.printStackTrace();
 			}
 		}
	 	});
		//Changed by Pawan on 30-12-11 to calculate commission.end
        
	}
	

	@Override
    public boolean onCreateOptionsMenu(Menu menu) {
    	// TODO Auto-generated method stub
    	MenuInflater inflater=getMenuInflater();
    	inflater.inflate(R.menu.buynow, menu);    	
    	return true;    	
    }
    
    public boolean onOptionsItemSelected(MenuItem item){
    	int itemId=item.getItemId();
    	if (itemId==R.id.BackBuynow){
    		//System.out.println("Exit Selected");
    		super.onDestroy();
    		this.finish();
    	}
    	if(itemId==R.id.Buynow){    		
    		Spinner spinnerMode=(Spinner)findViewById(R.id.payModeSelection);
    		fieldDataPayment=spinnerMode.getSelectedItem().toString();
    		
    		Spinner spinnerSoftware=(Spinner)findViewById(R.id.softwareSelection);
    		String fieldDataSoftware=spinnerSoftware.getSelectedItem().toString();
    		
    		if (fieldDataPayment.equals("Master / Visa Credit Card")){
    			
    			float amount = 5236894.53f;
    			NumberFormat usFormat = NumberFormat.getIntegerInstance(Locale.US);
    			//System.out.println("formatted int is: "+usFormat.format(amount));
    			
    			text = "Datacomp |2200101|"+getProduct()+"|100.00";
    			SmsComposer smsComposer = new SmsComposer();
    			smsComposer.showSendSMSDialogue(text,buyNow.this,phoneNo,"SMS sent successfully");
    		}
    		if(fieldDataPayment.equals("Cash")){
    			    			
    			text = "Datacomp |2200101|"+"3008"+"|100.00";
    			SmsComposer smsComposer = new SmsComposer();
    			smsComposer.showSendSMSDialogue(text,buyNow.this,phoneNo,"SMS sent successfully");
    		}    		
    	}
		return true;  
    }
    
    public int getProduct( )
    {
    	Spinner spinnerSoftware=(Spinner)findViewById(R.id.softwareSelection);
		String fieldDataSoftware=spinnerSoftware.getSelectedItem().toString();
		
        if(fieldDataSoftware.equals("Insurance Calc"))
        {
            return 1525;

        }else if(fieldDataSoftware.equals("Premium Calc"))
        {
            return 1509;
        }else if(fieldDataSoftware.equals("Need Analysis"))
        {
            return 1526;
        }
        else if(fieldDataSoftware.equals("IC + NAC"))
        {
            return 1527;
        }
        else if(fieldDataSoftware.equals("PC + IC + NAC"))
        {
            return 1528;
        }
        return 1509;
    }
    
//    public void showSendSMSDialogue(String strText,final Activity a)
//	{
//    	final String str1 = strText;
//		AlertDialog alertDialog = new AlertDialog.Builder( a ).create();
//		alertDialog.setTitle("Buy MM-PC...");
//		alertDialog.setIcon(R.drawable.icon);
//		alertDialog.setMessage("Is it ok to send SMS");			
//		alertDialog.setButton("Yes", new DialogInterface.OnClickListener() {
//		      public void onClick(DialogInterface dialog, int which) {
//		    	  //Toast.makeText( a, "Clicked Yes", Toast.LENGTH_LONG).show();
//		    	  boolean smsSentStatus = sendSmsViaSmsComposer(str1);
//		    	  if( smsSentStatus )
//		    	  {
//		    		  //System.out.println("Your sms sent successfully");
//		    		  showAlert("sms sent successfully!!",a);
//		    	  }
//		    	  else
//		    	  {
//		    		  //System.out.println("Your sms not sent ");
//		    		  showAlert("sms not sent! please try again.",a);
//		    	  }
//		      } 
//		});
//		alertDialog.setButton2("No", new DialogInterface.OnClickListener() {
//		      public void onClick(DialogInterface dialog, int which) {
//		    	  Toast.makeText(getBaseContext(), "Clicked No", Toast.LENGTH_LONG).show();
//		       //here you can add functions
//		    } 
//		});
//		alertDialog.show();
//	}
//    
//    private boolean sendSmsViaSmsComposer(String txt)
//    {
//    	boolean smsSentStatus = false;
//    	
//    	SmsComposer smsComposer = new SmsComposer();
//    	smsSentStatus = smsComposer.sendSMS( txt, phoneNo );
//    	
//   	  	return smsSentStatus;
//    }
//    
//    private void showAlert(String message,Activity a)
//    {
//    	AlertDialog alertDialog = new AlertDialog.Builder( a ).create();
//		alertDialog.setTitle("Buy MM-PC...");
//		alertDialog.setIcon(R.drawable.icon);
//		alertDialog.setMessage(message);			
//		alertDialog.setButton("Ok", new DialogInterface.OnClickListener() {
//		      public void onClick(DialogInterface dialog, int which) {
//		    	  //Toast.makeText( a, "Clicked Yes", Toast.LENGTH_LONG).show();
//		    	  dialog.dismiss();
//		      } 
//		});
//		alertDialog.show();
//    }
    //Changed by Pawan on 30-12-11 to add button instead of menu.start
    private void selectSpinner()
    {
    	Spinner spinnerMode=(Spinner)findViewById(R.id.payModeSelection);
		fieldDataPayment=spinnerMode.getSelectedItem().toString();
		
		Spinner spinnerSoftware=(Spinner)findViewById(R.id.softwareSelection);
		String fieldDataSoftware=spinnerSoftware.getSelectedItem().toString();
		
		if (fieldDataPayment.equals("Master / Visa Credit Card")){
			
			text = "Datacomp |2200101|"+getProduct()+"|100.00";
			SmsComposer smsComposer = new SmsComposer();
			smsComposer.showSendSMSDialogue(text,buyNow.this,phoneNo,"SMS sent successfully");
		}
		if(fieldDataPayment.equals("Cash")){
			    			
			text = "Datacomp |2200101|"+"3008"+"|100.00";
			SmsComposer smsComposer = new SmsComposer();
			smsComposer.showSendSMSDialogue(text,buyNow.this,phoneNo,"SMS sent successfully");
		}
    }
   //Changed by Pawan on 30-12-11 to add button instead of menu.end
}	
