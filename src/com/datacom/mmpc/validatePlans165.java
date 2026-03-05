package com.datacom.mmpc;

import java.util.ArrayList;
import java.util.Vector;
import android.app.Activity;
import android.app.AlertDialog;
import android.app.Dialog;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.preference.PreferenceManager;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.ContextThemeWrapper;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.WindowManager;
import android.view.View.OnClickListener;
import android.view.View.OnFocusChangeListener;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.Spinner;
import android.widget.TextView;
import com.datacom.reader.Reader;
import com.datacom.special.plan165;

public class validatePlans165 extends Activity implements OnFocusChangeListener, TextWatcher{
	private View currentView,backView165;
	private boolean stopValidation;
	private String alertMessage;
	private int onOKItemID;
	private double TrRate,TrRate1;
	//private UserDetails userDetails;
	public static UserDetails userDetails;
	public static int planNumber;
	private String dabSUM;
	private String TRSA;
	private String DSA;
	private double termRiderSUM;
	private String result;
	
	
	
	@Override
	protected void onCreate(Bundle savedInstanceState){
		super.onCreate(savedInstanceState);
		setContentView(R.layout.plan165);
		this.getWindow().setSoftInputMode(WindowManager.LayoutParams.SOFT_INPUT_STATE_HIDDEN); // Created for soft keyboard not to display while launching
		backView165=(LinearLayout)findViewById(R.id.plan165L1);
		setPlanFormValues();
		planMode();	
		
		//Changed by Pawan on 09-01-12 to calculate commission.start
        Button calPlan165Btn = (Button)findViewById(R.id.calPlan165Btn);
        calPlan165Btn.setOnClickListener(new OnClickListener() {
 		
 		@Override
 		public void onClick(View v) 
 		{
 			try
 			{
 				calculatePremium(); 				
 			}
 			catch(Exception e)
 			{
 				e.printStackTrace();
 			}
 		}
        }); 
        //Changed by Pawan on 09-01-12 to calculate commission.end
	}	

	private void setPlanFormValues() {
		// TODO Auto-generated method stub
		
		Intent intent=getIntent();
		Bundle planSlected=intent.getExtras();
		planNumber=planSlected.getInt("PlanNumber");
		
		EditText editField1=(EditText)findViewById(R.id.plan165nameEditField);
		editField1.setOnFocusChangeListener(this);		
		
		editField1=(EditText)findViewById(R.id.plan165ageEditField);
		editField1.setOnFocusChangeListener(this);
		editField1.addTextChangedListener(this);
		
		editField1=(EditText)findViewById(R.id.plan165termEditField);
		editField1.setOnFocusChangeListener(this);
		editField1.addTextChangedListener(this);
	
		editField1=(EditText)findViewById(R.id.plan165MonPreEditField);
		editField1.setOnFocusChangeListener(this);
		editField1.addTextChangedListener(this);
		
		editField1=(EditText)findViewById(R.id.plan165DeathSumEditField);
		editField1.setOnFocusChangeListener(this);
//		editField1.addTextChangedListener(this);
		
		editField1=(EditText)findViewById(R.id.plan165dabEditField);
		editField1.setOnFocusChangeListener(this);
		
		editField1=(EditText)findViewById(R.id.plan165TermRiderSAEditField);
		editField1.setOnFocusChangeListener(this);		
		
//		Spinner spinner=(Spinner)findViewById(R.id.premiumModeSelection);
// 		spinner.setOnItemSelectedListener(this); 
		
	}

	private void planMode() {
		// TODO Auto-generated method stub
		ArrayList PremiumModes=new ArrayList();	
		Spinner spinner = (Spinner) findViewById(R.id.plan165premiumModeSelection);
		{
            PremiumModes.add("All");
            PremiumModes.add("Yearly");
            PremiumModes.add("Half-Yearly");
            PremiumModes.add("Quarterly");
            PremiumModes.add("Monthly");
            ArrayAdapter<String> spinnerArrayAdapter = new ArrayAdapter<String>(this,   android.R.layout.simple_spinner_item,PremiumModes);
 	        spinnerArrayAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item); 
 	        spinner.setAdapter(spinnerArrayAdapter);
        }			
		
	}

	@Override
	public void onFocusChange(View v, boolean hasFocus) {
		// TODO Auto-generated method stub
		
		currentView = v;		
				
		if(hasFocus==true && stopValidation==false){
			checkEmptyFields(v,false,false);
		}
		else if(hasFocus==false && stopValidation==false){		
			checkEmptyFields(v,true,true);
		}		
	}
	
	private boolean checkNameEmptyFields() {		
		if(getFieldData(R.id.plan165nameEditField).equals(""))
		{
			showAlertDialog(0,R.id.plan165nameEditField,"Name cannot be empty");						
			return true;
		}
		return false;
	}

	private boolean checkAgeEmptyFields() {		
	    if(getFieldData(R.id.plan165ageEditField).equals(""))
		{
			showAlertDialog(1,R.id.plan165ageEditField,"Age Field Cannot be empty");
			return true;
		}else if(Integer.parseInt(getFieldData(R.id.plan165ageEditField))<12){
			showAlertDialog(2,R.id.plan165ageEditField,"Age cannot be less than "+12);
			return true;
		}else if(Integer.parseInt(getFieldData(R.id.plan165ageEditField))>60){
			showAlertDialog(3,R.id.plan165ageEditField,"Age cannot be greater than "+60);
			return true;
		}
		return false;
	}
	
/*	private boolean checkTermEmptyFields()
	{
		String fieldData = getFieldData(R.id.plan165termEditField);
		if(fieldData.equals("")){
			showAlertDialog(4,R.id.plan165termEditField,"Term cannot be empty");
			return true;
		}else{
			boolean validationError=checkTermValidation(fieldData,true);
			if(validationError==true){		
					return true;			
			}
		}
		return false;
	}*/
	
	private boolean checkTermEmptyFields()
	{
		String fieldData = getFieldData(R.id.plan165termEditField);
		if(fieldData.equals("")){
			showAlertDialog(4,R.id.plan165termEditField,"Term cannot be empty");
			return true;
		}else if (!(fieldData.equals(""))){
			boolean validationError= checkTermValidation(fieldData,true);
			//System.out.println("Finsished doing CheckValidation");
//					return true;			
		}
		//System.out.println("Outside bracket of checkterm empty field");
		return false;
	}
	
	private boolean checkTermValidation(String termData,boolean displayError) {
		boolean foundError=false;
		int term=Integer.parseInt(termData);
		//System.out.println("Printing checkTermValidation input term "+term);		
		
		int value=Integer.parseInt(getFieldData(R.id.plan165termEditField));
		//System.out.println("Printing checkTermValidation input Value "+value);
		{
			int age=Integer.parseInt(getFieldData(R.id.plan165ageEditField));
			//System.out.println("Printing checkTermValidation input age "+age);
			
			plan165 plan165;
			plan165 plan165specialPlan=new plan165(this);
//			if(age>=10 && age<=35){
			if(age>=12 && age<=35){
				if(!(value>=10 && value<=35)){
					if(displayError==true){
						showAlertDialog(9, R.id.plan165termEditField, "Please Enter Term between 10 to 35");
					}	
				}
				return true;
			}else if(age==60){
				if (!(value==10)){
					if(displayError==true){
						showAlertDialog(10, R.id.plan165termEditField, "Please Enter Term 10");
					}
				}	
				return true;
			}else if(term<10 || term>Integer.parseInt(plan165specialPlan.getTerm(age))){				
				if(displayError==true){
				showAlertDialog(11, R.id.plan165termEditField, "Please Enter Term between 10 to "+plan165specialPlan.getTerm(age));
				}
				return true;
			}
		}
		//System.out.println("Outside bracket of check term validation field");
		return foundError;
	}
	
	
	
	
	
	/*private boolean checkTermEmptyFields() {		
		String fieldData = getFieldData(R.id.termEditField);
			if(fieldData.equals(""))
		{
			showAlertDialog(4,R.id.plan165termEditField,"Term cannot be empty");				
			return true;
		}else{
			boolean validationError=checkTermValidation(fieldData,true);
			if(validationError==true){		
					return true;			
			}
		}	
		return false;
	}*/
	
	private boolean checkMonPreEmptyFields() {
		String fieldData = getFieldData(R.id.plan165MonPreEditField);
		int age=Integer.parseInt(getFieldData(R.id.plan165ageEditField));
		if(getFieldData(R.id.plan165MonPreEditField).equals(""))		{
			showAlertDialog(5,R.id.plan165MonPreEditField,"Monthly Premium cannot be empty");				
			return true;
		}else if (cheqSumMultiple(50,Long.parseLong(fieldData))){
			showAlertDialog(12, R.id.plan165MonPreEditField, "Please Enter Monthly Premium in multiples of 50");
			//System.out.println("Finsished doing CheckValidation");
			return true;
			
			}else{
					if (Long.parseLong(fieldData)>99999999){			
							showAlertDialog(13, R.id.plan165MonPreEditField, "Monthly Premium cannot be more than 99999999");
							return true;
						}
						if(age<=49){
							if(Integer.parseInt(fieldData)<250){
								showAlertDialog(14, R.id.plan165MonPreEditField, "Monthly Premium Min. Amt is 250");
								return true;							
							}
						}else {
							if(Integer.parseInt(fieldData)<400){
							showAlertDialog(15, R.id.plan165MonPreEditField, "Monthly Premium Min. Amt is 400");
							return true;					
						}							
					}			
				//System.out.println("Outside bracket of checkterm empty field");
				return false;
			}
	}	
	
	private boolean checkDabSAEmptyFields() {		
		String sa=getFieldData(R.id.plan165DeathSumEditField);
		String fieldData1=getFieldData(R.id.plan165dabEditField);
		//System.out.println("Priting DAB SA"+fieldData1);
		/*if(getFieldData(R.id.plan165dabEditField).equals(""))
		{
//			setlabelFieldData(R.id.plan165dabEditField, "0");
//			showAlertDialog(7,R.id.plan165dabEditField,"DAB SA cannot be empty");				
			return true;
		}else */if ((!(fieldData1.equals(""))) && (!(sa.equals("")))){					
//					if (Long.parseLong(fieldData1)>Long.parseLong(sa)){
					if(Long.parseLong(fieldData1)>Long.parseLong(sa)){
							showAlertDialog(16,R.id.plan165dabEditField,"DAB SA cannot be more than Death SA");
							return true;			
						}
					}	
				if(!(fieldData1.equals(""))){
					if (Long.parseLong(fieldData1)>5000000){					
						showAlertDialog(17,R.id.plan165dabEditField,"Max DAB SA is 5000000");
						return true;
					}
					if(Long.parseLong(fieldData1)<50000 && Long.parseLong(fieldData1)>0){
						showAlertDialog(18,R.id.plan165dabEditField,"Min DAB SA is 50000");
						return true;
					}				
				}		
		return false;
	}
	
	/*private boolean DABValidation(String sa){
		String fieldData1=getFieldData(R.id.plan165dabEditField);
		{
			if (Long.parseLong(fieldData1)>Long.parseLong(sa))		
			{
				showAlertDialog(16,R.id.plan165dabEditField,"DAB SA cannot be more than SA");
//            	showAlert("DAB Sum cannot be more than Sum Assured");
				return true;
			}

			if (Long.parseLong(fieldData1)>5000000)
			{
				showAlertDialog(176,R.id.plan165dabEditField,"Max DAB SA is 5000000");
//            	showAlert("Maximum DAB Sum is Rs.5000000");
				return true;
			}
		}
			{
			if(Long.parseLong(fieldData1)<50000){
        	 showAlertDialog(18,R.id.plan165dabEditField,"Min DAB SA is 50000");
        	 	return true;
			}
		}
		return false;		
	}*/
	
	private boolean checkEmptyFields(View v, boolean checkName,boolean checkFurther) {
	
		String fieldData="";
		LinearLayout linearLay=(LinearLayout)findViewById(R.id.plan165L2);		
		int currentItemIndex=linearLay.indexOfChild(v);
		
		if(checkName==true && findViewById(R.id.plan165nameEditField)!=null){
			//Leave Name Field, it will be checked when users selects any other Editable Field
			int nameIndex=linearLay.indexOfChild(findViewById(R.id.plan165nameEditField));
			if(nameIndex<=currentItemIndex){
				//Log.i("Focus","CheckName False--Name");
				if(checkNameEmptyFields())
				{			
					if(checkFurther==false){
						return true;
					}		
				}
			}
		}
		
		if(checkName==false && findViewById(R.id.plan165ageEditField)!=null && findViewById(R.id.plan165ageEditField).getVisibility()==View.VISIBLE){
			fieldData=getFieldData(R.id.plan165ageEditField);
			int ageIndex=linearLay.indexOfChild(findViewById(R.id.plan165ageEditField));
			if(ageIndex<currentItemIndex){
				//Log.i("Focus","CheckName False--Age");
				if(checkAgeEmptyFields())
				{
					if(checkFurther==false){
						return true;
					}	
				}
				else{
					String termRange=setTermRange(fieldData);
					try {
						//Log.i(termRange, termRange);
						
						if(termRange.equals(""))
						{
							setlabelFieldData(R.id.plan165termTextLabel,"");
						}else
						{
							setlabelFieldData(R.id.plan165termTextLabel, termRange);
						}
						TextView termED=(TextView)findViewById(R.id.plan165termTextLabel);
						termED.setText(termRange);
					} catch (Exception e) {
						e.printStackTrace();
					}
				}
				
			}
		}
		
		if(checkName==false && findViewById(R.id.plan165termEditField)!=null && findViewById(R.id.plan165termEditField).getVisibility()==View.VISIBLE){
			//	fieldData=getFieldData(R.id.termEditField);
				int termIndex=linearLay.indexOfChild(findViewById(R.id.plan165termEditField));
				if(checkName==false){
					if(termIndex<currentItemIndex){
						//Log.i("Focus","CheckName False--Term");
						if(checkTermEmptyFields())
						{
							if(checkFurther==false){
								return true;
							}	
						}
						
					}
				}
			}
		
		if(checkName==false && findViewById(R.id.plan165MonPreEditField)!=null && findViewById(R.id.plan165MonPreEditField).getVisibility()==View.VISIBLE){
			//	fieldData=getFieldData(R.id.termEditField);
				int monPreIndex=linearLay.indexOfChild(findViewById(R.id.plan165MonPreEditField));
				if(checkName==false){
					if(monPreIndex<currentItemIndex){
						//Log.i("Focus","CheckName False--Monthly Premium");
						if(checkMonPreEmptyFields())
						{
							if(checkFurther==false){
								return true;
							}	
						}
					}
				}
			}
		
		if(checkName==false && findViewById(R.id.plan165DeathSumEditField)!=null && findViewById(R.id.plan165DeathSumEditField).getVisibility()==View.VISIBLE){
			//	fieldData=getFieldData(R.id.termEditField);
				int deathSAIndex=linearLay.indexOfChild(findViewById(R.id.plan165DeathSumEditField));
				if(checkName==false){
					if(deathSAIndex<currentItemIndex){
						//Log.i("Focus","CheckName False--Death");
//						if(checkDeathSAEmptyFields())
						{
							if(checkFurther==false){
								return true;
							}	
						}
					}
				}
			}
		
		if(findViewById(R.id.plan165dabEditField)!=null && findViewById(R.id.plan165dabEditField).getVisibility()==View.VISIBLE){
			//	fieldData=getFieldData(R.id.termEditField);
				int dabIndex=linearLay.indexOfChild(findViewById(R.id.plan165dabEditField));
				//if(checkName==false)
				{
					if(dabIndex<=currentItemIndex){
						//Log.i("Focus","CheckName False--Dab");
						if(checkDabSAEmptyFields())
						{
							if(checkFurther==false){
								return true;
							}	
						}
					}
				}
			}
		
		if(findViewById(R.id.plan165TermRiderSAEditField)!=null && findViewById(R.id.plan165TermRiderSAEditField).getVisibility()==View.VISIBLE){
			//	fieldData=getFieldData(R.id.termEditField);
				int riderIndex=linearLay.indexOfChild(findViewById(R.id.plan165TermRiderSAEditField));
				//if(checkName==false)
				{	
					if(riderIndex<=currentItemIndex){
						//Log.i("Focus","CheckName False--Term Riders");
						if(!TRValidation())
						{
							if(checkFurther==false){
								return true;
							}	
						}
					}
				}
			}
		
		return false;
	}
	
	
	/*private boolean checkTermValidation(String termData,boolean displayError) {
		boolean foundError=false;
		int term=Integer.parseInt(termData);
		//System.out.println("Printing checkTermValidation input term "+term);		
		
		int value=Integer.parseInt(getFieldData(R.id.plan165termEditField));
		//System.out.println("Printing checkTermValidation input Value "+value);
		{
			int age=Integer.parseInt(getFieldData(R.id.plan165ageEditField));
			//System.out.println("Printing checkTermValidation input age "+age);
			plan165 plan165specialPlan=new plan165(this);
//			if(age>=10 && age<=35){
			if(age>=12 && age<=35){
				if(!(value>=10 && value<=35)){
					if(displayError==true){
						showAlertDialog(9, R.id.plan165termEditField, "Please Enter Term between 10 to 35 !");
					}	
				}
				return true;
			}else if(age==60){
				if (!(value==10)){
					if(displayError==true){
						showAlertDialog(10, R.id.plan165termEditField, "Please Enter Term 10 !");
					}
				}	
				return true;
			}else if(term<10 || term>Integer.parseInt(plan165specialPlan.getTerm(age))){
				int value1 =Integer.parseInt(plan165specialPlan.getTerm(age));
				//System.out.println("Printing plan165specialPlan.getTerm(age) "+value1);
				//System.out.println("Printing Integer.parseInt(plan165specialPlan.getTerm(age))+ " );
				if(displayError==true){
				showAlertDialog(11, R.id.plan165termEditField, "Please Enter Term between 10 to "+plan165specialPlan.getTerm(age)+" !");
				}
				return true;
			}
		}
		return false;	
		
		int term=Integer.parseInt(termData);
		//System.out.println("Printing checkTermValidation term "+term);
		{
			int age=Integer.parseInt(getFieldData(R.id.plan165ageEditField));
			int value=Integer.parseInt(getFieldData(R.id.plan165termEditField));
			//System.out.println("Printing checkTermValidation age "+age);
			plan165 plan165specialPlan=new plan165(this);
			if(value>=10 && value<=35){
				if(displayError==true){
				showAlertDialog(9, R.id.plan165termEditField, "Please Enter Term between 10 to 35 !");
				}
				return true;
			}else if(age==60){
				if(displayError==true){
				showAlertDialog(10, R.id.plan165termEditField, "Please Enter Term 10 !");
				}
				return true;
			}else if(term<10 || term>Integer.parseInt(plan165specialPlan.getTerm(age))){
				if(displayError==true){
				showAlertDialog(11, R.id.plan165termEditField, "Please Enter Term between 10 to "+plan165specialPlan.getTerm(age)+" !");
				}
				return true;
			}
		}
		return false;
		
	}*/	
	
	private String getFieldData(int editTextId) {
		String fieldData="";
		try {
			
			EditText editField=(EditText)findViewById(editTextId);
		
			if(editField.getVisibility() == View.VISIBLE)
				
			//if(editField != null)
			{				
					fieldData=editField.getText()+"";				
			//	//Log.i("Visible",editField.getText()+"");
			}else
			{
				fieldData = "0";
			//	//Log.i("InVisible","Field are not visible");
			}
		} catch (Exception e) {
			e.printStackTrace();
			//Log.i("Getfield Date","Exception Thrown");
		}
		return fieldData;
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
			ad=getAlert(alertMessage,R.id.plan165nameEditField);
			break;
		case 1:
			//Age is Empty
			ad=getAlert("Age Field Cannot be empty",R.id.plan165ageEditField);
			break;
		case 2:
			//Age is Less than minimum Age
			ad=getAlert("Age cannot be less than "+12, R.id.plan165ageEditField);
			break;
		case 3:
			//Age is greater than maximum Age
			ad=getAlert("Age cannot be greater than "+60, R.id.plan165ageEditField);
			break;
		case 4:
			//Term is Empty
			ad=getAlert("Term Field Cannot be empty ", R.id.plan165termEditField);
			break;
		case 5:
			//Montly Premium is Empty
			ad=getAlert("Monthly Premium Field Cannot be empty ", R.id.plan165MonPreEditField);
			break;
		case 6:
			//Death SA is Empty
			ad=getAlert("Death SA Field Cannot be empty ", R.id.plan165DeathSumEditField);
			break;
		case 7:
			//DAB SA is Empty
			ad=getAlert("DAB SA cannot be empty", R.id.plan165dabEditField);
			break;
		case 8:
			//Term Riders is Empty
			ad=getAlert("Term Riders cannot be empty", R.id.plan165TermRiderSAEditField);
			break;
		case 9:
			//Term is not equal to single term displayed along with TermLabel
			ad=getAlert(alertMessage, R.id.plan165termEditField);
			break;	
		case 10:
			//Term is not equal to single term displayed along with TermLabel
			ad=getAlert(alertMessage, R.id.plan165termEditField);
			break;
		case 11:
			//Term is not equal to single term displayed along with TermLabel
			ad=getAlert(alertMessage, R.id.plan165termEditField);
			break;
		case 12:
			//Term Mutiple of 50
			ad=getAlert(alertMessage, R.id.plan165MonPreEditField);
			break;
		case 13:
			//Term cannot be more than 99999999
			ad=getAlert(alertMessage, R.id.plan165MonPreEditField);
			break;
		case 14:
			//Term cannot be more than 99999999
			ad=getAlert(alertMessage, R.id.plan165MonPreEditField);
			break;
		case 15:
			//Term cannot be more than 99999999
			ad=getAlert(alertMessage, R.id.plan165MonPreEditField);
			break;
		case 16:
			//Term cannot be more than 99999999
			ad=getAlert(alertMessage, R.id.plan165dabEditField);
			break;
		case 17:
			//Term cannot be more than 99999999
			ad=getAlert(alertMessage, R.id.plan165dabEditField);
			break;
		case 18:
			//Term cannot be more than 99999999
			ad=getAlert(alertMessage, R.id.plan165dabEditField);
			break;			
		case 19:
			//Term cannot be more than 99999999
			ad=getAlert(alertMessage, R.id.plan165TermRiderSAEditField);
			break;			
		case 20:
			//Term cannot be more than 99999999
			ad=getAlert(alertMessage, R.id.plan165TermRiderSAEditField);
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
	 
	 private String getTermRangeOfPlan(int age)
	 {
	            if(age>= 12  && age<= 35 )
	            {               
	                return "Term (From 10 to 35)";
	            }
	            else if(age > 35 && age< 61)
	            {
	                if(age==60)
	                {                  
	                    return "Term (10)";
	                }else
	                {
	                    String termEnd = "Term (From 10 to "+getTermRangeof165(age)+")";
	                   
	                    if(!termEnd.equals(""))
	                    {
	                        return termEnd;
	                    }
	                }
	            }	        
	       return "";
	    }
	
	 public static String getTermRangeof165(int age) throws NullPointerException
	    {
	        try
	        {
	            String[] term = null;
	            if (age > 11) //Validate the age if not less than 12 according to the charts
	            {
	                if (age <= 30) //If age is below 30 then calculate the terms till 40 and fills the array
	                {
	                    term = new String[40 - 2];
	                    for (int i = 0, j = 3; i<(40-2);i++, j++)
	                    {
	                        term[i] = "" + (j);
	                        //// //System.out.println(i + " : " + term[i]);
	                    }
	                } 
	                else if (age > 30) //If age is ablove 30 then keep on decresing the terms as applicable.
	                {
	                    int c = 40;
	                    int len = (age - 30);
	                    len = c - len;
	                    term = new String[len-2];
	                    for (int i = 0, j = 3; i<(len-2); i++, j++)
	                    {
	                        term[i] = "" + (j);
	                        //// //System.out.println(i + " : " + term[i]);
	                    }
	                }
	                
	                String endTerm = "";
	                endTerm = term[term.length-1];

	                return endTerm;
	            } else
	            {
	                throw new NullPointerException();
	            }
	        } catch (NullPointerException e)
	        {
	            throw e;
	        }
	    }
	 
	 private String setTermRange(String ageTemp) {
			int age=0;
			String termRange="";
			{
				age=Integer.parseInt(ageTemp);
			}
			termRange=getTermRangeOfPlan(age);
			return termRange;
		}
	 
	 public void setlabelFieldData(int labelTextId,String value){
			try{
				TextView labelText=(TextView)findViewById(labelTextId);
				if(value!=null && !value.equals("")){
					labelText.setText(value);
				}
			}catch(Exception e){
				e.printStackTrace();
			}
			
		}
	 
	 private boolean cheqSumMultiple(int step,long sum)
	    {
			//System.out.println ("Inside Called Method of Cheque Mutliple of 5000");	
	        int i=0;       
	        boolean flag = false;       
	        while(i<sum)
	        {
	           i=i+step;
	        
	           if(i==sum)
	           {
	               flag=true;

	           }else
	           {
	              flag=false;
	           }
	        }
	        if(flag==false)
	        {
	            return true;
	        }else
	        {
	            return false;
	        }        
	    }

	@Override
	public void afterTextChanged(Editable s) 
	{		
		// TODO Auto-generated method stub
		String age=getFieldData(R.id.plan165ageEditField);
		if(age.equals(""))
		{
			EditText editField1=(EditText)findViewById(R.id.plan165termEditField);
			editField1.removeTextChangedListener(this);
			editField1.setText("");
			editField1.addTextChangedListener(this);
			
			showField(R.id.plan165dabEditField);
			showField(R.id.plan165dabTextLabel);
		}else
			{
				if((Integer.parseInt(getFieldData(R.id.plan165ageEditField)))<18)
				{
					removeField(R.id.plan165dabEditField);
					removeField(R.id.plan165dabTextLabel);
				}else 
				{
					showField(R.id.plan165dabEditField);
					showField(R.id.plan165dabTextLabel);
				}
			}
		
		
		if(currentView.equals(findViewById(R.id.plan165termEditField)))
		{			
			validateTerm();		         
		}
		
		if(currentView.equals(findViewById(R.id.plan165MonPreEditField))){
			//System.out.println("Current view is Monthly  Premium");
			String fieldData1=getFieldData(R.id.plan165MonPreEditField);			
			if(!fieldData1.equals("")){				
				String fielData2 = Long.toString((Long.parseLong(fieldData1))*250);				
				setlabelFieldData(R.id.plan165DeathSumEditField, fielData2);
				if(Long.parseLong(fielData2)<=5000000){
					if(Long.parseLong(fielData2)<50000){
						setlabelFieldData(R.id.plan165dabEditField, "0");
					}else{
						String fieldData3=Long.toString((Long.parseLong(fieldData1))*250);
						setlabelFieldData(R.id.plan165dabEditField, fieldData3);
					}					
				}else{
					setlabelFieldData(R.id.plan165dabEditField, "5000000");	
				}
			}else if (fieldData1.equals("")){
				setlabelFieldData(R.id.plan165DeathSumEditField, "0");				
			}
		}
		
		/*if(currentView.equals(findViewById(R.id.plan165DeathSumEditField))){
			//System.out.println("Current view is Death Sum Field");
			String fieldData1=getFieldData(R.id.plan165DeathSumEditField);
			if(fieldData1.equals("")){
				setlabelFieldData(R.id.plan165dabEditField, "0");
			}
		}	*/
	}		


	@Override
	public void beforeTextChanged(CharSequence s, int start, int count,
			int after) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void onTextChanged(CharSequence s, int start, int before, int count) {
		// TODO Auto-generated method stub
		
	}
	
	public void setEditFieldData(int editTextId,String value){
		try {
			EditText editField=(EditText)findViewById(editTextId);
			//if(value!=null && !value.equals("")){
				editField.setText(value);
		//	}
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	
	private void removeField(int id){
		View v=findViewById(id);
		if(v!=null){
			v.setVisibility(View.GONE);
		}
	}
	
	private void showField(int id){
		View v=findViewById(id);
		if(v!=null){
			v.setVisibility(View.VISIBLE);		
		}
	}
	
	private void validateTerm()
	{
		//System.out.println("Current view is Term");			
		validateTR();
	}	
		
	
	private void validateTR(){
		EditText editField=(EditText)findViewById(R.id.plan165termEditField);
		if(editField.getVisibility() == View.VISIBLE)
		{
			TrRate1=getTermRiderRate6(getFieldData(R.id.plan165ageEditField),getFieldData(R.id.plan165termEditField),"1");
            TrRate=getTermRiderRate6(getFieldData(R.id.plan165ageEditField),getFieldData(R.id.plan165termEditField),getFieldData(R.id.plan165termEditField));
		}else
        {
            TrRate = 0.0;
        }
		
		//System.out.println("Term Rider Rate :: "+TrRate);
		if(TrRate == 0.0)
		{
			//Log.i("Removed", "Term Rider Rate");
			removeField(R.id.plan165TermRiderSAEditField);
			removeField(R.id.plan165TermRiderSATextLabel);		
		}else
		{
			setEditFieldData(R.id.plan165TermRiderSAEditField, "");
			//Log.i("Show", "Term Rider Rate");
			showField(R.id.plan165TermRiderSAEditField);
			showField(R.id.plan165TermRiderSATextLabel);
		}		
	}
	
	private boolean TRValidation()
    {
		String trSA = getFieldData(R.id.plan165TermRiderSAEditField);
		//String monthlyPrem = getFieldData(R.id.plan165MonPreEditField);
		
         if(!trSA.equals(""))
         {
           long value1=Long.parseLong(trSA);
//
//            if(!plan_no.equals("162"))
//            {
//              if (Long.parseLong(trSA)>(Long.parseLong(monthlyPrem)*12))
//              {
//                  showAlertDialog(19, R.id.plan165TermRiderSAEditField, "Term Rider Sum cannot be more than Sum Assured");
//                  return true;
//              }
//            }

//              if(planNumber.equals("159"))
//              {
//                  if(Long.parseLong(trSA)>100000)
//                   {
//                      showAlert("Maximum Term Rider Sum is Rs.100000");
//                      return true;
//                   }
//              }
//              else
//              {
           if(Long.parseLong(trSA)>2500000)
           {
        	   showAlertDialog(19, R.id.plan165TermRiderSAEditField, "Maximum Term Rider Sum is Rs.2500000");
               return true;
           }
//              }           
           if(value1>0 && value1 <100000)
           {
        	   showAlertDialog(20, R.id.plan165TermRiderSAEditField, "Minimum Term Rider Sum is Rs."+100000);
               return true;
           }
           
         }
           return false;
    }
	
	public double getTermRiderRate6(String age,String term,String ppt)
    {
        String[] searchData=new String[]{term,ppt};
//        ////System.out.println("Termrider6 Age "+age);
//        ////System.out.println("Termrider6 Term "+term);
//        ////System.out.println("Termrider6 PPT "+ppt);

        int[] searchDataIndex=new int[]{0,1};      

        int[] requiredDataIndex=new int[]{2};

        Reader rd=new Reader(this,searchData, searchDataIndex, "props/TermRider6/tr6_"+age+".txt", true, requiredDataIndex);
        rd.searchData();
        Vector data=rd.getrequiredData();
        String[] dataTemp=null;//=(String[])data.elementAt(a);
        if(data.size()>0){
                try
                {
                   dataTemp=(String[])data.elementAt(0);
                  return Double.parseDouble(dataTemp[0]);
                }catch(Exception e)
                {
                    return 0.0D;
                }
        }
        return 0.0D;
    }
	
	private String getFieldSelectedData(int selectionFieldID) {
		String fieldData="";
		try {
			Spinner selectionField=(Spinner)findViewById(selectionFieldID);
			fieldData=selectionField.getSelectedItem()+"";
		} catch (Exception e) {
			e.printStackTrace();
		}
		return fieldData;
	}
	
	 public void addDataToHashTable()
	    {    
		 	//System.out.println("Inside addDataToHashTable");
//	    	 //Log.i(" PLAN no.",planNumber+"");
	    	 //Log.i(" PLAN no.",planNumber+"165");
	         //Log.i(" Age",getFieldData(R.id.plan165ageEditField)+"");
	         //Log.i(" Term",getFieldData(R.id.plan165termEditField)+"");
//	         //Log.i(" PPT",getFieldData(R.id.pptEditField)+"");
	         //Log.i(" Sum Assured",getFieldData(R.id.plan165dabEditField)+"");
	         //Log.i(" Mode",getFieldSelectedData(R.id.plan165premiumModeSelection)+"");
//	         //Log.i(" Returns",getFieldSelectedData(R.id.calculateReturnsSelection)+"");
	         //Log.i(" Medical",getFieldSelectedData(R.id.plan165mediRequirmentSelection)+"");
	        // //Log.i(" PWBrider",getFieldSelectedData(R.id.pwbSelection)+"");
//	         //Log.i(" PWB Rate",PWBRate+"");
//	         //Log.i(" CIR SA",getFieldData(R.id.cirSumEditField)+"");
	         //Log.i(" Term Rider SA",getFieldData(R.id.plan165TermRiderSAEditField)+"");
	         //Log.i(" DAB SA",getFieldData(R.id.plan165dabEditField)+"");
	         //Log.i(" Loyality Rate ",getFieldSelectedData(R.id.plan165GrowthScenarioSelection)+"");
	       
	    	 userDetails = new UserDetails();
	    	 
	         userDetails.put(UserDetails.NAME,getFieldData(R.id.plan165nameEditField));	         
	         userDetails.put(UserDetails.PLAN,"165");
	         userDetails.put(UserDetails.DATE_OF_BIRTH,getFieldData(R.id.plan165ageEditField));
	         userDetails.put(UserDetails.TERM,getFieldData(R.id.plan165termEditField));
	         userDetails.put(UserDetails.PPT,getFieldData(R.id.plan165termEditField)); //for plan 165 term & ppt same
	         userDetails.put(UserDetails.SUM_ASSURED,DSA);
	         userDetails.put(UserDetails.PREMIUM_AMMOUNT,getFieldData(R.id.plan165MonPreEditField));         
	         userDetails.put(UserDetails.TERMRIDERSA,TRSA);   
	         userDetails.put(UserDetails.DABSUM,dabSUM);	         
	         userDetails.put(UserDetails.MODE,getFieldSelectedData(R.id.plan165premiumModeSelection));	         
//	         userDetails.put(UserDetails.GROWTH,getFieldSelectedData(R.id.plan165GrowthScenarioSelection));
	         userDetails.put(UserDetails.LOYALITYRATE,getFieldSelectedData(R.id.plan165GrowthScenarioSelection));
	         userDetails.put(UserDetails.MEDICALREQUIREMENT,getFieldSelectedData(R.id.plan165mediRequirmentSelection));
	         userDetails.put(UserDetails.RESULTSTRING,getResultString());  	
	         userDetails.put(UserDetails.CIRSA,"0"); 
	         
	      //   //Log.i("end Result ",getResultString());      
	      
	}
	 
	 private String getResultString()
	    {
	        String res = "";	       
	
	        res = getDABResult();
	        //System.out.println("DAB Result " + res);
	        
	        if(!TRSA.equals("0"))
	        {
	            res = res + "Term Rider SA:" + TRSA + ";";
	        }
	        //System.out.println("Term Rider Result " + res);

	      /*  if(!CDBSA.equals("0"))
	        {
	            res = res + "CDB SA:" + CDBSA + ";";
	        }*/	        

	        if(res.equals(""))
	        {	        	
	            return res;
	        }else
	        {
	            return "\nwith\n" +res + "\n";
	        }
	    }
	 
	 public String getDABResult()
	 { 
		 if(!dabSUM.equals("0"))
	     {
			 return "DAB:" + dabSUM + ";";      
	      }else
	         {
	            return "";
	         }                
	 }
	 
	 @Override
		public boolean onPrepareOptionsMenu(Menu menu) {
			menu.clear();
			MenuInflater inflater=getMenuInflater();
	        inflater.inflate(R.menu.menuitemplanform, menu); 
			/*if(findViewById(R.id.resultFormL1)!=null){
				menu.removeItem(R.id.Calculate);
			}*/
	        
	      //changed by anandp.start.....14/12/2011    
			if(findViewById(R.id.plan165L1)!=null)
			{
				menu.removeItem(R.id.CalcCommission);
			}
			else if(findViewById(R.id.commissionFormID)!=null)
			{
				menu.removeItem(R.id.Calculate);
				menu.removeItem(R.id.CalcCommission);
			}
			else if(findViewById(R.id.resultFormL1)!=null)
			{
				menu.removeItem(R.id.Calculate);
			}
			//changed by anandp.end.....14/12/2011
			return true;
		}
	 
	 @Override
	    public boolean onCreateOptionsMenu(Menu menu) {
	    	return true;
	    }
	 
	 public void onBackPressed() {
			if(findViewById(R.id.resultFormL1)!=null)
			{
				setContentView(backView165);
				backView165.setVisibility(View.VISIBLE);
			}
			else if(findViewById(R.id.commissionFormID)!=null)
			{
				////System.out.println("Actual Result:: "+result);
				displayResult(result);
			}
			else
			{
				super.onBackPressed();
			}
		}
	 
	 public String displayMediReqments(String rs)
	    {
	    	  MedicalReqment mMedicalReqment;
	          String mMediReq=(String)userDetails.get(UserDetails.MEDICALREQUIREMENT);
	          //System.out.println("Printing displayMediReqments "+ mMediReq);
	          String mMode=(String)userDetails.get(UserDetails.MODE);
	          if(mMediReq.equals("Yes"))
	          {
	            mMedicalReqment = new MedicalReqment(userDetails);
	            return rs + mMedicalReqment.calcMedicalReqment(getPremiumPaid(mMode));
	          }else
	          {
	        	  return rs;
	          }
	   }
	 
	 public long getPremiumPaid(String Mode)
	    {
	        if(Mode.equals("All") || Mode.equals("Yearly"))
	        {
	            return validatePlans.yrlyPremium;
	        }else if(Mode.equals("Half-Yearly"))
	        {
	            return validatePlans.halfYrlyPremium;
	        }else if(Mode.equals("Monthly"))
	        {
	            return validatePlans.monthlyPremium;
	        }else if(Mode.equals("Quarterly"))
	        {
	            return validatePlans.quaterlyPermium;
	        }else if(Mode.equals("Single"))
	        {
	            return validatePlans.singleModePremium;
	        }
	        return validatePlans.yrlyPremium;
	    }
	 
	 @Override
		public boolean onOptionsItemSelected(MenuItem item) {
			int itemId=item.getItemId();
	    	if(itemId==R.id.Calculate)
	    	{
	    		//System.out.println("Clicked Calculate");
//	    		addDataToHashTable();
	    		if(!checkNameEmptyFields() && !checkAgeEmptyFields() && !checkTermEmptyFields()	
	    				&& !checkMonPreEmptyFields() &&	!checkDabSAEmptyFields() && !TRValidation())
	    		{
	    			 if(getFieldData(R.id.plan165dabEditField).equals(""))
	    	            {
	    	                this.dabSUM = "0";
	    	                //System.out.println("In If >>>>>>>");
	    	            }
	    	            else
	    	            {
	    	               this.dabSUM = getFieldData(R.id.plan165dabEditField);
	    	               //System.out.println("In Else >>>>>>>");	    	               
	    	            }
	    			 	if(getFieldData(R.id.plan165DeathSumEditField).equals("")){
	    			 		this.DSA="0";
	    			 	}
	    			 	else
	    			 	{
	    			 		this.DSA=Long.toString(Long.parseLong(getFieldData(R.id.plan165MonPreEditField))*250);
	    			 	}
	    	   
	    	            if(getFieldData(R.id.plan165TermRiderSAEditField).equals(""))
	    	            {
	    	                this.TRSA = "0";
	    	            }
	    	            else
	    	            {
	    	               this.TRSA = getFieldData(R.id.plan165TermRiderSAEditField);
	    	            }    	            
	    	            
	    	            addDataToHashTable();
	    	            plan165 plan165=new plan165(this);	    	            
//	    	            String result=plan165.displayPremium();
	    	            result=displayMediReqments(plan165.getMaturitySumAssured(userDetails));
//	    	            String result=plan165.getMaturitySumAssured(userDetails);
	    	            
	    	            //System.out.println("Printing RS "+result);
	    	            //displayResult(result);
	        			
	    	            showResultPage(); 
	    		}
	    
	    	}else if(itemId==R.id.Back) {
	    		//Toast.makeText(this, "selected Exit" + "!", Toast.LENGTH_SHORT).show();
	    		if(findViewById(R.id.resultFormL1)!=null){
	    			//setContentView(R.layout.plan165);
	    			setContentView(backView165);
	    			backView165.setVisibility(View.VISIBLE);
	    		}
	    		else if(findViewById(R.id.commissionFormID)!=null)
	    		{
	    			////System.out.println("Actual Result:: "+result);
	    			displayResult(result);
	    		}
	    		else
	    		{
	    			finish();
	    		}
	    	}
	    	/*else if(itemId==R.id.CalcCommission)
	    	{
	    		commissionPage commpg = new commissionPage();
	    		displayCommission(commpg.commissionDetails(userDetails));
	    	}*/
	    	return false;	
	    }
	 
	 public void displayCommission(String commission) 
	 {	
		 //Log.i("Commission:: ", commission);
		 setContentView(R.layout.commissionform);
		 //setEditFieldData(R.id.commissionEditField, commission);
	 }
	 
	 private void displayResult(String result) {	
			//Log.i("Result", result);			
//			String planName=planLabel.getText()+"";			
			setContentView(R.layout.resultform);
			TextView resultFormPlanNameLabel=(TextView)findViewById(R.id.resultFormPlanNameTextLabel);
//			resultFormPlanNameLabel.setText(planName);
			resultFormPlanNameLabel.setText("(165) JVN SARAL");  //changed for plan165
			setEditFieldData(R.id.resultEditField, result);
		}

	public String getResult() {
		// TODO Auto-generated method stub		
		String name=getFieldData(R.id.plan165nameEditField);
		 if ((name == null) || (name.equals("")))
         {
             return "" + "Your Premium";
         } else {
             return "Dear " + name + ", Your Premium";
         }			
	}
	
	 public long[] getDABRate1(int mDabSum)
	    {
	       return new long[] {MathFunctions.normalround(mDabSum * 0.001D),
	                    MathFunctions.normalround(mDabSum * 0.0005000000000000000D),
	                    MathFunctions.normalround(mDabSum * 0.0002500000000000000D),
	                    MathFunctions.normalround(mDabSum * 0.000083333333333333333D),
	                    MathFunctions.normalround(mDabSum * 0.000083333333333333333D)};   
	        
	    }

	 public long[] getTermRiderSum(long mTermRiderSA)
	    {
	        termRiderSUM=(mTermRiderSA/1000.0D)*TrRate;
	        return new long[]{MathFunctions.normalround(termRiderSUM),
	                       MathFunctions.normalround(termRiderSUM / 2.0D),
	                       MathFunctions.normalround(termRiderSUM / 4.0D),
	                       MathFunctions.normalround(termRiderSUM / 12.0D),
	                       MathFunctions.normalround(termRiderSUM / 12.0D),
	                       MathFunctions.normalround((mTermRiderSA/1000.0D)*TrRate1)

	                     };       
	    }
	 
	 private void showResultPage() 
	 {
		Bundle bundle=new Bundle();
		bundle.putInt("PlanNumber", planNumber);
		bundle.putString("Age", userDetails.get(UserDetails.DATE_OF_BIRTH)+"");
		bundle.putString("Name", userDetails.get(UserDetails.NAME)+"");
		bundle.putString("Term", userDetails.get(UserDetails.TERM)+"");
		bundle.putString("Ppt", userDetails.get(UserDetails.PPT)+"");
		bundle.putString("SA", userDetails.get(UserDetails.SUM_ASSURED)+"");
		bundle.putString("DAB", userDetails.get(UserDetails.DABSUM)+"");
		bundle.putString("termRiders", userDetails.get(UserDetails.TERMRIDERSA)+"");
		bundle.putString("cirSa", userDetails.get(UserDetails.CIRSA)+"");
		String pwbSelect = ""; 
//			if(PWBRate!=0 && getFieldSelectedData(R.id.pwbSelection).equals("Yes"))
//			{			
//				pwbSelect="Yes";
//			}else
//			{
//				pwbSelect="No";
//			}
		bundle.putString("pwb", pwbSelect+"");
		bundle.putString("yprem", validatePlans.yrlyPremium+"");
		bundle.putString("hprem", validatePlans.halfYrlyPremium+"");
		bundle.putString("qprem", validatePlans.quaterlyPermium+"");
		bundle.putString("mprem", validatePlans.monthlyPremium+"");
		//bundle.putString("pprem", validatePlans.SSLPremium+""); 
		//bundle.putString("sprem", validatePlans.singleModePremium+""); 	
		bundle.putString("ReturnSelected",userDetails.get(UserDetails.CALCULATERETURNS)+"");
		bundle.putString("mediReqSelected", userDetails.get(UserDetails.MEDICALREQUIREMENT)+"");
		bundle.putString("termEnd", validatePlans.termEnd+":");
		bundle.putString("bonus", validatePlans.bonus+"");
		bundle.putString("fab", validatePlans.fab+"");
		bundle.putString("totalBonus", validatePlans.totalBonus+"");
		bundle.putString("dmr", validatePlans.dmr+""); 
		bundle.putString("mediReq", validatePlans.mediReq+""); 
		bundle.putString("mode",getFieldSelectedData(R.id.plan165premiumModeSelection)); 
		
		SharedPreferences userInfoPrefs = PreferenceManager.getDefaultSharedPreferences(this);
		String registeredName = userInfoPrefs.getString("Name", "");

		bundle.putString("rs", result+"\n\nPlease contact - "+registeredName);
		
		Intent resultview=new Intent(this, resultPage.class);
		resultview.putExtras(bundle);    			
		startActivity(resultview);    
		
	}
	//Changed by Pawan on 09-01-12 to calculate commission.start
	  private void calculatePremium()
	  {
		  if(!checkNameEmptyFields() && !checkAgeEmptyFields() && !checkTermEmptyFields()	
  				&& !checkMonPreEmptyFields() &&	!checkDabSAEmptyFields() && !TRValidation())
  		{
  			 if(getFieldData(R.id.plan165dabEditField).equals(""))
  	            {
  	                this.dabSUM = "0";
  	                //System.out.println("In If >>>>>>>");
  	            }
  	            else
  	            {
  	               this.dabSUM = getFieldData(R.id.plan165dabEditField);
  	               //System.out.println("In Else >>>>>>>");	    	               
  	            }
  			 	if(getFieldData(R.id.plan165DeathSumEditField).equals("")){
  			 		this.DSA="0";
  			 	}
  			 	else
  			 	{
  			 		this.DSA=Long.toString(Long.parseLong(getFieldData(R.id.plan165MonPreEditField))*250);
  			 	}
  	   
  	            if(getFieldData(R.id.plan165TermRiderSAEditField).equals(""))
  	            {
  	                this.TRSA = "0";
  	            }
  	            else
  	            {
  	               this.TRSA = getFieldData(R.id.plan165TermRiderSAEditField);
  	            }    	            
  	            
  	            addDataToHashTable();
  	            plan165 plan165=new plan165(this);	    	            
//  	            String result=plan165.displayPremium();
  	            result=displayMediReqments(plan165.getMaturitySumAssured(userDetails));
//  	            String result=plan165.getMaturitySumAssured(userDetails);
  	            
  	            //System.out.println("Printing RS "+result);
  	            //displayResult(result);
      			
  	            showResultPage(); 
  		}
	  }
	  //Changed by Pawan on 09-01-12 to calculate commission.end 
}
