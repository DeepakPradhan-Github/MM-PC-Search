package com.datacom.mmpc;

import java.util.ArrayList;
import java.util.List;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.res.Resources;
import android.graphics.BitmapFactory;
import android.net.Uri;
import android.os.Bundle;
import android.preference.PreferenceManager;
import android.util.Log;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.widget.AdapterView;
import android.widget.GridView;
import android.widget.TextView;
import android.widget.AdapterView.OnItemClickListener;

import com.datacom.mmpc.AppInfoAdapter.ViewHolder;
import com.datacom.reader.Reader;

public class mainMenu extends Activity {
	private int counter;
	public int value;
	int value1=0;	
	private GridView mGridMain1;
	//private int counter1;
	TextView tv1, tv;
	boolean register;
	
	
	@Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);  
        setContentView(R.layout.main_menu);
        
        //saveVersionNo();
        //checkVersion();
        showMainMenu();
	}
	
	public void showMainMenu() {
		// TODO Auto-generated method stub
//	SharedPreferences versionInfoPrefs = PreferenceManager.getDefaultSharedPreferences(this);	
//	versionNo = versionInfoPrefs.getString("VersionNo", null);	
		
	
	 SharedPreferences chckRegnPrefs = PreferenceManager.getDefaultSharedPreferences(this);
	//if(chckRegnPrefs.contains("Registered"))
	
	register=chckRegnPrefs.getBoolean("Registered", false);
	//System.out.println("Printing regsiter "+register);
		
	SharedPreferences app_preferences1 = 	PreferenceManager.getDefaultSharedPreferences(this);
	//if(app_preferences1.contains("counter"))
	
    counter = app_preferences1.getInt("counter", counter);
    SharedPreferences.Editor editor = app_preferences1.edit();		
    //System.out.println(">> Printing Value counter1 on showMainMenu "+counter);
	editor.putInt("counter", ++counter);
    editor.commit(); // Very important
    
		
		
		
	//System.out.println(">> Printing Value counter1 on showMainMenu "+counter);
	 
		if(counter<=3)
		{
			if(register==false){
			value=0;	
			//Toast.makeText(mainMenu.this, "Application started "+counter1 , Toast.LENGTH_LONG).show();						
			setContentView(R.layout.main_menu);
		    mGridMain1 = (GridView)findViewById(R.id.gvMain1);
		    Resources res = getResources();
		    List<AppInfo> listAppInfo = new ArrayList<AppInfo>();
		    listAppInfo.add(new AppInfo(BitmapFactory.decodeResource(res, R.drawable.register), "Register"));
		    listAppInfo.add(new AppInfo(BitmapFactory.decodeResource(res, R.drawable.unlock_app), "Unlock App"));
		  //  listAppInfo.add(new AppInfo(BitmapFactory.decodeResource(res, R.drawable.con_tinue), "Continue"));
		    listAppInfo.add(new AppInfo(BitmapFactory.decodeResource(res, R.drawable.buy_now), "Buy Now"));
		    listAppInfo.add(new AppInfo(BitmapFactory.decodeResource(res, R.drawable.update), "Update Subscription"));	
		    listAppInfo.add(new AppInfo(BitmapFactory.decodeResource(res, R.drawable.exit), "Exit"));
		      
		    mGridMain1.setAdapter(new AppInfoAdapter(this, listAppInfo));
		    mGridMain1.setOnItemClickListener(mItemClickListener); // add a ItemClickListener
			}
		}
		if(counter>3) 
		{	
			if(register==false){
			value=1;
			//Toast.makeText(mainMenu.this, "Application started "+counter1, Toast.LENGTH_LONG).show();			
			setContentView(R.layout.main_menu);
			mGridMain1 = (GridView)findViewById(R.id.gvMain1);
		    Resources res = getResources();
		    tv1=(TextView)findViewById(R.id.mywidget1);
		    tv1.setSelected(true);
		    List<AppInfo> listAppInfo = new ArrayList<AppInfo>();
		    listAppInfo.add(new AppInfo(BitmapFactory.decodeResource(res, R.drawable.register), "Register"));
		    listAppInfo.add(new AppInfo(BitmapFactory.decodeResource(res, R.drawable.unlock_app), "Unlock App"));			    
		    listAppInfo.add(new AppInfo(BitmapFactory.decodeResource(res, R.drawable.buy_now), "Buy Now"));
		    listAppInfo.add(new AppInfo(BitmapFactory.decodeResource(res, R.drawable.update), "Update Subscription"));
		    listAppInfo.add(new AppInfo(BitmapFactory.decodeResource(res, R.drawable.exit), "Exit"));
		      
		    mGridMain1.setAdapter(new AppInfoAdapter(this, listAppInfo));
		    mGridMain1.setOnItemClickListener(mItemClickListener); // add a ItemClickListener
			}
		}
		
		if(register==true){
			{
			value=2;
			setContentView(R.layout.main_menu);
			mGridMain1 = (GridView)findViewById(R.id.gvMain1);
		    Resources res = getResources();
		    tv1=(TextView)findViewById(R.id.mywidget1);
		    tv1.setSelected(true);
		    List<AppInfo> listAppInfo = new ArrayList<AppInfo>();
		    listAppInfo.add(new AppInfo(BitmapFactory.decodeResource(res, R.drawable.con_tinue), "Continue"));
		    listAppInfo.add(new AppInfo(BitmapFactory.decodeResource(res, R.drawable.get_version), "Get Latest Version"));
		    listAppInfo.add(new AppInfo(BitmapFactory.decodeResource(res, R.drawable.exit), "Exit"));
		    //Changed by Pawan for search functionality.
		    listAppInfo.add(new AppInfo(BitmapFactory.decodeResource(res, R.drawable.exit), "Search"));
		    mGridMain1.setAdapter(new AppInfoAdapter(this, listAppInfo));
		    mGridMain1.setOnItemClickListener(mItemClickListener); // add a ItemClickListener
			}
		}
		
		//Changed by Pawan on 07-01-12 to take action on click of exit button.start
//        Button mainMenuExitBtn = (Button)findViewById(R.id.mainMenuExitBtn);
//        mainMenuExitBtn.setOnClickListener(new OnClickListener() {
// 		
// 		@Override
// 		public void onClick(View v) {
// 			try
// 			{
// 				//showAlert("Do you want to exit");
// 				showExitMsg();
// 			}
// 			catch(Exception e)
// 			{
// 				e.printStackTrace();
// 			}
// 		}
//        }); 
        //Changed by Pawan on 07-01-12 to take action on click of exit button.end
        
	}
	
	private OnItemClickListener mItemClickListener = new OnItemClickListener() {

		@Override
		public void onItemClick(AdapterView<?> parent, View view, int pos, long id) {
			ViewHolder holder = (ViewHolder)view.getTag();
			if(holder == null) {
				
				return;
			}
			else if(value==0)
			{
				if(pos==0){
					//Toast.makeText(mainMenu.this, "Clicked Register", Toast.LENGTH_LONG).show();
					Intent reister_intent=new Intent(mainMenu.this, register.class);
					startActivity(reister_intent);
					overridePendingTransition  (R.anim.right_slide_in, R.anim.right_slide_out);
				}else if(pos==1){
					//Toast.makeText(mainMenu.this, "Clicked Unlock App", Toast.LENGTH_LONG).show();
					Intent unlock_intent=new Intent(mainMenu.this, unlockApp.class);
					startActivity(unlock_intent);
					overridePendingTransition  (R.anim.right_slide_in, R.anim.right_slide_out);					
				}
				/*else if(pos==2){
					//Toast.makeText(mainMenu.this, "Clicked Continue", Toast.LENGTH_LONG).show();					
					SharedPreferences app_preferences=getSharedPreferences("counter", 0);
					counter = app_preferences.getInt("counter", 0);						
					SharedPreferences.Editor editor = app_preferences.edit();
					counter = app_preferences.getInt("counter", ++counter);
					app_preferences.edit().commit();
//				    editor.putInt("counter", ++counter);					    
			        editor.commit(); // Very important 
			        
			        //System.out.println("Printing Counter on continue Clicked "+counter);  			        
			        //Toast.makeText(mainMenu.this, "Continue Clicked "+counter, Toast.LENGTH_LONG).show();	
			        
			        Intent mmpc=new Intent(mainMenu.this, mmpc.class);
			        startActivity(mmpc);
			        overridePendingTransition  (R.anim.right_slide_in, R.anim.right_slide_out);					
				}*/
				else if(pos==2){
					//Toast.makeText(mainMenu.this, "Clicked Buy Now", Toast.LENGTH_LONG).show();						
					Intent buynow_intent=new Intent(mainMenu.this, buyNow.class);
			        startActivity(buynow_intent);
			        overridePendingTransition  (R.anim.right_slide_in, R.anim.right_slide_out);						
				}else if(pos==3){
					//Toast.makeText(mainMenu.this, "Clicked Update Subscription", Toast.LENGTH_LONG).show();
					Intent buynow_intent=new Intent(mainMenu.this, updateSubscription.class);
			        startActivity(buynow_intent);
			        overridePendingTransition  (R.anim.right_slide_in, R.anim.right_slide_out);						
				}else if(pos==4){
					try
		 			{
		 				//showAlert("Do you want to exit");
		 				showExitMsg();
		 			}
		 			catch(Exception e)
		 			{
		 				e.printStackTrace();
		 			}
				}
			}
			else if(value==1)
			{
				if(pos==0){
					//Toast.makeText(mainMenu.this, "Clicked Register", Toast.LENGTH_LONG).show();
					Intent reister_intent=new Intent(mainMenu.this, register.class);
					startActivity(reister_intent);
					overridePendingTransition  (R.anim.right_slide_in, R.anim.right_slide_out);
				}else if(pos==1){
					//Toast.makeText(mainMenu.this, "Clicked Unlock App", Toast.LENGTH_LONG).show();
					Intent unlock_intent=new Intent(mainMenu.this, unlockApp.class);
					startActivity(unlock_intent);
					overridePendingTransition  (R.anim.right_slide_in, R.anim.right_slide_out);
				}else if(pos==2){
					//Toast.makeText(mainMenu.this, "Clicked Buy Now", Toast.LENGTH_LONG).show();						
					Intent buynow_intent=new Intent(mainMenu.this, buyNow.class);
			        startActivity(buynow_intent);
			        overridePendingTransition  (R.anim.right_slide_in, R.anim.right_slide_out);
				}else if(pos==3){
					//Toast.makeText(mainMenu.this, "Clicked Update Subscription", Toast.LENGTH_LONG).show();
					Intent buynow_intent=new Intent(mainMenu.this, updateSubscription.class);
			        startActivity(buynow_intent);
			        overridePendingTransition  (R.anim.right_slide_in, R.anim.right_slide_out);
				}else if(pos==4){
					try
		 			{
		 				//showAlert("Do you want to exit");
		 				showExitMsg();
		 			}
		 			catch(Exception e)
		 			{
		 				e.printStackTrace();
		 			}
				}
		    }else if(value==2){
		    	if(pos==0){
					//Toast.makeText(mainMenu.this, "Clicked Continue", Toast.LENGTH_LONG).show();
					Intent mmpc=new Intent(mainMenu.this, mmpc.class);
			        startActivity(mmpc);
			        overridePendingTransition  (R.anim.right_slide_in, R.anim.right_slide_out);	
				}else if(pos==1){
					
					checkLatestVersion();					
				}else if(pos==2){
					try
		 			{
		 				//showAlert("Do you want to exit");
		 				showExitMsg();
		 			}
		 			catch(Exception e)
		 			{
		 				e.printStackTrace();
		 			}
				}
		    	//Changed by Pawan for search.start
				else if(pos==3){
					try
		 			{
						Intent searchTestActivity =new Intent(mainMenu.this, SearchTestActivity.class);
				        startActivity(searchTestActivity);
				        overridePendingTransition  (R.anim.right_slide_in, R.anim.right_slide_out);	
		 			}
		 			catch(Exception e)
		 			{
		 				e.printStackTrace();
		 			}
				}
		    	//Changed by Pawan for search.end
		    }
	}
 };

@Override
	public boolean onPrepareOptionsMenu(Menu menu) {
		menu.clear();
		MenuInflater inflater=getMenuInflater();		
		inflater.inflate(R.menu.exit, menu);
		
		return true;
	}

protected void checkLatestVersion() {
	try
	{	
		String url = "http://www.datacompwebtech.com/checkversionandroid.asp?product=PC&version=6.0.0"; 	
		Intent i = new Intent(Intent.ACTION_VIEW); 	
		i.setData(Uri.parse(url)); 	
		startActivity(i); 
	}
	catch(Exception error)
	{
	////System.out.println("Caught Exception: " + error.toString());
	}	
}

@Override
	public boolean onOptionsItemSelected(MenuItem item) {
		int menuId=item.getItemId();		
		if (menuId==R.id.Exit){
			//Toast.makeText(getBaseContext(), "Exit Selected", Toast.LENGTH_LONG).show();
			
		/*	AlertDialog alertDialog = new AlertDialog.Builder(mainMenu.this).create();
			alertDialog.setTitle("EXIT APPLICATION..");
			alertDialog.setIcon(R.drawable.icon);
			alertDialog.setMessage("Do you want to exit");			
			alertDialog.setButton("Yes", new DialogInterface.OnClickListener() {
			      public void onClick(DialogInterface dialog, int which) {
			    	  //Toast.makeText(getBaseContext(), "Clicked Yes", Toast.LENGTH_LONG).show();
			    	  //here you can add functions
//			    	  System.exit(0);
//			    	  finish();
			    	  /*ActivityManager am = (ActivityManager) mainMenu.this.getSystemService(ACTIVITY_SERVICE);
			    	    List<ActivityManager.RunningTaskInfo> taskInfo = am.getRunningTasks(1); 
			    	    ComponentName componentInfo = taskInfo.get(0).topActivity;
			    	    am.restartPackage(componentInfo.getPackageName());		*/
			    /*	  Intent intent=new Intent(mainMenu.this, mainScreen.class);
			    	  intent.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);
			    	  intent.putExtra("EXIT", true);
			    	  startActivity(intent);			    	  
			   } 
		/*	});
			alertDialog.setButton2("No", new DialogInterface.OnClickListener() {
			      public void onClick(DialogInterface dialog, int which) {
			    	  //Toast.makeText(getBaseContext(), "Clicked No", Toast.LENGTH_LONG).show();
			       //here you can add functions
			 
			    } 
			});
			alertDialog.show();      */
		showExitMsg();
		}
		return false;	
	}

	@Override
	public boolean onKeyDown(int keyCode, KeyEvent event) {
	// TODO Auto-generated method stub
		if(keyCode==event.KEYCODE_BACK && event.getRepeatCount()==0){
			showExitMsg();		
		}
		return false;
	}
	
	public void showExitMsg()
	{	
		Log.d("Back Pressed","2 Back Key is pressed");
		AlertDialog alertDialog = new AlertDialog.Builder(mainMenu.this).create();
		alertDialog.setTitle("EXIT APPLICATION..");
		alertDialog.setIcon(R.drawable.exit);
		alertDialog.setMessage("Do you want to exit"); 
		alertDialog.setButton("Yes", new DialogInterface.OnClickListener()
		{
			public void onClick(DialogInterface dialog, int which)
			{		
				Intent intent=new Intent(mainMenu.this, mainScreen.class);
				intent.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);
				intent.putExtra("EXIT", true);
				startActivity(intent);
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
	
	//Changed by Pawan on 07-01-12 to show "Exit" Alert.start
//	private void showAlert(String msg)
//	{
//		AlertDialog alertDialog = new AlertDialog.Builder(mainMenu.this).create();
//		alertDialog.setTitle("EXIT APPLICATION..");
//		alertDialog.setIcon(R.drawable.icon);
//		alertDialog.setMessage(msg);			
//		alertDialog.setButton("Yes", new DialogInterface.OnClickListener()
//		{
//		      public void onClick(DialogInterface dialog, int which)
//		      {
//		    	  Intent intent=new Intent(mainMenu.this, mainScreen.class);
//		    	  intent.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);
//		    	  intent.putExtra("EXIT", true);
//		    	  startActivity(intent);			    	  
//		      } 
//		});
//		alertDialog.setButton2("No", new DialogInterface.OnClickListener() {
//		      public void onClick(DialogInterface dialog, int which) {
//		    } 
//		});
//		alertDialog.show(); 
//	}
	//Changed by Pawan on 07-01-12 to show "Exit" Alert.end
	
}
 

	
