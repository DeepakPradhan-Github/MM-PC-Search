package com.datacom.mmpc;

import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.View.OnClickListener;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TableRow;
import android.widget.TextView;
import android.widget.Toast;


public class resultPage189 extends Activity{
	View backView,newView;
	boolean ridersGray,premsGray,returnsGray;
	private int planNumber;
	@Override
	protected void onCreate(Bundle savedInstanceState) {
		super.onCreate(savedInstanceState);
		setContentView(R.layout.resultpage189);
		resultProcess();
	}
	private void resultProcess() {
		Intent resultIntent=getIntent();
		Bundle planSlected=resultIntent.getExtras();
			planNumber=planSlected.getInt("PlanNumber");		
			
			String Age= planSlected.getString("Age");			
			String Name=planSlected.getString("Name");			
			String SA=planSlected.getString("SA");
			String PensionOption=planSlected.getString("Pension Option");
			String yprem=planSlected.getString("yprem");
			String hprem=planSlected.getString("hprem");
			String qprem=planSlected.getString("qprem");
			String mprem=planSlected.getString("mprem");			
			String mMode=planSlected.getString("mMode");			
		//	String mReturns=planSlected.getString("mReturns");
		//	String resultSet=planSlected.getString("resultSet");
			String rs=planSlected.getString("rs");   		
			
//			setContentView(R.layout.resultpage189);

			//setTextFieldData(R.id.Name, Name); 
			
			setTextFieldData(R.id.plan189age, Age);				
			setTextFieldData(R.id.plan189PremiumBudgetTextField, SA);
			setTextFieldData(R.id.plan189AnnuityOptionTextField, PensionOption);
			setTextFieldData(R.id.plan189yprem, yprem);			
			setTextFieldData(R.id.plan189hprem, hprem);
			setTextFieldData(R.id.plan189qprem, qprem);
			setTextFieldData(R.id.plan189mprem, mprem);	
			
			/*if(DAB.equals("0"))
			{
				removeField(R.id.dabTableTow);				
			}else
			{
				//System.out.println("**********************");
				//System.out.println("DAB set to Gray");
				ridersGray=true; // Set when 
				//findViewById(R.id.dabTableTow).setBackgroundColor(R.color.gray);
				TableRow t = (TableRow) findViewById(R.id.dabTableTow);
				//t.setBackgroundColor(0x);
			    t.setBackgroundResource(R.color.gray); 
			}
			if(termRiders.equals("0"))
			{
				removeField(R.id.termRiderTableTow);
			}else
			{
				setBackgroundTableRow(ridersGray,R.id.termRiderTableTow);
				if(ridersGray==true)
				{
					//System.out.println("**********************");
					//System.out.println("Term Rider set to Blue");
					ridersGray=false;
					//findViewById(R.id.termRiderTableTow).setBackgroundColor(R.color.blue);
					TableRow t = (TableRow) findViewById(R.id.termRiderTableTow);
				//	t.setBackgroundColor(0xDEDEDE);
					 t.setBackgroundResource(R.color.skyBlue); 

				}else
				{
					//System.out.println("**********************");
					//System.out.println("Term Rider set to Gray");
					ridersGray=true;
					//findViewById(R.id.termRiderTableTow).setBackgroundColor(R.color.gray);
					TableRow t = (TableRow) findViewById(R.id.termRiderTableTow);
				    t.setBackgroundResource(R.color.gray); 
				}
			}
			if(cirSa.equals("0"))
			{
				removeField(R.id.cirTableTow);
			}else
			{
				setBackgroundTableRow(ridersGray,R.id.cirTableTow);
				if(ridersGray==true)
				{
					//System.out.println("**********************");
					//System.out.println("CIR set to Blue");
					ridersGray=false;
					TableRow t = (TableRow) findViewById(R.id.cirTableTow);
					t.setBackgroundResource(R.color.skyBlue); 
				}else
				{
					//System.out.println("**********************");
					//System.out.println("CIR set to Gray");
					ridersGray=true;
					TableRow t = (TableRow) findViewById(R.id.cirTableTow);
					t.setBackgroundResource(R.color.gray); 
				}
			}
			if(pwb.equalsIgnoreCase("No"))
			{
				removeField(R.id.pwbTableTow);
			}else
			{
				setBackgroundTableRow(ridersGray,R.id.pwbTableTow);
				if(ridersGray==true)
				{
					//System.out.println("**********************");
					//System.out.println("PWB set to Blue");
					ridersGray=false;
					TableRow t = (TableRow) findViewById(R.id.pwbTableTow);
					t.setBackgroundResource(R.color.skyBlue); 
				}else
				{
					//System.out.println("**********************");
					//System.out.println("PWB set to Gray");
					ridersGray=true;
					TableRow t = (TableRow) findViewById(R.id.pwbTableTow);
					t.setBackgroundResource(R.color.gray); 
				}
			}
			
			if(DAB.equals("0") && termRiders.equals("0") && cirSa.equals("0") && pwb.equalsIgnoreCase("No"))
			{
				//System.out.println(">>>>>>>>>>>>>Removing the table layout<<<<<<<<<<<");	
				removeField(R.id.ridersTableTow);			
			}*/
			
			if(yprem.equals("0") || yprem.equals("1200"))
			{
				removeField(R.id.plan189ylyTableTow);
			}
			if(hprem.equals("0") || hprem.equals("600"))
			{
				removeField(R.id.plan189hlyTableTow);
			}
			if(qprem.equals("0") || qprem.equals("300"))
			{
				removeField(R.id.plan189qlyTableTow);
			}
			if(mprem.equals("0") || mprem.equals("75"))
			{
				removeField(R.id.plan189mlyTableTow);
			}			
			
			if(mMode.equals("All")){
				TableRow tYearly =(TableRow)findViewById(R.id.plan189ylyTableTow);
				tYearly.setBackgroundResource(R.color.gray);
				
				TableRow tHYearly =(TableRow)findViewById(R.id.plan189hlyTableTow);
				tHYearly.setBackgroundResource(R.color.skyBlue);
				
				TableRow tQuarterly =(TableRow)findViewById(R.id.plan189qlyTableTow);
				tQuarterly.setBackgroundResource(R.color.gray);
				
				TableRow tMonthly =(TableRow)findViewById(R.id.plan189mlyTableTow);
				tMonthly.setBackgroundResource(R.color.skyBlue);
				
				
                
	           		}else if(mMode.equals("Yearly")){
	           			removeField(R.id.plan189hprem);	 
	           			removeField(R.id.plan189hpremText);
	           			removeField(R.id.plan189hpremLine);
	           			removeField(R.id.plan189qprem);
	           			removeField(R.id.plan189qpremText);
	           			removeField(R.id.plan189qpremLine);
	           			removeField(R.id.plan189mprem);   	
	           			removeField(R.id.plan189mpremText);
	           			removeField(R.id.plan189mpremLine);
	           			
	           			TableRow tYearly =(TableRow)findViewById(R.id.plan189ylyTableTow);
	    				tYearly.setBackgroundResource(R.color.gray);
	           			
	                              
	           }else if(mMode.equals("Half-Yearly")){
	        	   removeField(R.id.plan189yprem);	 
          			removeField(R.id.plan189ypremText);
          			removeField(R.id.plan189ypremLine);
          			removeField(R.id.plan189qprem);
          			removeField(R.id.plan189qpremText);
          			removeField(R.id.plan189qpremLine);
          			removeField(R.id.plan189mprem);   	
          			removeField(R.id.plan189mpremText);
          			removeField(R.id.plan189mpremLine);         			
          			
          			TableRow tHYearly =(TableRow)findViewById(R.id.plan189hlyTableTow);
    				tHYearly.setBackgroundResource(R.color.gray);
	               
	           }else if(mMode.equals("Quarterly")){
	        	   removeField(R.id.plan189yprem);	 
         			removeField(R.id.plan189ypremText);
         			removeField(R.id.plan189ypremLine);
         			removeField(R.id.plan189hprem);
         			removeField(R.id.plan189hpremText);
         			removeField(R.id.plan189hpremLine);
         			removeField(R.id.plan189mprem);   	
         			removeField(R.id.plan189mpremText);
         			removeField(R.id.plan189mpremLine);    
         			
         			TableRow tHYearly =(TableRow)findViewById(R.id.plan189qlyTableTow);
    				tHYearly.setBackgroundResource(R.color.gray);
         			
	               
	           }else if(mMode.equals("Monthly")){
	        	   removeField(R.id.plan189yprem);	 
        			removeField(R.id.plan189ypremText);
        			removeField(R.id.plan189ypremLine);
        			removeField(R.id.plan189hprem);
        			removeField(R.id.plan189hpremText);
        			removeField(R.id.plan189hpremLine);
        			removeField(R.id.plan189qprem);   	
        			removeField(R.id.plan189qpremText);
        			removeField(R.id.plan189qpremLine);     	        		

        			TableRow tMonthly =(TableRow)findViewById(R.id.plan189mlyTableTow);
        			tMonthly.setBackgroundResource(R.color.gray);   
	           }
			
			/*TableRow t = (TableRow) findViewById(R.id.plan189ylyTableTow);
		    t.setBackgroundResource(R.color.gray); 
		    t.setOrientation(1);
		    final TextView[] tv = new TextView[2];
		    int n;
		    n=tv.length;
		    for (int i = 0; i < n; i++) {
		        // create a new textview
		        final TextView rowTextView = new TextView(this);

		        // set some properties of rowTextView or something
		        rowTextView.setText("This is row #" + i);
		        rowTextView.setGravity(2);

		        // add the textview to the linearlayout
		        t.addView(rowTextView);		        
		    }*/
		    /*t.addView(tv[0]);
		    tv[1].setText("testing 1");
		    t.addView(tv[1]);
		    tv[2].setText("testing 2");
		    t.addView(tv[2]);*/
		    
			
//			setTextFieldData(R.id.resultSetText, plan90.resultSet);
		/*	setTextFieldData(R.id.resultSetText, resultSet);
			if(mReturns.equals("No")){
				removeField(R.id.resultSetText);
			}*/ 			
			//System.out.println("Printing rs of "+rs);
			final String MessageContent=rs;  
			
			
//			final String MessageContent="plan90.rs"; 
		//	Log.i("Printing of Result ", MessageContent);
			Button smsButton =(Button)findViewById(R.id.SmsComposer);
			smsButton.setOnClickListener(new View.OnClickListener(){        	
	        	
			public void onClick(View v) {
			//	Log.i("Printing of Result inside onClick", "MessageContent");
				//System.out.println("Printing rs of on click "+ "MessageContent");
				try{ 
					Intent sendIntent = new Intent(Intent.ACTION_VIEW);
					sendIntent.putExtra("sms_body",MessageContent);
					sendIntent.setType("vnd.android-dir/mms-sms");
					startActivity(sendIntent);
				}catch (Exception e){
					Toast.makeText(getBaseContext(), "SMS Composer not found in device", Toast.LENGTH_LONG).show();
				}
			}    	    	
	    });
	        Button callButton= (Button)findViewById(R.id.callButton);
	        callButton.setOnClickListener(new OnClickListener() {
	 		
	 		public void onClick(View v) {
	 			try{
	 				Intent dial = new Intent();
	 				dial.setAction("android.intent.action.DIAL");
	 				String dial_number = "";
	 				dial.setData(Uri.parse("tel:"+dial_number));
	 				startActivity(dial);
	 			}catch(Exception e){
	 				Toast.makeText(getBaseContext(), "Call Facility not found in device", Toast.LENGTH_LONG).show();
	 			}
	 		}
	 	});
//	        Button calCommButton = (Button)findViewById(R.id.calCommButton);
//	        calCommButton.setOnClickListener(new OnClickListener() {
//	 		
//	 		@Override
//	 		public void onClick(View v) {
//	 			try{
//	 				//System.out.println("calculating commission");
//	 				//commissionPage commpg = new commissionPage();
//	 				//displayCommission(commpg.commissionDetails(validatePlans.userDetails));
//	 				//Intent commPageIntent=new Intent(resultPage.this, commissionPage.class);
//			        //startActivity(commPageIntent);
//			        
//			        Bundle bundle = new Bundle();
//		    		bundle.putInt("planNumber", planNumber);
//		    		
//		    		Intent commPageIntent=new Intent(resultPage189.this, commissionPage.class);
//		    		commPageIntent.putExtras(bundle); 
//		    		startActivity(commPageIntent);
//			        
//			        //setContentView(R.id.commissionform);
//			        
//	 			}catch(Exception e){
//	 				e.printStackTrace();
//	 			}
//	 		}
//	 	}); 
	}			
			
		
		/*private void setBackgroundTableRow(boolean flaggray,
			int tabletow) 
		{
			if(flaggray==true)
			{
				//System.out.println("**********************");
				//System.out.println("Term Rider set to Blue");
				ridersGray=false;
				//findViewById(R.id.termRiderTableTow).setBackgroundColor(R.color.blue);
				TableRow t = (TableRow) findViewById(tabletow);
			//	t.setBackgroundColor(0xDEDEDE);
				 t.setBackgroundResource(R.color.skyBlue); 

			}else
			{
				//System.out.println("**********************");
				//System.out.println("Term Rider set to Gray");
				ridersGray=true;
				//findViewById(R.id.termRiderTableTow).setBackgroundColor(R.color.gray);
				TableRow t = (TableRow) findViewById(tabletow);
			    t.setBackgroundResource(R.color.gray); 
			}
		
	}*/
		private void removeField(int id){
		View v=findViewById(id);
		if(v!=null){
			v.setVisibility(View.GONE);
		}
	}
	
	public void setTextFieldData(int editTextId,String value){
		try {
			TextView textField=(TextView)findViewById(editTextId);
			if(value!=null && !value.equals("")){
				textField.setText(value);
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	@Override
	public void onBackPressed() {
		if(findViewById(R.id.resultFormL1)!=null){
			setContentView(backView);
			backView.setVisibility(View.VISIBLE);
		}else{
			super.onBackPressed();
		}
	}
	
	public void setEditFieldData(int editTextId,String value){
		try {
			EditText editField=(EditText)findViewById(editTextId);
			if(value!=null && !value.equals("")){
				editField.setText(value);
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	
	public boolean onCreateOptionsMenu(Menu menu) {
    	// TODO Auto-generated method stub
    	MenuInflater inflater=getMenuInflater();
    	inflater.inflate(R.menu.menuitemplanform, menu);    	
    	return true;    	
    }
	
	@Override
	public boolean onPrepareOptionsMenu(Menu menu) {
		menu.clear();
		MenuInflater inflater=getMenuInflater();
        inflater.inflate(R.menu.menuitemplanform, menu);
		if(findViewById(R.id.resultPage189)!=null)
		{
			menu.removeItem(R.id.Calculate);
			menu.removeItem(R.id.Back);
		}
		return true;
	}
    
    public boolean onOptionsItemSelected(MenuItem item){
    	int itemId=item.getItemId();
    	if (itemId==R.id.CalcCommission)
    	{
    		try
    		{		        
		        Bundle bundle = new Bundle();
		        bundle.putInt("planNumber", planNumber);
	    		Intent commPageIntent=new Intent(resultPage189.this, commissionPage.class);
	    		commPageIntent.putExtras(bundle); 
	    		startActivity(commPageIntent);		        
		        //setContentView(R.id.commissionform);		        
 			}
    		catch(Exception e)
    		{
 				e.printStackTrace();
 			}
    	}    	
		return false;    	
    }
}

