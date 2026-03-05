package com.datacom.mmpc;

import com.datacom.mmpc.R;
import com.datacom.sms.SmsComposer;
import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.View.OnClickListener;
import android.widget.Button;
import android.widget.Spinner;

public class updateSubscription extends Activity {
	//String fieldDataPayment;
	String phoneNo = "09230534959";
	String text = "";
	@Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.update_subscription);
        
        
      //Changed by Pawan on 30-12-11 to calculate commission.start
        Button updSubOKBtn = (Button)findViewById(R.id.updSubOKBtn);
        updSubOKBtn.setOnClickListener(new OnClickListener() {
 		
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
    	inflater.inflate(R.menu.update, menu);    	
    	return true;    	
    }
    
    public boolean onOptionsItemSelected(MenuItem item){
    	int itemId=item.getItemId();
    	if (itemId==R.id.BackUpdate){
    		//System.out.println("Exit Selected");
    		super.onDestroy();
    		this.finish();
    	}
    	if(itemId==R.id.OkUpdate){
    		//System.out.println("Ok clicked in update sub. ");

    		Spinner spinnerMode=(Spinner)findViewById(R.id.payModeSelection);
    		String fieldDataPayment=spinnerMode.getSelectedItem().toString();
    		
    		if (fieldDataPayment.equals("Master / Visa Credit Card") || fieldDataPayment.equals("Cash")){
    			//Toast.makeText(updateSubscription.this, "Clicked "+fieldDataPayment , Toast.LENGTH_LONG).show();
    			
    			text = "Datacomp |2200101|"+"3008"+"|100.00";
    			SmsComposer smsComposer = new SmsComposer();
    			smsComposer.showSendSMSDialogue(text, updateSubscription.this, phoneNo,"SMS sent successfully");
    		}
//    		if(fieldDataPayment.equals("Cash")){
//    			Toast.makeText(updateSubscription.this, "Clicked "+fieldDataPayment , Toast.LENGTH_LONG).show();
//
//    			text = "Datacomp |2200101|"+"3008"+"|100.00";
//    			SmsComposer smsComposer = new SmsComposer();
//    			smsComposer.showSendSMSDialogue(text, updateSubscription.this, phoneNo,"SMS sent successfully");
//    		}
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
    
    /*private void showSendSMSDialogue()
	{
		AlertDialog alertDialog = new AlertDialog.Builder( updateSubscription.this ).create();
		alertDialog.setTitle("Buy MM-PC...");
		alertDialog.setIcon(R.drawable.icon);
		alertDialog.setMessage("Is it ok to send SMS");			
		alertDialog.setButton("Yes", new DialogInterface.OnClickListener() {
		      public void onClick(DialogInterface dialog, int which) {
		    	  Toast.makeText( updateSubscription.this, "Clicked Yes", Toast.LENGTH_LONG).show();
		    	  boolean smsSentStatus = sendSmsViaSmsComposer();
		    	  if( smsSentStatus )
		    	  {
		    		  //System.out.println("Your sms sent successfully");
		    		  showAlert("sms sent successfully!!");
		    	  }
		    	  else
		    	  {
		    		  //System.out.println("Your sms not sent ");
		    		  showAlert("sms not sent! please try again.");
		    	  }
		      } 
		});
		alertDialog.setButton2("No", new DialogInterface.OnClickListener() {
		      public void onClick(DialogInterface dialog, int which) {
		    	  Toast.makeText(getBaseContext(), "Clicked No", Toast.LENGTH_LONG).show();
		       //here you can add functions
		    } 
		});
		alertDialog.show();
		
	}
    
    private boolean sendSmsViaSmsComposer()
    {
    	boolean smsSentStatus = false;
    	
    	SmsComposer smsComposer = new SmsComposer();
    	smsSentStatus = smsComposer.sendSMS( text, phoneNo );
    	
   	  	return smsSentStatus;
    }
    
    private void showAlert(String message)
    {
    	AlertDialog alertDialog = new AlertDialog.Builder( updateSubscription.this ).create();
		alertDialog.setTitle("Buy MM-PC...");
		alertDialog.setIcon(R.drawable.icon);
		alertDialog.setMessage(message);			
		alertDialog.setButton("Ok", new DialogInterface.OnClickListener() {
		      public void onClick(DialogInterface dialog, int which) {
		    	  Toast.makeText( updateSubscription.this, "Clicked Yes", Toast.LENGTH_LONG).show();
		    	  dialog.dismiss();
		      } 
		});
		alertDialog.show();
    }*/
    
  //Changed by Pawan on 30-12-11 .start
    private void selectSpinner()
    {
    	//System.out.println("Ok clicked in update sub. ");

		Spinner spinnerMode=(Spinner)findViewById(R.id.payModeSelection);
		String fieldDataPayment=spinnerMode.getSelectedItem().toString();
		
		if (fieldDataPayment.equals("Master / Visa Credit Card") || fieldDataPayment.equals("Cash")){
			//Toast.makeText(updateSubscription.this, "Clicked "+fieldDataPayment , Toast.LENGTH_LONG).show();
			
			text = "Datacomp |2200101|"+"3008"+"|100.00";
			SmsComposer smsComposer = new SmsComposer();
			smsComposer.showSendSMSDialogue(text, updateSubscription.this, phoneNo,"SMS sent successfully");
		}
    }
    //Changed by Pawan on 30-12-11 .end
}	