package com.datacom.mmpc;

import android.app.Activity;
import android.content.Intent;
import android.content.pm.PackageManager.NameNotFoundException;
import android.os.Bundle;
import android.view.View;
import android.view.View.OnClickListener;
import android.widget.Button;
import android.widget.RadioButton;
import android.widget.RadioGroup;

import com.datacom.sms.SmsComposer;

public class sendDetail extends Activity {
	
	String mobileNo = "";
	private String mName,mBranchNo,mPinCode,mPinNo,mState,mModel,mModelNo,unlockKey,encryptKey;
	private String regRequest="",appVersionNo;
	int mKey2SendForDecyptn;
	
	public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        
        try
        {
            appVersionNo = this.getPackageManager().getPackageInfo(this.getPackageName(), 0).versionName;
        }
        catch (NameNotFoundException e)
        {
            //System.out.println("Version Error::"+e.getMessage());
        }
        
        Intent resultIntent=getIntent();
		Bundle planSlected=resultIntent.getExtras();
		   
		mName = planSlected.getString("mName");
		mBranchNo =planSlected.getString("mBranchNo");
		mPinCode =planSlected.getString("mPinCode");
		mState =planSlected.getString("mState");
		mPinNo =planSlected.getString("mPinNo");
		mModel =planSlected.getString("mModel");
		mModelNo =planSlected.getString("mModelNo");
		unlockKey =planSlected.getString("unlockKey");
		encryptKey =planSlected.getString("encryptKey");
		mKey2SendForDecyptn =planSlected.getInt("mKey2SendForDecyptn");
		
        setContentView(R.layout.send_details);
        
        Button selectSendDetail = (Button)findViewById(R.id.selectSendDetail);
        selectSendDetail.setOnClickListener(new OnClickListener() {
 		
 		@Override
 		public void onClick(View v) 
 		{
 			try
 			{
 				//System.out.println("select click");
 				selectSMSSpinner();
 			}
 			catch(Exception e)
 			{
 				e.printStackTrace();
 			}
 		}
	 	}); 
        
        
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
	
	private void selectSMSSpinner()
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
			mobileNo = rb1.getText().toString();
			//System.out.println("Mobile No:: "+mobileNo);
			
			//setContentView(R.layout.registrationrequest);
			//TextView txtview = (TextView)findViewById(R.id.reqText2);
			//txtview.setText(regRequest);
			
			 Bundle bundle = new Bundle();
			   bundle.putString("regRequest", regRequest);
			   bundle.putString("mobileNo", mobileNo);
			       
			   Intent regRequestIntent=new Intent(this, RegRequest.class);
			   regRequestIntent.putExtras(bundle);
			startActivity(regRequestIntent);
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
			smsComposer.showSendSMSDialogue(regRequest,sendDetail.this,shortCode,msg);
		}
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
	
	private String getProductCode()
    {
        return "01";
    }
	
	public int StringToAscii(char checksum)
    {               
        return (int) checksum;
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
}
