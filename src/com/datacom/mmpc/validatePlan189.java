package com.datacom.mmpc;

import android.app.Activity;
import android.app.AlertDialog;
import android.app.Dialog;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.preference.PreferenceManager;
import android.view.ContextThemeWrapper;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.WindowManager;
import android.view.View.OnClickListener;
import android.view.View.OnFocusChangeListener;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.Spinner;

import com.datacom.pension.plan189;


public class validatePlan189 extends Activity implements OnFocusChangeListener
{
	View backView189;
	public static int planNumber;
	private boolean stopValidation;
	private String alertMessage;
	private int onOKItemID;
	//private UserDetails userDetails;
	public static UserDetails userDetails;
	private String result;	
	
	public static String yrlyPremiumBudget;
	public static String yrlyPremium;
    public static String halfYrlyPremium;
    public static String quaterlyPermium;
    public static String monthlyPremium;
    public static String pensionOption; 
	
	@Override
	protected void onCreate(Bundle savedInstanceState) {
		super.onCreate(savedInstanceState);
		setContentView(R.layout.planform189);
		this.getWindow().setSoftInputMode(WindowManager.LayoutParams.SOFT_INPUT_STATE_HIDDEN); // Created for soft keyboard not to display while launching
		backView189=(LinearLayout)findViewById(R.id.plan189L1);
		setPlanFormValues();
		
		//Changed by Pawan on 09-01-12 to calculate commission.start
        Button calPlan189Btn = (Button)findViewById(R.id.calPlan189Btn);
        calPlan189Btn.setOnClickListener(new OnClickListener() {
 		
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
		
		Intent intent=getIntent();
		Bundle planSlected=intent.getExtras();
		planNumber=planSlected.getInt("PlanNumber");
			
		EditText editField1=(EditText)findViewById(R.id.plan189nameEditField);
		editField1.setOnFocusChangeListener(this);		
		
		editField1=(EditText)findViewById(R.id.plan189ageEditField);
		editField1.setOnFocusChangeListener(this);			
				
		editField1=(EditText)findViewById(R.id.plan189PrembudgetEditField);
		editField1.setOnFocusChangeListener(this);
		
	}

	@Override
	public void onFocusChange(View v, boolean hasFocus) {
	
		//Log.i("On focus change ","..............");
		if(hasFocus==true && stopValidation==false){
			
			checkEmptyFields(v,false,false);
		}
		else if(hasFocus==false && stopValidation==false){
		
			checkEmptyFields(v,true,true);
		}
		
	}
	
	@Override
	public boolean onOptionsItemSelected(MenuItem item) {
		int itemId=item.getItemId();
    	if(itemId==R.id.Calculate){
    		
    		if(!checkNameEmptyFields() && !checkAgeEmptyFields() && !checkSAEmptyFields())
    		{
    			addDataToHashTable();
    			/*backView189.setVisibility(View.INVISIBLE);    			
    			//Log.i("Result ", p.prem189(userDetails));*/
    			plan189 p = new plan189(this);
    			displayResult(p.prem189(userDetails));
    			showResultPage();
    		}
    	}else if(itemId==R.id.Back){
			if(findViewById(R.id.resultFormL1)!=null)
			{
    			setContentView(backView189);
    			backView189.setVisibility(View.VISIBLE);
			}
			else if(findViewById(R.id.commissionFormID)!=null)
			{
				////System.out.println("Actual Result:: "+result);
				//plan189 p = new plan189(this);
				//displayResult(p.prem189(userDetails));
				displayResult(result);
			}
			else
			{
				finish();
			}
    	}else if(itemId==R.id.CalcCommission)
    	{
    		//commissionPage commpg = new commissionPage();
    		//displayCommission(commpg.commissionDetails(userDetails));
    		
    		Bundle bundle = new Bundle();
    		bundle.putInt("planNumber", 189);
    		
    		Intent commPageIntent=new Intent(validatePlan189.this, commissionPage.class);
    		commPageIntent.putExtras(bundle); 
    		startActivity(commPageIntent);
    	}
    	return true;
	}
	
	/*public void displayCommission(String commission) 
	{	
		//Log.i("Commission:: ", commission);
		setContentView(R.layout.commissionform);
		//setEditFieldData(R.id.commissionEditField, commission);
	}*/
	
	@Override
	public void onBackPressed() {
		if(findViewById(R.id.resultFormL1)!=null)
		{
			setContentView(backView189);
			backView189.setVisibility(View.VISIBLE);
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
    		
	
	private boolean checkEmptyFields(View v, boolean checkName,boolean checkFurther) {
		boolean emptyFields=false;
		String fieldData="";
		LinearLayout linearLay=(LinearLayout)findViewById(R.id.plan189L2);
		//Log.i("In Check empty ","..............");
		int currentItemIndex=linearLay.indexOfChild(v);
		if(checkName==true && findViewById(R.id.plan189nameEditField)!=null){
			//Log.i("In Check empty ","..............");
			//Leave Name Field, it will be checked when users selects any other Editable Field
			int nameIndex=linearLay.indexOfChild(findViewById(R.id.plan189nameEditField));
			if(nameIndex<=currentItemIndex){
				if(checkNameEmptyFields())
				{			
					if(checkFurther==false){
						return true;
					}		
				}
			}
		}
		
		/*
		 * Validation of Age Field
		 */
		if(checkName==false && findViewById(R.id.plan189ageEditField)!=null && findViewById(R.id.plan189ageEditField).getVisibility()==View.VISIBLE){
			fieldData=getFieldData(R.id.plan189ageEditField);
			int ageIndex=linearLay.indexOfChild(findViewById(R.id.plan189ageEditField));
			if(ageIndex<currentItemIndex){
				
				if(checkAgeEmptyFields())
				{
					if(checkFurther==false){
						return true;
					}	
				}
			}
		}
		
		if(checkName==false && findViewById(R.id.plan189PrembudgetEditField)!=null && findViewById(R.id.plan189PrembudgetEditField).getVisibility()==View.VISIBLE){
//			if(checkName==true && findViewById(R.id.sumEditField)!=null){
				
				fieldData=getFieldData(R.id.plan189PrembudgetEditField);
				int nameIndex=linearLay.indexOfChild(findViewById(R.id.plan189PrembudgetEditField));
				if(nameIndex<currentItemIndex){
					if(checkSAEmptyFields())
					{
						if(checkFurther==false){
							return true;
						}	
					}
				}			
			}		
		return false;	
	}	
	
	@Override
	public boolean onPrepareOptionsMenu(Menu menu) {
		menu.clear();
		MenuInflater inflater=getMenuInflater();
        inflater.inflate(R.menu.menuitemplanform, menu); 
    //changed by anandp.start.....02/12/2011    
		if(findViewById(R.id.plan189L1)!=null)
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
   //changed by anandp.end.....02/12/2011
		
		return true;
	}
	
	@Override
	protected Dialog onCreateDialog(int id) {
		stopValidation=true;
		AlertDialog ad=null;
		ad=createAlert(id);
		return ad;
	}
	
	private void showAlertDialog(int dialogID,int editFieldID,String alertMessage) {
		this.alertMessage=alertMessage;
		stopValidation=true;
		showDialog(dialogID);
		//setEditFieldData(editFieldID, "");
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
	 
	  public AlertDialog createAlert(int id){
			AlertDialog ad=null;
			switch (id) {
			case 0:
					//Name Validation
					ad=getAlert(alertMessage,R.id.plan189nameEditField);
					break;
			case 1:
				//Age Validation
				ad=getAlert(alertMessage,R.id.plan189ageEditField);
				break;
			case 2:
				//Age Validation
				ad=getAlert(alertMessage,R.id.plan189ageEditField);
				break;
			case 3:
				//Age Validation
				ad=getAlert(alertMessage,R.id.plan189ageEditField);
				break;
			case 4:
				//Prem Budget Validation
				ad=getAlert(alertMessage,R.id.plan189PrembudgetEditField);
				break;
			case 5:
				//Prem Budget Validation
				ad=getAlert(alertMessage,R.id.plan189PrembudgetEditField);
				break;
			default:
				break;
			}
			return ad;
		}
	  
	  private boolean checkNameEmptyFields() {
			//Log.i("In Name valdtn","..............");
			if(getFieldData(R.id.plan189nameEditField).equals(""))
			{
				showAlertDialog(0,R.id.plan189nameEditField,"Name cannot be empty");
				return true;
			}
			return false;
		}
	  
	  private boolean checkAgeEmptyFields() {
			
		    int ageMin = 40;
		    int ageMax= 79;
		    if(getFieldData(R.id.plan189ageEditField).equals(""))
			{
				showAlertDialog(1,R.id.plan189ageEditField,"Age Field Cannot be empty");
				return true;
			}else if(Integer.parseInt(getFieldData(R.id.plan189ageEditField))<ageMin){
				showAlertDialog(2,R.id.ageEditField,"Age cannot be less than "+ageMin);
				return true;
			}else if(Integer.parseInt(getFieldData(R.id.plan189ageEditField))>ageMax){
				showAlertDialog(3,R.id.ageEditField,"Age cannot be greater than "+ageMax);
				return true;
			}
			return false;
		}		
		
	  
	  private boolean checkSAEmptyFields()
		{
			String fieldData = getFieldData(R.id.plan189PrembudgetEditField);
			if(fieldData.equals("")){
				showAlertDialog(4,R.id.plan189PrembudgetEditField,"Premium Budget cannot be empty");				
					return true;				
			}else if(Long.parseLong(fieldData)<50000 || Long.parseLong(fieldData)>1999999999)
			{				
				showAlertDialog(5, R.id.plan189PrembudgetEditField, "Enter Premium Budget between 50000 & 1999999999");
	            return true;
			}
			return false;
		}
	  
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
	  
      public String getPensionOption()
      {
    	  Spinner selectionField=(Spinner)findViewById(R.id.plan189AnnuitySelection);
    	  int index = selectionField.getSelectedItemPosition();
    	  //System.out.println("Spenner Value Sekected "+index);
    	  
          if(index == 0)
          {
              return "F";
          }
          else if(index == 1)
          {
              return "A";
          }else if(index == 2)
          {
              return "B";
          }else if(index == 3)
          {
              return "C";
          }else if(index == 4)
          {
              return "D";
          }else if(index == 5)
          {
              return "E";
          }else if(index == 6)
          {
              return "G";
          }else if(index == 7)
          {
              return "H";
          }else if(index == 8)
          {
              return "I";
          }
          return "A";
      }
      
      public String getResult()
	  {
		  	String name=getFieldData(R.id.plan189nameEditField);	       
            if ((name == null) || (name.equals("")))
            {
                return "";
            }else
            {
                return "Dear " + name + ",";
            }
        
	   }
	  
	  public void addDataToHashTable()
	  {
		 //Log.i(" Name ",getFieldData(R.id.plan189nameEditField)+"");
         //Log.i(" Age ",getFieldData(R.id.plan189ageEditField)+"");
         //Log.i(" Prem Budget ",getFieldData(R.id.plan189PrembudgetEditField)+"");
         //Log.i(" Pension Option ",getPensionOption()+"");
         //Log.i(" Mode ",getFieldSelectedData(R.id.annuityModeSelection)+"");
		 userDetails = new UserDetails();
	    	 
		 userDetails.put(UserDetails.PLAN,"189");
    	 userDetails.put(UserDetails.NAME,getFieldData(R.id.plan189nameEditField));         
         userDetails.put(UserDetails.DATE_OF_BIRTH,getFieldData(R.id.plan189ageEditField));
         userDetails.put(UserDetails.SUM_ASSURED,getFieldData(R.id.plan189PrembudgetEditField));
         userDetails.put(UserDetails.PENSION_OPTION,getPensionOption());
         userDetails.put(UserDetails.MODE,getFieldSelectedData(R.id.annuityModeSelection));
         
       
	  }
	  
	  private void displayResult(String res) {	
			//Log.i("Result", res);
			result = res;
			//TextView planLabel=(TextView)findViewById(R.id.plan189TextLabel);
			//String planName=planLabel.getText()+"";
//			setContentView(R.layout.resultform);
			//TextView resultFormPlanNameLabel=(TextView)findViewById(R.id.resultFormPlanNameTextLabel);
			//resultFormPlanNameLabel.setText(planName);
//			setEditFieldData(R.id.resultEditField, result);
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
	  
	  private void showResultPage() {			
			Bundle bundle=new Bundle();
			bundle.putInt("PlanNumber", planNumber);
			bundle.putString("Age", userDetails.get(UserDetails.DATE_OF_BIRTH)+"");			
			bundle.putString("SA", userDetails.get(UserDetails.SUM_ASSURED)+"");
			bundle.putString("Pension Option", validatePlan189.pensionOption);
			bundle.putString("yprem", validatePlan189.yrlyPremium);
			bundle.putString("hprem", validatePlan189.halfYrlyPremium);
			bundle.putString("qprem", validatePlan189.quaterlyPermium);
			bundle.putString("mprem", validatePlan189.monthlyPremium);			 
			bundle.putString("mMode", userDetails.get(UserDetails.MODE)+"");			 
			SharedPreferences userInfoPrefs = PreferenceManager.getDefaultSharedPreferences(this);
			String registeredName = userInfoPrefs.getString("Name", "");

			bundle.putString("rs", result+"\n\nPlease contact - "+registeredName);
			Intent resultview=new Intent(this, resultPage189.class);
			resultview.putExtras(bundle);    			
			startActivity(resultview);    
			
		}
	  //Changed by Pawan on 09-01-12 to calculate commission.start
	  private void calculatePremium()
	  {
		  if(!checkNameEmptyFields() && !checkAgeEmptyFields() && !checkSAEmptyFields())
   		{
   			addDataToHashTable();
   			plan189 p = new plan189( this );
   			displayResult(p.prem189(userDetails));
   			showResultPage();
   		}
	  }
	  //Changed by Pawan on 09-01-12 to calculate commission.end
}
