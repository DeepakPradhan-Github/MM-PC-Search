package com.datacom.mmpc;

import com.datacom.mmpc.R;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.preference.PreferenceManager;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.View.OnClickListener;
import android.widget.AdapterView;
import android.widget.Button;
import android.widget.EditText;
import android.widget.AdapterView.OnItemClickListener;

public class unlockApp extends Activity {
	@Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.unlockapp);
		
		//Changed by Pawan on 30-12-11 to calculate commission.start
        Button unlockAppSubmitBtn = (Button)findViewById(R.id.unlockAppSubmitBtn);
        unlockAppSubmitBtn.setOnClickListener(new OnClickListener() {
 		
 		@Override
 		public void onClick(View v) 
 		{
 			try
 			{
 				//System.out.println("ok click");
 				checkActivation(getFieldData(R.id.nameEditUnlock),getFieldData(R.id.keyEditUnlock));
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
    	inflater.inflate(R.menu.unlock, menu);    	
    	return true;    	
    }
    
    public boolean onOptionsItemSelected(MenuItem item){
    	int itemId=item.getItemId();
    	if (itemId==R.id.BackUnlock){
    		//System.out.println("Exit Selected");
    		super.onDestroy();
    		this.finish();
    	}
    	if(itemId==R.id.SubmitUnlock){
    		checkActivation(getFieldData(R.id.nameEditUnlock),getFieldData(R.id.keyEditUnlock));
    	}
		return true;  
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
    
    private void checkActivation(String name,String key)
    {
       String unlockKey = key.trim(),namevalue=name.trim();
       String errorMsg = "Registration Failed: Please enter correct Unlock Code and Name from the received message!";

       if(unlockKey.length() == 12)
       {               
           String keyvalue = unlockKey.substring(0,8);
           String checkSumToCheck = unlockKey.substring(8,unlockKey.length());

           try
           {
        	   String unlockKeyToCheck="";
        	   SharedPreferences unlockKeyPrefs = PreferenceManager.getDefaultSharedPreferences(this);
        	   if(unlockKeyPrefs.contains("UnlockKey"))
        	   {
        		   //System.out.println("Inside if..........");
        		   unlockKeyToCheck = unlockKeyPrefs.getString("UnlockKey", null);
        	   }
        	   else
        	   {
        		   //System.out.println("Inside else..........");
        		   showAlert(errorMsg,unlockApp.this);
        	   }
        	   
        	   if(checkSum(GetStringChecksum(namevalue),checkSumToCheck) && unlockKeyToCheck.equals(keyvalue))
        	   {
        		   /*
                    * Add data to the recordStore so that Midlet can understand
                    * next time that it is registered
                    */
        		   try
        		   {
        			   String unlockStatus="1";
        			   SharedPreferences registerPrefs = PreferenceManager.getDefaultSharedPreferences(this);
        		       SharedPreferences.Editor editor = registerPrefs.edit();
        		       editor.putString("UnlockStatus", unlockStatus);
        		       editor.commit();
        		   }
        		   catch(Exception e)
                   {
                       e.printStackTrace();
                   }
        		   
        		   /*
                    * If user is doing Reregistration save the Name of User
                    * to the RecordStore
                    */
        		   try
        		   {
        			   SharedPreferences userInfoPrefs = PreferenceManager.getDefaultSharedPreferences(this);
        		       SharedPreferences.Editor editor = userInfoPrefs.edit();
        		       editor.putString("Name", namevalue);
        		       editor.commit();
        		   }
        		   catch(Exception e)
                   {
                       e.printStackTrace();
                   }
        		   showAlert("Registered successfully!",unlockApp.this);
        	   }
        	   else
        	   {
        		   showAlert(errorMsg,unlockApp.this);
        	   }
           }
           catch(Exception e)
           {
               e.printStackTrace();
           }
       }
       else
	   {
		   showAlert(errorMsg,unlockApp.this);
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
        
        for(int x=1; x<=strtemp1.length(); x++)
        {
            if(((StringToAscii(strtemp1.charAt(x-1))) >= 48 && (StringToAscii(strtemp1.charAt(x-1)) <= 57)) ||
               ((StringToAscii(strtemp1.charAt(x-1))) >= 65 && (StringToAscii(strtemp1.charAt(x-1)) <= 90)))
            {
                strtemp2 = strtemp2 + strtemp1.charAt(x-1);
            }

        }

        for(int x=1 ; x<=strtemp2.length() ; x++)
        {
            if(x/2.0 == (int)(x/2.0))
//            if(x%2 == 0)
            {

                if(x <= 8 || x >= 14)
                {

                    StringChecksum = StringChecksum + (StringToAscii(strtemp2.charAt(x-1)) * 2);
                }else
                {

                    StringChecksum = StringChecksum + (StringToAscii(strtemp2.charAt(x-1)) / 2);
                }
            }else
            {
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
    
    private boolean checkSum(String checksum,String checkSumToCheck)
    {
        if(checkSumToCheck.equals(format(checksum)))
        {
            return true;
        }else
        {
            return false;
        }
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
    
    public void showAlert(String message,Activity a)
    {
    	AlertDialog alertDialog = new AlertDialog.Builder( a ).create();
		alertDialog.setTitle("MM-PC");
		//alertDialog.setIcon(R.drawable.icon);
		alertDialog.setMessage(message);
		if(message.equals("Registered successfully!"))
		{
			alertDialog.setButton("Ok", new DialogInterface.OnClickListener() {
			      public void onClick(DialogInterface dialog, int which) {
			    	  //Toast.makeText( a, "Clicked Yes", Toast.LENGTH_LONG).show();
			    	  dialog.dismiss();
			    	  Intent mmpc=new Intent(unlockApp.this, mmpc.class);
			    	  startActivity(mmpc);
			    	  overridePendingTransition  (R.anim.right_slide_in, R.anim.right_slide_out);
			      } 
			});
			SharedPreferences chckRegnPrefs = PreferenceManager.getDefaultSharedPreferences(this);
	        SharedPreferences.Editor editor = chckRegnPrefs.edit();
	        editor.putBoolean("Registered", true);
	        editor.commit();
			alertDialog.show();
		}
		else
		{
			alertDialog.setButton("Ok", new DialogInterface.OnClickListener() {
			      public void onClick(DialogInterface dialog, int which) {
			    	  //Toast.makeText( a, "Clicked Yes", Toast.LENGTH_LONG).show();
			    	  dialog.dismiss();
			      } 
			});
			alertDialog.show();
		}
    }
    
}	
