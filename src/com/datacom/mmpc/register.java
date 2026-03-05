package com.datacom.mmpc;

import java.util.Random;

import android.app.Activity;
import android.app.AlertDialog;
import android.app.Dialog;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.PackageManager.NameNotFoundException;
import android.os.Bundle;
import android.preference.PreferenceManager;
import android.view.ContextThemeWrapper;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.View.OnClickListener;
import android.view.View.OnFocusChangeListener;
import android.widget.AdapterView;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.AdapterView.OnItemSelectedListener;

import com.datacom.sms.SmsComposer;


public class register extends Activity implements OnFocusChangeListener,OnItemSelectedListener
{
	View registerView;
	private boolean stopValidation;
	private String alertMessage;
	private int onOKItemID;
	private int randomNo;
	private String mName,mBranchNo,mPinCode,mPinNo,mState,mModel,mModelNo,unlockKey,encryptKey;
	int mKey2SendForDecyptn;
	private String regRequest="",appVersionNo;
	String mobileNo = "";
	
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.register);
        registerView=(LinearLayout)findViewById(R.id.registerLayout);
        setPlanFormValues();
        
        try
        {
            appVersionNo = this.getPackageManager().getPackageInfo(this.getPackageName(), 0).versionName;
        }
        catch (NameNotFoundException e)
        {
            //System.out.println("Version Error::"+e.getMessage());
        }
	}
	
	private void setPlanFormValues() {
				
		EditText editField1=(EditText)findViewById(R.id.nameEdit);
		editField1.setOnFocusChangeListener(this);	
		
	    editField1=(EditText)findViewById(R.id.LicBranchEdit);
		editField1.setOnFocusChangeListener(this);	
		
		editField1=(EditText)findViewById(R.id.postalCodeEdit);
		editField1.setOnFocusChangeListener(this);
		
		Spinner spinner=(Spinner)findViewById(R.id.StateSelection);
		spinner.setOnFocusChangeListener(this);
		spinner.setOnItemSelectedListener(this);
		
		editField1=(EditText)findViewById(R.id.PinNoEdit);
		editField1.setOnFocusChangeListener(this);
		
	    spinner=(Spinner)findViewById(R.id.MakeSelection);
		spinner.setOnFocusChangeListener(this);
		spinner.setOnItemSelectedListener(this);
		
		editField1=(EditText)findViewById(R.id.OtherMake);
		editField1.setOnFocusChangeListener(this);
		
		editField1=(EditText)findViewById(R.id.ModelNameEdit);
		editField1.setOnFocusChangeListener(this);
		
	    removeField(R.id.OtherMake);
	    
	  //Changed by Pawan on 30-12-11 to calculate commission.start
        Button registerBtn = (Button)findViewById(R.id.registerBtn);
        registerBtn.setOnClickListener(new OnClickListener() {
 		
 		@Override
 		public void onClick(View v) 
 		{
 			try
 			{
 				//System.out.println("register click");
 				
 	    		if(!checkOtherMakeFields() && !checkNameEmptyFields() && !checkBranchNoEmptyFields() && !checkPostalCode() &&
 	    			!checkStateSelection() && !checkRegPINNoEmptyFields() && !checkVendorSelection() && !checkModelNameEmptyFields())
 	    		{
 	    			registerDetails(); 	    	        
 	    			//setContentView(R.layout.send_details);
 	    	        Bundle bundle = new Bundle();
			        bundle.putString("mName", mName);
			        bundle.putString("mBranchNo", mBranchNo);
			        bundle.putString("mPinCode", mPinCode);
			        bundle.putString("mState", mState);
			        bundle.putString("mPinNo", mPinNo);
			        bundle.putString("mModel", mModel);
			        bundle.putString("mModelNo", mModelNo);
			        bundle.putString("unlockKey", unlockKey);
			        bundle.putString("encryptKey", encryptKey);
			        bundle.putInt("mKey2SendForDecyptn", mKey2SendForDecyptn);
			       
 	    	        Intent sendDetailIntent=new Intent(register.this, sendDetail.class);
 	    	        sendDetailIntent.putExtras(bundle);
		    	    startActivity(sendDetailIntent);
 	    		}
 			}
 			catch(Exception e){
 				e.printStackTrace();
 			}
 		}
	 	}); 
		//Changed by Pawan on 30-12-11 to calculate commission.end 
	}
	
	private String getFieldData(int editTextId) {
		String fieldData="";
		try {
			EditText editField=(EditText)findViewById(editTextId);
			fieldData=editField.getText()+"";
		} catch (Exception e) {
			e.printStackTrace();
		}
		return fieldData;
	}	
	
	@Override
    public boolean onCreateOptionsMenu(Menu menu) {
    	// TODO Auto-generated method stub
    	MenuInflater inflater=getMenuInflater();
    	inflater.inflate(R.menu.register, menu);    	
    	return true;    	
    }
	
	private void removeField(int id){
		View v=findViewById(id);
		if(v!=null){
			v.setVisibility(View.GONE);
		}
	}
	
	private void showField(int id)
	 {
		View v=findViewById(id);
		if(v!=null){
			v.setVisibility(View.VISIBLE);		
		}
	 }
	
	/*@Override
	public void onBackPressed() 
	{
		if(findViewById(R.id.registerLayout)!=null)
		{
			Intent mainMenu=new Intent(this, mainMenu.class);
			startActivity(mainMenu);
		}
		else if(findViewById(R.id.sendDetailsLayout)!=null)
		{
			setContentView(registerView);
			registerView.setVisibility(View.VISIBLE);
			//setContentView(R.id.registerLayout);
		}
		else if(findViewById(R.id.registrationReq)!=null)
		{
			setContentView(R.layout.send_details);
		}
	}*/
    
    public boolean onOptionsItemSelected(MenuItem item){
    	int itemId=item.getItemId();
    	if(itemId==R.id.BackRegister)
    	{
//    		//System.out.println("Exit Selected");
//    		super.onDestroy();
//    		this.finish();
    		if(findViewById(R.id.registerLayout)!=null)
    		{
    			Intent mainMenu=new Intent(this, mainMenu.class);
				startActivity(mainMenu);
    		}
    		else if(findViewById(R.id.sendDetailsLayout)!=null)
    		{
    			setContentView(registerView);
    			registerView.setVisibility(View.VISIBLE);
    			//setContentView(R.id.registerLayout);
    		}
    		else if(findViewById(R.id.registrationReq)!=null)
    		{
    			setContentView(R.layout.send_details);
    		}
    	}
    	else if(itemId==R.id.Register)
    	{
    		//System.out.println("Register Selected");
//    		if(getFieldSelectedId(R.id.MakeSelection)==8)
//    		{
//				if(checkOtherMakeFields())
//				{
//					return true;
//				}
//    		}
    		
    		if(!checkNameEmptyFields() && !checkBranchNoEmptyFields() && !checkPostalCode() &&
    			!checkStateSelection() && !checkRegPINNoEmptyFields() && !checkVendorSelection() && !checkModelNameEmptyFields() && !checkOtherMakeFields() )
    		{
    			registerDetails();    	        
    			setContentView(R.layout.send_details);
    		}
    	}
    	else if(itemId==R.id.Select)
    	{
    		RadioGroup rg = (RadioGroup)findViewById(R.id.radiogrp);
    		RadioButton rb1 = (RadioButton)findViewById(rg.getCheckedRadioButtonId());
    		RadioButton rb2 = (RadioButton)findViewById(rg.getCheckedRadioButtonId());
    		
    		RadioButton radiob1 = (RadioButton)findViewById(R.id.radiobtn1);
    		RadioButton radiob2 = (RadioButton)findViewById(R.id.radiobtn2);
    		
    		if(radiob1.isChecked())
    		{
    			regRequest = getRegStringViaMobNo()+"+"+format(GetStringChecksum(getVersionCheckSumString()));
    			//System.out.println("Registration Request via MobileNo:: "+regRequest);
    			
    			setContentView(R.layout.registrationrequest);
    			TextView txtview = (TextView)findViewById(R.id.reqText2);
    			txtview.setText(regRequest);
    			
    			mobileNo = rb1.getText().toString();
    			//System.out.println("Mobile No:: "+mobileNo);
    		}
    		else if(radiob2.isChecked())
    		{
    			regRequest = getRegStringViaShortCode()+"_"+format(GetStringChecksum(getVersionCheckSumString()));
    			//System.out.println("Registration Request via Short code:: "+regRequest);
    			String msg = "Message sent successfully,"+
                "Your Unlock Code will be sent to"+
                " you shortly via SMS.Please use it to Unlock"+
                " the application using 'Unlock App' option"+
                " from the Main Menu.";
    			
    			String shortCode = rb2.getText().toString();
    			//System.out.println("Short Code No:: "+shortCode);
    			
    			SmsComposer smsComposer = new SmsComposer();
    			smsComposer.showSendSMSDialogue(regRequest,register.this,shortCode,msg);
    		}
    	}
    	else if(itemId==R.id.Send)
    	{
    		String msg = "Message sent successfully,"+
            "Your Unlock Code will be sent to"+
            " you shortly via SMS.Please use it to Unlock"+
            " the application using 'Unlock App' option"+
            " from the Main Menu.";
    		
    		SmsComposer smsComposer = new SmsComposer();
			smsComposer.showSendSMSDialogue(regRequest,register.this,mobileNo,msg);
    	}
		return true;  
    }
    
    private void saveRegistnData() 
    {
    	try
    	{
    		//System.out.println("In saveRegistnData....");
	        SharedPreferences userInfoPrefs = PreferenceManager.getDefaultSharedPreferences(this);
	        SharedPreferences.Editor editor = userInfoPrefs.edit();
	        editor.putString("Name", mName);
	        editor.putString("Branch", mBranchNo);
	        editor.putString("Pincode", mPinCode);
	        editor.putInt("State", getSpinnerSelectedId(R.id.StateSelection));
	        editor.putString("PinNo", mPinNo);
	        editor.putInt("Model", getSpinnerSelectedId(R.id.MakeSelection));
	        if(getFieldSelectedId(R.id.MakeSelection)==8)
	        {
	        	editor.putString("OtherModel", mModel);
	        	editor.putString("ModelNo", mModelNo);
	        }
	        else
	        {
	        	editor.putString("ModelNo", mModelNo);
	        }
	        editor.commit();
    	}
    	catch(Exception e)
    	{
    		e.printStackTrace();
    	}
	}

    private void saveUnlockKey(String unlockKey)
    {
    	//System.out.println("In saveUnlockKey....");
    	SharedPreferences unlockKeyPrefs = PreferenceManager.getDefaultSharedPreferences(this);
        SharedPreferences.Editor editor = unlockKeyPrefs.edit();
        editor.putString("UnlockKey", unlockKey);
        editor.commit();
    }
    
	public boolean onPrepareOptionsMenu(Menu menu) {
		menu.clear();
		MenuInflater inflater=getMenuInflater();
        inflater.inflate(R.menu.register, menu); 
        
        if(findViewById(R.id.registerLayout)!=null)
		{
			menu.removeItem(R.id.Select);
			menu.removeItem(R.id.Send);
		}
        else if(findViewById(R.id.sendDetailsLayout)!=null)
		{
			menu.removeItem(R.id.Send);
			menu.removeItem(R.id.Register);
		}
        else if(findViewById(R.id.registrationReq)!=null)
		{
			menu.removeItem(R.id.Select);
			menu.removeItem(R.id.Register);
		}
        return true;
    }

	@Override
	public void onFocusChange(View v, boolean hasFocus) {
		
		if(hasFocus==true && stopValidation==false){
			
			checkEmptyFields(v,false,false);
		}
		else if(hasFocus==false && stopValidation==false){
		
			checkEmptyFields(v,true,true);
		}
	}
	
	
	private boolean checkEmptyFields(View v, boolean checkName,boolean checkFurther) {
		//boolean emptyFields=false;
		LinearLayout linearLay=(LinearLayout)findViewById(R.id.L2);
	
		int currentItemIndex=linearLay.indexOfChild(v);
		if(checkName==true && findViewById(R.id.nameEdit)!=null){
			//Leave Name Field, it will be checked when users selects any other Editable Field
			int nameIndex=linearLay.indexOfChild(findViewById(R.id.nameEdit));
			if(nameIndex<=currentItemIndex){
				if(checkNameEmptyFields())
				{			
					if(checkFurther==false){
						return true;
					}		
				}
			}
		}
		
		if(checkName==false && findViewById(R.id.LicBranchEdit)!=null){
			//Leave Name Field, it will be checked when users selects any other Editable Field
			int branchNoIndex=linearLay.indexOfChild(findViewById(R.id.LicBranchEdit));
			if(branchNoIndex<currentItemIndex){
				if(checkBranchNoEmptyFields())
				{			
					if(checkFurther==false){
						return true;
					}		
				}
			}
		}
		
		if(checkName==false && findViewById(R.id.postalCodeEdit)!=null){
			//Leave Name Field, it will be checked when users selects any other Editable Field
			int nameIndex=linearLay.indexOfChild(findViewById(R.id.postalCodeEdit));
			if(nameIndex<currentItemIndex){
				if(checkPostalCode())
				{			
					if(checkFurther==false){
						return true;
					}		
				}
			}
		}
		
/*		if(checkName==false && findViewById(R.id.postalCodeEdit)!=null){
			//Leave Name Field, it will be checked when users selects any other Editable Field
			int nameIndex=linearLay.indexOfChild(findViewById(R.id.postalCodeEdit));
			if(nameIndex<currentItemIndex){
				if( checkPostalCode(R.id.postalCodeEdit, "Postal Code should be of 6 Digit.",1))
				{			
					if(checkFurther==false){
						return true;
					}		
				}
			}
		}*/
		
		if(checkName==false && findViewById(R.id.StateSelection)!=null){
			final Spinner spinner=(Spinner)findViewById(R.id.StateSelection);	
			spinner.setFocusable(true);
			spinner.setFocusableInTouchMode(true);
//			spinner.requestFocus();
			//Leave Name Field, it will be checked when users selects any other Editable Field			
			int nameIndex=linearLay.indexOfChild(findViewById(R.id.StateSelection));
			if(nameIndex<currentItemIndex){
				if(checkStateSelection())
				{			
					if(checkFurther==false){
						return true;
					}
				}
			}
		}
		
//		stateSelectionValidation();
//		return false;
		
		
		if(checkName==false && findViewById(R.id.PinNoEdit)!=null){
			//Leave Name Field, it will be checked when users selects any other Editable Field
			int nameIndex=linearLay.indexOfChild(findViewById(R.id.PinNoEdit));
			if(nameIndex<currentItemIndex){
				if(checkRegPINNoEmptyFields())
				{			
					if(checkFurther==false){
						return true;
					}		
				}
			}
		}
		
		if(checkName==false && findViewById(R.id.MakeSelection)!=null){
			//Leave Name Field, it will be checked when users selects any other Editable Field
			int nameIndex=linearLay.indexOfChild(findViewById(R.id.MakeSelection));
			if(nameIndex<currentItemIndex){
				if(checkVendorSelection())
				{			
					if(checkFurther==false){
						return true;
					}
				}
			}
		}
		
		if(getFieldSelectedId(R.id.MakeSelection)==8)
		{
			if(checkName==false && findViewById(R.id.OtherMake)!=null){
				//Leave Name Field, it will be checked when users selects any other Editable Field
				int nameIndex=linearLay.indexOfChild(findViewById(R.id.OtherMake));
				if(nameIndex<currentItemIndex){
					if(checkOtherMakeFields())
					{			
						if(checkFurther==false){
							return true;
						}		
					}
				}
			}
		}
		
//		if(checkName==false && findViewById(R.id.ModelName)!=null){
//			//Leave Name Field, it will be checked when users selects any other Editable Field
//			int nameIndex=linearLay.indexOfChild(findViewById(R.id.ModelName));
//			if(nameIndex<currentItemIndex){
//				if(checkModelNameEmptyFields())
//				{			
//					if(checkFurther==false){
//						return true;
//					}		
//				}
//			}
//		}
		return false;
	}
	
	private boolean checkNameEmptyFields() {
		
		if(getFieldData(R.id.nameEdit).equals(""))
		{
			showAlertDialog(0,R.id.nameEditField,"Name cannot be empty");
			return true;
		}
		return false;
	}
	private boolean checkBranchNoEmptyFields() {
		
		if(getFieldData(R.id.LicBranchEdit).equals(""))
		{
			showAlertDialog(1,R.id.LicBranchEdit,"L.I.C. Branch Number cannot be empty");
			return true;
		}
		return false;
	}
	
	private boolean checkPostalCode() {
		
		if(getFieldData(R.id.postalCodeEdit).equals(""))
		{			
			showAlertDialog(2,R.id.postalCodeEdit,"Postal Code cannot be empty");
			return true;
		}
		else if(getFieldData(R.id.postalCodeEdit).length()!=6 )
		{			
			showAlertDialog(3,R.id.postalCodeEdit,"Postal Code should be of 6 Digit.");
			return true;
		}
		return false;
	}
	
	private boolean checkRegPINNoEmptyFields() {
		
		if(getFieldData(R.id.PinNoEdit).equals(""))
		{
			showAlertDialog(4,R.id.PinNoEdit,"Registration PIN Number cannot be empty");
			return true;
		}
		return false;
	}
	
	private boolean checkModelNameEmptyFields() {
		
		if(getFieldData(R.id.ModelNameEdit).equals(""))
		{
			showAlertDialog(5,R.id.ModelNameEdit,"Model Name cannot be empty");
			return true;
		}
		return false;
	}
	
	private boolean checkStateSelection() {
		
		if(getFieldSelectedId(R.id.StateSelection)==0)
		{
			final Spinner spinner=(Spinner)findViewById(R.id.StateSelection);
			showSpinnerAlert("Select a State",spinner,R.id.StateSelection);
			return true;
		}
		return false;
	}
	
	private boolean checkVendorSelection() {
		
		if(getFieldSelectedId(R.id.MakeSelection)==0)
		{
			final Spinner spinner=(Spinner)findViewById(R.id.MakeSelection);
			showSpinnerAlert("Select a Vendor",spinner,R.id.MakeSelection);
			return true;
		}
		return false;
	}
	
	private boolean checkOtherMakeFields() {
		if(getFieldSelectedId(R.id.MakeSelection)==8)
		{
			if(getFieldData(R.id.OtherMake).equals(""))
			{
				showAlertDialog(6,R.id.OtherMake,"Other Field cannot be empty");
				return true;
			}
		}
		return false;
	}
	
	
	private void showAlertDialog(int dialogID,int editFieldID,String alertMessage) {
		this.alertMessage=alertMessage;
		stopValidation=true;
		showDialog(dialogID);
		//setEditFieldData(editFieldID, "");
	}
	
	@Override
	protected void onPrepareDialog(int id, Dialog dialog) {
		dialog=createAlert(id);
	}
	
	@Override
	protected Dialog onCreateDialog(int id) {
		stopValidation=true;
		AlertDialog ad=null;
		ad=createAlert(id);
		return ad;
	}
	
	public AlertDialog createAlert(int id){
		AlertDialog ad=null;
		switch (id) {
		case 0:
				//Name Validation
				ad=getAlert(alertMessage,R.id.nameEdit);
				break;
		case 1:
				
				ad=getAlert(alertMessage,R.id.LicBranchEdit);
				break;
		case 2:
		
			ad=getAlert(alertMessage,R.id.postalCodeEdit);
			break;
	    case 3:
			
			ad=getAlert(alertMessage,R.id.postalCodeEdit);
			break;
	    case 4:
			
			ad=getAlert(alertMessage,R.id.PinNoEdit);
			break;
	    case 5:
			
			ad=getAlert(alertMessage,R.id.ModelNameEdit);
			break;
	    case 6:
			
			ad=getAlert(alertMessage,R.id.OtherMake);
			break;
		default:
			break;
		}
		return ad;
	}
	 public AlertDialog getAlert(String text,int onOKAlertItemID){
	    	onOKItemID=onOKAlertItemID;
	    	AlertDialog ad=null;
//	    	AlertDialog.Builder alertBuilder=new AlertDialog.Builder(this);
	    	AlertDialog.Builder alertBuilder=new AlertDialog.Builder(new ContextThemeWrapper(this, R.style.AlertDialogCustom));
	    	alertBuilder.setNegativeButton("OK", new DialogInterface.OnClickListener() {
				
				
				public void onClick(DialogInterface dialog, int which) {
					EditText editText=null;
					try {
						editText=(EditText)findViewById(onOKItemID);
					} catch (Exception e) {
						e.printStackTrace();
					}
					editText.requestFocus();
					editText.setSelected(true);
					stopValidation=false;
					dialog.cancel();
				}
			});
			if(text!=null && !text.equals("")){
				alertBuilder.setMessage(text);
			}
			ad=alertBuilder.create();
	    	return ad;
	    }
	
	 protected void showSpinnerAlert(String msg, final Spinner spinner,int spinnerId) 
	 {
		 //System.out.println("In Show Alert!!!!");
	  	 onOKItemID = spinnerId;
   	  	 AlertDialog.Builder builder =new AlertDialog.Builder(register.this);       
         builder.setMessage(msg);
         builder.setNegativeButton("OK", new DialogInterface.OnClickListener() 
            {
				@Override
				public void onClick(DialogInterface dialog, int which) 
				{
					setSpinnerSelectedData(onOKItemID, 0);
					spinner.setFocusable(true);
					spinner.requestFocus();
				}
			});
        builder.show();
	}

	 private long getFieldSelectedId(int selectionFieldID) 
	 {
		long fieldData = 0;
		try {
			Spinner selectionField=(Spinner)findViewById(selectionFieldID);
			fieldData=selectionField.getSelectedItemId();
		} catch (Exception e) {
			e.printStackTrace();
		}
		return fieldData;
	 }
	 
	 public void setEditFieldData(int editTextId,String value)
	 {
		try 
		{
			EditText editField=(EditText)findViewById(editTextId);
		    editField.setText(value);
		} 
		catch (Exception e) {
			e.printStackTrace();
		}
	 }

	 private void setSpinnerSelectedData(int selectionFieldID,int seln)
	 {
		try {
			Spinner spinner =(Spinner)findViewById(selectionFieldID);
			spinner.setSelection(seln);
		} catch (Exception e) {
			e.printStackTrace();
		}
	 }
	 
	 private int getSpinnerSelectedId(int selectionFieldID) {
			int fieldData=0;
			try {
				Spinner selectionField=(Spinner)findViewById(selectionFieldID);
				fieldData=selectionField.getSelectedItemPosition();
			} catch (Exception e) {
				e.printStackTrace();
			}
			return fieldData;
		}
	 
	 private String getSpinnerSelectedData(int selectionFieldID) {
			String fieldData="";
			try {
				Spinner selectionField=(Spinner)findViewById(selectionFieldID);
				fieldData=selectionField.getSelectedItem()+"";
			} catch (Exception e) {
				e.printStackTrace();
			}
			return fieldData;
		}
	 
	@Override
	public void onItemSelected(AdapterView<?> arg0, View arg1, int arg2,
			long arg3) {
		// TODO Auto-generated method stub
		if(getFieldSelectedId(R.id.MakeSelection)==8)
		{
			showField(R.id.OtherMake);
		}
		else
		{
			removeField(R.id.OtherMake);
		}
		
	}

	@Override
	public void onNothingSelected(AdapterView<?> arg0) {
		// TODO Auto-generated method stub
				
	}
	
	public String generateRandomNo()
    {
         Random r= new Random();
         randomNo =r.nextInt(99999999);
      
       //   //System.out.println("Random No generated " + randomNo);

         checkIfNegativeRandomNo();

         if(Integer.toString(randomNo).length() == 8)
         {             
              return Integer.toString(randomNo);
         }else
         {
             while(Integer.toString(randomNo).length() < 8)
             {
                randomNo =r.nextInt(99999999);

                checkIfNegativeRandomNo();

                if(Integer.toString(randomNo).length() < 8)
                {                  
                    continue;
                }else
                {                   
                    break;
                }
             }
              return Integer.toString(randomNo);
         }
    }

    public void checkIfNegativeRandomNo()
    {
         if(randomNo < 0)
         {            
            randomNo=Integer.parseInt(Integer.toString(randomNo).substring(1,Integer.toString(randomNo).length()));
         }
    }
    
    public int StringToAscii(char checksum)
    {               
        return (int) checksum;
    }

    private String GetStringChecksum(String checksum)
    {
        String strtemp1 = checksum.toUpperCase();
        String strtemp2 = "";
        int StringChecksum=0;
      //  //////System.out.println("upper case input string\n : " + strtemp1 + "Substr\n" + strtemp1.substring(0,1)+ "ssff\n"+   strtemp1.substring(1,2) + "second\n" + strtemp1.substring(2,3) + "sdsd\n" +strtemp1.substring(3,4));


        for(int x=1; x<=strtemp1.length(); x++)
        {
           // //////System.out.println("Input length :: "  +strtemp1.length());

             if(((StringToAscii(strtemp1.charAt(x-1))) >= 48 && (StringToAscii(strtemp1.charAt(x-1)) <= 57)) ||
               ((StringToAscii(strtemp1.charAt(x-1))) >= 65 && (StringToAscii(strtemp1.charAt(x-1)) <= 90)))
            {
                // //////System.out.println("<<<<<<< Char at value >>>>" + strtemp1.charAt(x-1));
                strtemp2 = strtemp2 + strtemp1.charAt(x-1);
                 //////System.out.println("<<<<<<< temp str >>>>" + strtemp2);
            }

        }

        for(int x=1 ; x<=strtemp2.length() ; x++)
        {
       //     //////System.out.println("X value :: " + (int)(x/2.0) + "abdd " + x/2.0);
            if(x/2.0 == (int)(x/2.0))
//            if(x%2 == 0)
            {

                if(x <= 8 || x >= 14)
                {

                    StringChecksum = StringChecksum + (StringToAscii(strtemp2.charAt(x-1)) * 2);
                  //  //////System.out.println("If : Even no" + StringChecksum);
                }else
                {

                    StringChecksum = StringChecksum + (StringToAscii(strtemp2.charAt(x-1)) / 2);
                   //  //////System.out.println("Else : Even no" + StringChecksum);
                }
            }else
            {
              //   //////System.out.println("Odd no");
                if(x <= 9)
                {
                     StringChecksum = StringChecksum + StringToAscii(strtemp2.charAt(x-1));
                }else
                {
                     StringChecksum = StringChecksum + (StringToAscii(strtemp2.charAt(x-1)) * 3);
                }
            }
        }
        return Integer.toString(StringChecksum);
    }
    
    private String format(String str)
    {        
        if(str.length() == 1)
        {
            return "000"+str;
        }else if(str.length() == 2)
        {
            return "00" + str;
        }else if(str.length() == 3)
        {
            return "0" + str;
        }else if(str.length() == 4)
        {
            return str;
        }
        return  str;
    }
    
//    public String getVersionNo()
//    {
//        //return "1.0";
//    	//System.out.println("Application Version No:: "+appVersionNo);
//    	return appVersionNo;
//    }

    private String getProductCode()
    {
        return "01";
    }
    
    private String getVersionCheckSumString() 
    {
        return appVersionNo+mPinNo+mName+mPinCode+getProductCode();
    }
    
    public String getRegStringViaMobNo()
    {
    	return "RM+" + getProductCode()+"+" + appVersionNo+"+" + mPinNo.trim() + "+" + mName.trim() + "+"
        		+ mState.trim() + "+" + mPinCode.trim() + "+" +  mModel.trim() + "|"+ mBranchNo.trim() +
        			"+" + mModelNo.trim() + "+" + encryptKey.trim() + mKey2SendForDecyptn;
    }
    
    public String getRegStringViaShortCode()
    {
    	return "DWT " + "RM_" + getProductCode()+"_" + appVersionNo+"_" + mPinNo.trim() + "_" + mName.trim() + "_"
        		+ mState.trim() + "_" + mPinCode.trim() + "_" +  mModel.trim() + "-"+ mBranchNo.trim() +
        			"_" + mModelNo.trim() + "_" + encryptKey.trim() + mKey2SendForDecyptn;
    }
    
    private void registerDetails()
    {
    	mName = getFieldData(R.id.nameEdit);
		mBranchNo = getFieldData(R.id.LicBranchEdit);
		mPinCode = getFieldData(R.id.postalCodeEdit);
        mState = getSpinnerSelectedData(R.id.StateSelection);
        mPinNo = getFieldData(R.id.PinNoEdit);
        if(getFieldSelectedId(R.id.MakeSelection)==8)
        {
        	mModel = getFieldData(R.id.OtherMake);
        }
        else
        {
        	mModel = getSpinnerSelectedData(R.id.MakeSelection);
        }
        mModelNo = getFieldData(R.id.ModelNameEdit);
        
        saveRegistnData();
        
        unlockKey = generateRandomNo();
        //System.out.println("Unlock Key:: "+unlockKey);
        saveUnlockKey(unlockKey);
        EncryptKey mencryptKey = new EncryptKey();
        encryptKey = mencryptKey.encryptUnlockKey(unlockKey);
        mKey2SendForDecyptn = mencryptKey.key2SendForDecryption(unlockKey.charAt(0));
    }
}
