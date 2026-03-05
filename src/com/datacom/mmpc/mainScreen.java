package com.datacom.mmpc;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.PackageManager.NameNotFoundException;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.preference.PreferenceManager;
import android.util.Log;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.View.OnClickListener;
import android.widget.Button;
import android.widget.Toast;

public class mainScreen extends Activity {
	
	private int count;	
	private String versionNo,appVersionNo;
	
	@Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        if (getIntent().getBooleanExtra("EXIT", false)) 
        {
        	 finish();
        }
        else
        {
        	try
            {
                appVersionNo = this.getPackageManager().getPackageInfo(this.getPackageName(), 0).versionName;
            }
            catch (NameNotFoundException e)
            {
                //System.out.println("Version Error::"+e.getMessage());
            }
	        count=0;
	        SplashHandler mHandler = new SplashHandler();        
	        setContentView(R.layout.activity_splash);        
	        Message msg = new Message();       
	        msg.what = 0;        
	        mHandler.sendMessageDelayed(msg, 3000);
        }
	}
	
	 private class SplashHandler extends Handler {
		  public void handleMessage(Message msg){
			  super.handleMessage(msg);
			  checkVersion();
			  //showDisclaimer();			  
		  }
	 }
	 
	 public void showDisclaimer(){
		 count=1;
		 setContentView(R.layout.activity_main);
		 
		 Button acceptButton=(Button)findViewById(R.id.AcceptButton);
		 acceptButton.setOnClickListener(new View.OnClickListener(){        	
	        	
				public void onClick(View v) {
					Intent mainMenuIntent=new Intent (mainScreen.this, mainMenu.class);
					startActivity(mainMenuIntent);
					
				}    	    	
		    });
		 
		        Button rejectButton= (Button)findViewById(R.id.RejectButton);
		        rejectButton.setOnClickListener(new OnClickListener() {		 		
		 		public void onClick(View v) {
		 			System.exit(0);
			    	  finish();	   
		 		}
		 	});
	 }	 
	 
	
	/*@Override
		public boolean onPrepareOptionsMenu(Menu menu) {
			menu.clear();
			MenuInflater inflater=getMenuInflater();
			if (count==1){
				inflater.inflate(R.menu.disclaimer, menu); 
			}else{
				menu.removeGroup(R.menu.disclaimer);
			}			
			return true;			
		}*/
	
	
	 /*@Override
		public boolean onOptionsItemSelected(MenuItem item) {
			int menuId=item.getItemId();
			if(menuId==R.id.Accept){
				//Toast.makeText(getBaseContext(), "Accept Chosen", Toast.LENGTH_LONG).show();
				Intent mainMenuIntent=new Intent (mainScreen.this, mainMenu.class);
				startActivity(mainMenuIntent);
			}
			if(menuId==R.id.Reject){
				//Toast.makeText(getBaseContext(), "Reject Selected", Toast.LENGTH_LONG).show();
				
				AlertDialog alertDialog = new AlertDialog.Builder(mainScreen.this).create();
				alertDialog.setTitle("EXIT...");
				alertDialog.setIcon(R.drawable.icon);
				alertDialog.setMessage("Do you want to exit");			
				alertDialog.setButton("Yes", new DialogInterface.OnClickListener() {
				      public void onClick(DialogInterface dialog, int which) {
				    	  //Toast.makeText(getBaseContext(), "Clicked Yes", Toast.LENGTH_LONG).show();
				    	  //here you can add functions
				    	  System.exit(0);
				    	  finish();	    	  	
				 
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
			return false;		
		}	*/
	 
	 @Override
		public boolean onKeyDown(int keyCode, KeyEvent event) {
			// TODO Auto-generated method stub
			if(keyCode==event.KEYCODE_BACK && event.getRepeatCount()==0){
				Log.d("Back Pressed","2 Back Key is pressed");				
			}
			return false;
		}
	 
	 public String getVersionNo()
     {
         //return "1.0";
    	 //System.out.println("Application Version No:: "+appVersionNo);
    	 return appVersionNo;
     }
	
	 public void checkVersion()
	 {
		 SharedPreferences versionInfoPrefs = PreferenceManager.getDefaultSharedPreferences(this);
		 if(versionInfoPrefs.contains("VersionNo"))
		 {
			 versionNo = versionInfoPrefs.getString("VersionNo", null);
			 if(versionNo.equals(getVersionNo()))
			 {
				 //showMainMenu();
				 showDisclaimer();
			 }
			 else
			 {	
				 setContentView(R.layout.main_menu);
				 clearSharePreferenceData();
				 
				 SharedPreferences.Editor editor = versionInfoPrefs.edit();
		    	 String versionNumber = getVersionNo();
		    	 //System.out.println("Version Number when New version replaced Old version:: "+versionNumber);
		         editor.putString("VersionNo", versionNumber);
		         editor.commit();
		         
				 showAlert("You have Installed another Version,Kindly Register!", mainScreen.this);
			 }
		 }
		 else
		 {
	    	 SharedPreferences.Editor editor = versionInfoPrefs.edit();
	    	 String versionNumber = getVersionNo();
	    	 //System.out.println("Version Number in saveVersionNo():: "+versionNumber);
	         editor.putString("VersionNo", versionNumber);
	         editor.commit();
	         
	         //showMainMenu();
	         showDisclaimer();
		 }
	 }
	 
	public void showAlert(String message,Activity a)
    {
    	AlertDialog alertDialog = new AlertDialog.Builder( a ).create();
		alertDialog.setTitle("MM-PC");		
		alertDialog.setMessage(message);
		if(message.equals("You have Installed another Version,Kindly Register!"))
		{
			alertDialog.setButton("Ok", new DialogInterface.OnClickListener() {
			      public void onClick(DialogInterface dialog, int which) {
			    	  //Toast.makeText( a, "Clicked Yes", Toast.LENGTH_LONG).show();
			    	  dialog.dismiss();
			    	  //showDisclaimer();
			    	  Intent mainMenuIntent=new Intent (mainScreen.this, mainMenu.class);
					  startActivity(mainMenuIntent);
			    	  
			      } 
			});
			alertDialog.show();
		}
    }
	
	public void clearSharePreferenceData()
	{
		 SharedPreferences chckRegnPrefs = PreferenceManager.getDefaultSharedPreferences(this);
		 chckRegnPrefs.edit().remove("Registered").commit();
		 
		 SharedPreferences app_preferences1 = 	PreferenceManager.getDefaultSharedPreferences(this);
		 app_preferences1.edit().remove("counter").commit();
		 
		 SharedPreferences app_preferences = 	PreferenceManager.getDefaultSharedPreferences(this);
		 app_preferences.edit().remove("counter").commit();
		 
		 SharedPreferences userInfoPrefs = PreferenceManager.getDefaultSharedPreferences(this);
		 userInfoPrefs.edit().remove("Name").commit();
		 userInfoPrefs.edit().remove("Branch").commit();
		 userInfoPrefs.edit().remove("Pincode").commit();
		 userInfoPrefs.edit().remove("State").commit();
		 userInfoPrefs.edit().remove("PinNo").commit();
		 userInfoPrefs.edit().remove("Model").commit();
		 userInfoPrefs.edit().remove("ModelNo").commit();
		 
		 SharedPreferences unlockKeyPrefs = PreferenceManager.getDefaultSharedPreferences(this);
		 unlockKeyPrefs.edit().remove("UnlockKey").commit();
	}	
	
	
}
