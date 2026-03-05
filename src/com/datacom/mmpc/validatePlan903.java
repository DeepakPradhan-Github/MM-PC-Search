package com.datacom.mmpc;

import java.util.Vector;
import com.datacom.reader.Reader;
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
import android.widget.AdapterView;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.AdapterView.OnItemSelectedListener;


public class validatePlan903 extends Activity implements OnFocusChangeListener,OnItemSelectedListener,TextWatcher
{
	View backView;
	public static int planNumber=903;
	private boolean stopValidation;
	private String alertMessage;
	private int onOKItemID;
	public static UserDetails userDetails;
	public Vector vecDetails;
	public static long yrlyPremium;
	private int noOfNext= 0,noOfNext4Goto1stPage=0;
	private int Noofmembers;
	private String ageMin,ageMax; 
	private int indexNextElement;
	private boolean flag;   
    private boolean flagSpouse;
    private boolean flagFather;
    private boolean flagMother;
    private boolean flagFatherInLaw;
    private boolean flagMotherInLaw;
	private View currentView;
	private double ylyRebateMode;
	private double hlyRebateMode;  
	private int HCBRateIndex;
	private String fileName;
	private int agemin;
	private int countFather;
	private int countMother;
	private int countSpouse;
	private int countFatherinlaw;
	private int countMotherinlaw;
	private boolean flagForHCBValdtn=true;
    public  static long AnnualPrem;
	public static String PremiumMode;
	public static String result;	
//	public long TotalPrem;
	public static String mMode;	
	private static String SpouseName;	
	private static String LifeCoverSpouse;	
	private static String AACSpouse;		
	
	@Override
	
	protected void onCreate(Bundle savedInstanceState) {
		super.onCreate(savedInstanceState);
		setContentView(R.layout.planform903);
		
		this.getWindow().setSoftInputMode(WindowManager.LayoutParams.SOFT_INPUT_STATE_HIDDEN); // Created for soft keyboard not to display while launching
		ageMin="18";
		ageMax="65"; 
		vecDetails =new Vector();       
		backView=(LinearLayout)findViewById(R.id.plan903L1);
		removeField(R.id.ReltnPISelection);
		removeField(R.id.ReltnPITextLabel);			
		setPlanFormValues();
	}
	
	

	private void setPlanFormValues() {			
		 
		EditText editField1=(EditText)findViewById(R.id.PiNameEditField);
		editField1.setOnFocusChangeListener(this);			
				
		editField1=(EditText)findViewById(R.id.plan903ageEditField);		
		editField1.setOnFocusChangeListener(this);	
		editField1.addTextChangedListener(this);
		
		Spinner s1= (Spinner)findViewById(R.id.ReltnPISelection);
		s1.setOnFocusChangeListener(this);
		s1.setOnItemSelectedListener(this);
		
		s1= (Spinner)findViewById(R.id.GenderSelection);
		s1.setOnFocusChangeListener(this);
		
		s1= (Spinner)findViewById(R.id.plan903premModeSelection);
		s1.setOnFocusChangeListener(this);
		
		editField1=(EditText)findViewById(R.id.hcbAmtEditField);
		editField1.setOnFocusChangeListener(this); 
		
		
		editField1=(EditText)findViewById(R.id.plan903TrSAEditField);
		editField1.setOnFocusChangeListener(this);
		
	
		editField1=(EditText)findViewById(R.id.plan903dabSaEditField);
		editField1.setOnFocusChangeListener(this);
	
		editField1=(EditText)findViewById(R.id.AddMembersEditField);
		editField1.setOnFocusChangeListener(this);
		editField1.addTextChangedListener(this);
		
		//Changed by Pawan.start
		setButtonListener();
		
		removeButton(R.id.nextBtn903);
    	removeButton(R.id.prvBtn903);
    	removeButton(R.id.goTo1stPageBtn903);
		//Changed by Pawan.end
	}

	public void onFocusChange(View v, boolean hasFocus) {
	
		//Log.i("On focus change ","..............");
		currentView = v;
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
    	if(itemId==R.id.Calculate)
    	{	
    		calculateResult();
    	}
    	else if(itemId==R.id.Back){
			callBack();
    		
    	}else if(itemId==R.id.Next)
    	{
    		actionNext();
    	}else if(itemId==R.id.Previous)
    	{
    		actionPrev();
    		showRequiredButton();
    	}else if(itemId==R.id.GotoFirstPage)
    	{
    		 int index = noOfNext*9 + 9;

             if(index > vecDetails.size())
             {
                 addData();          
                 //System.out.println("Vector Details Size Prev: " + vecDetails.size());
             }
    		  if(!checkNameEmptyFields() && !valtnSelection() && !checkAgeEmptyFields() && !checkHCBEmptyFields() && !checkTREmptyFields() && !checkDABEmptyFields() && !checkMembers())
              {
                  showFirstPage();
                  showRequiredButton();
              }
    	}else if(itemId==R.id.Reset)
    	{
    		resetData();
    	}    	
    		
    	return true;
	}
	
	@Override
	public void onBackPressed() {
		if(findViewById(R.id.resultFormL1)!=null)
		{
			System.out.println(" 1  Actual Result::");
			setContentView(backView);
			backView.setVisibility(View.VISIBLE);
		}
		else if(findViewById(R.id.commissionFormID)!=null)
		{
			System.out.println(" 2  Actual Result::");
			displayResult(result);
		}
		else
		{
			System.out.println(" 3  Actual Result::");
			super.onBackPressed();
		}
	}
	
	private boolean checkEmptyFields(View v, boolean checkName,boolean checkFurther) {
		boolean emptyFields=false;
		String fieldData="";
		LinearLayout linearLay=(LinearLayout)findViewById(R.id.plan903L2);
		//Log.i("In Check empty ","..............");
		int currentItemIndex=linearLay.indexOfChild(v);
		if(checkName==true && findViewById(R.id.PiNameEditField)!=null){
			//Log.i("In Check empty ","..............");
			//Leave Name Field, it will be checked when users selects any other Editable Field
			int nameIndex=linearLay.indexOfChild(findViewById(R.id.PiNameEditField));
			if(nameIndex<=currentItemIndex){
				if(checkNameEmptyFields())
				{			
					if(checkFurther==false){
						return true;
					}		
				}
			}
		}
		
	
		
		
		if(checkName==false && findViewById(R.id.ReltnPISelection).getVisibility() == View.VISIBLE)
		{				
			final Spinner spinner=(Spinner)findViewById(R.id.ReltnPISelection);
			spinner.setFocusable(true);
			spinner.setFocusableInTouchMode(true);
			
			int Index=linearLay.indexOfChild(findViewById(R.id.ReltnPISelection));
		
			if(Index<currentItemIndex){
				if(valtnSelection())
				{
					if(checkFurther==false){
						return true;
					}	
				}
			}			
		}
		
		if(checkName==false && findViewById(R.id.GenderSelection).getVisibility() == View.VISIBLE)
		{ 
			final Spinner spinner=(Spinner)findViewById(R.id.GenderSelection);
			spinner.setFocusable(true);
			spinner.setFocusableInTouchMode(true);
			int Index=linearLay.indexOfChild(findViewById(R.id.GenderSelection)); 
		}

		
		/*
		 * Validation of Age Field
		 */
	   if(checkName==false && findViewById(R.id.plan903ageEditField)!=null && findViewById(R.id.plan903ageEditField).getVisibility()==View.VISIBLE){
			fieldData=getFieldData(R.id.plan903ageEditField);
			int ageIndex=linearLay.indexOfChild(findViewById(R.id.plan903ageEditField));
			if(ageIndex<currentItemIndex){
				
				if(checkAgeEmptyFields())
				{
					if(checkFurther==false){
						return true;
					}	
				}
			}
		}
		
		if(checkName==false && findViewById(R.id.hcbAmtEditField)!=null && findViewById(R.id.hcbAmtEditField).getVisibility()==View.VISIBLE){
			fieldData=getFieldData(R.id.hcbAmtEditField);
			int hcbIndex=linearLay.indexOfChild(findViewById(R.id.hcbAmtEditField));
			if(hcbIndex<currentItemIndex){
				
				if(checkHCBEmptyFields())
				{
					if(checkFurther==false){
						return true;
					}	
				}
			}
		}
		
		if(checkName==false && findViewById(R.id.plan903TrSAEditField)!=null && findViewById(R.id.plan903TrSAEditField).getVisibility()==View.VISIBLE){
			fieldData=getFieldData(R.id.plan903TrSAEditField);
			int trIndex=linearLay.indexOfChild(findViewById(R.id.plan903TrSAEditField));
			if(trIndex<currentItemIndex){
				
				if(checkTREmptyFields())
				{
					if(checkFurther==false){
						return true;
					}	
				}
			}
		}
		
		if(checkName==false && findViewById(R.id.plan903dabSaEditField)!=null && findViewById(R.id.plan903dabSaEditField).getVisibility()==View.VISIBLE){
			fieldData=getFieldData(R.id.plan903dabSaEditField);
			int dabIndex=linearLay.indexOfChild(findViewById(R.id.plan903dabSaEditField));
			if(dabIndex<currentItemIndex){
				
				if(checkDABEmptyFields())
				{
					if(checkFurther==false){
						return true;
					}	
				}
			}
		}
		

		if(checkName==false && findViewById(R.id.AddMembersEditField)!=null && findViewById(R.id.AddMembersEditField).getVisibility()==View.VISIBLE){
			fieldData=getFieldData(R.id.AddMembersEditField);
			int members=linearLay.indexOfChild(findViewById(R.id.AddMembersEditField));
			if(members<currentItemIndex){
				
				if(checkMembers())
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
        inflater.inflate(R.menu.menuplan903, menu);
        
		if(findViewById(R.id.resultFormL1)!=null)
		{
			menu.removeItem(R.id.Calculate);
			menu.removeItem(R.id.Reset);
			menu.removeItem(R.id.GotoFirstPage);
			menu.removeItem(R.id.Next);
			menu.removeItem(R.id.Previous);
		}
		if(findViewById(R.id.plan903L1)!=null)
		{
			menu.removeItem(R.id.CalcCommission);
		}
		else if(findViewById(R.id.commissionFormID)!=null)
		{
			menu.removeItem(R.id.Calculate);
			menu.removeItem(R.id.CalcCommission);
			menu.removeItem(R.id.Reset);
			menu.removeItem(R.id.GotoFirstPage);
			menu.removeItem(R.id.Next);
			menu.removeItem(R.id.Previous);
		}

		if(noOfNext==0 && Noofmembers==0)
		{
			//System.out.println("First Page :: No Members Added");
			menu.removeItem(R.id.Next);
			menu.removeItem(R.id.Previous);
			menu.removeItem(R.id.GotoFirstPage);
		}else if(noOfNext==0 && Noofmembers!=0)
		{
			//System.out.println("First Page :: Members Added");
			menu.removeItem(R.id.Previous);
			menu.removeItem(R.id.GotoFirstPage);
		}
		else if((noOfNext)==Noofmembers )
	    {
			//System.out.println(":: Last Page ::");
			menu.removeItem(R.id.Back);
			menu.removeItem(R.id.Next);
	    }         
	    else if(Noofmembers >= 1 && Noofmembers <=10)
	    {
	    	//System.out.println(":: In Between Pages ::");
	           menu.removeItem(R.id.Back);
	     }      
		return true;
	}
	
	@Override
	protected Dialog onCreateDialog(int id) {
		//Log.i("onCreateDialog  ", "Invoked" + "ID   " + id);
		stopValidation=true;
		AlertDialog ad=null;
		ad=createAlert(id);
		return ad;
	}
	
	protected void onPrepareDialog(int id , Dialog diag) 
	{
		stopValidation=true;
		AlertDialog ad=null;
		ad=createAlert(id);
		//Log.i("onPrepareDialog  ", "Invoked" + "ID   " + id);
	}
	
	private void showAlertDialog(int dialogID,int editFieldID,String alertMessage) {
		//Log.i("Show Alert Dialog  ", "Invoked" + "ID   " + dialogID);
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
					
					
					{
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
				}
			});
			if(text!=null && !text.equals("")){
			//	System.out.println("Text msg to show :: " + text);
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
				
				//Log.i("In Create Alert Name",R.id.PiNameEditField+"");
				    {
				    	ad=getAlert(alertMessage,R.id.PiNameEditField);
				    }
					break;
			case 1:
				//Age Validation
				//Log.i("In Create Alert Age",R.id.plan903ageEditField+"");
				ad=getAlert(alertMessage,R.id.plan903ageEditField);
				break;
			case 2:
				//Age Validation
				ad=getAlert(alertMessage,R.id.plan903ageEditField);
				break;
			case 3:
				//Age Validation
				ad=getAlert(alertMessage,R.id.plan903ageEditField);
				break;
			case 4:
				//Prem Budget Validation
				ad=getAlert(alertMessage,R.id.plan189PrembudgetEditField);
				break;
			case 5:
				//Prem Budget Validation
				ad=getAlert(alertMessage,R.id.plan189PrembudgetEditField);
				break;
			case 6:
				//Prem Budget Validation
				ad=getAlert(alertMessage,R.id.hcbAmtEditField);
				break;
			case 7:
				//Prem Budget Validation
				ad=getAlert(alertMessage,R.id.hcbAmtEditField);
				break;
			case 8:
				//Prem Budget Validation
				ad=getAlert(alertMessage,R.id.hcbAmtEditField);
				break;
			case 9:
				//Prem Budget Validation
				ad=getAlert(alertMessage,R.id.hcbAmtEditField);
				break;
			case 10:
				//Prem Budget Validation
				ad=getAlert(alertMessage,R.id.hcbAmtEditField);
				break;
			case 11:
				//Prem Budget Validation
				ad=getAlert(alertMessage,R.id.hcbAmtEditField);
				break;
			case 12:
				//Prem Budget Validation
				ad=getAlert(alertMessage,R.id.hcbAmtEditField);
				break;
			case 13:
				//Prem Budget Validation
				ad=getAlert(alertMessage,R.id.hcbAmtEditField);
				break;
			case 14:
				//Prem Budget Validation
				ad=getAlert(alertMessage,R.id.plan903TrSAEditField);
				break;
			case 15:
				//Prem Budget Validation
				ad=getAlert(alertMessage,R.id.plan903TrSAEditField);
				break;
			case 16:
				//Prem Budget Validation
				ad=getAlert(alertMessage,R.id.plan903TrSAEditField);
				break;
			case 17:
				//Prem Budget Validation
				ad=getAlert(alertMessage,R.id.plan903TrSAEditField);
				break;
			case 18:
				//Prem Budget Validation
				ad=getAlert(alertMessage,R.id.plan903dabSaEditField);
				break;
			case 19:
				//Prem Budget Validation
				ad=getAlert(alertMessage,R.id.plan903dabSaEditField);
				break;
			case 20:
				//Prem Budget Validation
				ad=getAlert(alertMessage,R.id.plan903dabSaEditField);
				break;
			case 21:
				//Prem Budget Validation
				ad=getAlert(alertMessage,R.id.AddMembersEditField);
				break;
			case 22:
				//Age Validation
				ad=getAlert(alertMessage,R.id.plan903ageEditField);
				break;
			case 23:
				//Age Validation
				ad=getAlert(alertMessage,R.id.plan903ageEditField);
				break;
			case 24:
				//Age Validation
				ad=getAlert(alertMessage,R.id.plan903ageEditField);
				break;
			case 25:
				//Age Validation
				ad=getAlert(alertMessage,R.id.plan903ageEditField);
				break;
			case 26:
				//Age Validation
				ad=getAlert(alertMessage,R.id.plan903ageEditField);
				break;	
				
			case 27:
				//Age Validation
				ad=getAlert(alertMessage,R.id.AddMembersEditField);
				break;	
			case 28:
				//Prem Budget Validation
				ad=getAlert(alertMessage,R.id.plan903TrSAEditField);
				break;
			default:
				break;
			}
			return ad;
		}
	  
	  private boolean checkNameEmptyFields() {
			//Log.i("In Name valdtn","..............");
			if(getFieldData(R.id.PiNameEditField).equals(""))
			{
				String name="";
			    if(noOfNext==0)
	            {			    	
	                name = "PI";                
	            }else
	            {
	            	flag = true;
	                name = "Member";
	            }
				showAlertDialog(0,R.id.PiNameEditField,name+" Name cannot be empty");
				return true;
			}
			return false;
		}
	  
	  private boolean checkAgeEmptyFields() {
		  //Log.i("In Age Valin","..............AgeMin " + ageMin + "AgeMAX "+ ageMax);
		   // int agemin = Integer.parseInt(ageMin);
		//    int agemax = Integer.parseInt(ageMax);
		      
		      Spinner selectionField=(Spinner)findViewById(R.id.ReltnPISelection);
			  int selReltn=selectionField.getSelectedItemPosition();
		    if(getFieldData(R.id.plan903ageEditField).equals(""))
			{
				showAlertDialog(1,R.id.plan903ageEditField,"Age Field Cannot be empty");
				return true;
			}
		    int ageEnter =  Integer.parseInt(getFieldData(R.id.plan903ageEditField));
		    if(noOfNext==0 && ageEnter<18 ) //PI
			{
				showAlertDialog(2,R.id.ageEditField,"Age cannot be less than 18");
				return true;
			}else if(noOfNext==0 && ageEnter>65 ) {//PI
				showAlertDialog(3,R.id.ageEditField,"Age cannot be greater than 65");
				return true;
			}else if(noOfNext!=0 && selReltn==1 &&  ageEnter<18) //Spouse
			{
				showAlertDialog(22,R.id.ageEditField,"Age cannot be less than 18");
				return true;
			}else if(noOfNext!=0 && selReltn==1 &&  ageEnter>65) //Spouse
			{
				showAlertDialog(23,R.id.ageEditField,"Age cannot be greater than 65");
				return true;
			}else if(noOfNext!=0 && (selReltn == 2 || selReltn == 3)) // Son & Daughter
			{
                if(ageEnter > 17)
                {
                	showAlertDialog(24,R.id.ageEditField,"Age cannot be greater than 17");
                    return true;
                }
			}else if(noOfNext!=0 && (selReltn >=4 || selReltn <=7)) //Father Mother In-Law
			{
                if(ageEnter < 18 )
                {
                	showAlertDialog(25,R.id.ageEditField,"Age cannot be less than 18");
                    return true;
                }else if(ageEnter > 75)
                {
                	showAlertDialog(26,R.id.ageEditField,"Age cannot be greater than 75");
                    return true;
                }
			}
			return false;
		}
	
	  private boolean checkHCBEmptyFields() {
		  String fieldData = getFieldData(R.id.hcbAmtEditField);
			if(fieldData.equals("")){
				showAlertDialog(6,R.id.hcbAmtEditField,"HCB Amount cannot be empty");				
					return true;				
			}else if(Long.parseLong(fieldData)<1000 )
			{				
				showAlertDialog(7, R.id.hcbAmtEditField, "Minimum Initial Daily Benefit cannot be less than RS.1000");
	            return true;
			}else if(cheqSumMultiple(1000, Integer.parseInt(fieldData)))
			{
				showAlertDialog(8, R.id.hcbAmtEditField, "HCB Amt. should be in multiples of Rs.1000");
	            return true;
			}else if(Integer.parseInt(fieldData)>4000 && noOfNext==0)
			{				
				showAlertDialog(9, R.id.hcbAmtEditField, "Maximum Initial Daily Benefit of Principal Insurer cannot be greater than Rs.4000");
	            return true;
			}
			
	       if(!vecDetails.isEmpty())
	        {
	    	  
	    	   // TODO Handling for Number format exception while Reading from a Vector
	            int hcbPI = Integer.parseInt(vecDetails.elementAt(5).toString());
	            //System.out.println("PI Amt **** " + hcbPI);
	            Spinner s = (Spinner)findViewById(R.id.ReltnPISelection);

	                 int spousePrem = 0;
	                 int childPrem = 0;
	                 int parentsPrem = 0;
	                 int countChild=0,tempChildPrem=0,countParent=0,tempParentPrem=0;
	                 boolean flagChild = false,flagParents = false;
	                 
	                if(s.getSelectedItemPosition()==1)
	                {
	                	flagForHCBValdtn = false;
	                }
	                
	                if(noOfNext!=0 && flagForHCBValdtn) // If spouse not yet selected then show valtn
	                {
	                	if(Integer.parseInt(getFieldData(R.id.hcbAmtEditField)) > hcbPI)
	                	{
	                	 showAlertDialog(10, R.id.hcbAmtEditField, "Initial Daily Benefit cannot be greater than HCB Amount of PI");
	     	             return true;
	                	}
	                }else if(noOfNext!=0 && s.getSelectedItemPosition()==1)
	                {
	                	if(Integer.parseInt(getFieldData(R.id.hcbAmtEditField)) > hcbPI)
	                	{
	                	 showAlertDialog(10, R.id.hcbAmtEditField, "Initial Daily Benefit cannot be greater than HCB Amount of PI");
	     	             return true;
	                	}
	                }
               
	                 
	                 for(int i=1;i<(vecDetails.size()/9);i++)
	                 {
	                    int hcbMember;
	                    int index = ((i)*9);
	                    if(vecDetails.elementAt(index + 5).equals(""))
	                    {
	                        hcbMember=0;
	                    }else
	                    {
	                        hcbMember = Integer.parseInt(vecDetails.elementAt(index + 5).toString());
	                    }
	                    int relatn = Integer.parseInt(vecDetails.elementAt(index + 1).toString().toString());

	                   
	                   /*  if(hcbMember > hcbPI)
	                     {
	                         showAlertDialog(10, R.id.hcbAmtEditField, "Initial Daily Benefit cannot be greater than HCB Amount of PI!");
	         	             return true;
	                     }*/
	                    
	                     if(relatn==1)          // Spouse
	                     {
	                         spousePrem =hcbMember;
	                          ////System.out.println("spouse Premium enter>>>>>>. " + spousePrem);
	                        // break;
	                     }
	                     if(relatn==2 || relatn==3) // Child
	                     {   
	                         childPrem = hcbMember;
	                         if(countChild!=0)
	                         {
	                             if(tempChildPrem!=childPrem)
	                             {
	                                 flagChild=true;
	                             }
	                         }
	                         countChild++;
	                         tempChildPrem = hcbMember;

	                         ////System.out.println("Child Premium enter>>>>>>. " + childPrem);
	                       //  break;
	                     }
	                     if(relatn==4 || relatn == 5 || relatn == 6 || relatn == 7)  // Parents
	                     {
	                         parentsPrem = hcbMember;
	                         if(countParent!=0)
	                         {
	                             if(tempParentPrem!=parentsPrem)
	                             {
	                                 flagParents=true;
	                             }
	                         }
	                         countParent++;
	                         tempParentPrem = hcbMember;
	                          ////System.out.println("parents Premium enter>>>>>>. " + parentsPrem);
	                        // break;
	                     }

	                     if(spousePrem!=0 && (hcbMember > spousePrem))
	                     {
	                      /*   String reltn ="";
	                         if(relatn==2 || relatn==3)
	                         {
	                             reltn = "Child ";
	                             System.out.println("Reltn selected " + relatn + " " + reltn);
	                         }else
	                         {
	                             reltn = "Parents ";
	                             System.out.println("else Reltn selected " + relatn + " " + reltn);
	                         }*/

	                         showAlertDialog(11, R.id.hcbAmtEditField, "HCB Amount cannot be greater than Spouse HCB Amount");
	         	             return true;
	                     }

	                     if(flagChild)
	                     {	                            
                             showAlertDialog(12, R.id.hcbAmtEditField, "All childrens HCB should be same");
	         	             return true;
	                        
	                     }else if(flagParents)
	                     { 
	                         showAlertDialog(13, R.id.hcbAmtEditField, "Parents HCB should be same");
	         	             return true;
	                     }
	                 }       
	        }
		  return false;
	  }
	  
	  private boolean checkTREmptyFields() {
		  String fieldData = getFieldData(R.id.plan903TrSAEditField);
			  
			  
		  if(findViewById(R.id.plan903TrSAEditField).getVisibility() == View.VISIBLE)
		  {
//			String fieldData = getFieldData(R.id.plan903TrSAEditField);
		    if(fieldData!="")
		    {
			if(Integer.parseInt(fieldData)<100000){
				showAlertDialog(14,R.id.plan903TrSAEditField,"Term Rider Sum should not be less than Rs.100000");				
					return true;			
			}else if(cheqSumMultiple(25000, Integer.parseInt(fieldData)))
			{
				showAlertDialog(15,R.id.plan903TrSAEditField,"Term Rider Sum should be in multiples of Rs.25000");				
				return true;	
			}else if(noOfNext==0){ 			

				String hcbAmt=getFieldData(R.id.hcbAmtEditField);
				final EditText et=(EditText)findViewById(R.id.plan903TrSAEditField);
				if(Integer.parseInt(fieldData)> (100*(Integer.parseInt(hcbAmt))))
				{				

				String text="Term Rider Sum cannot be greater than Rs."+ (100*(Integer.parseInt(hcbAmt)))+"!";				

				AlertDialog alertDialog = new AlertDialog.Builder(validatePlan903.this).create(); 
				alertDialog.setMessage(text); 
				alertDialog.setButton("OK", new DialogInterface.OnClickListener() {
				public void onClick(DialogInterface dialog, int which) {
				et.requestFocus();
				} 
				});
				alertDialog.show();
				hcbAmt="";
				text="";
				return true;

				}

			}else if(noOfNext!=0){

				String hcbAmt=getFieldData(R.id.hcbAmtEditField);
				final EditText et=(EditText)findViewById(R.id.plan903TrSAEditField);
				if(Integer.parseInt(fieldData)> (100*(Integer.parseInt(hcbAmt))))
				{			
				String text="Term Rider Sum cannot be greater than Rs."+ (100*(Integer.parseInt(hcbAmt)));
				AlertDialog alertDialog = new AlertDialog.Builder(validatePlan903.this).create(); 
				alertDialog.setMessage(text); 
				alertDialog.setButton("OK", new DialogInterface.OnClickListener() {
				public void onClick(DialogInterface dialog, int which) {
				et.requestFocus();
				} 
				});
				alertDialog.show();
				hcbAmt="";
				text="";				
				return true;

				} 

				}

		    }
		  }
		  
			return false;
	  }
	  
	  private boolean checkDABEmptyFields() {
		  String fieldData = getFieldData(R.id.plan903dabSaEditField);		  
		 
		  if(findViewById(R.id.plan903dabSaEditField).getVisibility() == View.VISIBLE)
		  {
		  //System.out.println("DAB Validations");
//		   String fieldData = getFieldData(R.id.plan903dabSaEditField);
		    if(fieldData!="")
		    {
			if(getFieldData(R.id.plan903TrSAEditField).equals(""))
			{
				//System.out.println("Term Rider sum compulsory");
				showAlertDialog(17,R.id.plan903TrSAEditField,"Term Rider Sum is compulsory for DAB sum");				
				return true;	
			}		  
			else if(Integer.parseInt(fieldData) < 25000){
				showAlertDialog(18,R.id.plan903dabSaEditField,"DAB Sum should not be less than RS.25000");				
					return true;			
			}else if(cheqSumMultiple(5000, Integer.parseInt(fieldData)))
            {               
            	showAlertDialog(19,R.id.plan903dabSaEditField,"DAB Sum should be in multiples of RS.5000");				
				return true;	
            }
            else if(Integer.parseInt(fieldData) > Integer.parseInt(getFieldData(R.id.plan903TrSAEditField)))
            {
            	showAlertDialog(20,R.id.plan903dabSaEditField,"DAB Sum cannot be greater than Term Rider Sum");				
				return true;	
            }
		    }
		  }
			return false;
	  }
	  
	  private boolean checkMembers()
	  {
		if(noOfNext==0)
        {
            if(!getFieldData(R.id.AddMembersEditField).equals(""))
            {
              if(Integer.parseInt(getFieldData(R.id.AddMembersEditField)) > 10)
              {
                  showAlertDialog(27,R.id.AddMembersEditField,"Maximum no. of members are 10");
                  return true;
              }
            }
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
	  
	  private String getFieldSelectedIndex(int selectionFieldID) {
			String fieldData="";
			try {
				Spinner selectionField=(Spinner)findViewById(selectionFieldID);
				fieldData=selectionField.getSelectedItemPosition()+"";
			} catch (Exception e) {
				e.printStackTrace();
			}
			return fieldData;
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
		  userDetails = new UserDetails();
		  userDetails.put(UserDetails.PLAN,"903"); 
		  userDetails.put(UserDetails.NAME, getFieldData(R.id.plan903PIName)); 
	  }
	  
	  private void displayResult(String result) {	
			//Log.i("Result", result);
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
	  public void setTextViewData(int TextId,String value){
			try {
				TextView textView=(TextView)findViewById(TextId);
				//if(value!=null && !value.equals("")){
					textView.setText(value);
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
	  
	  private void actionNext() 
	  {
	        noOfNext4Goto1stPage++;	        
	       
	        int index = noOfNext*9 + 9;
	        if(!vecDetails.isEmpty())
	        {
	            if(index > vecDetails.size())
	            {
	                 addData();
	                 //flag = false;
	            }else
	            {
	                setData();
	            }
	        }else
	        {
	            addData();
	        }
	        //System.out.println("Vector Details Size Next : " + vecDetails.size());

	        if(!checkNameEmptyFields() && !valtnSelection() && !checkAgeEmptyFields() && !checkHCBEmptyFields() && !checkTREmptyFields() && !checkDABEmptyFields() && !checkMembers())
	        {
	            //flagNext = true;
	            
	            setContentView(R.layout.planform903);
	            setPlanFormValues();
	            findViewById(R.id.PiNameEditField).requestFocus();
	            getNextData(); // latest 
	            noOfNext++;
	
	            Spinner s=(Spinner)findViewById(R.id.plan903premModeSelection);
	            if(s.getVisibility() == View.VISIBLE)
	            {
	            	removeField(R.id.plan903premModeTextLabel);
	            	removeField(R.id.plan903premModeSelection);
	            }
	            
	            EditText e = (EditText)findViewById(R.id.AddMembersEditField);
	            if(e.getVisibility() == View.VISIBLE)
	            {
	            	removeField(R.id.AddMembersTextLabel);
	            	removeField(R.id.AddMembersEditField);
	            }           
	            if(noOfNext==0)
	            {
	                setlabelFieldData(R.id.PinameTextLabel,"PI Name"); 
	            }else
	            {
	            	setlabelFieldData(R.id.PinameTextLabel,"Member Name "+noOfNext); 
	            }
	        }
	  }
	  
    private void addData() 
    { 
        /*
         * 0 - PI Name Or Member Name
         * 1 - Relation With PI
         * 2 - Age
         * 3 - Gender
         * 4 - Premium Mode
         * 5 - HCB Amt
         * 6 - Term Rider
         * 7 - DAB Sum
         * 8 - No of Members
         */
        //System.out.println("$$$$ Added Data Suceessfuly $$$$ " + "Vector Size " + vecDetails.size());
        vecDetails.addElement(getFieldData(R.id.PiNameEditField));
      
        Spinner s=(Spinner)findViewById(R.id.ReltnPISelection);
        if(s.getVisibility() == View.VISIBLE)
        {
             vecDetails.addElement(getFieldSelectedIndex(R.id.ReltnPISelection));
        }else
        {
            vecDetails.addElement("");
        }
     
        vecDetails.addElement(getFieldData(R.id.plan903ageEditField));
   
        vecDetails.addElement(getFieldSelectedIndex(R.id.GenderSelection));
        
        Spinner s1=(Spinner)findViewById(R.id.plan903premModeSelection);
        if(s1.getVisibility() == View.VISIBLE)
        {
            vecDetails.addElement(getFieldSelectedIndex(R.id.plan903premModeSelection));
        }else
        {
            vecDetails.addElement("");
        }
        vecDetails.addElement(getFieldData(R.id.hcbAmtEditField));
        
        if(findViewById(R.id.plan903TrSAEditField).getVisibility() == View.VISIBLE)
        {
          vecDetails.addElement(getFieldData(R.id.plan903TrSAEditField));
            
        }else
        {
             vecDetails.addElement("");
        }
        if(findViewById(R.id.plan903dabSaEditField).getVisibility() == View.VISIBLE)
        {
            vecDetails.addElement(getFieldData(R.id.plan903dabSaEditField));
             
        }else
        {
             vecDetails.addElement("");
        }
        
        if(findViewById(R.id.AddMembersEditField).getVisibility() == View.VISIBLE)
        {	         
            vecDetails.addElement(getFieldData(R.id.AddMembersEditField));
                 
        }else
        {
             vecDetails.addElement("");
        }  
    }
    
    private void setData()
    {
       //System.out.println("Set Data @@@@@@@@@@@@@@ " + noOfNext);
       int index = noOfNext*9;           
        vecDetails.setElementAt(getFieldData(R.id.PiNameEditField), index);
     
        Spinner s=(Spinner)findViewById(R.id.ReltnPISelection);
        if(s.getVisibility() == View.VISIBLE)
        {
             vecDetails.setElementAt(getFieldSelectedIndex(R.id.ReltnPISelection),(index+1));
        }else
        {
            vecDetails.setElementAt("",(index+1));
        }
      
        vecDetails.setElementAt(getFieldData(R.id.plan903ageEditField),(index+2));
    
        vecDetails.setElementAt(getFieldSelectedIndex(R.id.GenderSelection),(index+3));
        
        Spinner s1=(Spinner)findViewById(R.id.plan903premModeSelection);
        if(s1.getVisibility() == View.VISIBLE)
        {
            vecDetails.setElementAt(getFieldSelectedIndex(R.id.plan903premModeSelection),(index+4));
        }else
        {
            vecDetails.setElementAt("",(index+4));
        }
     
        vecDetails.setElementAt(getFieldData(R.id.hcbAmtEditField),(index+5));
        if(findViewById(R.id.plan903TrSAEditField).getVisibility() == View.VISIBLE)
        {         
          vecDetails.setElementAt(getFieldData(R.id.plan903TrSAEditField),(index+6));
           
        }else
        {
             vecDetails.setElementAt("",(index+6));
        }
        if(findViewById(R.id.plan903dabSaEditField).getVisibility() == View.VISIBLE)
        {            
            vecDetails.setElementAt(getFieldData(R.id.plan903dabSaEditField),(index+7));
            
        }else
        {
             vecDetails.setElementAt("",(index+7));
        }
        
        if(findViewById(R.id.AddMembersEditField).getVisibility() == View.VISIBLE)
        {          
            vecDetails.setElementAt(getFieldData(R.id.AddMembersEditField),(index+8));
                    
        }else
        {
             vecDetails.setElementAt("",(index+8));
        }  
    }
    private void setSpinnerSelectedData(int selectionFieldID,int seln) {
    	//	String fieldData="";
    		try {
    			Spinner selectionField=(Spinner)findViewById(selectionFieldID);
    			selectionField.setSelection(seln);
    		} catch (Exception e) {
    			e.printStackTrace();
    		}
    		//return fieldData;
    }
   
    private void getNextData() 
    {
        indexNextElement = (noOfNext*9)+9;  
        
       // //System.out.println("Values :: " + vecDetails.elementAt(indexNextElement));
        if(vecDetails.size() > indexNextElement)
        {
        	//System.out.println("Values :: " + vecDetails.elementAt(indexNextElement));
            setEditFieldData(R.id.PiNameEditField,vecDetails.elementAt(indexNextElement).toString());
            setSpinnerSelectedData(R.id.ReltnPISelection,Integer.parseInt(vecDetails.elementAt(indexNextElement+1).toString()));
            setEditFieldData(R.id.plan903ageEditField,vecDetails.elementAt(indexNextElement+2).toString());
            setSpinnerSelectedData(R.id.GenderSelection,Integer.parseInt(vecDetails.elementAt(indexNextElement+3).toString()));

            setEditFieldData(R.id.hcbAmtEditField,vecDetails.elementAt(indexNextElement+5).toString());
                       
            if(vecDetails.elementAt(indexNextElement+6).toString().equals(""))
            {
                if(vecDetails.elementAt(indexNextElement+1).toString().equals("0"))
                {                   
                	setEditFieldData(R.id.plan903TrSAEditField,"");
                }else
                {                
                   if(findViewById(R.id.plan903TrSAEditField).getVisibility() == View.VISIBLE)
                   {
                	   removeField(R.id.plan903TrSATextLabel);
                	   removeField(R.id.plan903TrSAEditField);
                   }

                }
            }else
            {            
            	setEditFieldData(R.id.plan903TrSAEditField,vecDetails.elementAt(indexNextElement+6).toString());
            }


            if(vecDetails.elementAt(indexNextElement+7).toString().equals(""))
            {
                if(vecDetails.elementAt(indexNextElement+1).toString().equals("0"))
                {
                	setEditFieldData(R.id.plan903dabSaEditField,"");
                }else
                {
                	if(findViewById(R.id.plan903dabSaEditField).getVisibility() == View.VISIBLE)
                    {
                 	   removeField(R.id.plan903dabSaTextLabel);
                 	   removeField(R.id.plan903dabSaEditField);
                    }
                }            
            }else
            {
            	setEditFieldData(R.id.plan903dabSaEditField,vecDetails.elementAt(indexNextElement+7).toString());
            }
        }
    }
    private void actionPrev() 
    {                
         noOfNext4Goto1stPage--;
         int index = noOfNext*9 + 9;

         if(index > vecDetails.size())
         {
             addData();          
             //System.out.println("Vector Details Size Prev: " + vecDetails.size());
         }else
         {
             setData();
         }
         if(!checkNameEmptyFields() && !valtnSelection() && !checkAgeEmptyFields() && !checkHCBEmptyFields() && !checkTREmptyFields() && !checkDABEmptyFields() && !checkMembers())
         {
           
            setContentView(R.layout.planform903);
            setPlanFormValues();
            findViewById(R.id.PiNameEditField).requestFocus();
            getPrevData((noOfNext*9) - 9);
         //   removeField(R.id.ReltnPISelection);
    	//	removeField(R.id.ReltnPITextLabel);

            noOfNext--;

            if(noOfNext!=0)
            {
            	Spinner s=(Spinner)findViewById(R.id.plan903premModeSelection);
                if(s.getVisibility() == View.VISIBLE)
                {
                	removeField(R.id.plan903premModeTextLabel);
                	removeField(R.id.plan903premModeSelection);
                }
                
                EditText e = (EditText)findViewById(R.id.AddMembersEditField);
                if(e.getVisibility() == View.VISIBLE)
                {
                	removeField(R.id.AddMembersTextLabel);
                	removeField(R.id.AddMembersEditField);
                }           
                setEditFieldData(R.id.PinameTextLabel,"Member Name ");           
            }else
            {
            	Spinner s=(Spinner)findViewById(R.id.ReltnPISelection);
                if(s.getVisibility() == View.VISIBLE)
                {
                	removeField(R.id.ReltnPITextLabel);
                	removeField(R.id.ReltnPISelection);
                }
            }
            if(noOfNext==0)
            {
                setlabelFieldData(R.id.PinameTextLabel,"PI Name"); 
            }else
            {
            	setlabelFieldData(R.id.PinameTextLabel,"Member Name "+noOfNext); 
            }
         }         
    }
    
    private void getPrevData(int indexElement) 
    {
    	//System.out.println("Values :: " + vecDetails.elementAt(indexElement));
        if(vecDetails.elementAt(indexElement).equals("0"))
        {        
        	setEditFieldData(R.id.PiNameEditField, "");
        }else
        {
        	setEditFieldData(R.id.PiNameEditField,vecDetails.elementAt(indexElement).toString());
        }

        if(noOfNext == 1)
        {
            setEditFieldData(R.id.plan903ageEditField,vecDetails.elementAt(indexElement+2).toString());
            setEditFieldData(R.id.AddMembersEditField,vecDetails.elementAt(indexElement+8).toString());
        }else 
        {
        	setSpinnerSelectedData(R.id.ReltnPISelection,Integer.parseInt(vecDetails.elementAt(indexElement+1).toString()));
        	setEditFieldData(R.id.plan903ageEditField,vecDetails.elementAt(indexElement+2).toString());
        }
        
        setSpinnerSelectedData(R.id.GenderSelection,Integer.parseInt(vecDetails.elementAt(indexElement+3).toString()));
        if(noOfNext==1)
        {
        	setSpinnerSelectedData(R.id.plan903premModeSelection,Integer.parseInt(vecDetails.elementAt(indexElement+4).toString()));
        }
       
        setEditFieldData(R.id.hcbAmtEditField,vecDetails.elementAt(indexElement+5).toString());
        if(vecDetails.elementAt(indexElement+6).toString().equals(""))
        {
            if(noOfNext != 1)
            {
                if(vecDetails.elementAt(indexElement+1).toString().equals("0"))
                {
                     ////System.out.println("IF >>> selected relation :: " + vecDetails.elementAt(indexElement+1));
                	setEditFieldData(R.id.plan903TrSAEditField,"");
                }else
                {
                	if(findViewById(R.id.plan903TrSAEditField).getVisibility() == View.VISIBLE)
                    {
                       removeField(R.id.plan903TrSATextLabel);
                       removeField(R.id.plan903TrSAEditField);
                    }
                }
            }
            else
            {
                checkTermRider(Integer.parseInt(vecDetails.elementAt(indexElement+2).toString())); // Index 6 becoz Form is newly created  
            }
        }else
        {            
        	setEditFieldData(R.id.plan903TrSAEditField,vecDetails.elementAt(indexElement+6).toString());
        }
       
         
        if(vecDetails.elementAt(indexElement+7).toString().equals(""))
        {
            if(noOfNext!=1)
            {
                if(vecDetails.elementAt(indexElement+1).toString().equals("0"))
                {
                	setEditFieldData(R.id.plan903dabSaEditField,"");
                }else
                {
                	if(findViewById(R.id.plan903dabSaEditField).getVisibility() == View.VISIBLE)
                    {
                 	   removeField(R.id.plan903dabSaTextLabel);
                 	   removeField(R.id.plan903dabSaEditField);
                    }
                }
            }else
            {
                 checkDAB(Integer.parseInt(vecDetails.elementAt(indexElement+2).toString()));
            }
        }else
        {
        	setEditFieldData(R.id.plan903dabSaEditField,vecDetails.elementAt(indexElement+7).toString());
        }

    }
    
    private void checkTermRider(int age) 
    {
        //System.out.println("Age >> " +age);
        if(age < 18 || age > 50 )
        {
        	if(findViewById(R.id.plan903TrSAEditField).getVisibility() == View.VISIBLE)
            {
               removeField(R.id.plan903TrSATextLabel);
               removeField(R.id.plan903TrSAEditField);
            }       
        }else
        {
        	if(findViewById(R.id.plan903TrSAEditField).getVisibility() != View.VISIBLE)
            {
               showField(R.id.plan903TrSATextLabel);
               showField(R.id.plan903TrSAEditField);
            }        
        }
    }
    
    private void showField(int id){
		View v=findViewById(id);
		if(v!=null){
			v.setVisibility(View.VISIBLE);		
		}
	}
    
    private void checkDAB(int age)
    {
        if(age < 18 || age > 50 )
        {           
        	if(findViewById(R.id.plan903dabSaEditField).getVisibility() == View.VISIBLE)
            {
         	   removeField(R.id.plan903dabSaTextLabel);
         	   removeField(R.id.plan903dabSaEditField);
            }
        }else
        {
        	if(findViewById(R.id.plan903dabSaEditField).getVisibility() != View.VISIBLE)
            {
         	   showField(R.id.plan903dabSaTextLabel);
         	   showField(R.id.plan903dabSaEditField);
            }
        }
    }
    
    private boolean valtnSelection()
    {
    	final Spinner s = (Spinner)findViewById(R.id.ReltnPISelection);
    	if(noOfNext>0)
    	{
	    	if(s.getSelectedItemPosition()==0)
	    	{
	    		 showAlert("Please select Relation with PI",s);
	    		 return true;
	    	}
    	}
    	return false;
    }
    private boolean validationonReltnOfPI(){
		
    	if(noOfNext >= 0)
        {
    		
            if(vecDetails.size() > 9) // If more than PI Entry
            {
                checkRelationEntry();
            }
        }    	
    	
    	//checkRelationEntry();
		final Spinner spinner=(Spinner)findViewById(R.id.ReltnPISelection);
		
		
		spinner.setOnItemSelectedListener(
                new OnItemSelectedListener() {                

					public void onItemSelected(AdapterView<?> arg0, View arg1,
							int arg2, long arg3) {
						//Log.i("getage","validatn");
						//    ageMin="";
			                // ageMax="";
						if(countSpouse==1)
				    	{
							if(spinner.getSelectedItemPosition()==1)
							{
								flagSpouse=true;
								
							}else
							{
								flagSpouse=false;
							}
				    	}
						if(countFather==1)
				    	{
							if(spinner.getSelectedItemPosition()==4)
							{
								flagFather=true;
							}else
							{
								flagFather=false;
							}
				    	}
						if(countMother==1)
				    	{
							if(spinner.getSelectedItemPosition()==5)
							{
								flagMother=true;
							}else
							{
								flagMother=false;
							}
				    	}
						if(countFatherinlaw==1)
				    	{
							if(spinner.getSelectedItemPosition()==6)
							{
								flagFatherInLaw=true;
							}else
							{
								flagFatherInLaw=false;
							}
				    	}
						if(countMotherinlaw==1)
				    	{
							if(spinner.getSelectedItemPosition()==7)
							{
								flagMotherInLaw=true;
							}else
							{
								flagMotherInLaw=false;
							}
				    	}
			            
			     			int fieldDatareltn=spinner.getSelectedItemPosition();	
			     			if(getFieldData(R.id.PiNameEditField).equals(""))
			     			{
			     				// showAlertDialog(0,R.id.PiNameEditField,"Name Cannot be empty!");
			     			}
			     			
			     			else if(flagSpouse)
			                   {    
			     				  //Log.i("Spouse entry ","Twice");
			                     //  showAlertDialog(6,R.id.ReltnPISelection,"Spouse entry can not be created twice!");
			                       showAlert("Spouse entry can not be created twice!",spinner);
			                      
			                   }else
			                   if(flagFather)
			                   {  
			                	     //System.out.println("::::::::Showing Alert::::::");
			                	     showAlert("Father entry can not be created twice!",spinner);
			                 			
			                 	 // showAlertForSpinner();            	 
			                     //  showAlertDialog(7,R.id.ReltnPISelection,"Father entry can not be created twice!");
			                     
			                   }else if(flagMother)
			                   {  
			                      // showAlertDialog(8,R.id.ReltnPISelection,"Mother entry can not be created twice!");
			                       showAlert("Mother entry can not be created twice!",spinner);
			                   }else if(flagFatherInLaw)
			                   {  
			                      // showAlertDialog(9,R.id.ReltnPISelection,"Father In-Law entry can not be created twice!");
			                       showAlert("Father In-Law entry can not be created twice!",spinner);
			                   }else if(flagMotherInLaw)
			                   { 
			                       //showAlertDialog(10,R.id.ReltnPISelection,"Mother In-Law entry can not be created twice!");
			                       showAlert("Mother In-Law entry can not be created twice!",spinner);
			                   }
			               
								else if(fieldDatareltn==1)
								{
									 ageMin="18";ageMax="65";
									 setlabelFieldData(R.id.plan903ageTextLabel, "Age("+ageMin+" to "+ageMax+")");
									 showField(R.id.plan903TrSATextLabel);
									 showField(R.id.plan903TrSAEditField);
									 showField(R.id.plan903dabSaTextLabel);
									 showField(R.id.plan903dabSaEditField);									 
								}						
								else if(fieldDatareltn == 2 ||  fieldDatareltn == 3)
								{	
									//System.out.println("In age validation");
									 ageMin="0";ageMax="17";                                   	
					                 setlabelFieldData(R.id.plan903ageTextLabel, "Age("+ageMin+" to "+ageMax+")");
					                 /*
					                  * Rider Not Availabe for son & Daughter 
					                  */
					                 removeField(R.id.plan903TrSATextLabel);
					                 removeField(R.id.plan903TrSAEditField);
					                 removeField(R.id.plan903dabSaTextLabel);
					                 removeField(R.id.plan903dabSaEditField);
					                 					                 
								}else if(fieldDatareltn >= 4 || fieldDatareltn <=7)
								{
									 ageMin="18";ageMax="75";
									 setlabelFieldData(R.id.plan903ageTextLabel, "Age("+ageMin+" to "+ageMax+")");
									 
									 /*
					                  * Rider Not Availabe for Father,Mother,In Laws
					                  */
									 removeField(R.id.plan903TrSATextLabel);
									 removeField(R.id.plan903TrSAEditField);
									 removeField(R.id.plan903dabSaTextLabel);
									 removeField(R.id.plan903dabSaEditField);
								}	
			     			
				     			if(fieldDatareltn==2 || fieldDatareltn == 4 || fieldDatareltn == 6)
				                {
				     				// set default to Male
				     				setSpinnerSelectedData(R.id.GenderSelection, 0);				                    
				                }else
				                {
				                	// set default to Female
				                	setSpinnerSelectedData(R.id.GenderSelection, 1);
				                }								
							
					}

					public void onNothingSelected(AdapterView<?> arg0) {
				
						
					}
				
                });
		return false;
		
	}   
   

    protected void showAlert(String msg, final Spinner spinner) {
    	//System.out.println("in show alert");
    	 AlertDialog.Builder builder =new AlertDialog.Builder(validatePlan903.this);         
          builder.setMessage(msg);
          builder.setNegativeButton("OK", new DialogInterface.OnClickListener() {
				
				public void onClick(DialogInterface dialog, int which) {
					// TODO Auto-generated method stub
					
					setSpinnerSelectedData(R.id.ReltnPISelection, 0);
					spinner.setFocusable(true);
					spinner.requestFocus();
		
					
				}
			});
         builder.show();
		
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
    
    private void checkRelationEntry() 
    {
    	 //System.out.println(":: In check relation entry :: " + noOfNext);
         try{
      //   String member = Integer.toString(chgReltnWithPI.getSelectedIndex());
         countFather=0;countSpouse=0;
         countMother=0;countFatherinlaw=0;countMotherinlaw=0;
         for(int i=1;i<(vecDetails.size()/9);i++)
         {
             int index = ((i)*9);                   
             String relatnselctedUptil;

             relatnselctedUptil = vecDetails.elementAt(index + 1).toString();
             //System.out.println(":: Relation Selected Uptil :: " + relatnselctedUptil);

             if(relatnselctedUptil.equals("1"))
             {
                countSpouse++;
                if(countSpouse>=2)
                {                     
                    flagSpouse = true;
                    break;
                }
             }else if(relatnselctedUptil.equals("4"))
             {
                countFather++;
                //System.out.println("Count Father :: " + countFather);
                
                if(countFather>=2)
                {
                    flagFather = true;
                   
                    break;
                }
             }else if(relatnselctedUptil.equals("5"))
             {
                countMother++;
                if(countMother>=2)
                {
                    flagMother = true;
                    break;
                }
             }else if(relatnselctedUptil.equals("6"))
             {
                 countFatherinlaw++;
                 if(countFatherinlaw>=2)
                 {
                    flagFatherInLaw = true;
                    break;
                 }
             }else if(relatnselctedUptil.equals("7"))
             {
                 countMotherinlaw++;
                 if(countMotherinlaw>=2)
                 {
                    flagMotherInLaw = true;
                    break;
                 }
             }

         }
         }catch(Exception e)
         {
             
         }
    }

	public void onItemSelected(AdapterView<?> arg0, View arg1, int arg2,
			long arg3) {
		// TODO Auto-generated method stub
		//Log.i("onItem Selected", "....");
		validationonReltnOfPI();
		
	}

	public void onNothingSelected(AdapterView<?> arg0) {
		// TODO Auto-generated method stub
		
	}
	
	private boolean cheqSumMultiple(int step,int sum)
    {
        int i=0;       
        boolean flag = false;
       
        while(i<sum)
        {
           i=i+step;
        //   // ////System.out..println("term step :: "+i);
           if(i==sum)
           {
            //   // ////System.out..println("Valid SA::::");
               flag=true;

           }else
           {
             //  // ////System.out..println("InValid SA::::");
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

	public void afterTextChanged(Editable arg0) {
		// TODO Auto-generated method stub
		if(currentView.equals(findViewById(R.id.plan903ageEditField)))
		{			
			Spinner spinner=(Spinner)findViewById(R.id.ReltnPISelection);
			int selc = spinner.getSelectedItemPosition();
			int age=0;
			if(!getFieldData(R.id.plan903ageEditField).equals(""))
			{
			   age = Integer.parseInt(getFieldData(R.id.plan903ageEditField));
			}			
           
            if(selc==0 || noOfNext==0)
            {   
            	//System.out.println("In If " + selc);
                checkTermRider(age); 
                checkDAB(age);            
            }
            /*else
            {
            	//System.out.println("In Else " + selc);
                checkTermRider(age); 
                checkDAB(age);
            }*/  
		}else if(currentView.equals(findViewById(R.id.AddMembersEditField)))
		{
			if(getFieldData(R.id.AddMembersEditField).equals(""))
			{
				Noofmembers = 0;
			}else
			{
				Noofmembers = Integer.parseInt(getFieldData(R.id.AddMembersEditField));
			}
		}
	}

	public void beforeTextChanged(CharSequence arg0, int arg1, int arg2,
			int arg3) {
		// TODO Auto-generated method stub
		
	}

	public void onTextChanged(CharSequence arg0, int arg1, int arg2, int arg3) {
		// TODO Auto-generated method stub
		//Changed by Pawan on 10-01-12.start
		if(currentView.equals(findViewById(R.id.plan903ageEditField)))
		{
			//Log.i("OnTextChange","Age");
			String name = getFieldData(R.id.plan903ageEditField);
			if(!name.equals(""))
			{
				showRequiredButton();
			}
		}
		else if(currentView.equals(findViewById(R.id.AddMembersEditField)))
		{
			//Log.i("OnTextChange","addMember");
			
			if(getFieldData(R.id.AddMembersEditField).equals(""))
			{
				Noofmembers = 0;
				showRequiredButton();
			}else
			{
				Noofmembers = Integer.parseInt(getFieldData(R.id.AddMembersEditField));
				showRequiredButton();
			}			
		}
		//Changed by Pawan on 10-01-12.end
	}	
	
    private void calculate() throws Exception 
    {
        ylyRebateMode = 0.02;
        hlyRebateMode = 0.01;

        // ////System.out.println("Member into the family >>> " + vecDetails.elementAt(8));
        int noMember=0 ;
        if(vecDetails.elementAt(8).toString().equals(""))
        {
            noMember = 0;
        }else
        {
            noMember = Integer.parseInt(vecDetails.elementAt(8).toString());
        }
        long[] prem = new long[noMember+1];
       //  long[] prem = new long[vecDetails.size()/9];
        ////System.out.println("Member into the family >>> " + noMember);
     //  for(int i = 0; i < (vecDetails.size()/9) ; i++)
        for(int i = 0; i < (noMember+1) ; i++)
        { 
            int index = (i*9);  
            double hcbRate = getHCBRate(i);
            ////System.out.println("HCB Rate$$$$$$$$$ " + hcbRate);
            if(hcbRate == 0)
            {
                prem[i] = 0;
            }else
            {
                prem[i]=lessHCBRebate(i,getPremium(hcbRate));
              
                if(vecDetails.elementAt(index+1).equals("1") || i==0) // Age PI Or Spouse
                {
                    int age = Integer.parseInt(vecDetails.elementAt(index+2).toString());
                    if(age >=18 && age <=50)
                    {                    
                        prem[i] = addRiders(i,prem[i]);
                        ////System.out.println("Rider Prem $$$$$$$$$ " + addRiders(i,prem[i]));
                    }
                }                
                prem[i]=getPremiumModeWise(prem[i]);
            }
            //System.out.println("Final Premium $$$$$$$$$ " + i + "::"+prem[i]);
        }        
        result = getResult(prem,noMember);
       // displayResult(result);      
       
    }
    
    private double getHCBRate(int noNext)
    {
         int index = (noNext*9);
         fileName = "";
         int rateIndex[];
         String filename = checkfileNames(noNext);
         if(filename.equals(""))
         {
             ////System.out.println("Return filename " + filename);
             return 0.0D;
         }
      //   ////System.out.println("FileName ::: " + filename);
         HCBRateIndex =  Integer.parseInt(vecDetails.elementAt(index + 2).toString()) - agemin + 2;
        // ////System.out.println("No of next :: " + noOfNext + " Iterations :: "+noNext);
         Reader rd=new Reader(this);
         if(vecDetails.elementAt(index+3).toString().equals("0")) // Male
         {
            rateIndex=new int[]{0};         
         }else // Female
         {
             rateIndex=new int[]{1};          
         }
         rd.getRowColData(filename ,HCBRateIndex, rateIndex);
         Vector data=rd.getrequiredData();
         String hcbAmt="";

         if(noNext == 0)
         {
             hcbAmt = vecDetails.elementAt(5).toString();
             ////System.out.println("On every first page index :: " + index);
             ////System.out.println("HCB Amt index :: " + (index-9)+5);
         }else
         {
             hcbAmt = vecDetails.elementAt(index+5).toString();
             ////System.out.println("On every first page index :: " + index);
             ////System.out.println("HCB Amt index :: " + (index+5));
         }

         if(data.size()>0)
         {
             try
             {
                 String dataTemp=(String)data.elementAt(0);                 
                 ////System.out.println("In 1000 PremiumRate "+dataTemp);
                 if(hcbAmt.equals("1000"))
                 {
                     return Double.parseDouble(dataTemp);
                 }else if(hcbAmt.equals("2000"))
                 {
                     return (Double.parseDouble(dataTemp)*2);
                 }else if(hcbAmt.equals("3000"))
                 {
                     return (Double.parseDouble(dataTemp)*3);
                 }else if(hcbAmt.equals("4000"))
                 {
                     return (Double.parseDouble(dataTemp)*4);
                 }                 
             }catch(Exception e)
             {
                 return 0.0D;
             }
         }
         return 0.0D;
    }

    private long getPremium(double hCBRate) throws Exception
    {  
    //   ////System.out.println("Mode ::: " + vecDetails.elementAt(4));
       if(vecDetails.elementAt(4).toString().equals("0")) // Yearly
        {
          // ////System.out.println("No of next  >>> " + noOfNext + "HCB Rate :: " +hCBRate);

         return MathFunctions.roundOF(hCBRate - (hCBRate*ylyRebateMode)); // Minus Mode Rebate
       }else if(vecDetails.elementAt(4).toString().equals("1")) // Half-Yearly
       {
          return MathFunctions.roundOF((hCBRate - (hCBRate*hlyRebateMode)));
       }else
       {
           return MathFunctions.roundOF(hCBRate);
       }
    }

    private int getHCBRebate(int hcbAmt,int noNext) 
    {
        int rebate;
        int rebateNext;
    
        if(noNext == 0)
        {
             rebate =  500;
             rebateNext = 500;
        }else
        {
            rebate = 250;
            rebateNext = 250;
        }
        int i = 2000;
        while(i<=4000)
        {
            if(i == hcbAmt)
            {
                return rebate;
            }else
            {
                rebate = rebate + rebateNext; 
            }
            i = i + 1000;
        }
        return rebate;
    }

    private String checkfileNames(int noNext)
    {       
         int index = (noNext*9);
         if(index!=0)
         {
             ////System.out.println("Size            @@@@@@@@ " + vecDetails.size());
             ////System.out.println("index @@@@@@@@ " + index);
             if(index < vecDetails.size())
             {
                 return getfileNames(noNext);
             }else
             {
                 return "";
             }
         }else
         {
            return getfileNames(noNext);
         }
    }

    private String getfileNames(int noNext)
    {
         int index = (noNext*9);
         int age;
         try{
             age = Integer.parseInt(vecDetails.elementAt(index+2).toString());
         }catch(NumberFormatException e)
         {
             ////System.out.println("In Number format exception");
             age = -1;
             return "";
         }
         if(noNext == 0)
         {
            agemin= 18;
            fileName = "props/Health Plan/plan903/HCBRatePI.txt";
         }else if(age >= 0 && age <=17)
         {
             agemin=0;
             fileName = "props/Health Plan/plan903/HCBRateChild.txt";
         }else if(age >= 18 && age <= 75)
         {
             agemin=18;
             fileName = "props/Health Plan/plan903/HCBRateOther.txt";
         }
         return fileName;
    }

    private long lessHCBRebate(int noNext,long prem) 
    {
        long premium = 0;
        int index = (noNext*9); 
         
        try
        {
            if(vecDetails.elementAt(index+5).toString().equals("1000"))
            {
                premium = prem;
            }else
            {
                premium = prem - getHCBRebate(Integer.parseInt(vecDetails.elementAt(index+5).toString()),noNext);
              //  ////System.out.println("Premium B4 :: " + prem + "HCB Rebate :: " + getHCBRebate(Integer.parseInt(vecDetails.elementAt(index+5).toString()),noNext));
            }
        }catch(NumberFormatException e)
        {
            return 0;
        }        
        return premium;  
    }

    private String getResult(long[] prem,int noMember)
    {       
        String result="";
        long TotalPrem=0;
          ////System.out.println("In show result " + noMember);
        for(int i = 0; i < (noMember+1) ; i++)
        {
            String temp="";
            String hcbAmt,LifeCover,AccCover,name;
            if(prem[i]!=0)
            {
            int index = (i*9);
            if(vecDetails.elementAt(index+1).toString().equals("")) // PI
            {
                hcbAmt = vecDetails.elementAt(index+5).toString();
                LifeCover = vecDetails.elementAt(index+6).toString();
                AccCover = vecDetails.elementAt(index+7).toString();

                if(!LifeCover.equals("") && AccCover.equals(""))
                {
                    temp = "Self: Daily HCB- "+hcbAmt+", Life cover- "+LifeCover; 
                    LifeCoverSpouse="0";
                    AACSpouse="0";
                }
                else if(!LifeCover.equals("") && !AccCover.equals(""))
                {
                     temp = "Self: Daily HCB- "+hcbAmt+", Life cover- "+LifeCover+", Acc.cover- "+AccCover;
                     LifeCoverSpouse="0";
                     AACSpouse="0";
                   
                }else
                {
                    temp = "Self: Daily HCB- "+hcbAmt;LifeCoverSpouse="0";
                    LifeCoverSpouse="0";
                    AACSpouse="0";
                    
                    
                }          
            }
            else
            {
                name = vecDetails.elementAt(index+0).toString();
                hcbAmt = vecDetails.elementAt(index+5).toString();
                LifeCover = vecDetails.elementAt(index+6).toString();
                AccCover = vecDetails.elementAt(index+7).toString();                
                
                if(!LifeCover.equals("") && AccCover.equals(""))
                {
                    temp = name+": HCB- "+hcbAmt+", Life cover- "+LifeCover;
                    SpouseName=name;
                    LifeCoverSpouse=LifeCover;
                    AACSpouse="0";
                    
                }
                else if(!LifeCover.equals("") && !AccCover.equals(""))
                {
                     temp = name+": HCB- "+hcbAmt+", Life cover- "+LifeCover+", Acc.cover- "+AccCover;
                     SpouseName=name;
                     LifeCoverSpouse=LifeCover;
                     AACSpouse=AccCover;
                     //System.out.println("%%%%%Printing Life Cover " +LifeCoverSpouse);
                     //System.out.println("%%%%%Printing ACC Cover " +AACSpouse);
                }else
                {
                    temp = name+": HCB- "+hcbAmt;                    
                }
            }    
            
          //  //System.out.println("Member NAme < :: >" +  vecDetails.elementAt(index+0));
            ////System.out.println("HCB Member < :: >" +  vecDetails.elementAt(index+5));
          
            }
            if(!temp.equals(""))
            {
                result = result + temp+"\n";
            }

            TotalPrem = TotalPrem + prem[i];
            
           
        }

        AnnualPrem = TotalPrem;
        PremiumMode = getModes(Integer.parseInt(vecDetails.elementAt(4).toString()));        

        return  "Dear " + vecDetails.elementAt(0) + ",your premium for Jeevan Arogya policy is Rs. " + TotalPrem+"\nBenefits are:"+
                "\n"+result+"MSB for all is 100 times of HCB";
        
    }

    private long addRiders(int noNext, long prem) 
    {
        ////System.out.println("Premium b4 :: " + prem);
        String filename = "props/Health Plan/plan903/TermRiderRate.txt";
        double Rate=0;
        int index = (noNext*9); 
        int age = Integer.parseInt(vecDetails.elementAt(index+2).toString());
        ////System.out.println("Age of member :: " + age);
       
        String strTermRider = vecDetails.elementAt(index+6).toString();
        String strDABSum = vecDetails.elementAt(index+7).toString();        
        int TermRiderSum,DABSum;
        if(strTermRider.equals(""))
        {
            TermRiderSum=0;
        }else
        {
            TermRiderSum = Integer.parseInt(strTermRider);
        }
        
        if(strDABSum.equals(""))
        {
            DABSum = 0;
        }else
        {
            DABSum = Integer.parseInt(strDABSum);
        }
        int term = Math.min((60-age),35);
        
        String[] searchData=new String[]{Integer.toString(age),Integer.toString(term)};

        int[] searchDataIndex=new int[]{0,1};

        int[] requiredDataIndex=new int[]{2};

        Reader rd=new Reader(this,searchData, searchDataIndex,filename,false, requiredDataIndex);
        rd.searchData();
        Vector data=rd.getrequiredData();       
        String[] dataTemp=null;
        if(data.size() > 0)
        {
              dataTemp=(String[])data.elementAt(0);     
        }
        if(dataTemp[0] != null)
        {
            Rate = Double.parseDouble(dataTemp[0]);
        }else
        {
            Rate = 0;
        }
        ////System.out.println("Term Rider rate : " +Double.parseDouble(dataTemp[0]));
        long TermRiderPrem = MathFunctions.roundOF((TermRiderSum/1000.0D)*Rate);
        long DABPrem = MathFunctions.roundOF((DABSum/1000.0D)*0.5);
        
       return prem + TermRiderPrem + DABPrem;
    }
    
    private long getPremiumModeWise(long prem)
    {
       long premium=0;
       if(vecDetails.elementAt(4).toString().equals("0")) // Yearly
       {
           premium = prem;
       }
       else if(vecDetails.elementAt(4).toString().equals("1")) //Half-Yearly
       {
           premium = MathFunctions.roundOF(prem/2.0);
       }else if(vecDetails.elementAt(4).toString().equals("2")) // Quarterly
       {
            premium = MathFunctions.roundOF(prem/4.0);
       }else if(vecDetails.elementAt(4).toString().equals("3")) // Monthly
       {
            premium = MathFunctions.roundOF(prem/12.0);
       }
       return premium;
    }
    
    private String getModes(int SelectedIndex)
    {
        if(SelectedIndex==0)
        {
            return "Yearly";
        }else if(SelectedIndex == 1)
        {
            return "Half-Yearly";
        }else if(SelectedIndex == 2)
        {
            return "Quarterly";
        }else if(SelectedIndex == 3)
        {
            return "Monthly";
        }
        return "Yearly";
    }
    
    private void showFirstPage()
    {        
    	setContentView(R.layout.planform903);
        setPlanFormValues();
        findViewById(R.id.PiNameEditField).requestFocus();
        noOfNext4Goto1stPage=0;        
       
        noOfNext=0;

        setEditFieldData(R.id.PiNameEditField,vecDetails.elementAt(0).toString());        
        setEditFieldData(R.id.plan903ageEditField,vecDetails.elementAt(2).toString());
        setSpinnerSelectedData(R.id.GenderSelection,Integer.parseInt(vecDetails.elementAt(3).toString()));
        setSpinnerSelectedData(R.id.plan903premModeSelection,Integer.parseInt(vecDetails.elementAt(4).toString()));
        setEditFieldData(R.id.hcbAmtEditField,vecDetails.elementAt(5).toString());
        if(vecDetails.elementAt(6).equals(""))
        {
         checkTermRider(Integer.parseInt(vecDetails.elementAt(2).toString()));
        }else
        {
        	setEditFieldData(R.id.plan903TrSAEditField,vecDetails.elementAt(6).toString());
        }
        if(vecDetails.elementAt(7).equals(""))
        {
        	checkDAB(Integer.parseInt(vecDetails.elementAt(2).toString()));
        }else
        {
        	setEditFieldData(R.id.plan903dabSaEditField,vecDetails.elementAt(7).toString());
        }
        setEditFieldData(R.id.AddMembersEditField,vecDetails.elementAt(8).toString());       

        removeField(R.id.ReltnPISelection);
		removeField(R.id.ReltnPITextLabel);	
    }
    
    private void resetData()
    {
         //alert = new Alert("Info","This will reset the current page data", null, AlertType.INFO);
    	AlertDialog alertDialog = new AlertDialog.Builder(validatePlan903.this).create();
		alertDialog.setTitle("INFO");		
		alertDialog.setMessage("This will reset the current page data");			
		alertDialog.setButton("Yes", new DialogInterface.OnClickListener() {
		      public void onClick(DialogInterface dialog, int which) {
		    				    	
		          findViewById(R.id.PiNameEditField).requestFocus();
		          
		    	  setEditFieldData(R.id.PiNameEditField,"");
                  if(noOfNext4Goto1stPage!=0)
                  {
                	  setSpinnerSelectedData(R.id.ReltnPISelection,0);
                	  setTextViewData(R.id.plan903ageTextLabel, "Age(18 to 65)");
                     
                  }else
                  {
                	  setSpinnerSelectedData(R.id.plan903premModeSelection,0);
                      setEditFieldData(R.id.AddMembersEditField, "");
                  }
                  setEditFieldData(R.id.plan903ageEditField, "");
                  setSpinnerSelectedData(R.id.GenderSelection,0);
                  setEditFieldData(R.id.hcbAmtEditField, "");
                  if(findViewById(R.id.plan903TrSAEditField).getVisibility()==View.VISIBLE)
                  {
                	  setEditFieldData(R.id.plan903TrSAEditField, "");
                  }
                  if(findViewById(R.id.plan903dabSaEditField).getVisibility()==View.VISIBLE)
                  {
                	  setEditFieldData(R.id.plan903dabSaEditField, "");
                  }                 
               		 
		    } 
		});
		alertDialog.setButton2("No", new DialogInterface.OnClickListener() {
		      public void onClick(DialogInterface dialog, int which) {
		    	
		       //here you can add functions
		 
		    } 
		});
		alertDialog.show();     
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
    
    private void showResultPage() 
    {
    	Bundle bundle=new Bundle();
		bundle.clear();
		bundle.putInt("PlanNumber", planNumber);		
		bundle.putString("PI NAME", "SELF");
		bundle.putString("SPOUSE NAME", SpouseName);
		bundle.putString("HCB SELF",(String) vecDetails.elementAt(5));
		//System.out.println("PRINTING SIZE OF VECTOR "+vecDetails.size());
		int vectorValue=vecDetails.size();
		int vectorValue1=vecDetails.size();
		vectorValue=((vectorValue/9)-1);
		if (vectorValue1>9){
			for (int i=1; i<=vectorValue; i++){
				////System.out.println("I val ::: " + i);
				int j=(i*9);
				bundle.putString("Member Name"+(i), (String) vecDetails.elementAt(j));
				//System.out.println("Printing Members Name Value "+ vecDetails.elementAt(j) + j);
				//System.out.println("Printing Members Name NUmber"+ i );				
				
				int k=((i*9)+5);
				bundle.putString("HCB Member"+(i),(String) vecDetails.elementAt(k));
				//System.out.println("Printing HCB Amt Value "+ vecDetails.elementAt(k) +k);				
			}			
		}		
		if (vectorValue1>=8){
			for(int i=10; i>vectorValue; i--){
				bundle.putString("Member Name"+(i), "0");
				//System.out.println("DECRIMENTING VALUE mEMEBER NAME"+i );
				bundle.putString("HCB Member"+(i), "0");
				//System.out.println("DECRIMENTING VALUE HCB NAME"+i );
			}
		}		

		bundle.putString("LIFECOVER SELF",(String) vecDetails.elementAt(6));
		bundle.putString("LIFECOVER SPOUSE",LifeCoverSpouse);		

		//System.out.println("Printing AAC of plan 903 "+ getFieldData(R.id.plan903dabSaEditField));
		bundle.putString("AAC SELF", (String) vecDetails.elementAt(7));		
		bundle.putString("AAC SPOUSE", AACSpouse);		

		mMode=getModes(Integer.parseInt(vecDetails.elementAt(4).toString()));
		bundle.putString("MODE", mMode);
		
		bundle.putLong("PREMAMT", AnnualPrem);
		//System.out.println("PRINTING TOTAL PREMIUM" +AnnualPrem);
		
		SharedPreferences userInfoPrefs = PreferenceManager.getDefaultSharedPreferences(this);
		String registeredName = userInfoPrefs.getString("Name", "");

		bundle.putString("rs", result+"\n\nPlease contact - "+registeredName);
    	
		Intent resultview=new Intent(this, resultPage903.class);
		resultview.putExtras(bundle);    			
		startActivity(resultview);    
		
	}
    //Changed by Pawan on 10-01-12 .start
    private void showRequiredButton()
    {
		if(noOfNext==0 && Noofmembers==0)
		{
			//System.out.println("First Page :: No Members Added");
			showAllButton();
			
			removeButton(R.id.nextBtn903);
			removeButton(R.id.prvBtn903);
			removeButton(R.id.goTo1stPageBtn903);
		}else if(noOfNext==0 && Noofmembers!=0)
		{
			//System.out.println("First Page :: Members Added");
			showAllButton();
			
			//removeButton(R.id.prvBtn903);
			//removeButton(R.id.goTo1stPageBtn903);
			
			makeButtonInvisible(R.id.prvBtn903);
			makeButtonInvisible(R.id.goTo1stPageBtn903);
			
			//LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(100, 50, 0);

			/*TableLayout.LayoutParams params = new TableLayout.LayoutParams(LayoutParams.WRAP_CONTENT, LayoutParams.FILL_PARENT);
			params.weight = 0;

	        Button nxtBtn = (Button)findViewById(R.id.nextBtn903);
	        nxtBtn.setLayoutParams(params);
	        
	        removeField(R.id.btnGap2);
	        removeField(R.id.btnGap3);*/
		}
		else if((noOfNext)==Noofmembers )
	    {
			//System.out.println(":: Last Page ::");
			showAllButton();
			
			removeButton(R.id.backBtn903);
			removeButton(R.id.nextBtn903);
	    }         
	    else if(Noofmembers >= 1 && Noofmembers <=10)
	    {
	    	//System.out.println(":: In Between Pages ::");  
	    	showAllButton();
	        removeButton(R.id.backBtn903);
	    }
    }
    
    private void removeButton(int id){
		Button button = (Button)findViewById(id);
		if(button!=null){
			button.setVisibility(View.GONE);
		}
	}
    
    private void makeButtonInvisible(int id){
		Button button = (Button)findViewById(id);
		if(button!=null){
			button.setVisibility(View.INVISIBLE);
		}
	}
    
    private void showButton(int id){
		Button button = (Button)findViewById(id);
		if(button!=null){
			button.setVisibility(View.VISIBLE);
		}
	}
    
    private void showAllButton()
    {
    	showButton(R.id.nextBtn903);
		showButton(R.id.prvBtn903);
		showButton(R.id.goTo1stPageBtn903);
		showButton(R.id.resetBtn903);
		showButton(R.id.backBtn903);
		showButton(R.id.calculateBtn903);
    }
    
    private void setButtonListener()
    {
    	Button calculateBtn903 = (Button)findViewById(R.id.calculateBtn903);
    	calculateBtn903.setOnClickListener(new OnClickListener() {
 		
 		public void onClick(View v)
 		{
 			try
 			{
 				//System.out.println("calculating commission");
 				calculateResult();    
 			}
 			catch(Exception e)
 			{
 				e.printStackTrace();
 			}
 		}
        });
    	
    	Button nextBtn903 = (Button)findViewById(R.id.nextBtn903);
    	nextBtn903.setOnClickListener(new OnClickListener() {
 		
 		public void onClick(View v) {
 			actionNext();
 			showRequiredButton();
 		}
        });
    	
    	Button prvBtn903 = (Button)findViewById(R.id.prvBtn903);
    	prvBtn903.setOnClickListener(new OnClickListener() {
 		
 		public void onClick(View v) {
 			actionPrev();
 			showRequiredButton();
 		}
        });
    	
    	Button goTo1stPageBtn903 = (Button)findViewById(R.id.goTo1stPageBtn903);
    	goTo1stPageBtn903.setOnClickListener(new OnClickListener() {
 		
 		public void onClick(View v) {
 			int index = noOfNext*9 + 9;

 	         if(index > vecDetails.size())
 	         {
 	             addData();          
 	             //System.out.println("Vector Details Size Prev: " + vecDetails.size());
 	         }
 			if(!checkNameEmptyFields() && !valtnSelection() && !checkAgeEmptyFields() && !checkHCBEmptyFields() && !checkTREmptyFields() && !checkDABEmptyFields() && !checkMembers())
            {
                showFirstPage();
                showRequiredButton();
            }
 		}
        });
    	
    	Button resetBtn903 = (Button)findViewById(R.id.resetBtn903);
    	resetBtn903.setOnClickListener(new OnClickListener() {
 		
 		public void onClick(View v) {
 			resetData();
 		}
        });
    	
    	Button backBtn903 = (Button)findViewById(R.id.backBtn903);
    	backBtn903.setOnClickListener(new OnClickListener() {
 		
 		public void onClick(View v) {
 			callBack();
 		}
        });
    	
    }
    
    private void calculateResult()
    {
    	try{
				//System.out.println("calculating commission");
				int index = noOfNext*9 + 9;
	             if(noOfNext!=0) // For Other than PI
	             {
	                 if(index > vecDetails.size())
	                 {
	                      addData();
	                 }else
	                 {
	                     setData();
	                 }
	             }else // For PI
	             {
	                  if(vecDetails.isEmpty())
	                  {
	                     addData();
	                  }else
	                  {
	                      setData();
	                  }
	             }
	    		if(!checkNameEmptyFields() && !valtnSelection() && !checkAgeEmptyFields() && !checkHCBEmptyFields() && !checkTREmptyFields() && !checkDABEmptyFields() && !checkMembers())
	    		{
	    			addDataToHashTable();

	    		    try {    		    		
						calculate();
						showResultPage();
					} catch (Exception e) {
						// TODO Auto-generated catch block
						e.printStackTrace();
					}
	    		}
	        
			}catch(Exception e){
				e.printStackTrace();
			}
    }
    
    private void callBack()
    {
    	if(findViewById(R.id.resultFormL1)!=null)
		{
			setContentView(backView);
			backView.setVisibility(View.VISIBLE);
		}
		else if(findViewById(R.id.commissionFormID)!=null)
		{
			displayResult(result);
		}
		else
		{
			finish();
		}
    }
    //Changed by Pawan on 10-01-12 .end	
}
