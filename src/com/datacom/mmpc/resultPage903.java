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
import android.widget.Spinner;
import android.widget.TableRow;
import android.widget.TextView;
import android.widget.Toast;


public class resultPage903 extends Activity{
	View backView,newView;
	private int planNumber;
	
	@Override
	protected void onCreate(Bundle savedInstanceState) {
		super.onCreate(savedInstanceState);
		setContentView(R.layout.resultpage903);
		resultProcess();
	}
	 public void resultProcess() {		
		
		Intent resultIntent=getIntent();
		Bundle planSlected=resultIntent.getExtras();
		planNumber=planSlected.getInt("PlanNumber");	
			
			String PIName=planSlected.getString("PI NAME");
			String MemberName1=planSlected.getString("Member Name1");		
			String MemberName2=planSlected.getString("Member Name2");
			String MemberName3=planSlected.getString("Member Name3");
			String MemberName4=planSlected.getString("Member Name4");
			String MemberName5=planSlected.getString("Member Name5");
			String MemberName6=planSlected.getString("Member Name6");
			String MemberName7=planSlected.getString("Member Name7");
			String MemberName8=planSlected.getString("Member Name8");
			String MemberName9=planSlected.getString("Member Name9");
			String MemberName10=planSlected.getString("Member Name10");
			
			String HCBbSelf= planSlected.getString("HCB SELF");			
			String MemberHCB1=planSlected.getString("HCB Member1");
			String MemberHCB2=planSlected.getString("HCB Member2");
			String MemberHCB3=planSlected.getString("HCB Member3");
			String MemberHCB4=planSlected.getString("HCB Member4");
			String MemberHCB5=planSlected.getString("HCB Member5");
			String MemberHCB6=planSlected.getString("HCB Member6");
			String MemberHCB7=planSlected.getString("HCB Member7");
			String MemberHCB8=planSlected.getString("HCB Member8");
			String MemberHCB9=planSlected.getString("HCB Member9");
			String MemberHCB10=planSlected.getString("HCB Member10");
			
			String SpouseName=planSlected.getString("SPOUSE NAME");
			String LifeCoverSelf=planSlected.getString("LIFECOVER SELF");
			String LifeCoverSpouse=planSlected.getString("LIFECOVER SPOUSE");
			
			
			String AACSelf=planSlected.getString("AAC SELF");
			String AACSpouse=planSlected.getString("AAC SPOUSE");
			
			String Mode=planSlected.getString("MODE");
			String PremAmt=String.valueOf(validatePlan903.AnnualPrem);
//			String PremAmt=planSlected.getString((String)"PREMAMT");
			
			String rs=planSlected.getString("rs");
			
			setTextFieldData(R.id.plan903PIName, PIName);
			setTextFieldData(R.id.plan903PI, HCBbSelf);
			setTextFieldData(R.id.plan903membersname1, MemberName1);
			setTextFieldData(R.id.plan903HcbAmt1, MemberHCB1);
			setTextFieldData(R.id.plan903membersname2, MemberName2);
			setTextFieldData(R.id.plan903HcbAmt2, MemberHCB2);
			setTextFieldData(R.id.plan903membersname3, MemberName3);
			setTextFieldData(R.id.plan903HcbAmt3, MemberHCB3);
			setTextFieldData(R.id.plan903membersname4, MemberName4);
			setTextFieldData(R.id.plan903HcbAmt4, MemberHCB4);
			setTextFieldData(R.id.plan903membersname5, MemberName5);
			setTextFieldData(R.id.plan903HcbAmt5, MemberHCB5);
			setTextFieldData(R.id.plan903membersname6, MemberName6);
			setTextFieldData(R.id.plan903HcbAmt6, MemberHCB6);
			setTextFieldData(R.id.plan903membersname7, MemberName7);
			setTextFieldData(R.id.plan903HcbAmt7, MemberHCB7);
			setTextFieldData(R.id.plan903membersname8, MemberName8);
			setTextFieldData(R.id.plan903HcbAmt8, MemberHCB8);
			setTextFieldData(R.id.plan903membersname9, MemberName9);
			setTextFieldData(R.id.plan903HcbAmt9, MemberHCB9);
			setTextFieldData(R.id.plan903membersname10, MemberName10);
			setTextFieldData(R.id.plan903HcbAmt10, MemberHCB10);			
			
			setTextFieldData(R.id.plan903SelfLifeCover, LifeCoverSelf);
			setTextFieldData(R.id.plan903SpouseLiFeCoverText, SpouseName);
			setTextFieldData(R.id.plan903SpouseLiFeCover, LifeCoverSpouse);
			
			setTextFieldData(R.id.plan903SelfAmt, AACSelf);
			setTextFieldData(R.id.plan903SpouseAmtText, SpouseName);
			setTextFieldData(R.id.plan903SpouseAmt, AACSpouse);
			
			setTextFieldData(R.id.plan903Mode, Mode);
			setTextFieldData(R.id.plan903PremAmt, PremAmt);			
			
			TableRow spouseLifeCoverTabRow=(TableRow)findViewById(R.id.plan903SpouseLifeCoverTow);
			if(LifeCoverSelf.equals(""))
			{				
				removeField(R.id.plan903SelfLifeCoverTow);			
				spouseLifeCoverTabRow.setBackgroundResource(R.color.gray);
			}
			if(LifeCoverSpouse.equals("0")){
				removeField(R.id.plan903SpouseLifeCoverTow);
			}
			
			if(LifeCoverSelf.equals("") && LifeCoverSpouse.equals("0")){
				removeField(R.id.plan903LifeCoverTable1);
				removeField(R.id.plan903LifeCoverTable2);
			}
			
			TableRow spouseAACTabRow=(TableRow)findViewById(R.id.plan903SpouseAmtTow);
			if(AACSelf.equals(""))
			{
				removeField(R.id.plan903SelfAmtTow);
				spouseAACTabRow.setBackgroundResource(R.color.gray);
			}
			if (AACSpouse.equals("0")){
				removeField(R.id.plan903SpouseAmtTow);
			}
			
			if (AACSelf.equals("")&& AACSpouse.equals("0")){
				removeField(R.id.plan903AACTable1);
				removeField(R.id.plan903AACTable2);
			}
			
			if(MemberName1.equals("0")){
				removeField(R.id.plan903Hcbtable1);	
			}
			if(MemberName2.equals("0")){
				removeField(R.id.plan903Hcbtable2);	
			}
			if(MemberName3.equals("0")){
				removeField(R.id.plan903Hcbtable3);	
			}			
			if(MemberName4.equals("0")){
				removeField(R.id.plan903Hcbtable4);	
			}
			if(MemberName5.equals("0")){
				removeField(R.id.plan903Hcbtable5);	
			}
			if(MemberName6.equals("0")){
				removeField(R.id.plan903Hcbtable6);	
			}
			if(MemberName7.equals("0")){
				removeField(R.id.plan903Hcbtable7);	
			}
			if(MemberName8.equals("0")){
				removeField(R.id.plan903Hcbtable8);	
			}
			if(MemberName9.equals("0")){
				removeField(R.id.plan903Hcbtable9);	
			}
			if(MemberName10.equals("0")){
				removeField(R.id.plan903Hcbtable10);	
			}
			
			
			//System.out.println("Printing rs of "+rs);
			final String MessageContent=rs;  			

			Button smsButton =(Button)findViewById(R.id.plan903SmsComposer);
			smsButton.setOnClickListener(new View.OnClickListener(){        	
	        	
			public void onClick(View v) {
				//Log.i("Printing of Result inside onClick", "MessageContent");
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
	        Button callButton= (Button)findViewById(R.id.plan903callButton);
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
//	        Button calCommButton = (Button)findViewById(R.id.plan903calCommButton);
//	        calCommButton.setOnClickListener(new OnClickListener() {
//	 		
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
//		    		Intent commPageIntent=new Intent(resultPage903.this, commissionPage.class);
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
	
	public String getFieldSelectedData(int selectionFieldID) {
		String fieldData="";
		try {
			Spinner selectionField=(Spinner)findViewById(selectionFieldID);
			fieldData=selectionField.getSelectedItem()+"";
		} catch (Exception e) {
			e.printStackTrace();
		}
		return fieldData;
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
		if(findViewById(R.id.resultPage903)!=null)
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
	    		Intent commPageIntent=new Intent(resultPage903.this, commissionPage.class);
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

