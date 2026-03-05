package com.datacom.mmpc;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.SharedPreferences.Editor;

public class AppPreferences {
	private SharedPreferences appSharedPrefs;
    private Editor prefsEditor;
    public int AppPrefs_counter1;
    
    public AppPreferences(Context context)
    {
    	/*System.out.print(" context is : "+context);
        this.appSharedPrefs = context.getSharedPreferences("counter",0);
        this.prefsEditor = appSharedPrefs.edit();*/
    }
    
    public void addCounter(){
//    	AppPrefs_counter1 = appSharedPrefs.getInt("counter", 0);
	     SharedPreferences.Editor prefsEditor=appSharedPrefs.edit();	
		 prefsEditor.putInt("counter1", AppPrefs_counter1++);		 
	     prefsEditor.commit();    	
    }
    
    public int getcounter(){   	
    	
		return AppPrefs_counter1;    	
    }

	
}
