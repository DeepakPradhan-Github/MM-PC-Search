package com.datacom.mmpc;

import com.datacom.sms.SmsComposer;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.view.View.OnClickListener;
import android.widget.Button;
import android.widget.TextView;

public class RegRequest extends Activity{

	String mobileNo = "";
	String regRequest = "";
	
	 public void onCreate(Bundle savedInstanceState) {
	        super.onCreate(savedInstanceState);
	        
	        Intent resultIntent=getIntent();
			Bundle planSlected=resultIntent.getExtras();
			   
			regRequest = planSlected.getString("regRequest");
			mobileNo =planSlected.getString("mobileNo");
			
	        setContentView(R.layout.registrationrequest);
	        
	        TextView txtview = (TextView)findViewById(R.id.reqText2);
			txtview.setText(regRequest);
	        
	        Button sendReqBtn = (Button)findViewById(R.id.sendReqBtn);
	        sendReqBtn.setOnClickListener(new OnClickListener() {
	 		
	 		@Override
	 		public void onClick(View v) 
	 		{
	 			try
	 			{
	 			//	System.out.println("send click");
	 				String msg = "Message sent successfully,"+
	 	            "Your Unlock Code will be sent to"+
	 	            " you shortly via SMS.Please use it to Unlock"+
	 	            " the application using 'Unlock App' option"+
	 	            " from the Main Menu.";
	 	    		
	 	    		SmsComposer smsComposer = new SmsComposer();
	 				smsComposer.showSendSMSDialogue( regRequest, RegRequest.this, mobileNo, msg);
	 			}
	 			catch(Exception e){
	 				e.printStackTrace();
	 			}
	 		}
		 	});
	        
	        
		}
}
