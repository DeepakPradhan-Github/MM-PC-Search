package com.datacom.mmpc;


import com.datacom.childrenPlans.plan103;
import com.datacom.childrenPlans.plan159_168;
import com.datacom.childrenPlans.plan184_185;
import com.datacom.childrenPlans.plan90_102;
import com.datacom.endowment.plan14_48;
import com.datacom.endowment.plan88_89_91_133_149;
import com.datacom.reader.Reader;
import com.datacom.mmpc.MathFunctions;
import com.datacom.mmpc.R;
import com.datacom.mmpc.UserDetails;
import com.datacom.mmpc.bonusRates;
import com.datacom.moneyBack.plan106_107_108;
import com.datacom.moneyBack.plan178;
import com.datacom.moneyBack.plan179;
import com.datacom.moneyBack.plan192;
import com.datacom.moneyBack.plan75_93;
import com.datacom.singlePremium.plan171_175;
import com.datacom.special.plan162;
import com.datacom.special.plan164_190;
import com.datacom.special.plan167;
import com.datacom.special.plan186;
import com.datacom.wholeLife.plan2_5;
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
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.AdapterView.OnItemSelectedListener;


public class validatePlans extends Activity implements OnFocusChangeListener,TextWatcher,OnItemSelectedListener {
	View backView;
	private int ageMin,ageMax;
	public static int planNumber;
	private int termMin,termMax,termMax1;
	private String filename;
	private boolean stopValidation;
	private int onOKItemID;
	private String alertMessage;
	private String pptCeasing;
	private double premiumRate186;
	private static double Rebate;
	private int term_val,ppt_val;
	private int bonus_rate;
	private bonusRates mbonusRates;
	private String termbonurate;
	private double CIRate,CIRate1;
	private double termRiderSUM;
	private double TrRate,TrRate1;
	private View currentView;	
	private double TrRateY;
	private double TrRateM;
	private double TrRateH;
	private double TrRateO;
	private double TrRateQ;
	private double TrRateS;
	private double PWBRate;
	private int pwbTable;
	private String dabSUM;
	private String TRSA;
	private String CISA;
	private String result;

	//private UserDetails userDetails;
	public static UserDetails userDetails;
	private Vector pptData;	
	
	/*
     * Commisson Variables
     */
    public static long yrlyPremium;
    public static long halfYrlyPremium;
    public static long quaterlyPermium;
    public static long monthlyPremium;
    public static long SSLPremium;
    public static long singleModePremium;
    public static int termEnd;
    public static long bonus;
    public static long fab;
    public static long totalBonus;
    public static String dmr;
    public static String mediReq;
    public static long maturityAmt;
    public static Vector sb;
    private String[][] age_diff;
    
  //plan number 186
    public static long yrlyPremium186_1;
    public static long yrlyPremium186_sub;
    public static long halfYrlyPremium186_1;
    public static long halfYrlyPremium186_sub;
    
  //plan number 199
    public static long premium_199;
    
  //plan number 165
    public static int[] growthScenario = new int[2];
	public static boolean isBothSelected;
	public static long fab165;
	public static long totalBonus165;
      
	@Override
	protected void onCreate(Bundle savedInstanceState) {
		super.onCreate(savedInstanceState);
		setContentView(R.layout.planform);
		this.getWindow().setSoftInputMode(WindowManager.LayoutParams.SOFT_INPUT_STATE_HIDDEN); // Created for soft keyboard not to display while launching
		backView=(LinearLayout)findViewById(R.id.L1);
		setPlanFormValues();
		planModes();
		spinnerPWB();
		
		//Changed by Pawan on 09-01-12 to calculate commission.start
        Button calPlanformBtn = (Button)findViewById(R.id.calPlanformBtn);
        calPlanformBtn.setOnClickListener(new OnClickListener() {
 		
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
		Intent childrenIntent=getIntent();
		Bundle planSlected=childrenIntent.getExtras();
		planNumber=planSlected.getInt("PlanNumber");
		//Log.i("Plan Value",planNumber+"");
		String ageRange="";
		String partnerAgeRange="";
		try {
			String[] serchData=new String[]{planNumber+""};
			int[] searchDataIndex=new int[]{0};
			int[] requiredDataIndex=new int[]{1,2};
			Reader rdr=new Reader(this,serchData, searchDataIndex,"props/plan_age_range.txt" , true, requiredDataIndex);
			rdr.searchData();
			Vector requiredData=rdr.getrequiredData();
			String[] minMax=(String[])requiredData.elementAt(0);
			String min=minMax[0];
			String max=minMax[1];
			//Log.i("Min Max",min+"  "+max);
			ageMin=Integer.parseInt(min);
			
			ageMax=Integer.parseInt(max);
			ageRange="Age (From "+min+" to "+max+")";
			partnerAgeRange="Partner's Age (From "+min+" to "+max+")";
		} catch (Exception e) {
			e.printStackTrace();
		}
		
		
		EditText editField1=(EditText)findViewById(R.id.nameEditField);
		editField1.setOnFocusChangeListener(this);
		editField1.addTextChangedListener(this);
		
		editField1=(EditText)findViewById(R.id.ageEditField);
		editField1.setOnFocusChangeListener(this);	
		editField1.addTextChangedListener(this);
		
		
		editField1=(EditText)findViewById(R.id.proposerAgeEditField);
		editField1.setOnFocusChangeListener(this);
		editField1.addTextChangedListener(this);
		
		editField1=(EditText)findViewById(R.id.termEditField);
		editField1.setOnFocusChangeListener(this);
		editField1.addTextChangedListener(this);
	
		editField1=(EditText)findViewById(R.id.pptEditField);
		editField1.setOnFocusChangeListener(this);
		editField1.addTextChangedListener(this);
		
		editField1=(EditText)findViewById(R.id.sumEditField);
		editField1.setOnFocusChangeListener(this);
		editField1.addTextChangedListener(this);
		
		editField1=(EditText)findViewById(R.id.dabEditField);
		editField1.setOnFocusChangeListener(this);
		
		editField1=(EditText)findViewById(R.id.riderSumEditField);
		editField1.setOnFocusChangeListener(this);
		
		editField1=(EditText)findViewById(R.id.cirSumEditField);
		editField1.setOnFocusChangeListener(this);
		//editField1.addTextChangedListener(this);
		
		Spinner spinner=(Spinner)findViewById(R.id.pwbSelection);
		spinner.setOnFocusChangeListener(this);
		
	    spinner=(Spinner)findViewById(R.id.premiumModeSelection);
		//spinner.setOnItemSelectedListener(this); //changed by anandp
		
		
		if(planNumber==102){
			removeField(R.id.partnerAgeTextLabel);
			removeField(R.id.partnerAgeEditField);
			removeField(R.id.pptTextLabel);
			removeField(R.id.pptEditField);
			removeField(R.id.dabEditField);
			removeField(R.id.dabTextLabel);
			removeField(R.id.riderSumEditField);
			removeField(R.id.riderSumTextLabel);
			removeField(R.id.cirSumEditField);
			removeField(R.id.cirSumTextLabel);			
			
			setlabelFieldData(R.id.planNameTextLabel, "102 JEEVAN KISHORE");
			setlabelFieldData(R.id.ageTextLabel, ageRange);
			setlabelFieldData(R.id.proposerAgeTextLabel,getProposerAgeRange());
		}	
			
			else if(planNumber==90){
				//No PPT for plan 90
				removeField(R.id.pptTextLabel);
				removeField(R.id.pptEditField);			
				removeField(R.id.proposerAgeEditField);
				removeField(R.id.proposerAgeTextLabel);			
				removeField(R.id.partnerAgeEditField);
				removeField(R.id.partnerAgeTextLabel);
				
				plan90_102 plan90=new plan90_102(this);
				filename=plan90.filename90;
				pwbTable=plan90.pwbtable;
				//Log.i("PWB Table",pwbTable+"");
				setlabelFieldData(R.id.planNameTextLabel, "(90) MARRIAGE/EDUCATION ANNUITY WITH PROFIT  Plan");
				setlabelFieldData(R.id.ageTextLabel, ageRange);			
				
			}else if (planNumber==103){
				removeField(R.id.proposerAgeEditField);
				removeField(R.id.proposerAgeTextLabel);
				removeField(R.id.partnerAgeEditField);
				removeField(R.id.partnerAgeTextLabel);
				removeField(R.id.pptTextLabel);
				removeField(R.id.pptEditField);
				removeField(R.id.cirSumEditField);
				removeField(R.id.cirSumTextLabel);
				removeField(R.id.pwbSelection);
				removeField(R.id.pwbTextLabel);
				removeField(R.id.riderSumTextLabel);
				removeField(R.id.riderSumEditField);
				
				plan103 plan103=new plan103(this);
				filename=plan103.filename103;
				setlabelFieldData(R.id.planNameTextLabel, "(103) JEEVAN CHHAYA");
				setlabelFieldData(R.id.ageTextLabel, ageRange);
				//Log.i(ageRange, ageRange);	
				
			} else if (planNumber==159){
				removeField(R.id.cirSumEditField);
				removeField(R.id.cirSumTextLabel);
				removeField(R.id.dabEditField);
				removeField(R.id.dabTextLabel);
				removeField(R.id.pptEditField);
				removeField(R.id.pptTextLabel);
				removeField(R.id.partnerAgeEditField);
				removeField(R.id.partnerAgeTextLabel);
								
				plan159_168 plan159=new plan159_168(this);
				filename=plan159.filename159;
				setlabelFieldData(R.id.planNameTextLabel,"(159) KOMAL JEEVAN");
				setlabelFieldData(R.id.ageTextLabel, ageRange);
				setlabelFieldData(R.id.proposerAgeTextLabel, getProposerAgeRange());
				//Log.i(ageRange, ageRange);			
							
			} else if (planNumber==168){
				removeField(R.id.pptEditField);
				removeField(R.id.pptTextLabel);
				removeField(R.id.proposerAgeEditField);
				removeField(R.id.proposerAgeTextLabel);
				removeField(R.id.partnerAgeEditField);
				removeField(R.id.partnerAgeTextLabel);
				
				plan159_168 plan168=new plan159_168(this);
				filename=plan168.filename168;
				pwbTable=plan168.getPWBTable(planNumber+"");	         
				setlabelFieldData(R.id.planNameTextLabel, "(168) JEEVAN ANURAG");
				setlabelFieldData(R.id.ageTextLabel, ageRange);
				//Log.i(ageRange, ageRange);				
				
			}else if(planNumber==184){
				removeField(R.id.pptEditField);
				removeField(R.id.pptTextLabel);
				removeField(R.id.partnerAgeEditField);
				removeField(R.id.partnerAgeTextLabel);
				removeField(R.id.dabEditField);
				removeField(R.id.dabTextLabel);
				removeField(R.id.riderSumEditField);
				removeField(R.id.riderSumTextLabel);
				removeField(R.id.cirSumEditField);
				removeField(R.id.cirSumTextLabel);
				
				plan184_185 plan184=new plan184_185(this);
				filename=plan184.filename184;
				setlabelFieldData(R.id.planNameTextLabel, "(184) CHILD CAREER PLAN");
				setlabelFieldData(R.id.ageTextLabel, ageRange);
				setlabelFieldData(R.id.proposerAgeTextLabel,getProposerAgeRange());
				//Log.i(ageRange, ageRange);					
				
			}else if(planNumber==185){
				removeField(R.id.pptEditField);
				removeField(R.id.pptTextLabel);
				removeField(R.id.partnerAgeEditField);
				removeField(R.id.partnerAgeTextLabel);
				removeField(R.id.dabEditField);
				removeField(R.id.dabTextLabel);
				removeField(R.id.riderSumEditField);
				removeField(R.id.riderSumTextLabel);
				removeField(R.id.cirSumEditField);
				removeField(R.id.cirSumTextLabel);
								
				plan184_185 plan184=new plan184_185(this);
				filename=plan184.filename184;
				setlabelFieldData(R.id.planNameTextLabel, "(185) CHILD FUTURE PLAN");
				setlabelFieldData(R.id.ageTextLabel, ageRange);
				setlabelFieldData(R.id.proposerAgeTextLabel,getProposerAgeRange());
				//Log.i(ageRange, ageRange);			
						
			}else if(planNumber==14){
				removeField(R.id.partnerAgeTextLabel);
				removeField(R.id.partnerAgeEditField);
				removeField(R.id.pptTextLabel);
				removeField(R.id.pptEditField);			
				removeField(R.id.proposerAgeEditField);
				removeField(R.id.proposerAgeTextLabel);
			
				plan14_48 plan14=new plan14_48(this);
				filename=plan14.filename14;
				pwbTable=2;
				setlabelFieldData(R.id.planNameTextLabel, "(14) ENDOWMENT WITH PROFITS");
				setlabelFieldData(R.id.ageTextLabel, ageRange);				
			
			} else if(planNumber==48){
				removeField(R.id.partnerAgeEditField);
				removeField(R.id.partnerAgeTextLabel);
				removeField(R.id.pptEditField);
				removeField(R.id.pptTextLabel);
				removeField(R.id.proposerAgeEditField);
				removeField(R.id.proposerAgeTextLabel);			
			
				plan14_48 plan48=new plan14_48(this);
				filename=plan48.filename48;
				pwbTable=3;
				setlabelFieldData(R.id.planNameTextLabel, "(48) LTD. PAYMENT END PROFITS");
				setlabelFieldData(R.id.ageTextLabel, ageRange);
				//Log.i(ageRange, ageRange);
						
			
			}else if (planNumber==88){
				removeField(R.id.partnerAgeEditField);
				removeField(R.id.partnerAgeTextLabel);
				removeField(R.id.proposerAgeEditField);
				removeField(R.id.proposerAgeTextLabel);
				removeField(R.id.pptEditField);
				removeField(R.id.pptTextLabel);				
				
				plan88_89_91_133_149 plan88=new plan88_89_91_133_149(this);
				filename =plan88.getFileName(planNumber+"");
                pwbTable=plan88.getPWBTable(planNumber+"");
				setlabelFieldData(R.id.planNameTextLabel, "(88) JEEVAN MITRA");
				setlabelFieldData(R.id.ageTextLabel, ageRange);
				//Log.i(ageRange, ageRange);
			
			/*	EditText editField=(EditText)findViewById(R.id.nameEditField);
				editField.setOnFocusChangeListener(this);
			
				editField=(EditText)findViewById(R.id.ageEditField);
				editField.setOnFocusChangeListener(this);
						
				editField=(EditText)findViewById(R.id.termEditField);
				editField.setOnFocusChangeListener(this);
			
				editField=(EditText)findViewById(R.id.sumEditField);
				editField.setOnFocusChangeListener(this);
				editField.addTextChangedListener(this);
			
				editField=(EditText)findViewById(R.id.dabEditField);
				editField.setOnFocusChangeListener(this);
			
				editField=(EditText)findViewById(R.id.riderSumEditField);
				editField.setOnFocusChangeListener(this);
			
				editField=(EditText)findViewById(R.id.cirSumEditField);
				editField.setOnFocusChangeListener(this);*/
			
			}else if (planNumber==89){
				removeField(R.id.proposerAgeEditField);
				removeField(R.id.proposerAgeTextLabel);
				removeField(R.id.pptEditField);
				removeField(R.id.pptTextLabel);
				removeField(R.id.riderSumEditField);
				removeField(R.id.riderSumTextLabel);
				removeField(R.id.cirSumEditField);
				removeField(R.id.cirSumTextLabel);
				removeField(R.id.pwbTextLabel);
				removeField(R.id.pwbSelection);
				
				
				plan88_89_91_133_149 plan89=new plan88_89_91_133_149(this);

				this.age_diff=plan89.getAgeDiff_89();
                this.filename = plan89.getFileName(planNumber+"");
				
				//Log.i(filename, filename);
				setlabelFieldData(R.id.planNameTextLabel, "(89) JEEVAN SATHI");
				setlabelFieldData(R.id.ageTextLabel, ageRange);
				setlabelFieldData(R.id.partnerAgeTextLabel, partnerAgeRange);
				
				editField1=(EditText)findViewById(R.id.partnerAgeEditField);
				editField1.setOnFocusChangeListener(this);
				//Log.i(ageRange, ageRange);
				//Log.i(partnerAgeRange, partnerAgeRange);
			
			/*	EditText editField=(EditText)findViewById(R.id.nameEditField);
				editField.setOnFocusChangeListener(this);
			
				editField=(EditText)findViewById(R.id.ageEditField);				
				editField.setOnFocusChangeListener(this);
				
				editField=(EditText)findViewById(R.id.partnerAgeEditField);
				editField.setOnFocusChangeListener(this);
						
				editField=(EditText)findViewById(R.id.termEditField);
				editField.setOnFocusChangeListener(this);
			
				editField=(EditText)findViewById(R.id.sumEditField);
				editField.setOnFocusChangeListener(this);
				editField.addTextChangedListener(this);
			
				editField=(EditText)findViewById(R.id.dabEditField);
				editField.setOnFocusChangeListener(this);*/
			
			}else if (planNumber==91){
				removeField(R.id.partnerAgeEditField);
				removeField(R.id.partnerAgeTextLabel);
				removeField(R.id.proposerAgeEditField);
				removeField(R.id.proposerAgeTextLabel);
				removeField(R.id.pptEditField);
				removeField(R.id.pptTextLabel);
				removeField(R.id.riderSumEditField);
				removeField(R.id.riderSumTextLabel);
				removeField(R.id.cirSumEditField);
				removeField(R.id.cirSumTextLabel);
				removeField(R.id.dabEditField);
				removeField(R.id.dabTextLabel);
				removeField(R.id.pwbSelection);
				removeField(R.id.pwbTextLabel);
				
				plan88_89_91_133_149 plan91=new plan88_89_91_133_149(this);
				filename=plan91.getFileName(planNumber+"");
				setlabelFieldData(R.id.planNameTextLabel, "(91) NEW JANARAKSHA POLICY");
				setlabelFieldData(R.id.ageTextLabel, ageRange);
				//Log.i(ageRange, ageRange);
			
		/*		EditText editField=(EditText)findViewById(R.id.nameEditField);
				editField.setOnFocusChangeListener(this);
			
				editField=(EditText)findViewById(R.id.ageEditField);
				editField.setOnFocusChangeListener(this);
				
				editField=(EditText)findViewById(R.id.partnerAgeEditField);
				editField.setOnFocusChangeListener(this);
						
				editField=(EditText)findViewById(R.id.termEditField);
				editField.setOnFocusChangeListener(this);
			
				editField=(EditText)findViewById(R.id.sumEditField);
				editField.setOnFocusChangeListener(this);
				editField.addTextChangedListener(this);*/
		
			}else if (planNumber==133){
				removeField(R.id.partnerAgeEditField);
				removeField(R.id.partnerAgeTextLabel);
				removeField(R.id.proposerAgeEditField);
				removeField(R.id.proposerAgeTextLabel);
				removeField(R.id.pptEditField);
				removeField(R.id.pptTextLabel);
				
				plan88_89_91_133_149 plan133=new plan88_89_91_133_149(this);
				filename=plan133.getFileName(planNumber+"");			
				pwbTable=plan133.getPWBTable(planNumber+"");
				
				setlabelFieldData(R.id.planNameTextLabel, "(133) JEEVAN MITRA-TRIPLE COVER");
				setlabelFieldData(R.id.ageTextLabel, ageRange);
				//Log.i(ageRange, ageRange);
			
			/*	EditText editField=(EditText)findViewById(R.id.nameEditField);
				editField.setOnFocusChangeListener(this);
			
				editField=(EditText)findViewById(R.id.ageEditField);
				editField.setOnFocusChangeListener(this);
				
				editField=(EditText)findViewById(R.id.partnerAgeEditField);
				editField.setOnFocusChangeListener(this);
						
				editField=(EditText)findViewById(R.id.termEditField);
				editField.setOnFocusChangeListener(this);
			
				editField=(EditText)findViewById(R.id.sumEditField);
				editField.setOnFocusChangeListener(this);
				editField.addTextChangedListener(this);
				
				editField=(EditText)findViewById(R.id.riderSumEditField);
				editField.setOnFocusChangeListener(this);
				
				editField=(EditText)findViewById(R.id.cirSumEditField);
				editField.setOnFocusChangeListener(this);
				
				editField=(EditText)findViewById(R.id.dabEditField);
				editField.setOnFocusChangeListener(this);*/
		
			}else if (planNumber==149){
				removeField(R.id.partnerAgeEditField);
				removeField(R.id.partnerAgeTextLabel);
				removeField(R.id.proposerAgeEditField);
				removeField(R.id.proposerAgeTextLabel);
				removeField(R.id.pptEditField);
				removeField(R.id.pptTextLabel);
				removeField(R.id.riderSumEditField);
				removeField(R.id.riderSumTextLabel);
				
				TextView textview = (TextView)findViewById(R.id.dabTextLabel);
				textview.setText("Prev. SA under 149");
								
				
			//	removeField(R.id.pwbSelection);
				//removeField(R.id.pwbTextLabel);
			//	removeField(R.id.riderSumEditField);
				//removeField(R.id.riderSumTextLabel);
				//removeField(R.id.cirSumEditField);
				//removeField(R.id.cirSumTextLabel);
				
				plan88_89_91_133_149 plan149=new plan88_89_91_133_149(this);
				
				filename=plan149.getFileName(planNumber+"");
				pwbTable=plan149.getPWBTable(planNumber+"");
				 
				setlabelFieldData(R.id.planNameTextLabel, "(149) JEEVAN ANAND");
				setlabelFieldData(R.id.ageTextLabel, ageRange);
				//Log.i(ageRange, ageRange);
			
		/*		EditText editField=(EditText)findViewById(R.id.nameEditField);
				editField.setOnFocusChangeListener(this);
			
				editField=(EditText)findViewById(R.id.ageEditField);
				editField.setOnFocusChangeListener(this);

				editField=(EditText)findViewById(R.id.termEditField);
				editField.setOnFocusChangeListener(this);
			
				editField=(EditText)findViewById(R.id.sumEditField);
				editField.setOnFocusChangeListener(this);
				editField.addTextChangedListener(this);*/
						
			}else if (planNumber==75){
					removeField(R.id.partnerAgeEditField);
					removeField(R.id.partnerAgeTextLabel);
					removeField(R.id.proposerAgeEditField);
					removeField(R.id.proposerAgeTextLabel);
					removeField(R.id.pptEditField);
					removeField(R.id.pptTextLabel);
					removeField(R.id.pwbSelection);
					removeField(R.id.pwbTextLabel);
			//changed by anandp....start
				    //removeField(R.id.riderSumEditField);
				    //removeField(R.id.riderSumTextLabel);
					//removeField(R.id.cirSumEditField);
				    //removeField(R.id.cirSumTextLabel);
					
					plan75_93 plan75=new plan75_93(this);
					pwbTable = plan75.pwbtable;
					filename=plan75.filename75;
					setlabelFieldData(R.id.planNameTextLabel, "(75) MONEY BACK");
					setlabelFieldData(R.id.ageTextLabel, ageRange);
					//Log.i(ageRange, ageRange);
					
/** Note : Changed in text file plan_age_range.txt 
 * from AgeMin=12 & AgeMax=50 to AgeMin=13 & AgeMax=50 
**/				
				/*	EditText editField=(EditText)findViewById(R.id.nameEditField);
					editField.setOnFocusChangeListener(this);
				
					editField=(EditText)findViewById(R.id.ageEditField);
					editField.setOnFocusChangeListener(this);

					editField=(EditText)findViewById(R.id.termEditField);
					editField.setOnFocusChangeListener(this);
				
					editField=(EditText)findViewById(R.id.sumEditField);
					editField.setOnFocusChangeListener(this);
					editField.addTextChangedListener(this);
					
					editField=(EditText)findViewById(R.id.dabEditField);
					editField.setOnFocusChangeListener(this);*/
							
				} else if (planNumber==93){
					removeField(R.id.partnerAgeEditField);
					removeField(R.id.partnerAgeTextLabel);
					removeField(R.id.proposerAgeEditField);
					removeField(R.id.proposerAgeTextLabel);
					removeField(R.id.pptEditField);
					removeField(R.id.pptTextLabel);
					//removeField(R.id.pwbSelection);
					//removeField(R.id.pwbTextLabel);
			//changed by anandp....start
					/*removeField(R.id.riderSumEditField);
					removeField(R.id.riderSumTextLabel);
					removeField(R.id.cirSumEditField);
					removeField(R.id.cirSumTextLabel);*/
				
					plan75_93 plan93=new plan75_93(this);
					pwbTable = plan93.pwbtable;
					filename=plan93.filename93;
					setlabelFieldData(R.id.planNameTextLabel, "(93) NEW MONEY BACK");
					setlabelFieldData(R.id.ageTextLabel, ageRange);
					//Log.i(ageRange, ageRange);
			
					/*EditText editField=(EditText)findViewById(R.id.nameEditField);
					editField.setOnFocusChangeListener(this);
					
			
					editField=(EditText)findViewById(R.id.ageEditField);
					editField.setOnFocusChangeListener(this);

					editField=(EditText)findViewById(R.id.termEditField);
					editField.setOnFocusChangeListener(this);
			
					editField=(EditText)findViewById(R.id.sumEditField);
					editField.setOnFocusChangeListener(this);
					editField.addTextChangedListener(this);
				
					editField=(EditText)findViewById(R.id.dabEditField);
					editField.setOnFocusChangeListener(this);*/
			//changed by anandp....end
						
			}else if (planNumber==106){
				removeField(R.id.partnerAgeEditField);
				removeField(R.id.partnerAgeTextLabel);
				removeField(R.id.proposerAgeEditField);
				removeField(R.id.proposerAgeTextLabel);
				removeField(R.id.pptEditField);
				removeField(R.id.pptTextLabel);
				removeField(R.id.pwbSelection);
				removeField(R.id.pwbTextLabel);
				removeField(R.id.riderSumEditField);
				removeField(R.id.riderSumTextLabel);
				removeField(R.id.cirSumEditField);
				removeField(R.id.cirSumTextLabel);
		//changed by anandp.start
				removeField(R.id.dabEditField);
				removeField(R.id.dabTextLabel);
				
				plan106_107_108 plan106=new plan106_107_108(this);
				filename=plan106.filename106;
				setlabelFieldData(R.id.planNameTextLabel, "(106) JVN SURABHI-15YRS");
				setlabelFieldData(R.id.ageTextLabel, ageRange);
				//Log.i(ageRange, ageRange);
				
/** Note : Changed in text file plan_age_range.txt 
* from AgeMin=13 & AgeMax=55 to AgeMin=14 & AgeMax=55 
**/			
				/*EditText editField=(EditText)findViewById(R.id.nameEditField);
				editField.setOnFocusChangeListener(this);
			
				editField=(EditText)findViewById(R.id.ageEditField);
				editField.setOnFocusChangeListener(this);

				editField=(EditText)findViewById(R.id.termEditField);
				editField.setOnFocusChangeListener(this);
				editField.addTextChangedListener(this);
				
				editField=(EditText)findViewById(R.id.pptEditField);
				editField.setOnFocusChangeListener(this);
			
				editField=(EditText)findViewById(R.id.sumEditField);
				editField.setOnFocusChangeListener(this);
				editField.addTextChangedListener(this);
				
				editField=(EditText)findViewById(R.id.dabEditField);
				editField.setOnFocusChangeListener(this);*/
		//changed by anandp.end
						
			}else if (planNumber==107){
				removeField(R.id.partnerAgeEditField);
				removeField(R.id.partnerAgeTextLabel);
				removeField(R.id.proposerAgeEditField);
				removeField(R.id.proposerAgeTextLabel);
				removeField(R.id.pptEditField);
				removeField(R.id.pptTextLabel);
				removeField(R.id.pwbSelection);
				removeField(R.id.pwbTextLabel);
				removeField(R.id.riderSumEditField);
				removeField(R.id.riderSumTextLabel);
				removeField(R.id.cirSumEditField);
				removeField(R.id.cirSumTextLabel);
		//changed by anandp.start		
				removeField(R.id.dabEditField);
				removeField(R.id.dabTextLabel);
				
				plan106_107_108 plan107=new plan106_107_108(this);
				filename=plan107.filename107;
				setlabelFieldData(R.id.planNameTextLabel, "(107) JVN SURABHI-20YRS");
				setlabelFieldData(R.id.ageTextLabel, ageRange);
				//Log.i(ageRange, ageRange);
/** Note : Changed in text file plan_age_range.txt 
* from AgeMin=13 & AgeMax=55 to AgeMin=14 & AgeMax=55 
**/	
			/*
				EditText editField=(EditText)findViewById(R.id.nameEditField);
				editField.setOnFocusChangeListener(this);
			
				editField=(EditText)findViewById(R.id.ageEditField);
				editField.setOnFocusChangeListener(this);

				editField=(EditText)findViewById(R.id.termEditField);
				editField.setOnFocusChangeListener(this);
				editField.addTextChangedListener(this);
				
				editField=(EditText)findViewById(R.id.pptEditField);
				editField.setOnFocusChangeListener(this);
			
				editField=(EditText)findViewById(R.id.sumEditField);
				editField.setOnFocusChangeListener(this);
				editField.addTextChangedListener(this);
				
				editField=(EditText)findViewById(R.id.dabEditField);
				editField.setOnFocusChangeListener(this);*/
		//changed by anandp.start
						
			}else if (planNumber==108){
				removeField(R.id.partnerAgeEditField);
				removeField(R.id.partnerAgeTextLabel);
				removeField(R.id.proposerAgeEditField);
				removeField(R.id.proposerAgeTextLabel);
				removeField(R.id.pptEditField);
				removeField(R.id.pptTextLabel);
				removeField(R.id.pwbSelection);
				removeField(R.id.pwbTextLabel);
				removeField(R.id.riderSumEditField);
				removeField(R.id.riderSumTextLabel);
				removeField(R.id.cirSumEditField);
				removeField(R.id.cirSumTextLabel);
	    //changed by anandp......start
				removeField(R.id.dabEditField);
				removeField(R.id.dabTextLabel);
				
				plan106_107_108 plan108=new plan106_107_108(this);
				filename=plan108.filename108;
				setlabelFieldData(R.id.planNameTextLabel, "(108) JVN SURABHI-25YRS");
				setlabelFieldData(R.id.ageTextLabel, ageRange);
				//Log.i(ageRange, ageRange);
/** Note : Changed in text file plan_age_range.txt 
* from AgeMin=13 & AgeMax=55 to AgeMin=14 & AgeMax=55 
**/			
				/*EditText editField=(EditText)findViewById(R.id.nameEditField);
				editField.setOnFocusChangeListener(this);
			
				editField=(EditText)findViewById(R.id.ageEditField);
				editField.setOnFocusChangeListener(this);

				editField=(EditText)findViewById(R.id.termEditField);
				editField.setOnFocusChangeListener(this);
				editField.addTextChangedListener(this);
				
				editField=(EditText)findViewById(R.id.pptEditField);
				editField.setOnFocusChangeListener(this);
			
				editField=(EditText)findViewById(R.id.sumEditField);
				editField.setOnFocusChangeListener(this);
				editField.addTextChangedListener(this);
				
				editField=(EditText)findViewById(R.id.dabEditField);
				editField.setOnFocusChangeListener(this);*/
	   //changed by anandp......end
				
			}else if (planNumber==178){
				removeField(R.id.partnerAgeEditField);
				removeField(R.id.partnerAgeTextLabel);
				removeField(R.id.proposerAgeEditField);
				removeField(R.id.proposerAgeTextLabel);
				removeField(R.id.pptEditField);
				removeField(R.id.pptTextLabel);
				//removeField(R.id.pwbSelection);
				//removeField(R.id.pwbTextLabel);
	//changed by anandp......start
				/*removeField(R.id.riderSumEditField);
				removeField(R.id.riderSumTextLabel);
				removeField(R.id.cirSumEditField);
				removeField(R.id.cirSumTextLabel);*/
				
				plan178 plan178=new plan178(this);
				filename=plan178.filename178;
				pwbTable=plan178.pwbtable;
				setlabelFieldData(R.id.planNameTextLabel, "(178) JVN TARANG");
				setlabelFieldData(R.id.ageTextLabel, ageRange);
				setlabelFieldData(R.id.proposerAgeTextLabel, getProposerAgeRange());
				//Log.i(ageRange, ageRange);
/** Note : Changed in text file plan_age_range.txt 
* from AgeMin=13 & AgeMax=55 to AgeMin=14 & AgeMax=55 
**/			
				/*EditText editField=(EditText)findViewById(R.id.nameEditField);
				editField.setOnFocusChangeListener(this);
			
				editField=(EditText)findViewById(R.id.ageEditField);
				editField.setOnFocusChangeListener(this);
				
				editField=(EditText)findViewById(R.id.proposerAgeEditField);
				editField.setOnFocusChangeListener(this);

				editField=(EditText)findViewById(R.id.termEditField);
				editField.setOnFocusChangeListener(this);
				editField.addTextChangedListener(this);
				
				editField=(EditText)findViewById(R.id.pptEditField);
				editField.setOnFocusChangeListener(this);
			
				editField=(EditText)findViewById(R.id.sumEditField);
				editField.setOnFocusChangeListener(this);
				editField.addTextChangedListener(this);
				
				editField=(EditText)findViewById(R.id.dabEditField);
				editField.setOnFocusChangeListener(this);*/
				
			}else if (planNumber==179){
				removeField(R.id.partnerAgeEditField);
				removeField(R.id.partnerAgeTextLabel);
				removeField(R.id.proposerAgeEditField);
				removeField(R.id.proposerAgeTextLabel);
				removeField(R.id.pptEditField);
				removeField(R.id.pptTextLabel);
				removeField(R.id.pwbSelection);
				removeField(R.id.pwbTextLabel);
				removeField(R.id.riderSumEditField);
				removeField(R.id.riderSumTextLabel);
				removeField(R.id.cirSumEditField);
				removeField(R.id.cirSumTextLabel);
				
				removeField(R.id.dabEditField);
				removeField(R.id.dabTextLabel);
				
				plan179 plan179=new plan179(this);
				filename=plan179.filename179;
				setlabelFieldData(R.id.planNameTextLabel, "(179) NEW BIMA GOLD");
				setlabelFieldData(R.id.ageTextLabel, ageRange);
				//Log.i(ageRange, ageRange);
/** Note : Changed in text file plan_age_range.txt 
* from AgeMin=13 & AgeMax=55 to AgeMin=14 & AgeMax=55 
**/			
				/*EditText editField=(EditText)findViewById(R.id.nameEditField);
				editField.setOnFocusChangeListener(this);
			
				editField=(EditText)findViewById(R.id.ageEditField);
				editField.setOnFocusChangeListener(this);

				editField=(EditText)findViewById(R.id.termEditField);
				editField.setOnFocusChangeListener(this);
				editField.addTextChangedListener(this);
				
				editField=(EditText)findViewById(R.id.pptEditField);
				editField.setOnFocusChangeListener(this);
				
				editField=(EditText)findViewById(R.id.sumEditField);
				editField.setOnFocusChangeListener(this);
				editField.addTextChangedListener(this);
				
				editField=(EditText)findViewById(R.id.dabEditField);
				editField.setOnFocusChangeListener(this);*/
		//changed by anandp......end
				
			}else if (planNumber==192){
				removeField(R.id.partnerAgeEditField);
				removeField(R.id.partnerAgeTextLabel);
				removeField(R.id.proposerAgeEditField);
				removeField(R.id.proposerAgeTextLabel);
				removeField(R.id.pptEditField);
	 
				removeField(R.id.pptTextLabel);
	 //changed by anandp......start 29/11/11
				/*removeField(R.id.pwbSelection);
				removeField(R.id.pwbTextLabel);
				removeField(R.id.riderSumEditField);
				removeField(R.id.riderSumTextLabel);
				removeField(R.id.cirSumEditField);
				removeField(R.id.cirSumTextLabel);*/
				
				plan192 plan192=new plan192(this);
				filename=plan192.filename192;
				pwbTable = plan192.pwbtable;
				setlabelFieldData(R.id.planNameTextLabel, "(192) JVN BHARATI-I");
				setlabelFieldData(R.id.ageTextLabel, ageRange);
				setlabelFieldData(R.id.riderSumTextLabel, "CDB Rider SA");
				//Log.i(ageRange, ageRange);
/** Note : Changed in text file plan_age_range.txt 
* from AgeMin=13 & AgeMax=55 to AgeMin=14 & AgeMax=55 
**/			
				/*EditText editField=(EditText)findViewById(R.id.nameEditField);
				editField.setOnFocusChangeListener(this);
			
				editField=(EditText)findViewById(R.id.ageEditField);
				editField.setOnFocusChangeListener(this);

				editField=(EditText)findViewById(R.id.termEditField);
				editField.setOnFocusChangeListener(this);
			
				editField=(EditText)findViewById(R.id.sumEditField);
				editField.setOnFocusChangeListener(this);
				editField.addTextChangedListener(this);
				
				editField=(EditText)findViewById(R.id.dabEditField);
				editField.setOnFocusChangeListener(this);*/
	 //changed by anandp......end 29/11/11
				
			}else if (planNumber ==162){
				removeField(R.id.partnerAgeEditField);
				removeField(R.id.partnerAgeTextLabel);
				removeField(R.id.proposerAgeEditField);
				removeField(R.id.proposerAgeTextLabel);
				removeField(R.id.pwbSelection);
				removeField(R.id.pwbTextLabel);
				removeField(R.id.pptEditField);
				removeField(R.id.pptTextLabel);
				
				plan162 plan162=new plan162(this);
				filename=plan162.filename162;
				setlabelFieldData(R.id.planNameTextLabel, "(162) JVN SHREE-I");
				setlabelFieldData(R.id.ageTextLabel, ageRange);
				//Log.i(ageRange, ageRange);
			
				EditText editField=(EditText)findViewById(R.id.nameEditField);
				editField.setOnFocusChangeListener(this);
			
				editField=(EditText)findViewById(R.id.ageEditField);
				editField.setOnFocusChangeListener(this);
				
				editField=(EditText)findViewById(R.id.partnerAgeEditField);
				editField.setOnFocusChangeListener(this);
						
				editField=(EditText)findViewById(R.id.termEditField);
				editField.setOnFocusChangeListener(this);
				editField.addTextChangedListener(this);
				
				editField=(EditText)findViewById(R.id.pptEditField);
				editField.setOnFocusChangeListener(this);
			
				editField=(EditText)findViewById(R.id.sumEditField);
				editField.setOnFocusChangeListener(this);
				editField.addTextChangedListener(this);
								
				editField=(EditText)findViewById(R.id.riderSumEditField);
				editField.setOnFocusChangeListener(this);
				
				editField=(EditText)findViewById(R.id.cirSumEditField);
				editField.setOnFocusChangeListener(this);
				
				editField=(EditText)findViewById(R.id.dabEditField);				
				editField.setOnFocusChangeListener(this);
				
			}else if (planNumber ==164){
				removeField(R.id.partnerAgeEditField);
				removeField(R.id.partnerAgeTextLabel);
				removeField(R.id.proposerAgeEditField);
				removeField(R.id.proposerAgeTextLabel);
//				removeField(R.id.pwbSelection);
//				removeField(R.id.pwbTextLabel);
				removeField(R.id.pptEditField);
				removeField(R.id.pptTextLabel);
				removeField(R.id.riderSumEditField);
				removeField(R.id.riderSumTextLabel);
				removeField(R.id.cirSumEditField);
				removeField(R.id.cirSumTextLabel);
				removeField(R.id.dabEditField);
				removeField(R.id.dabTextLabel);
				removeField(R.id.calculateReturnsSelection);
				removeField(R.id.calculateReturnsTextLabel);
				
				plan164_190 plan164=new plan164_190(this);
				filename=plan164.filename164;
				setlabelFieldData(R.id.planNameTextLabel, "(164) ANMOL JEEVAN-I");
				setlabelFieldData(R.id.ageTextLabel, ageRange);
				//Log.i(ageRange, ageRange);
			
				/*EditText editField=(EditText)findViewById(R.id.nameEditField);
				editField.setOnFocusChangeListener(this);
			
				editField=(EditText)findViewById(R.id.ageEditField);
				editField.setOnFocusChangeListener(this);
				
				editField=(EditText)findViewById(R.id.partnerAgeEditField);
				editField.setOnFocusChangeListener(this);
						
				editField=(EditText)findViewById(R.id.termEditField);
				editField.setOnFocusChangeListener(this);
				editField.addTextChangedListener(this);
			
				editField=(EditText)findViewById(R.id.sumEditField);
				editField.setOnFocusChangeListener(this);
				editField.addTextChangedListener(this);
				
				editField=(EditText)findViewById(R.id.pptEditField);
				editField.setOnFocusChangeListener(this);*/
				
			}/* else if (planNumber ==165){
				removeField(R.id.partnerAgeEditField);
				removeField(R.id.partnerAgeTextLabel);
				removeField(R.id.proposerAgeEditField);
				removeField(R.id.proposerAgeTextLabel);
				removeField(R.id.pwbSelection);
				removeField(R.id.pwbTextLabel);
				removeField(R.id.pptEditField);
				removeField(R.id.pptTextLabel);
				removeField(R.id.riderSumEditField);
				removeField(R.id.riderSumTextLabel);
				removeField(R.id.cirSumEditField);
				removeField(R.id.cirSumTextLabel);
				removeField(R.id.dabEditField);
				removeField(R.id.dabTextLabel);
				removeField(R.id.calculateReturnsSelection);
				removeField(R.id.calculateReturnsTextLabel);
				
				plan165 plan165=new plan165(this);
				filename=plan165.filename165;
				setlabelFieldData(R.id.planNameTextLabel, "(165) JVN SARAL");
				setlabelFieldData(R.id.ageTextLabel, ageRange);
				//Log.i(ageRange, ageRange);
			
				EditText editField=(EditText)findViewById(R.id.nameEditField);
				editField.setOnFocusChangeListener(this);
			
				editField=(EditText)findViewById(R.id.ageEditField);
				editField.setOnFocusChangeListener(this);
				
				editField=(EditText)findViewById(R.id.partnerAgeEditField);
				editField.setOnFocusChangeListener(this);
						
				editField=(EditText)findViewById(R.id.termEditField);
				editField.setOnFocusChangeListener(this);
			
				editField=(EditText)findViewById(R.id.sumEditField);
				editField.setOnFocusChangeListener(this);
				
				editField=(EditText)findViewById(R.id.pptEditField);
				editField.setOnFocusChangeListener(this);
				
			}*/
				else if (planNumber ==167){
				removeField(R.id.partnerAgeEditField);
				removeField(R.id.partnerAgeTextLabel);
				removeField(R.id.proposerAgeEditField);
				removeField(R.id.proposerAgeTextLabel);
				removeField(R.id.pwbSelection);
				removeField(R.id.pwbTextLabel);
				removeField(R.id.pptEditField);
				removeField(R.id.pptTextLabel);
				removeField(R.id.riderSumEditField);
				removeField(R.id.riderSumTextLabel);
				removeField(R.id.cirSumEditField);
				removeField(R.id.cirSumTextLabel);
				removeField(R.id.dabEditField);
				removeField(R.id.dabTextLabel);
				
				plan167 plan167=new plan167(this);
				filename=plan167.filename167;
				setlabelFieldData(R.id.planNameTextLabel, "(167) JVN PRAMUKH");
				setlabelFieldData(R.id.ageTextLabel, ageRange);
				//Log.i(ageRange, ageRange);
			
//				EditText editField=(EditText)findViewById(R.id.nameEditField);
//				editField.setOnFocusChangeListener(this);
//			
//				editField=(EditText)findViewById(R.id.ageEditField);
//				editField.setOnFocusChangeListener(this);
//				
//				editField=(EditText)findViewById(R.id.partnerAgeEditField);
//				editField.setOnFocusChangeListener(this);
//						
//				editField=(EditText)findViewById(R.id.termEditField);
//				editField.setOnFocusChangeListener(this);
//				editField.addTextChangedListener(this);
//				
//				editField=(EditText)findViewById(R.id.pptEditField);
//				editField.setOnFocusChangeListener(this);
//			
//				editField=(EditText)findViewById(R.id.sumEditField);
//				editField.setOnFocusChangeListener(this);
//				editField.addTextChangedListener(this);		
				
			}else if (planNumber ==186){
				removeField(R.id.partnerAgeEditField);
				removeField(R.id.partnerAgeTextLabel);
				removeField(R.id.proposerAgeEditField);
				removeField(R.id.proposerAgeTextLabel);
				removeField(R.id.pwbSelection);
				removeField(R.id.pwbTextLabel);
				removeField(R.id.pptEditField);
				removeField(R.id.pptTextLabel);
				removeField(R.id.riderSumEditField);
				removeField(R.id.riderSumTextLabel);
				removeField(R.id.cirSumEditField);
				removeField(R.id.cirSumTextLabel);
				removeField(R.id.dabEditField);
				removeField(R.id.dabTextLabel);
//				removeField(R.id.calculateReturnsSelection);
//				removeField(R.id.calculateReturnsTextLabel);
				
				plan186 plan186=new plan186(this);
				filename=plan186.filename186;
				setlabelFieldData(R.id.planNameTextLabel, "(186) JEEVAN AMRIT");
				setlabelFieldData(R.id.ageTextLabel, ageRange);
				//Log.i(ageRange, ageRange);
			
//				EditText editField=(EditText)findViewById(R.id.nameEditField);
//				editField.setOnFocusChangeListener(this);
//			
//				editField=(EditText)findViewById(R.id.ageEditField);
//				editField.setOnFocusChangeListener(this);
//				
//				editField=(EditText)findViewById(R.id.partnerAgeEditField);
//				editField.setOnFocusChangeListener(this);
//						
//				editField=(EditText)findViewById(R.id.termEditField);
//				editField.setOnFocusChangeListener(this);
//			
//				editField=(EditText)findViewById(R.id.sumEditField);
//				editField.setOnFocusChangeListener(this);
//				editField.addTextChangedListener(this);
//				
//				editField=(EditText)findViewById(R.id.pptEditField);
//				editField.setOnFocusChangeListener(this);
	
			}else if (planNumber ==190){
				removeField(R.id.partnerAgeEditField);
				removeField(R.id.partnerAgeTextLabel);
				removeField(R.id.proposerAgeEditField);
				removeField(R.id.proposerAgeTextLabel);
				removeField(R.id.pwbSelection);
				removeField(R.id.pwbTextLabel);
				removeField(R.id.pptEditField);
				removeField(R.id.pptTextLabel);
				removeField(R.id.riderSumEditField);
				removeField(R.id.riderSumTextLabel);
				removeField(R.id.cirSumEditField);
				removeField(R.id.cirSumTextLabel);
				removeField(R.id.dabEditField);
				removeField(R.id.dabTextLabel);
				removeField(R.id.calculateReturnsSelection);
				removeField(R.id.calculateReturnsTextLabel);
				
				plan164_190 plan190=new plan164_190(this);
				filename=plan190.filename190;
				setlabelFieldData(R.id.planNameTextLabel, "(190) AMULYA JEEVAN-I");
				setlabelFieldData(R.id.ageTextLabel, ageRange);
				//Log.i(ageRange, ageRange);
			
//				EditText editField=(EditText)findViewById(R.id.nameEditField);
//				editField.setOnFocusChangeListener(this);
//			
//				editField=(EditText)findViewById(R.id.ageEditField);
//				editField.setOnFocusChangeListener(this);
//							
//				editField=(EditText)findViewById(R.id.termEditField);
//				editField.setOnFocusChangeListener(this);
//				editField.addTextChangedListener(this);
//			
//				editField=(EditText)findViewById(R.id.sumEditField);
//				editField.setOnFocusChangeListener(this);
//				editField.addTextChangedListener(this);
//				
//				editField=(EditText)findViewById(R.id.pptEditField);
//				editField.setOnFocusChangeListener(this);
				
			}else if (planNumber ==171){
				removeField(R.id.partnerAgeEditField);
				removeField(R.id.partnerAgeTextLabel);
				removeField(R.id.proposerAgeEditField);
				removeField(R.id.proposerAgeTextLabel);
				removeField(R.id.pwbSelection);
				removeField(R.id.pwbTextLabel);
				removeField(R.id.pptEditField);
				removeField(R.id.pptTextLabel);
				//Changed by Pawan .start
//				removeField(R.id.riderSumEditField);
//				removeField(R.id.riderSumTextLabel);
				//Changed by Pawan .end
				removeField(R.id.cirSumEditField);
				removeField(R.id.cirSumTextLabel);
				removeField(R.id.dabEditField);
				removeField(R.id.dabTextLabel);
				//Changed by Pawan .start
//				removeField(R.id.calculateReturnsSelection);
//				removeField(R.id.calculateReturnsTextLabel);
				//Changed by Pawan .end
				
				plan171_175 plan171=new plan171_175(this);
				filename=plan171.filename175;
				setlabelFieldData(R.id.planNameTextLabel, "(171) BIMA NIVESH-2005");
				setlabelFieldData(R.id.ageTextLabel, ageRange);
				//Log.i(ageRange, ageRange);
			
//				EditText editField=(EditText)findViewById(R.id.nameEditField);
//				editField.setOnFocusChangeListener(this);
//			
//				editField=(EditText)findViewById(R.id.ageEditField);
//				editField.setOnFocusChangeListener(this);
//							
//				editField=(EditText)findViewById(R.id.termEditField);
//				editField.setOnFocusChangeListener(this);
//			
//				editField=(EditText)findViewById(R.id.sumEditField);
//				editField.setOnFocusChangeListener(this);
//				editField.addTextChangedListener(this);
//				
//				editField=(EditText)findViewById(R.id.pptEditField);
//				editField.setOnFocusChangeListener(this);
				
			}else if (planNumber==175){
				removeField(R.id.partnerAgeEditField);
				removeField(R.id.partnerAgeTextLabel);
				removeField(R.id.proposerAgeEditField);
				removeField(R.id.proposerAgeTextLabel);
				removeField(R.id.pwbSelection);
				removeField(R.id.pwbTextLabel);
				removeField(R.id.pptEditField);
				removeField(R.id.pptTextLabel);
				removeField(R.id.riderSumEditField);
				removeField(R.id.riderSumTextLabel);
				removeField(R.id.cirSumEditField);
				removeField(R.id.cirSumTextLabel);
				removeField(R.id.dabEditField);
				removeField(R.id.dabTextLabel);
//				removeField(R.id.calculateReturnsSelection);
//				removeField(R.id.calculateReturnsTextLabel);
				
				plan171_175 plan175=new plan171_175(this);
				filename=plan175.filename175;
				setlabelFieldData(R.id.planNameTextLabel, "(175) BIMA BACHAT");
				setlabelFieldData(R.id.ageTextLabel, ageRange);
				//Log.i(ageRange, ageRange);
			
//				EditText editField=(EditText)findViewById(R.id.nameEditField);
//				editField.setOnFocusChangeListener(this);
//			
//				editField=(EditText)findViewById(R.id.ageEditField);
//				editField.setOnFocusChangeListener(this);
//							
//				editField=(EditText)findViewById(R.id.termEditField);
//				editField.setOnFocusChangeListener(this);
//				editField.addTextChangedListener(this);
//			
//				editField=(EditText)findViewById(R.id.sumEditField);
//				editField.setOnFocusChangeListener(this);
//				editField.addTextChangedListener(this);
//				
//				editField=(EditText)findViewById(R.id.pptEditField);
//				editField.setOnFocusChangeListener(this);
				
			}else if (planNumber==2){
				removeField(R.id.partnerAgeEditField);
				removeField(R.id.partnerAgeTextLabel);
				removeField(R.id.proposerAgeEditField);
				removeField(R.id.proposerAgeTextLabel);
				removeField(R.id.pwbSelection);
				removeField(R.id.pwbTextLabel);
				removeField(R.id.pptEditField);
				removeField(R.id.pptTextLabel);
				removeField(R.id.riderSumEditField);
				removeField(R.id.riderSumTextLabel);
				removeField(R.id.cirSumEditField);
				removeField(R.id.cirSumTextLabel);
				removeField(R.id.dabEditField);
				removeField(R.id.dabTextLabel);
							
				plan2_5 plan2=new plan2_5(this);
				filename=plan2.filename2;
				setlabelFieldData(R.id.planNameTextLabel, "(2) WHOLE LIFE WITH PROFIT");
				setlabelFieldData(R.id.ageTextLabel, ageRange);
				//Log.i(ageRange, ageRange);
	//changed by anandp 29/11/11.....start
				/*EditText editField=(EditText)findViewById(R.id.nameEditField);
				editField.setOnFocusChangeListener(this);
			
				editField=(EditText)findViewById(R.id.ageEditField);
				editField.setOnFocusChangeListener(this);
							
				editField=(EditText)findViewById(R.id.termEditField);
				editField.setOnFocusChangeListener(this);
			
				editField=(EditText)findViewById(R.id.sumEditField);
				editField.setOnFocusChangeListener(this);
				editField.addTextChangedListener(this);*/					
				
			}else if (planNumber==5){
				removeField(R.id.partnerAgeEditField);
				removeField(R.id.partnerAgeTextLabel);
				removeField(R.id.proposerAgeEditField);
				removeField(R.id.proposerAgeTextLabel);
				removeField(R.id.pwbSelection);
				removeField(R.id.pwbTextLabel);
				removeField(R.id.pptEditField);
				removeField(R.id.pptTextLabel);
				removeField(R.id.riderSumEditField);
				removeField(R.id.riderSumTextLabel);
				removeField(R.id.cirSumEditField);
				removeField(R.id.cirSumTextLabel);
				removeField(R.id.dabEditField);
				removeField(R.id.dabTextLabel);
				//removeField(R.id.calculateReturnsSelection);
				//removeField(R.id.calculateReturnsTextLabel);
				
				plan2_5 plan5=new plan2_5(this);
				filename=plan5.filename5;
				setlabelFieldData(R.id.planNameTextLabel, "(5) LTD. PAYMENT WHOLELIFE WITH PROFIT");
				setlabelFieldData(R.id.ageTextLabel, ageRange);
				//Log.i(ageRange, ageRange);
			
				/*EditText editField=(EditText)findViewById(R.id.nameEditField);
				editField.setOnFocusChangeListener(this);
			
				editField=(EditText)findViewById(R.id.ageEditField);
				editField.setOnFocusChangeListener(this);
							
				editField=(EditText)findViewById(R.id.termEditField);
				editField.setOnFocusChangeListener(this);
				editField.addTextChangedListener(this);
				
				editField=(EditText)findViewById(R.id.pptEditField);
				editField.setOnFocusChangeListener(this);
			
				editField=(EditText)findViewById(R.id.sumEditField);
				editField.setOnFocusChangeListener(this);
				editField.addTextChangedListener(this);	*/
		//changed by anandp 29/11/11.....end
				
				
			}		
	}
	
	@Override
	public boolean onOptionsItemSelected(MenuItem item) 
	{
		int itemId=item.getItemId();
	    if(itemId==R.id.Calculate)
	    {
	    	{    		
	    		calculatePremium();    		
	    	}
		} 	
		else if(itemId==R.id.Back)
		{
			if(findViewById(R.id.resultFormL1)!=null){
				setContentView(backView);
				backView.setVisibility(View.VISIBLE);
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
		else if(itemId==R.id.CalcCommission)
		{
			//commissionPage commpg = new commissionPage();
			//displayCommission(commpg.commissionDetails(userDetails));
			//Intent commPageIntent = new Intent(validatePlans.this, commissionPage.class);
	        //startActivity(commPageIntent);
	        
	        Bundle bundle = new Bundle();
			bundle.putInt("planNumber", Integer.parseInt((String)userDetails.get(UserDetails.PLAN)));
			
			Intent commPageIntent=new Intent(validatePlans.this, commissionPage.class);
			commPageIntent.putExtras(bundle); 
			startActivity(commPageIntent);
		}
		return true;
	}
	
	
	
	private void showResultPage() {
		
		Bundle bundle=new Bundle();
		bundle.putInt("PlanNumber", planNumber);
		bundle.putString("Age", userDetails.get(UserDetails.DATE_OF_BIRTH)+"");
		bundle.putString("Name", userDetails.get(UserDetails.NAME)+"");
		bundle.putString("Term", userDetails.get(UserDetails.TERM)+"");
		bundle.putString("Ppt", userDetails.get(UserDetails.PPT)+"");
		bundle.putString("SA", userDetails.get(UserDetails.SUM_ASSURED)+"");
		if(planNumber==149)
        {                
           long sa= Long.parseLong(getFieldData(R.id.sumEditField));
           long diff = 500000 - Long.parseLong(dabSUM);

           if(diff > 0)
           {               
        	 bundle.putString("DAB", Math.min(diff,sa)+"");            
           }else
           {
        	 bundle.putString("DAB", "0");           
           }
        }else
        {
        	bundle.putString("DAB", userDetails.get(UserDetails.DABSUM)+"");
        }
		bundle.putString("termRiders", userDetails.get(UserDetails.TERMRIDERSA)+"");
		bundle.putString("cirSa", userDetails.get(UserDetails.CIRSA)+"");
		String pwbSelect = ""; 
		if(PWBRate!=0 && getFieldSelectedData(R.id.pwbSelection).equals("Yes"))
		{			
			pwbSelect="Yes";
		}else
		{
			pwbSelect="No";
		}
		bundle.putString("pwb", pwbSelect+"");
		if(planNumber==186)
		{
			bundle.putString("yprem", validatePlans.yrlyPremium186_1+"");
			bundle.putString("hprem", validatePlans.yrlyPremium186_sub+"");
			bundle.putString("qprem", validatePlans.halfYrlyPremium186_1+"");
			bundle.putString("mprem", validatePlans.halfYrlyPremium186_sub+"");
		}
		else
		{
			bundle.putString("yprem", validatePlans.yrlyPremium+"");
			bundle.putString("hprem", validatePlans.halfYrlyPremium+"");
			bundle.putString("qprem", validatePlans.quaterlyPermium+"");
			bundle.putString("mprem", validatePlans.monthlyPremium+"");
		}		
		bundle.putString("pprem", validatePlans.SSLPremium+""); 
		bundle.putString("sprem", validatePlans.singleModePremium+""); 	
		bundle.putString("ReturnSelected",userDetails.get(UserDetails.CALCULATERETURNS)+"");
		bundle.putString("mediReqSelected", userDetails.get(UserDetails.MEDICALREQUIREMENT)+"");
		bundle.putString("termEnd", validatePlans.termEnd+"");
		bundle.putString("bonus", validatePlans.bonus+"");
		bundle.putString("fab", validatePlans.fab+"");
		bundle.putString("totalBonus", validatePlans.totalBonus+"");
		bundle.putString("dmr", validatePlans.dmr+""); 
		bundle.putString("mediReq", validatePlans.mediReq+""); 
		bundle.putString("mode",getFieldSelectedData(R.id.premiumModeSelection)); 
		bundle.putString("maturitySA",validatePlans.maturityAmt+""); 
		
		SharedPreferences userInfoPrefs = PreferenceManager.getDefaultSharedPreferences(this);
		String registeredName = userInfoPrefs.getString("Name", "");

		bundle.putString("rs", result+"\n\nPlease contact - "+registeredName);
		
		Intent resultview=new Intent(this, resultPage.class);
		resultview.putExtras(bundle);    			
		startActivity(resultview);    
		
	}

	//Changed by Pawan on 03-01-12 as it is not being used now.start 
	/*public void displayCommission(String commission) 
	{	
		//Log.i("Commission:: ", commission);
		setContentView(R.layout.commissionform);
		//setEditFieldData(R.id.commissionEditField, commission);
	}*/
	//Changed by Pawan on 03-01-12 as it is not being used now.end
    //changed by anandp.end.......02/12/2011	
	
	private boolean checkNameEmptyFields() {
		
		if(getFieldData(R.id.nameEditField).equals(""))
		{
			showAlertDialog(0,R.id.nameEditField,"Name cannot be empty");
			return true;
		}
		return false;
	}
	private boolean checkAgeEmptyFields() {
		
	    if(getFieldData(R.id.ageEditField).equals(""))
		{
			showAlertDialog(1,R.id.ageEditField,"Age Field Cannot be empty");
			return true;
		}else if(Integer.parseInt(getFieldData(R.id.ageEditField))<ageMin){
			showAlertDialog(2,R.id.ageEditField,"Age cannot be less than "+ageMin);
			return true;
		}else if(Integer.parseInt(getFieldData(R.id.ageEditField))>ageMax){
			showAlertDialog(3,R.id.ageEditField,"Age cannot be greater than "+ageMax);
			return true;
		}
		return false;
	}		
	
	private boolean checkProposerAgeEmptyFields()
	{
		if(findViewById(R.id.proposerAgeEditField).getVisibility()==View.VISIBLE)
		{
		String fieldData = getFieldData(R.id.proposerAgeEditField);
		if(fieldData.equals("")){
			showAlertDialog(4,R.id.proposerAgeEditField,"Proposer Age Field Cannot be empty");
			return true;
		}else if(planNumber==159){
			if(((Integer.parseInt(fieldData)) < 20) || (Integer.parseInt(fieldData)) > 50){	
				showAlertDialog(5,R.id.proposerAgeEditField,"Please Enter Proposer Age between 20 to 50");
				return true;
            }
		}else if(planNumber==184 || planNumber==185 || planNumber==178){
            if(((Integer.parseInt(fieldData)) < 18) || (Integer.parseInt(fieldData)) > 55){
            	showAlertDialog(5,R.id.proposerAgeEditField,"Please Enter Proposer Age between 18 to 55");
            	return true;
            }
		}else if(planNumber==102){
            if(((Integer.parseInt(fieldData)) < 18) || (Integer.parseInt(fieldData)) > 50)
            {
                showAlertDialog(5,R.id.proposerAgeEditField,"Please Enter Proposer Age between 18 to 50");
                return true;
            }
        }
		}
		return false;
	}
	
	private boolean checkPartnerAgeEmptyFields()
	{
		if(findViewById(R.id.partnerAgeEditField).getVisibility()==View.VISIBLE)
		{
		String fieldData = getFieldData(R.id.partnerAgeEditField);
		if(fieldData.equals("")){
			showAlertDialog(6,R.id.partnerAgeEditField,"Partner's Age Field Cannot be empty");
			return true;			
		}else{
           if(((Integer.parseInt(fieldData)) < ageMin) || (Integer.parseInt(fieldData)) > ageMax){
               showAlertDialog(7,R.id.partnerAgeEditField,"Please Enter Spouse Age between " + ageMin + " to " + ageMax);
            return true;			
            }			
		}
		}
		return false;
	}
	
	private boolean checkTermEmptyFields()
	{
		String fieldData = getFieldData(R.id.termEditField);
		if(fieldData.equals("")){
			showAlertDialog(8,R.id.termEditField,"Term cannot be empty");
			return true;
		}else{
			boolean validationError=checkTermValidation(fieldData,true);
			if(validationError==true){		
					return true;			
			}
		}
		return false;
	}
	
	private boolean checkPPTEmptyFields()
	{		
		if(findViewById(R.id.pptEditField).getVisibility()==View.VISIBLE)
		{
		String fieldData = getFieldData(R.id.pptEditField);
		if(fieldData.equals("")){
			showAlertDialog(12, R.id.pptEditField,"PPT cannot be empty");
			return true;			
		}else{
			   if(planNumber!=171)
               {
                   if(!contains(pptData))
                   {
                	   showAlertDialog(13, R.id.pptEditField, "Invalid PPT Entered");                       
                	   return true;   						
                   }
               }
			}
		}
		return false;		
	}
	
	private boolean checkSAEmptyFields()
	{
		String fieldData = getFieldData(R.id.sumEditField);
		if(fieldData.equals("")){
			showAlertDialog(14,R.id.sumEditField,"Sum Assured cannot be empty");
			
				return true;
			
		}else if(planNumber==192){
			if(Long.parseLong(fieldData)<50000 || Long.parseLong(fieldData)>2500000){
				showAlertDialog(15, R.id.sumEditField, "Enter Sum Assured between 50000 & 2500000");				
				return true;				
			}else{						
				if(!(planNumber==165))
		        {							 
		            if(cheqSumMultiple(5000,Long.parseLong(fieldData)))
		            {		            	 
		            	showAlertDialog(27, R.id.sumEditField, "Enter Sum Assured in multiples of 5000");		            	
			            return true;			           
		            }
		        }
			}
		}else if(planNumber==2 || planNumber==5 || planNumber==14 || planNumber==48 || planNumber==75 || planNumber==88 || 
				planNumber==89 ||planNumber==90 || planNumber==93 || planNumber==102 || planNumber==103 || planNumber==106|| 
				planNumber==107 || planNumber==108 ||planNumber==133 || planNumber==168 || planNumber==179){
			if(Long.parseLong(fieldData)<50000 || Long.parseLong(fieldData)>1999999999)
			{
				//System.out.println("In if condition..................:: "); 
				//System.out.println("printing between values:: "+fieldData);
				showAlertDialog(15, R.id.sumEditField, "Enter Sum Assured between 50000 & 1999999999");
	            return true;	           
			}else{						
				if(!(planNumber==165))
		        {							 
		            if(cheqSumMultiple(5000,Long.parseLong(fieldData)))
		            {		            	 
		            	showAlertDialog(27, R.id.sumEditField, "Enter Sum Assured in multiples of 5000");		            	
			            return true;			           
		            }
		        }
			}
		}else if(planNumber==175){
			if(Long.parseLong(fieldData)<20000 || Long.parseLong(fieldData)>1999999999){
				showAlertDialog(15, R.id.sumEditField, "Enter Sum Assured between 20000 & 1999999999");				
					return true;				
			}else{						
				if(!(planNumber==165))
		        {							 
		            if(cheqSumMultiple(5000,Long.parseLong(fieldData)))
		            {		            	 
		            	showAlertDialog(27, R.id.sumEditField, "Enter Sum Assured in multiples of 5000");		            	
			            return true;			            
		            }
		        }
			}				
	}else if(planNumber==159){
		if(Long.parseLong(fieldData)<100000 || Long.parseLong(fieldData)>2500000){
			showAlertDialog(15, R.id.sumEditField, "Enter Sum Assured between 100000 & 2500000");			
			return true;		
		}else{						
			if(!(planNumber==165))
	        {							 
	            if(cheqSumMultiple(5000,Long.parseLong(fieldData)))
	            {	            	 
	            	showAlertDialog(27, R.id.sumEditField, "Enter Sum Assured in multiples of 5000");	            	
		            return true;		           
	            }
	        }
		}
	}else if(planNumber==184 || planNumber==185){
		if(Long.parseLong(fieldData)<100000 || Long.parseLong(fieldData)>10000000){
			showAlertDialog(15, R.id.sumEditField, "Enter Sum Assured between 100000 & 10000000");			
			return true;
			
		}else{						
			if(!(planNumber==165))
	        {							 
	            if(cheqSumMultiple(5000,Long.parseLong(fieldData)))
	            {	            	 
	            	showAlertDialog(27, R.id.sumEditField, "Enter Sum Assured in multiples of 5000");	            	
		            return true;		            
	            }
	        }
		}
	}else if(planNumber==149 || planNumber==178 || planNumber==186){
		if(Long.parseLong(fieldData)<100000 || Long.parseLong(fieldData)>1999999999){
			showAlertDialog(15, R.id.sumEditField, "Enter Sum Assured between 100000 & 1999999999");			
				return true;
			
		}else{						
			if(!(planNumber==165))
	        {							 
	            if(cheqSumMultiple(5000,Long.parseLong(fieldData)))
	            {	            	 
	            	showAlertDialog(27, R.id.sumEditField, "Enter Sum Assured in multiples of 5000");	            	
		            return true;		            
	            }
	        }
		}
	}else if(planNumber==162){
		if(Long.parseLong(fieldData)<500000 || Long.parseLong(fieldData)>1999999999){
			showAlertDialog(15, R.id.sumEditField, "Enter Sum Assured between 500000 & 1999999999");			
			return true;			
		}else{						
			if(!(planNumber==165))
	        {							 
	            if(cheqSumMultiple(5000,Long.parseLong(fieldData)))
	            {	            	 
	            	showAlertDialog(27, R.id.sumEditField, "Enter Sum Assured in multiples of 5000");	            	
		            return true;		            
	            }
	        }
		}
	}else if(planNumber==164){
		if(Long.parseLong(fieldData)<500000 || Long.parseLong(fieldData)>2400000){
			showAlertDialog(15, R.id.sumEditField, "Enter Sum Assured between 500000 & 2400000");			
			return true;			
		}else{						
			if(!(planNumber==165))
	        {							 
	            if(cheqSumMultiple(5000,Long.parseLong(fieldData)))
	            {	            	 
	            	showAlertDialog(27, R.id.sumEditField, "Enter Sum Assured in multiples of 5000");	            	
		            return true;		            
	            }
	        }
		}
	}else if(planNumber==167){
		if(Long.parseLong(fieldData)<1000000 || Long.parseLong(fieldData)>1999999999){
			showAlertDialog(15, R.id.sumEditField, "Enter Sum Assured between 1000000 & 1999999999");		
			return true;			
		}else{						
			if(!(planNumber==165))
	        {							 
	            if(cheqSumMultiple(5000,Long.parseLong(fieldData)))
	            {	            	 
	            	showAlertDialog(27, R.id.sumEditField, "Enter Sum Assured in multiples of 5000");	            	
		            return true;		           
	            }
	        }
		}
	}else if(planNumber==190){
		if(Long.parseLong(fieldData)<2500000 || Long.parseLong(fieldData)>1999999999){
			showAlertDialog(15, R.id.sumEditField, "Enter Sum Assured between 2500000 & 1999999999");
			return true;			
		}else{						
			if(!(planNumber==165))
	        {							 
	            if(cheqSumMultiple(5000,Long.parseLong(fieldData)))
	            {	            	 
	            	showAlertDialog(27, R.id.sumEditField, "Enter Sum Assured in multiples of 5000");	            	
		            return true;		           
	            }
	        }
		}
	}else if(planNumber==91){
		if(Long.parseLong(fieldData)<30000 || Long.parseLong(fieldData)>1000000){
			showAlertDialog(15, R.id.sumEditField, "Enter Sum Assured between 30000 & 1000000");			
			return true;				
			}
		}else{						
			if(!(planNumber==165))
	        {							 
	            if(cheqSumMultiple(5000,Long.parseLong(fieldData)))
	            {	            	 
	            	showAlertDialog(27, R.id.sumEditField, "Enter Sum Assured in multiples of 5000");	            	
		            return true;		            
	            }
	        }
		}
	return false;
	}
	
	private void displayResult(String result) {	
		//Log.i("Result", result);
		//TextView planLabel=(TextView)findViewById(R.id.planNameTextLabel);
		//String planName=planLabel.getText()+"";
		setContentView(R.layout.resultform);
		//TextView resultFormPlanNameLabel=(TextView)findViewById(R.id.resultFormPlanNameTextLabel);
		//resultFormPlanNameLabel.setText(planName);
		setEditFieldData(R.id.resultEditField, result);
	}

	@Override
    public boolean onCreateOptionsMenu(Menu menu) {
    	return true;
    }

	@Override
	public boolean onPrepareOptionsMenu(Menu menu) {
		menu.clear();
		MenuInflater inflater=getMenuInflater();
        inflater.inflate(R.menu.menuitemplanform, menu); 
    //changed by anandp.start.....02/12/2011    
		if(findViewById(R.id.L1)!=null)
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
				ad=getAlert(alertMessage,R.id.nameEditField);
				break;
		case 1:
				//Age is Empty
				ad=getAlert("Age Field Cannot be empty",R.id.ageEditField);
				break;
		case 2:
				//Age is Less than minimum Age
				ad=getAlert("Age cannot be less than "+ageMin, R.id.ageEditField);
				break;
		case 3:
				//Age is greater than maximum Age
				ad=getAlert("Age cannot be greater than "+ageMax, R.id.ageEditField);
				break;
		case 4:
				//Proposer Age is Empty
				ad=getAlert("Proposer Age Field Cannot be empty",R.id.proposerAgeEditField);
				break;
		case 5:
				//Proposers Age Range Validations
				ad=getAlert(alertMessage, R.id.proposerAgeEditField);
				break;
		case 6:	
				//Partners Age is Empty
				ad=getAlert("Partner's Age Field Cannot be empty",R.id.partnerAgeEditField);
				break;
		case 7:
				//Partners Age Range Validations
				ad=getAlert(alertMessage, R.id.partnerAgeEditField);
				break;
		case 8:
				//Term is Empty
				ad=getAlert("Term cannot be empty",R.id.termEditField);
				break;
		case 9:
				//Term is less than TermMin
				ad=getAlert("Term cannot be less than"+termMin, R.id.termEditField);
				break;
		case 10:
				//Term is greater than TermMax
				ad=getAlert("Term cannot be greater than "+termMax, R.id.termEditField);
			    break;
		case 11:
				//Term is not equal to single term displayed along with TermLabel
				ad=getAlert(alertMessage, R.id.termEditField);
				break;
		case 12:
				//PPT is Empty
				ad=getAlert("PPT cannot be empty", R.id.pptEditField);
				break;
		case 13:
				//PPT is not same as PPT Range
				ad=getAlert(alertMessage, R.id.pptEditField);
				break;
		case 14:
				//Sum Assured Empty
				ad=getAlert(alertMessage, R.id.sumEditField);
				break;
		case 15:
				//Sum Assured validation for Plan No: 192
				ad=getAlert(alertMessage, R.id.sumEditField);
				break;
		case 16:
				//Show Alert when DAB greater than SA
				ad=getAlert(alertMessage, R.id.dabEditField);
				break;
		case 17:
				//Maximum DAB Sum is Rs.5000000
				ad=getAlert(alertMessage, R.id.dabEditField);
				break;
		case 18:
				//Minimum DAB Sum is Rs.50000
				ad=getAlert(alertMessage, R.id.dabEditField);
				break;
		case 19:
				//Term Rider Sum cannot be more than Sum Assured
				ad=getAlert(alertMessage, R.id.riderSumEditField);
				break;				
		case 20:
				//Maximum Term Rider Sum is Rs.100000
				ad=getAlert(alertMessage, R.id.riderSumEditField);
				break;
		case 21:
				//Maximum Term Rider Sum is Rs.2500000
				ad=getAlert(alertMessage, R.id.riderSumEditField);
				break;
		case 22:
				//Minimum Term Rider Sum for Plan 159
				ad=getAlert(alertMessage, R.id.riderSumEditField);
				break;
		case 23:
				//Minimum DAB Sum is Rs.50000
				ad=getAlert(alertMessage, R.id.riderSumEditField);
				break;
		case 24:
				//CIR Sum cannot be more than Sum Assured
				ad=getAlert(alertMessage, R.id.cirSumEditField);
				break;
		case 25:
				//Maximum CIR Sum is Rs.500000
				ad=getAlert(alertMessage, R.id.cirSumEditField);
				break;
		case 26:
				//Minimum CIR Sum is Rs.50000
				ad=getAlert(alertMessage, R.id.cirSumEditField);
				break;
		case 27:
				//SA not in multiple of 5000
				ad=getAlert(alertMessage, R.id.sumEditField);
				break;
		case 28:
			ad=getAlert(alertMessage, R.id.dabEditField);
			break;
		case 29:
			ad=getAlert(alertMessage, R.id.dabEditField);
			break;
		default:
			break;
		}
		return ad;
	}
	
	@Override
	public void onBackPressed() 
	{
		if(findViewById(R.id.resultFormL1)!=null)
		{
			setContentView(backView);
			backView.setVisibility(View.VISIBLE);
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
	
    public AlertDialog getAlert(String text,int onOKAlertItemID){
    	onOKItemID=onOKAlertItemID;
    	AlertDialog ad=null;
//    	AlertDialog.Builder alertBuilder=new AlertDialog.Builder(this);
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

   
    
	public void onFocusChange(View v, boolean hasFocus) {
		
		currentView = v;
		//int itemID=v.getId();
		//String fieldData="";
		
		/*if(hasFocus==true){
			checkEmptyFields(v);
		}
		else*/ 
		if(hasFocus==true && stopValidation==false){
	
			checkEmptyFields(v,false,false);
		}
		else if(hasFocus==false && stopValidation==false){
		
			checkEmptyFields(v,true,true);
/*			switch (itemID) {
			case R.id.nameEditField:
				fieldData=getFieldData(R.id.nameEditField);
				if(fieldData.equals("")){
					showAlertDialog(0,R.id.nameEditField);
				}
				break;
			case R.id.ageEditField :
				fieldData=getFieldData(R.id.ageEditField);
				if(fieldData.equals("")){
					showAlertDialog(1,R.id.ageEditField);
				}else if(Integer.parseInt(fieldData)<ageMin){
					showAlertDialog(2,R.id.ageEditField);
				}else if(Integer.parseInt(fieldData)>ageMax){
					showAlertDialog(3,R.id.ageEditField);
				}else{
					String termRange=setTermRange(fieldData);
					try {
						TextView termED=(TextView)findViewById(R.id.termTextLabel);
						termED.setText(termRange);
					} catch (Exception e) {
						e.printStackTrace();
					}
				}
				break;
			case R.id.termEditField:
				fieldData=getFieldData(R.id.termEditField);
				if(fieldData.equals("")){
					showAlertDialog(4,R.id.termEditField);
				}else if(Integer.parseInt(fieldData)<termMin){
					showAlertDialog(5,R.id.termEditField);
				}
				break;
			default:
				break;
			}*/
		}
		
		
	}

	
	
	private void showAlertDialog(int dialogID,int editFieldID,String alertMessage) {
		this.alertMessage=alertMessage;
		stopValidation=true;
		showDialog(dialogID);
		//setEditFieldData(editFieldID, "");
	}


	private boolean checkEmptyFields(View v, boolean checkName,boolean checkFurther) {
		boolean emptyFields=false;
		String fieldData="";
		LinearLayout linearLay=(LinearLayout)findViewById(R.id.L2);
	
		int currentItemIndex=linearLay.indexOfChild(v);
		if(checkName==true && findViewById(R.id.nameEditField)!=null){
			//Leave Name Field, it will be checked when users selects any other Editable Field
			int nameIndex=linearLay.indexOfChild(findViewById(R.id.nameEditField));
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
		if(checkName==false && findViewById(R.id.ageEditField)!=null && findViewById(R.id.ageEditField).getVisibility()==View.VISIBLE){
			fieldData=getFieldData(R.id.ageEditField);
			int ageIndex=linearLay.indexOfChild(findViewById(R.id.ageEditField));
			if(ageIndex<currentItemIndex){
				
				if(checkAgeEmptyFields())
				{
					if(checkFurther==false){
						return true;
					}	
				}
				else
				{
					if(planNumber!=89)
					{
						String termRange=setTermRange(fieldData);
						try {
							//Log.i(termRange, termRange);
							
							if(termRange.equals(""))
							{
								setlabelFieldData(R.id.termTextLabel,"");
							}else
							{
								setlabelFieldData(R.id.termTextLabel, termRange);
							}
							/*TextView termED=(TextView)findViewById(R.id.termTextLabel);
							termED.setText(termRange);*/
						} catch (Exception e) {
							e.printStackTrace();
						}
					}
				}				
			}
		}
				
		/*
		 * Validation for Proposers'Age
		 */
		if(checkName==false && findViewById(R.id.proposerAgeEditField)!=null && findViewById(R.id.proposerAgeEditField).getVisibility()==View.VISIBLE){
			//fieldData=getFieldData(R.id.proposerAgeEditField);
			int ageIndex=linearLay.indexOfChild(findViewById(R.id.proposerAgeEditField));
			if(ageIndex<currentItemIndex){
				
				if(checkProposerAgeEmptyFields())
				{
					if(checkFurther==false){
						return true;
					}	
				}					
			}
		}		
		
		/*
		 * Validation for Partner's Age
		 */
		if(checkName==false && findViewById(R.id.partnerAgeEditField)!=null  && findViewById(R.id.partnerAgeEditField).getVisibility()==View.VISIBLE){
		//	fieldData=getFieldData(R.id.partnerAgeEditField);
			int ageIndex=linearLay.indexOfChild(findViewById(R.id.partnerAgeEditField));
			if(ageIndex<currentItemIndex){
				if(checkPartnerAgeEmptyFields())
				{
					if(checkFurther==false){
						return true;
					}	
				}
				else
				{
					String termRange=setTermRange(fieldData);
					try {
						//Log.i(termRange, termRange);
						
						if(termRange.equals(""))
						{
							setlabelFieldData(R.id.termTextLabel,"");
						}else
						{
							setlabelFieldData(R.id.termTextLabel, termRange);
						}
						/*TextView termED=(TextView)findViewById(R.id.termTextLabel);
						termED.setText(termRange);*/
					} catch (Exception e) {
						e.printStackTrace();
					}
				}
			}
		}
				
		/*
		 * Validation for Term
		 */
		if(findViewById(R.id.termEditField)!=null && findViewById(R.id.termEditField).getVisibility()==View.VISIBLE){
		//	fieldData=getFieldData(R.id.termEditField);
			int termIndex=linearLay.indexOfChild(findViewById(R.id.termEditField));
			if(checkName==false){
				if(termIndex<currentItemIndex){
					if(checkTermEmptyFields())
					{
						if(checkFurther==false){
							return true;
						}	
					}
				}
			}
		}
		
/*
 * Validation for DAB		
 */
		/*if(currentView.equals(findViewById(R.id.dabEditField))){
			//Log.i("In Focus DAB Validation", "...........");
			if(planNumber!=149){
				DABValidation();
			}			
		}*/
		
		if(findViewById(R.id.dabEditField)!=null && findViewById(R.id.dabEditField).getVisibility()==View.VISIBLE){
			//	fieldData=getFieldData(R.id.termEditField);
				int termIndex=linearLay.indexOfChild(findViewById(R.id.dabEditField));
				if(checkName==false){				
					if(termIndex<currentItemIndex){
						//Log.i("DAB Focus True","CheckName False");
						if(!DABValidation())
						{
							if(checkFurther==false){
								return true;
							}	
						}
					}
				}
		}
		
		/*if(checkName==false && findViewById(R.id.dabEditField)!=null && findViewById(R.id.dabEditField).getVisibility()==View.VISIBLE){
			fieldData=getFieldData(R.id.dabEditField);
			int ageIndex=linearLay.indexOfChild(findViewById(R.id.dabEditField));
			if(ageIndex<currentItemIndex){
				if((fieldData.equals(""))){
					
					if(checkFurther==false){
						return true;
					}					
				}else{
				DABValidation();
			}
		}	
	}*/
		

/*
 * Validation for Term Riders
 */
	/*	if(currentView.equals(findViewById(R.id.riderSumEditField))){
			if(findViewById(R.id.riderSumEditField)!=null){
				TRValidation();
			}			
		}*/
		
		if(findViewById(R.id.riderSumEditField)!=null && findViewById(R.id.riderSumEditField).getVisibility()==View.VISIBLE){
			//	fieldData=getFieldData(R.id.termEditField);
			
				int termIndex=linearLay.indexOfChild(findViewById(R.id.riderSumEditField));
				//Log.i("Term Index",termIndex+"" );
				//Log.i("Current Index",currentItemIndex+"" );
				//if(checkName==false){					
					if(termIndex<=currentItemIndex){
						//Log.i("Focus True","CheckName False" );
						if(!TRValidation())
						{
							if(checkFurther==false){
								return true;
							}	
						}
				//	}
				}
		}
		
		/*if(checkName==false && findViewById(R.id.riderSumEditField)!=null && findViewById(R.id.riderSumEditField).getVisibility()==View.VISIBLE){
			fieldData=getFieldData(R.id.riderSumEditField);
			int ageIndex=linearLay.indexOfChild(findViewById(R.id.riderSumEditField));
			if(ageIndex<currentItemIndex){
				if((fieldData.equals(""))){					
					if(checkFurther==false){
						return true;
					}					
				}else{
				TRValidation();
			}
		}	
	}*/
		
		
/*
 * Validation for CIR Riders
 */
		/*if(currentView.equals(findViewById(R.id.cirSumEditField))){
			if(findViewById(R.id.cirSumEditField)!=null){
				CIRValidation();
			}			
		}*/
		
		if(findViewById(R.id.cirSumEditField)!=null && findViewById(R.id.cirSumEditField).getVisibility()==View.VISIBLE){
			//	fieldData=getFieldData(R.id.termEditField);
				int termIndex=linearLay.indexOfChild(findViewById(R.id.cirSumEditField));
				//if(checkName==false){
					if(termIndex<=currentItemIndex){
						if(!CIRValidation())
						{
							if(checkFurther==false){
								return true;
							}	
						}
				//	}
				}
		}
		
		if(checkName==false && findViewById(R.id.pwbSelection)!=null){
			final Spinner spinner=(Spinner)findViewById(R.id.pwbSelection); 
			spinner.setFocusable(true);
			spinner.setFocusableInTouchMode(true);			

			int nameIndex=linearLay.indexOfChild(findViewById(R.id.pwbSelection));
			if(nameIndex<currentItemIndex){		

			}

			}



		/*if(checkName==false && findViewById(R.id.cirSumEditField)!=null && findViewById(R.id.cirSumEditField).getVisibility()==View.VISIBLE){
			fieldData=getFieldData(R.id.cirSumEditField);
			int ageIndex=linearLay.indexOfChild(findViewById(R.id.cirSumEditField));
			if(ageIndex<currentItemIndex){
				if((fieldData.equals(""))){				
							if(checkFurther==false){
								return true;
							}					
						}else{
						CIRValidation();
					}
				}	
			}*/
			
/* Put on block comment to implement
 * TextWatcher below			
 */
			/*else{
				if(!fieldData.equals("")){
					boolean validationError=checkTermValidation(fieldData,false);
					if(validationError==false){
						//No Term Validation Error then show PPT						
						 checkPPT();						 
					}
				}else{
					removeField(R.id.pptEditField);
					removeField(R.id.pptTextLabel);
				}
			}*/
		
		
		/*	Validation for PPT
		 * 
		 */
		if(findViewById(R.id.pptEditField)!=null && findViewById(R.id.pptEditField).getVisibility()==View.VISIBLE){
			fieldData=getFieldData(R.id.pptEditField);
			int termIndex=linearLay.indexOfChild(findViewById(R.id.pptEditField));
			if(checkName==false){
				if(termIndex<currentItemIndex){
					if(checkPPTEmptyFields())
					{
						if(checkFurther==false){
							return true;
						}	
					}
				}
			}
		}
/*
 * Validation for Sum Assured	
 */
		if(checkName==false && findViewById(R.id.sumEditField)!=null && findViewById(R.id.sumEditField).getVisibility()==View.VISIBLE){
//		if(checkName==true && findViewById(R.id.sumEditField)!=null){
			
			fieldData=getFieldData(R.id.sumEditField);
			int nameIndex=linearLay.indexOfChild(findViewById(R.id.sumEditField));
			if(nameIndex<currentItemIndex){
				if(checkSAEmptyFields())
				{
					if(checkFurther==false){
						return true;
					}	
				}
			}			
		}		
		CirPwbValidation();
		return false;	
	}
	
			
// Validation for SA Amount to be in 5000 multiple
				
				/*if (!(fieldData.equals(""))){
					if(!(planNumber==165))
			        {
			            if(cheqSumMultiple(5000,Long.parseLong(fieldData)))
			            {
			            	showAlertDialog(15, R.id.sumEditField, "Please Enter SA in multiples of 5000");
			                return true;
			            }
			        }
					
				}
				if(planNumber==165)
		        {
		            if(txtPremAmt != null)
		            {
		                if(txtPremAmt.getString().equals(""))
		                {
		                     showAlert("Please Enter Monthly Prem !");
		                     return false;
		                }
		                if(cheqSumMultiple(50,Integer.parseInt(txtPremAmt.getString())))
		                {
		                    showAlert("Please Enter Monthly Prem in multiples of 50");
		                    return false;
		                }
		            }
		        }
			}			*/
						
	
	
	
/*  Used TextWatcher implemented method
 *	to bring cursor on PPT when populated    	
 */
	
	@Override
	public void afterTextChanged(Editable s) {
	
		
		/*Changes done by anandp.start
		 * Validation done in order to remove Spinner PWB Rider from layout
		 */
		String str = ",103,89,91,106,107,108,179,164,165,167,186,190,171,175,2,5,189,903,";
		if(currentView.equals(findViewById(R.id.nameEditField)))
		{
			if(str.indexOf(","+planNumber+",")>=0)
			{
				validateNamePWBRider();
			}
				
		}
		//Changes done by anandp.end
		
		/*
		 * Validation for PPT after entering Term
		 */		
		else if(currentView.equals(findViewById(R.id.termEditField)))
		{			
			validateTerm();		         
		}		
		
		/*
		 * Changes Done by Smita
		 * DAB Validation on Age
		 * 
		 */
		else if(currentView.equals(findViewById(R.id.ageEditField)))
		{
			validateAge();	
		}		

		/*
		 * Changes Done by Smita
		 * Riders Validation on PPT
		 * 
		 */
		else if(currentView.equals(findViewById(R.id.pptEditField)))
		{	
			validatePPT();			
		}
		
		else if(currentView.equals(findViewById(R.id.sumEditField)))
		{			
			validateSA();
		}
		
		//changed by anandp.....start
		else if(currentView.equals(findViewById(R.id.proposerAgeEditField)))
		{
			if(planNumber==178)
			{
				if(!getFieldData(R.id.ageEditField).equals(""))
				{
					if(Integer.parseInt(getFieldData(R.id.ageEditField)) >= 0 && Integer.parseInt(getFieldData(R.id.ageEditField)) <= 17 )
		              {
						removeField(R.id.riderSumEditField);
					    removeField(R.id.riderSumTextLabel);
						removeField(R.id.cirSumEditField);
					    removeField(R.id.cirSumTextLabel);
					    removeField(R.id.pwbSelection);
					    removeField(R.id.pwbTextLabel);
		              }
	            }
			}
			validatePWB();
		}
		/*else if(currentView.equals(findViewById(R.id.cirSumEditField)))
		{
			if(getFieldData(R.id.cirSumEditField).equals(""))
			{
				Spinner selectionField=(Spinner)findViewById(R.id.pwbSelection);
				if(selectionField.getVisibility()!=View.VISIBLE)
				{
					setSpinnerSelectedData(R.id.pwbSelection,0);
				}
			}
		}*/
		//changed by anandp.....end
		
	}	
	

	private void validateSA() 
	{
		// Set DAB SA
		String fieldData1 = getFieldData(R.id.sumEditField);
	    EditText editFieldDab=(EditText)findViewById(R.id.dabEditField);
		if(!fieldData1.equals("")){
			if(!(planNumber==149)){
				
                   if(planNumber==89)
                   {      
                       if((Long.parseLong(fieldData1)) >= 5000000)
                       {
                           editFieldDab.setText("10000000");
                       }else
                       {
                           if(Long.parseLong(fieldData1) < 50000)
                           {
                               editFieldDab.setText("0");
                           }else
                           {
                            editFieldDab.setText(Long.toString(Long.parseLong(fieldData1)*2));
                           }
                       }
                   }else{
                   	   if(Long.parseLong(fieldData1) <= 5000000)
                   	   {
                   		   if(Long.parseLong(fieldData1) < 50000)
                   		   {
                   			   editFieldDab.setText("0");
                   		   }else
	                   	   {
	                   			   editFieldDab.setText(fieldData1);
	                   	    }
                   	   }
                   	   if(Long.parseLong(fieldData1)>=5000000)
                   	   {
                   		   editFieldDab.setText("5000000");
                   	   }
                   }
				}
			}
			
		checkPWBAccorSA();
		// Set Term Rider SA for 159 
		//TODO check auto text for Term Rider SA
		
		/*EditText txtTRSA=(EditText)findViewById(R.id.riderSumEditField);
					
		if(planNumber==159)
        {
			if(txtTRSA != null)
              {
                    if(planNumber==159)
                    {
                        if(((Long.parseLong(fieldData1)/100)*20) >= 100000)
                        {
                            txtTRSA.setText("100000");
                        }else
                        {
                            if(Long.parseLong(fieldData1) < 100000)
                            {
                                txtTRSA.setText("0");
                            }else
                            {
                             txtTRSA.setText(Long.toString((Long.parseLong(fieldData1)/100)*20));
                            }
                        }

                    }else if(planNumber==162)
                    {
                        if(Long.parseLong(fieldData1) <= 2500000)
                        {
                            if(Long.parseLong(fieldData1) <= 50000)
                            {
                                txtTRSA.setText("0");
                            }else
                            {
                                 txtTRSA.setText(Long.toString(Long.parseLong(fieldData1)*2));
                            }
                        }
                        if(Long.parseLong(fieldData1)>=2500000)
                        {
                             txtTRSA.setText("2500000");
                        }
                    }
                    else
                    {
                        if(Long.parseLong(fieldData1) <= 2500000)
                        {
                            if(Long.parseLong(fieldData1) <= 50000)
                            {
                                txtTRSA.setText("0");
                            }else
                            {
                                 txtTRSA.setText(fieldData1);
                            }
                        }
                        if(Long.parseLong(fieldData1)>=2500000)
                        {
                             txtTRSA.setText("2500000");
                        }
                    }
                }else
                {
                    txtTRSA.setText("");
                }
            }*/
     }
	

	private void validatePPT() {
		//System.out.println("Current view is PPT");
		String fieldData2 = getFieldData(R.id.pptEditField);
		LinearLayout linearLay2=(LinearLayout)findViewById(R.id.L2);
		
		if(planNumber==102 || planNumber==178 || planNumber==159)
        {
           validatePWBforSingle();
        }
        if(planNumber==102)
        {
        	if(fieldData2!="1")
            {
                validatePWB();
            }               
        }
		
		if(planNumber==159)
        {
            validateTRFor159();
           
            if(getFieldData(R.id.pptEditField)!="1")
            {
                validatePWB();
            }              
        }
		
		if (!fieldData2.equals("")){
			//Log.i("after text change","PPT" +" "+planNumber);
			
			if(planNumber==48 || planNumber==168 || planNumber==162)
	          {
				//Log.i("after text change","PPT");
	            validateTR();
	            validateCIR();
	            validatePWBCI();
	          }
	         
	          if(planNumber==184 || planNumber==185)
	          {
	              validatePWB();
	          }
	          //change by anandp....start
	          if(planNumber==178)
	          {
	              if(!getFieldData(R.id.ageEditField).equals(""))
	              {
		              if(Integer.parseInt(getFieldData(R.id.ageEditField)) >= 0 && Integer.parseInt(getFieldData(R.id.ageEditField)) <= 17 )
		              {
		                  validatePWB();
		              }
		              else if(Integer.parseInt(getFieldData(R.id.ageEditField)) >= 18 && Integer.parseInt(getFieldData(R.id.ageEditField)) <= 60 )
		              {
		                  validateTR();
		                  validateCIR();
		                  validatePWBCI();
		              }
	              }
	          }
	        //change by anandp....end
		}	
		
		/*
		 * Validation for Premium Mode after entering PPT =1			
		 */
		
		String fieldDataPpt=getFieldData(R.id.pptEditField);
		if((fieldDataPpt.trim().length())==1 && (Integer.parseInt(fieldDataPpt)==1)){					
			ArrayList PremiumModes=new ArrayList();			
			Spinner spinner = (Spinner) findViewById(R.id.premiumModeSelection);				
			PremiumModes.add("Single");
			ArrayAdapter<String> spinnerArrayAdapter = new ArrayAdapter<String>(this,   android.R.layout.simple_spinner_item,PremiumModes);
			spinnerArrayAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item); 
			spinner.setAdapter(spinnerArrayAdapter);
		}else {
			planModes();
		}
	}

	private void validateAge()
	{
		String fieldData1 = getFieldData(R.id.ageEditField);
		LinearLayout linearLay1=(LinearLayout)findViewById(R.id.L2);
		
		if (!fieldData1.equals(""))
		{		
			//Log.i("after text change","AGE" +" "+planNumber);
			 if(planNumber!=91 && planNumber!=149 && planNumber!=102 && planNumber!=159
		             && planNumber!=184 && planNumber!=185 && planNumber!=175 && planNumber!=171
		              && planNumber!=164 && planNumber!=167 && planNumber!=186 && planNumber!=190 && planNumber!=165
		             && planNumber!=189)
			 {
				 validateDAB();
			 }
			 
			 //changed by anandp....start
			 if(planNumber==178)
			 {
				 int age=Integer.parseInt(getFieldData(R.id.ageEditField));
				 if(age>=0 && age<=17)
				 {
					 showField(R.id.proposerAgeEditField);
					 showField(R.id.proposerAgeTextLabel);
				 }
				 else
				 {
					 removeField(R.id.proposerAgeEditField);
					 removeField(R.id.proposerAgeTextLabel);
				 }
			 }
			//changed by anandp....end
		}
		else
		{
			EditText editField1=(EditText)findViewById(R.id.termEditField);
			editField1.removeTextChangedListener(this);
			editField1.setText("");
			EditText editField2=(EditText)findViewById(R.id.pptEditField);
			if(editField2.getVisibility() == View.VISIBLE)
			{
				editField2.removeTextChangedListener(this);
				editField2.setText("");
				editField2.addTextChangedListener(this);
			}
			editField1.addTextChangedListener(this);
			
			
		//	EditText editField1=(EditText)findViewById(R.id.termEditField);
		//	editField1.setOnFocusChangeListener(this);
			//editField1.addTextChangedListener(this);
		//	setSpinnerSelectedData(R.id.pwbSelection);
			//setSpinnerSelectedData(R.id.premiumModeSelection);
			//setSpinnerSelectedData(R.id.calculateReturnsSelection);
			//setSpinnerSelectedData(R.id.mediRequirmentSelection);			
		}
	}

	private void validateTerm()
	{
		//System.out.println("Current view is Term");
		
		String fieldData = getFieldData(R.id.termEditField);
	
		if (!fieldData.equals("")){
			boolean validationError=checkTermValidation(fieldData,false);
			if(validationError==false){
				checkPPT();
			
			/*showField(R.id.pptEditField);
			showField(R.id.pptTextLabel);
			setlabelFieldData(R.id.pptTextLabel, "Testing");*/
			
			}else{
				//changed by anandp.start 27/12/2011
				EditText editField2=(EditText)findViewById(R.id.pptEditField);
				if(editField2.getVisibility() == View.VISIBLE)
				{
					editField2.removeTextChangedListener(this);
					editField2.setText("");
					editField2.addTextChangedListener(this);
				}
				//changed by anandp.end 27/12/2011
				removeField(R.id.pptEditField);
				removeField(R.id.pptTextLabel);			
			}
			

			if(planNumber==171)
	         {
	             TrRate=getTermRiderRate4(getFieldData(R.id.ageEditField),getFieldData(R.id.termEditField),"1");
	            //  ////System.out.println("term rate SA 171 :: "+ TrRate);
	         }
			else if(planNumber==175)//Changed by Pawan on 29-11-11 to add J2me code in android.start
			{
                String selectedAge = getFieldData(R.id.ageEditField).trim();
                String selectedTerm = getFieldData(R.id.termEditField).trim();
                
                String[] searchData=new String[]{selectedTerm};
                
                int[] searchDataIndex=new int[]{0};

                int[] requiredDataIndex=new int[]{0};

                Reader rd=new Reader(this, searchData, searchDataIndex ,"props/Single Premium Plans/plan175/plan175_"+selectedAge+".txt", false, requiredDataIndex);
                rd.searchData();
                Vector dataTemp=rd.getrequiredData();
                if(dataTemp.size()>0){
                	pptData=new Vector();
                    String[] plan175Array=new String[]{"1"};
                    pptData.addElement(plan175Array);
                    addPPTtoForm(pptData);
                }
			}//Changed by Pawan on 29-11-11 to add J2me code in android.end
			else
				if(planNumber==14 || planNumber==88 || planNumber==133 
			              || planNumber==90 || planNumber==75 || planNumber==93)
	            {
					//Log.i("after text change","TERM" +" "+planNumber);
	                validateTR();
	                validateCIR();
	                validatePWBCI();
	            }else if(planNumber==149)
	            {
	            	validateCIR();
	            	validatePWBCI();
	            }	//changed by anandp....start 29/11/11
			else if(planNumber==192)
            {
                validateCDB();
                validateCIR192();
                validatePWB192();
            }
			//changed by anandp....end 29/11/11
			} 
	}

	private void validateDAB() {
		// TODO Auto-generated method stub		
		int age=Integer.parseInt(getFieldData(R.id.ageEditField));
		if(age < 18)
		{
			removeField(R.id.dabTextLabel);
			removeField(R.id.dabEditField);			
			
		}else
		{
			//setEditFieldData(R.id.dabEditField, "");
			
			showField(R.id.dabTextLabel);
			showField(R.id.dabEditField);			
		}	
	}
	
	private void validateTR(){
		if(planNumber!=88 && planNumber!=133 && planNumber!=149 && planNumber!=192)
        {
		    EditText editField=(EditText)findViewById(R.id.pptEditField);
				
			if(editField.getVisibility() == View.VISIBLE)
			//if(getFieldData(R.id.pptEditField).equals(""))
			{ 
				//System.out.println("PPT Present-------");
				 if(planNumber==171)
                 {
                     TrRate=getTermRiderRate4(getFieldData(R.id.ageEditField),getFieldData(R.id.termEditField),"1");
                    //  ////System.out.println("term rate SA 171 :: "+ TrRate);
                 }else if(planNumber==162)
                 {
                      // //System.out..println("PPT#########"+txtPPT.getString());
                     TrRate1=getTermRiderRate5(getFieldData(R.id.ageEditField),getFieldData(R.id.termEditField),"1");
                     TrRate=getTermRiderRate5(getFieldData(R.id.ageEditField),getFieldData(R.id.termEditField),getFieldData(R.id.pptEditField));
                 }
                 else
                 {
                     // //System.out..println("PPT#########"+txtPPT.getString());
                     TrRate1=getTermRiderRate6(getFieldData(R.id.ageEditField),getFieldData(R.id.termEditField),"1");
                     TrRate=getTermRiderRate6(getFieldData(R.id.ageEditField),getFieldData(R.id.termEditField),getFieldData(R.id.pptEditField));
                 }				
			}else
	        {
				//System.out.println("PPT NULL......");
	             TrRate1=getTermRiderRate6(getFieldData(R.id.ageEditField),getFieldData(R.id.termEditField),"1");
	             TrRate=getTermRiderRate6(getFieldData(R.id.ageEditField),getFieldData(R.id.termEditField),getFieldData(R.id.termEditField));
	        }
        }else
        {
            TrRate = 0.0;
        }
		//System.out.println("Term Rider Rate :: "+TrRate);
		if(TrRate == 0.0)
		{
			//Log.i("Removed", "Term Rider Rate");
			removeField(R.id.riderSumTextLabel);
			removeField(R.id.riderSumEditField);		
		}else
		{
			setEditFieldData(R.id.riderSumEditField, "");
			//Log.i("Show", "Term Rider Rate");
			showField(R.id.riderSumTextLabel);
			showField(R.id.riderSumEditField);
		}
	}
	
	private void validateTRFor159()
    {
        int defePeriod = 0;
        int proposerAge = 0;
        TrRateY=0.0;
        if(!getFieldData(R.id.termEditField).equals(""))
        {
             if(Integer.parseInt(getFieldData(R.id.termEditField)) > 18)
             {
                defePeriod=Integer.parseInt(getFieldData(R.id.termEditField))-8;
             }else
             {
                 defePeriod=Integer.parseInt(getFieldData(R.id.termEditField));
             }
        }
        if(!getFieldData(R.id.proposerAgeEditField).equals(""))
        {
             proposerAge=Integer.parseInt(getFieldData(R.id.proposerAgeEditField));
        }

        String fileName="";
        if(proposerAge >= 20 && proposerAge <= 25)
        {
            fileName="props/TermRider2/tr2_20_25.txt";
        } else if(proposerAge >= 26 && proposerAge <= 30)
        {
            fileName="props/TermRider2/tr2_26_30.txt";
        } if(proposerAge >= 31 && proposerAge <= 35)
        {
            fileName="props/TermRider2/tr2_31_35.txt";
        } if(proposerAge >= 36 && proposerAge <= 40)
        {
            fileName="props/TermRider2/tr2_36_40.txt";
        } if(proposerAge >= 41 && proposerAge <= 45)
        {
            fileName="props/TermRider2/tr2_41_45.txt";
        } if(proposerAge >= 46 && proposerAge <= 50)
        {
            fileName="props/TermRider2/tr2_46_50.txt";
        }

        //////System.out.println("FileNAme ==  DefePeriod "+fileName+" == "+defePeriod);
        Reader rd=new Reader(this);
        int[] returnColIndex=new int[]{0,1,2,3,4,5};
        rd.getRangeFindRowColData(fileName, 0, 1,defePeriod,returnColIndex);
        Vector data=rd.getrequiredData();
        if(data.size()>0){
                String h=(String) data.elementAt(0);
                String m=(String) data.elementAt(1);
                String o=(String) data.elementAt(2);
                String q=(String) data.elementAt(3);
                String y=(String) data.elementAt(4);
                String s=(String) data.elementAt(5);
                //System.out.println("Rate h "+ h);
                //System.out.println("Rate m "+ m);
                //System.out.println("Rate o "+ o);
                //System.out.println("Rate q "+q);
                //System.out.println("Rate s "+s);
                //System.out.println("Rate y "+y);
                TrRateH=Double.parseDouble(h);
                TrRateM=Double.parseDouble(m);
                TrRateO=Double.parseDouble(o);
                TrRateQ=Double.parseDouble(q);
                TrRateY=Double.parseDouble(y);
                TrRateS=Double.parseDouble(s);
        }

        if(proposerAge>=20 && proposerAge<=50)
        {
            if(TrRateY==0.0)
            {
            	//Log.i("Removed", "Term Rider Rate");
            	removeField(R.id.riderSumTextLabel);
    			removeField(R.id.riderSumEditField);    			
            }else
            {
            	setEditFieldData(R.id.riderSumEditField, "");
            	//Log.i("Show", "Term Rider Rate");
            	showField(R.id.riderSumTextLabel);
    			showField(R.id.riderSumEditField);
            }
        }
    }
	private void validateCIR(){
		
		EditText editField=(EditText)findViewById(R.id.pptEditField);
			
        if(editField.getVisibility() == View.VISIBLE)
	//	if(getFieldData(R.id.pptEditField).equals(""))
        {
             CIRate1=getCriticalIllnessRate(getFieldData(R.id.ageEditField),getFieldData(R.id.termEditField),"1");
            CIRate=getCriticalIllnessRate(getFieldData(R.id.ageEditField),getFieldData(R.id.termEditField),getFieldData(R.id.pptEditField));
        }else
        {
             CIRate1=getCriticalIllnessRate(getFieldData(R.id.ageEditField),getFieldData(R.id.termEditField),"1");
            CIRate=getCriticalIllnessRate(getFieldData(R.id.ageEditField),getFieldData(R.id.termEditField),getFieldData(R.id.termEditField));
        }
		//System.out.println("Critical Illness Rate :: "+CIRate);
		if(CIRate == 0.0)
		{
			//Log.i("Removed", "Critical Illness rider");
			removeField(R.id.cirSumTextLabel);
			removeField(R.id.cirSumEditField);			
		}else
		{
			setEditFieldData(R.id.cirSumEditField, "");
			//Log.i("Show", "Critical Illness rider");
			showField(R.id.cirSumTextLabel);
			showField(R.id.cirSumEditField);
		}
	}
	private void validatePWBCI(){
		
	   EditText editField=(EditText)findViewById(R.id.pptEditField);
		
	   if(editField.getVisibility() == View.VISIBLE)
	   //if(!getFieldData(R.id.pptEditField).equals(""))
       {
          if(pwbTable == 2)
          {
              //System.out.println("PWB Table 2 :::::::::");
               PWBRate=getPWBRate2(getFieldData(R.id.ageEditField),getFieldData(R.id.termEditField));
          }else if(pwbTable == 3)
          {
             // if(!getFieldData(R.id.pptEditField).equals(""))
              {
	              if(planNumber==178)
	              {
	                   PWBRate=getPWBRate2(getFieldData(R.id.ageEditField),getFieldData(R.id.termEditField),getFieldData(R.id.pptEditField));
	              }else
	              {
	               PWBRate=getPWBRate1(getFieldData(R.id.ageEditField),getFieldData(R.id.termEditField),getFieldData(R.id.pptEditField));
	               // //System.out..println("PWB Rate :: "+PWBRate);
	              }
              }
          }
       }
       else
       {
         if(pwbTable == 2)
         {
        	 //System.out.println("PWB Table 2 >>>>>>>");
             PWBRate=getPWBRate2(getFieldData(R.id.ageEditField),getFieldData(R.id.termEditField));
         }else if(pwbTable == 3)
         {
              if(planNumber==178)
              {
                  PWBRate=getPWBRate2(getFieldData(R.id.ageEditField),getFieldData(R.id.termEditField),getFieldData(R.id.termEditField));
              }else
              {
             PWBRate=getPWBRate1(getFieldData(R.id.ageEditField),getFieldData(R.id.termEditField),getFieldData(R.id.termEditField));
              }
         }
       }
	   
	   //Log.i("PWB Rate >>> ",PWBRate+"");
	   if(PWBRate == 0.0 )
       {
		   validatePWB1();
       }else
       {
          if(!(getFieldData(R.id.sumEditField).equals("")))
          {
              if(Long.parseLong(getFieldData(R.id.sumEditField)) > 500000)
              {
                  // //System.out..println("In IF > 500000 ::::::::");
            	  validatePWB1();
              }else
              {
                  // //System.out..println("In IF < 500000 ::::::::");
                   validatePWB2();
              }
          }else
          {
              // //System.out..println("In ELSE ::::::::");
               validatePWB2();
          }
       }
	}
	
	private void validatePWB1()
	{
		//Log.i("Removed", "PWB");
		 removeField(R.id.pwbTextLabel);
		 removeField(R.id.pwbSelection);		
	}
	
	private void validatePWB2()
	{
		long sa;
        if(getFieldData(R.id.sumEditField).equals(""))
        {
            sa=0;
        }else
        {
            sa=Long.parseLong(getFieldData(R.id.sumEditField));
        }
        
        if(sa <= 500000)
        {
        	//Log.i("Show", "PWB");
        	setSpinnerSelectedData(R.id.pwbSelection,0);
        	showField(R.id.pwbTextLabel);
			showField(R.id.pwbSelection);        	
        }
	}
	
	private void validatePWB(){
	
	     EditText editField=(EditText)findViewById(R.id.pptEditField);
			
		if(editField.getVisibility() == View.VISIBLE)
		//if(getFieldData(R.id.pptEditField).equals(""))
        {
            if(!getFieldData(R.id.pptEditField).equals("1"))
            {
                  PWBRate=getPWBRate();
                  //System.out.println(">>>>> ppt not equal 1 : " + PWBRate);
            }
            else
            {
                PWBRate = 0.0;
                //System.out.println("in else rate : " + PWBRate);
            }
        }
		else
        {
            PWBRate = 0.0;
            //System.out.println("in else rate : " + PWBRate);
        }
		
		if(PWBRate == 0.0)
		{
			//Log.i("Removed", "PWB");
			removeField(R.id.pwbTextLabel);
			removeField(R.id.pwbSelection);			
		}else
		{
			//Log.i("Show", "PWB");
			if(planNumber==178)
			{
				setSpinnerSelectedData(R.id.pwbSelection,1);
			}
			else
			{
				setSpinnerSelectedData(R.id.pwbSelection,0);
			}
			showField(R.id.pwbTextLabel);
			showField(R.id.pwbSelection);
		}
	}
	
    private double getPWBRate()
    {
        this.PWBRate=0.0;
        int defePeriod = 0;
        int proposerAge=0;
        String filename="";
        if(planNumber==184 || planNumber==185 || planNumber==178)
        {        	
            if(getFieldData(R.id.pptEditField).equals(""))
            {
                defePeriod = 0;
            }else
            {
                defePeriod = Integer.parseInt(getFieldData(R.id.pptEditField));
            }
            
        }else
        {
            if(!getFieldData(R.id.ageEditField).equals(""))
            {
                defePeriod=18-Integer.parseInt(getFieldData(R.id.ageEditField));
            }
        }
       
        if(!getFieldData(R.id.proposerAgeEditField).equals(""))
        {
             proposerAge=Integer.parseInt(getFieldData(R.id.proposerAgeEditField));
        }

        if(planNumber==102)
        {
            if(proposerAge >= 0 && proposerAge <= 25)
            {
                filename="props/PWBRateCode1/pwb0_25.txt";
            } else if(proposerAge >= 26 && proposerAge <= 30)
            {
                filename="props/PWBRateCode1/pwb26_30.txt";
            } if(proposerAge >= 31 && proposerAge <= 35)
            {
                filename="props/PWBRateCode1/pwb31_35.txt";
            } if(proposerAge >= 36 && proposerAge <= 40)
            {
                filename="props/PWBRateCode1/pwb36_40.txt";
            } if(proposerAge >= 41 && proposerAge <= 45)
            {
               filename="props/PWBRateCode1/pwb41_45.txt";
            } if(proposerAge >= 46 && proposerAge <= 50)
            {
                filename="props/PWBRateCode1/pwb46_50.txt";
            }
        }else if(planNumber==159)
        {
            if(proposerAge >= 20 && proposerAge <= 25)
            {
                filename="props/PWBRateCode7/pwb20_25.txt";
            } else if(proposerAge >= 26 && proposerAge <= 30)
            {
                filename="props/PWBRateCode7/pwb26_30.txt";
            } if(proposerAge >= 31 && proposerAge <= 35)
            {
                filename="props/PWBRateCode7/pwb31_35.txt";
            } if(proposerAge >= 36 && proposerAge <= 40)
            {
                filename="props/PWBRateCode7/pwb36_40.txt";
            } if(proposerAge >= 41 && proposerAge <= 45)
            {
               filename="props/PWBRateCode7/pwb41_45.txt";
            } if(proposerAge >= 46 && proposerAge <= 50)
            {
                filename="props/PWBRateCode7/pwb46_50.txt";
            }
        }else if((planNumber==184) || (planNumber==185) || (planNumber==178))
        {
            if(proposerAge >= 18 && proposerAge <= 25)
            {
                if(planNumber==178)
                    filename="props/PWBRateCode9/pwb18_25.txt";
                else
                    filename="props/PWBRateCode8/pwb18_25.txt";
           //     ////System.out.println("File Name :"+filename);
            } else if(proposerAge >= 26 && proposerAge <= 30)
            {
                if(planNumber==178)
                    filename="props/PWBRateCode9/pwb26_30.txt";
                else
                    filename="props/PWBRateCode8/pwb26_30.txt";
            } if(proposerAge >= 31 && proposerAge <= 35)
            {
                if(planNumber==178)
                    filename="props/PWBRateCode9/pwb31_35.txt";
                else
                    filename="props/PWBRateCode8/pwb31_35.txt";
            } if(proposerAge >= 36 && proposerAge <= 40)
            {
                if(planNumber==178)
                    filename="props/PWBRateCode9/pwb36_40.txt";
                else
                     filename="props/PWBRateCode8/pwb36_40.txt";
            } if(proposerAge >= 41 && proposerAge <= 45)
            {
                if(planNumber==178)
                    filename="props/PWBRateCode9/pwb41_45.txt";
                else
                     filename="props/PWBRateCode8/pwb41_45.txt";
            } if(proposerAge >= 46 && proposerAge <= 50)
            {
                if(planNumber==178)
                    filename="props/PWBRateCode9/pwb46_50.txt";
                else
                    filename="props/PWBRateCode8/pwb46_50.txt";
            }if(proposerAge >= 51 && proposerAge <= 55)
            {
                if(planNumber==178)
                    filename="props/PWBRateCode9/pwb51_55.txt";
                else
                    filename="props/PWBRateCode8/pwb51_55.txt";
            }
        }
       //System.out.println("FileNAme ==  DefePeriod "+filename+" == "+defePeriod);
        Reader rd=new Reader(this);
        int[] returnColIndex=new int[]{0};
        rd.getRangeFindRowColData(filename, 0, 1,defePeriod,returnColIndex);
        Vector data=rd.getrequiredData();
        if(data.size()>0){
           
            try
            {
                 String pwbRate=(String)data.elementAt(0);
                //System.out.println("PWB Rate : "+ pwbRate);
                 return Double.parseDouble(pwbRate);
            }catch(Exception e)
            {
               //System.out.println("Exception");
                return 0.0D;
            }
        }else
            return 0.0D;
    }
    
    public double getPWBRate2(String age,String term,String ppt)
    {
        String[] searchData=new String[]{term,ppt};

        int[] searchDataIndex=new int[]{0,1};

        int[] requiredDataIndex=new int[]{2};

        Reader rd=new Reader(this,searchData, searchDataIndex, "props/PWBCI3_RateCode2/pwb3_"+age+".txt", true, requiredDataIndex);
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

	@Override
	public void beforeTextChanged(CharSequence s, int start, int count,
			int after) {
		// TODO Auto-generated method stub
			
	}

	@Override
	public void onTextChanged(CharSequence s, int start, int before,
			int count) {
		// TODO Auto-generated method stub
		/*if(currentView.equals(findViewById(R.id.ageEditField)))
		{
			//Log.i("OnTextChange","Age");
			String age = getFieldData(R.id.ageEditField);
			if(age.equals(""))
			{
				setEditFieldData(R.id.termEditField, "");
			}
		}*/
	}	
	

	private boolean checkTermValidation(String termData,boolean displayError) {
		boolean foundError=false;
		int term=Integer.parseInt(termData);
		if(planNumber==75){
			if(term!=20)
            {
				if(displayError==true){
					showAlertDialog(11, R.id.termEditField, "Please Enter Term 20 !");
				}
                return true;
            }
		}else if(planNumber==93){
			if(term!=25)
            {
				if(displayError==true){
				showAlertDialog(11, R.id.termEditField, "Please Enter Term 25 !");
				}
                return true;
            }
		}else if(planNumber==106){
			if(term!=15)
            {
				if(displayError==true){
				showAlertDialog(11, R.id.termEditField, "Please Enter Term 15 !");
				}
                return true;
            }
			//changed by anandp.....start
		}
		else if(planNumber==107){
			//changed by anandp....end
			if(term!=20)
            {
				if(displayError==true){
				showAlertDialog(11, R.id.termEditField, "Please Enter Term 20 !");
				}
                return true;
            }
		}else if(planNumber==108){
			if(term!=25){
				if(displayError==true){
				showAlertDialog(11, R.id.termEditField, "Please Enter Term 25 !");
				}
                return true;
			}
		}
		/*else if(planNumber==165){
			int age=Integer.parseInt(getFieldData(R.id.ageEditField));
			plan165 plan165specialPlan=new plan165(this);
			if(age>=12 && age<=35){
				if(displayError==true){
				showAlertDialog(11, R.id.termEditField, "Please Enter Term between 10 to 35 !");
				}
				return true;
			}else if(age==60){
				if(displayError==true){
				showAlertDialog(11, R.id.termEditField, "Please Enter Term 10 !");
				}
				return true;
			}else if(term<10 || term>Integer.parseInt(plan165specialPlan.getTerm(age))){
				if(displayError==true){
				showAlertDialog(11, R.id.termEditField, "Please Enter Term between 10 to "+plan165specialPlan.getTerm(age)+" !");
				}
				return true;
			}
		}*/
		else if(planNumber==102){
			int termstep=1;
	        int termstep1=5;
	        int i=0,j=termMax;
	        boolean flag=true;
	        if(term > termMax && term <= termMax1)
	        {
	               
	               while(j<=term)
	               {
	                   
	                   if(j==term)
	                   {
	                       flag=true;

	                   }else
	                   {
	                       flag=false;

	                   }
	                   j=j+termstep1;

	               }
	               if(flag==false)
	               {
	   				   if(displayError==true){
	            	   showAlertDialog(11, R.id.termEditField, "Invalid Term Enter !");
	   				   }
	   				   return true;
	               }
	         }else if(term > termMax1){
				   if(displayError==true){
	        	   showAlertDialog(11, R.id.termEditField, "Invalid Term Enter !");
				   }
	               return true;
	         }else if(term >= termMin && term <= termMax)
	         {
//	           //System.out.println("In If Condition");
	               if(termMin!=termMax)
	               {
	                   while(i<term)
	                   {
	                       i=i+termstep;
	                       if(i==term)
	                       {
	                           flag=true;
//	                      //System.out.println("Valid Term::::");

	                       }else
	                       {
	                           flag=false;
//	                     //System.out.println("InValid Term::::");

	                       }

//	                 //System.out.println("i >>>>>"+i);
	                   }
	               }else
	               {

	               }

	               if(flag==false)
	               {
	   				   if(displayError==true){
	            	   showAlertDialog(11, R.id.termEditField, "Invalid Term Enter !");
	   				   }
	                   return true;
	               }
	           }else
	           {
	               // //System.out..println("In else Condition");
				   if(displayError==true){
	        	   showAlertDialog(11, R.id.termEditField, "Invalid Term Enter !");
				   }
	               return true;
	           }
		}else{
			int i=0;
	        boolean flag=true;
	        int termStep=getTermSteps();
	        if(term >= termMin && term<= termMax)
	        {
	           //    // //System.out..println("In If Condition");
	               if(termMin!=termMax)
	               {
	                   while(i<term)
	                   {
	                       i=i+termStep;
	                       if(i==term)
	                       {
	                           flag=true;
	                     //      // //System.out..println("Valid Term::::");

	                       }else
	                       {
	                           flag=false;
	                    //       // //System.out..println("InValid Term::::");

	                       }

	                //      // //System.out..println("i >>>>>"+i);
	                   }
	               }else
	               {

	               }

	               if(flag==false)
	               {
	   				   if(displayError==true){
	            	   showAlertDialog(11, R.id.termEditField, "Invalid Term Enter !");
	   				   }
	                   return true;
	               }
	           }else
	           {
	           //    // //System.out..println("In else Condition");
				   if(displayError==true){
	        	   showAlertDialog(11, R.id.termEditField, "Invalid Term Enter !");
				   }
	               return true;
	           }
		}
		return foundError;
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
	 
	private String setTermRange(String ageTemp) {
		int age=0;
		String termRange="";
		if(planNumber==89){
			age=getAgeRangefor89();
		}else{
			age=Integer.parseInt(ageTemp);
		}
		termRange=getTermRangeOfPlan(age);
		return termRange;
	}
	
	 private String getTermRangeOfPlan(int age)
	    {

	        int termStep=getTermSteps();

	        if(planNumber==171)
	        {
	            
	            if(age>=13 && age<=65)
	            {
	                 termMin=5;
	                 termMax=10;
	                 return "Term (From " + termMin + " to " + termMax + " in step of 5)";

	            }else if(age>=66 && age<=70)
	            {
	                 termMin=5;
	                 termMax=5;
	                 return "Term (5)";
	            }
	        }
	        if(planNumber==165)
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
	        }
	        else if(planNumber==75
	            || planNumber==107)
	        {
	            return "Term (20)";
	        }
	        else if(planNumber==93 || planNumber==108)
	        {
	            return "Term (25)";
	        }
	        else if(planNumber==106)
	        {
	            return "Term (15)";
	        }
	        else if(planNumber==102)
	        {
	        	plan90_102 plan102=new plan90_102(this);
	        	String[][] termRange1=plan102.getTermRange1();
	        	String[][] termRange=plan102.getTermRange();
	            for(int i=0 ; i < termRange1.length ; i++)
	            {
	                if((age+"").equals(termRange1[i][0]))
	                {
	                    termMin = Integer.parseInt(termRange1[i][1]);
	                    termMax = Integer.parseInt(termRange1[i][2]);
	                    termMax1 = Integer.parseInt(termRange1[i][3]);
	                }
	            }
	            for(int i=0 ; i < termRange.length ; i++)
	            {
	                if((age+"").equals(termRange[i][0]))
	                {
	                    return "Term " + termRange[i][1];
	                }
	            }
	        }else{
	            if(termStep==1)
	            {
	                Reader rd= new Reader(this);
	                if(planNumber==2)
	                {
	                    termMin=getTermRangeof2(age+"");
	                    termMax=termMin;
	                    return "Term ("+termMax+")";
	                }
	                else if(planNumber==103 || planNumber==90 || planNumber==133 || planNumber==14 ||
	                        planNumber==149 || planNumber==88 || planNumber==89 || planNumber==91  ||
	                        planNumber==5)
	                {
	                    int colIndex[]=new int[]{1,2};
	                    rd.getRowColData(filename+age+".txt", 0, colIndex );
	                }
	                else
	                {
	                    rd.getRange(filename+age+".txt" ,0);
	                }
	                Vector data=rd.getrequiredData();
	                termMin  =Integer.parseInt((String)data.elementAt(0));
	                termMax  =Integer.parseInt((String)data.elementAt(1));
	                //System.out.println("Term Min"+termMin);
	                //System.out.println("Term Max"+termMax);
	                if(termMin==termMax)
	                {
	                    return "Term ("+termMax+")";
	                }else
	                {
	                    return "Term (From " + termMin + " to " + termMax+")";
	                }
	            }else
	            {

	                    Reader rd= new Reader(this);
	                    rd.getRange(filename+age+".txt" ,0);
	                   // //System.out.println("File Name : " + filename+age+".txt");
	                    Vector data=rd.getrequiredData();

	                  //  //System.out.println("Data Size : " + data.size());
	                    termMin  =Integer.parseInt((String)data.elementAt(0));
	                    termMax  =Integer.parseInt((String)data.elementAt(1));

	                     if(termMin==termMax)
	                     {
	                         return "Term ("+termMax+")";
	                     }
	                     else
	                     {
	                        return "Term (From " + termMin + " to " + termMax + " in step of " + termStep + ")";
	                     }
	            }
	        }
	        return "";
	    } 
	 
	 private int getTermRangeof2(String age)
	    {
	        String[] searchData=new String[]{age};

	        int[] searchDataIndex=new int[]{0};

	        int[] requiredDataIndex=new int[]{1};       

	        Reader rd=new Reader(this,searchData, searchDataIndex, "props/Whole Life Plans/plan2/plan2.txt", true, requiredDataIndex);
	        rd.searchData();
	        Vector data=rd.getrequiredData();
	        String[] dataTemp=null;//=(String[])data.elementAt(a);
	        try
	        {
	        dataTemp=(String[])data.elementAt(0);         
	        return Integer.parseInt(dataTemp[0]); 
	        }catch(Exception e)
	        {
	            return 0;
	        }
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
	 
	 private int getTermSteps(){
		 if(planNumber==90 || planNumber==102 || planNumber==103 || planNumber==159 || planNumber==168 ||
			planNumber==184 || planNumber==185 || planNumber==14 || planNumber==88 || planNumber==89   ||
			planNumber==91 || planNumber==133 || planNumber==149 || planNumber==75 || planNumber==93   ||
			planNumber==106 || planNumber==107 || planNumber==108 || planNumber==164 || planNumber==186||
			planNumber==190 || planNumber==2 || planNumber==5){
			 return 1;
		 }else if(planNumber==48 || planNumber==178 || planNumber==192 || planNumber==162 || planNumber==167 || planNumber==171){
			 return 5;
		 }else if(planNumber==179){
			 return 4;
		 }else if(planNumber==175){
			 return 3;
		 }else{
			 return 1;
		 }
	 }
	 
	 
	 private void checkPPT() {
			/*
			 * Check For PPT 
			 */
		 if(planNumber==102 || planNumber==159 || planNumber==168 || planNumber==184 || planNumber==185 || planNumber==48 || planNumber==178 || 
		    planNumber==162 || planNumber==164 || planNumber==167 || planNumber==186 || planNumber==190){
			 setPPT(false);
		 }else if(planNumber==106 || planNumber==107 || planNumber==108){
			 setPPT(true);
		 }else if(planNumber==2){
			 String age=getFieldData(R.id.ageEditField);
			 age=age.trim();
			 if(Integer.parseInt(age) >= 41 && Integer.parseInt(age) <= 60){
				 setPPT(true);
			 }
		 }else if(planNumber==175){
		     Vector data=null;
		     String age=getFieldData(R.id.ageEditField);
		     age=age.trim();
		     String term=getFieldData(R.id.termEditField);
		     term=term.trim();
		     String filePath="props/Single Premium Plans/plan175/plan175_"+age+".txt";
		     String[] searchData=new String[]{term};

             int[] searchDataIndex=new int[]{0};

             int[] requiredDataIndex=new int[]{0};

             Reader rd=new Reader(this,searchData, searchDataIndex ,filePath,
                     false, requiredDataIndex);
             rd.searchData();
             Vector dataTemp=rd.getrequiredData();
             if(dataTemp.size()>0){
                 data=new Vector();
                 String[] plan175Array=new String[]{"1"};
                 data.addElement(plan175Array);
                 addPPTtoForm(data);
             }
		 }
			
	}
	 
	 private void addPPTtoForm(Vector pptData) {
		String[] pptArray=bubbleSort(convertVectorintoString(pptData));
		String pptRange="";
		for (int j = 0; j < pptArray.length; j++)
        {
			pptRange=pptRange+pptArray[j]+",";
        }
		if (!pptData.isEmpty())
        {
			String pptRangeInt= pptRange.substring(0,(pptRange.length()-1));			
			//System.out.println("pptRange is "+pptRangeInt);			
			
			pptRange = "PPT( "+pptRangeInt+" )";
			//System.out.println("PPT Range is "+pptRange);
			showField(R.id.pptTextLabel);
			setlabelFieldData(R.id.pptTextLabel, pptRange);			
			showField(R.id.pptEditField);			
			
		//	setEditFieldData(R.id.pptEditField, "");
						
/*	Note : To bring focus specific
 *	at pptEditField  
 */
  			
//			EditText editText= (EditText)findViewById(R.id.pptEditField);
//			editText.requestFocus();
//			editText.setSelected(true);
//			showField(R.id.pptEditField);
//			showField(R.id.pptTextLabel);
        }
        else
        {
            //remove PPTEDitField and PPTTextLabel if its present
        	removeField(R.id.pptEditField);
        	removeField(R.id.pptTextLabel);
        
        }
	}

	public void setPPT(boolean ageWise)
	 {
	   // pptData=null;
		String age=getFieldData(R.id.ageEditField);
		age=age.trim();
		String term=getFieldData(R.id.termEditField);
		term=term.trim();
		String filePath="";
		
		if(planNumber==102 || planNumber==159 || planNumber==168 || planNumber==184 || planNumber==185){
			//Children Plans
			filePath="props/Children Plans/plan"+planNumber+"/plan"+planNumber+"_"+age+".txt";
		}else if(planNumber==48){
			//Endowment Plans
			filePath="props/Endowment Plans/plan"+planNumber+"/plan"+planNumber+"_"+age+".txt";
		}else if(planNumber==178){
			//MoneyBack Plan
			filePath="props/Money Back Plans/plan"+planNumber+"/plan"+planNumber+"_"+age+".txt";
		}else if(planNumber==162 || planNumber==164 || planNumber==167 || planNumber==186 || planNumber==190){
			//Special Plans
			filePath="props/Special Plans/plan"+planNumber+"/plan"+planNumber+"_"+age+".txt";
		}else if(planNumber==106 || planNumber==107 || planNumber==108){
			//MoneyBack Plans
			filePath="props/Money Back Plans/plan"+planNumber+"/plan"+planNumber+".txt";
		}else if(planNumber==2){
			//Whole Life
			filePath="props/Whole Life Plans/plan"+planNumber+"/plan"+planNumber+".txt";
		}
		if(ageWise==true){
			pptData=getPPTAgeWiseData(age, term, filePath);
		}else{
			pptData=getPPTData(age, term, filePath);
		}
		addPPTtoForm(pptData);
	 }
	 
	 public Vector getPPTData(String age,String term,String filePath)
	 {
		 /*
		  * Search in FileName="filePath"+age.txt
		  * Search using "term" only
		  */
		 Vector data;
	     String[] searchData=new String[]{term};
	     int[] searchDataIndex=new int[]{0};
	     int[] requiredDataIndex=new int[]{1};
	     Reader rd=new Reader(this,searchData, searchDataIndex,filePath, false, requiredDataIndex);
	     rd.searchData();
	     data=rd.getrequiredData();
	     return data;
	 }
	 
	 public Vector getPPTAgeWiseData(String age,String term,String filePath){
		 /*
		  * Search in FileName="filePath"
		  * Search using "term" and "age"
		  */
		 Vector data;
		 String[] searchData=new String[]{age,term};
	     int[] searchDataIndex=new int[]{0,1};
	     int[] requiredDataIndex=new int[]{2};
	     Reader rd=new Reader(this,searchData, searchDataIndex,filePath, false, requiredDataIndex);
	     rd.searchData();
	     data=rd.getrequiredData();
		 return data;
	 }
	 
	 public String[] convertVectorintoString(Vector temp)
	    {
	        String[] string = new String[temp.size()];
	       // //System.out.println("Temp ::"+temp.size());
	        for (int i = 0; i < temp.size(); i++)
	        {
	           String[] tmp=(String[]) temp.elementAt(i);
	           string[i]=tmp[0];
	     //       //System.out.println("Str ::"+string[i]);
	        }
	        return string;
	    }
	
	 private String[] bubbleSort(String arr[])
	    {
	        int a[]=new int[arr.length];
	        for(int i=0;i<arr.length;i++)
	        {
	           a[i]=Integer.parseInt(arr[i]);
	        }
	        int n=a.length;
	        int tmp=0;

	        for (int i=0; i<n-1; i++)
	        {
	         for (int j=0; j<n-1-i; j++)
	         {
	            if ( a[j+1]<a[j])
	            {  /* compare the two neighbors */

	              tmp = a[j];         /* swap a[j] and a[j+1]      */

	              a[j] = a[j+1];

	              a[j+1] = tmp;

	            }
	         }
	        }
	       
	        for(int i=0;i<a.length;i++)
	        {
	            pptCeasing=Integer.toString(a[0]);
//	            // //System.out..println("PPT Ceasing :: "+pptCeasing);
	             arr[i]=Integer.toString(a[i]);
	        }

	        return arr;
	    }
	 
	 public double premiumRate(String age,String term,String ppt,String filename)
	    {
		    //System.out.println("In Prem Rate");
	        String[] searchData=null;
	        int[] requiredDataIndex=null;
	        int[] searchDataIndex=null;
	        int premRateIndex=0;
	        boolean withoutTermRange=false;
	        //System.out.println("Age : " + age + "term : "+term+"ppt : " + ppt + "filename :"+filename);
	        if(planNumber==186){
	            searchData=new String[]{term,ppt};
	            searchDataIndex=new int[]{0,1};
	            requiredDataIndex=new int[]{2,3};
	        }
	        else if(planNumber==103 || planNumber==90 || planNumber==133 ||
	                planNumber==14|| planNumber==149|planNumber==88||planNumber==89
	                ||planNumber==91|| planNumber==5)
	        {
	            premRateIndex=Integer.parseInt(term)-termMin+2;//2 is offset of TermRangeRow and PremRate
	            withoutTermRange=true;
	        }
	        else if(planNumber==179|| planNumber==192||planNumber==175){
	            searchData=new String[]{term};
	            searchDataIndex=new int[]{0};
	            requiredDataIndex=new int[]{1};
	        }
	        else
	        {
	          //   //System.out.println("term and ppt are not same");
	            searchData=new String[]{term,ppt};
	            searchDataIndex=new int[]{0,1};
	            requiredDataIndex=new int[]{2};
	        }

	        if(withoutTermRange == false){
	            Reader rd=new Reader(this,searchData, searchDataIndex, filename, true, requiredDataIndex);
	            rd.searchData();
	            Vector data=rd.getrequiredData();
	            String[] dataTemp=null;//=(String[])data.elementAt(a);
	            if(data.size()>0)
	            {
	                 //System.out.println("Data Size :"+data.size());
	                    for(int a=0;a<data.size();a++)
	                    {
	                    dataTemp=(String[])data.elementAt(a);
	                    for(int b=0;b<dataTemp.length;b++)
	                    {
	                        //System.out.println("Premium rate :"+dataTemp[b]);
	                        if(planNumber==186)
	                        {
	                            try{
	                            premiumRate186=Double.parseDouble(dataTemp[1]);//PremRateSub
	                            }catch(Exception e)
	                            {
	                                premiumRate186=0.0;
	                            }
	                        }                      
	                    }
	                   }
	                return Double.parseDouble(dataTemp[0]);
	            }
	            return 0.0D;
	        }else{
	             Reader rd=new Reader(this);
	             int rateIndex[]=new int[]{0};
	             rd.getRowColData(filename, premRateIndex, rateIndex);
	             Vector data=rd.getrequiredData();
	             if(data.size()>0)
	            {
	                 try
	                 {
	                     String dataTemp=(String)data.elementAt(0);
	                     //System.out.println("PremiumRate "+dataTemp);
	                     return Double.parseDouble(dataTemp);
	                 }catch(Exception e)
	                 {
	                     return 0.0D;
	                 }
	            }
	            return 0.0D;
	        }
	    }
	 //changed by anandp.....start
	 public double premiumRateAgeWise(String age,String term,String ppt,String filename)
	    {
	   ////System.out.println("Age : " + age + "term : "+term+"ppt : " + ppt + "filename :"+filename);
	        String[] searchData;
	        int[] searchDataIndex,requiredDataIndex;
	     
	        if(planNumber==75 || planNumber==93)
	        {
	            searchData=new String[]{age,term};
	            searchDataIndex=new int[]{0,1};
	            requiredDataIndex=new int[]{2};

	        }else
	        {
	            searchData=new String[]{age,term,ppt};
	            searchDataIndex=new int[]{0,1,2};
	            requiredDataIndex=new int[]{3};
	        }
	        
	        Reader rd=new Reader(this,searchData, searchDataIndex, filename, true, requiredDataIndex);
	        rd.searchData();
	        Vector data=rd.getrequiredData();
	        String[] dataTemp=null;//=(String[])data.elementAt(a);
	        if(data.size()>0)
	        {
	               try
	               {
	                dataTemp=(String[])data.elementAt(0);
	                ////System.out.println("PremiumRate "+dataTemp[0]);
	                ////Log.i("PremiumRate ", dataTemp[0]);
	                return Double.parseDouble(dataTemp[0]);
	               }catch(Exception e)
	               {
	                   return 0.0D;
	               }
	        }
	         return 0.0D;
	    }
	 //changed by anandp.....end
	 
	    private double getTermRiderRate4(String age, String term, String ppt)
	    {
	        String[] searchData=new String[]{term,ppt};

	        int[] searchDataIndex=new int[]{0,1};

	        int[] requiredDataIndex=new int[]{2};

	        Reader rd=new Reader(this,searchData, searchDataIndex, "props/TermRider4/tr4_"+age+".txt", true, requiredDataIndex);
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
	    private double getTermRiderRate5(String age, String term, String ppt)
	    {
	      String[] searchData=new String[]{term,ppt};
//	        ////System.out.println("Termrider5 Age "+age);
//	        ////System.out.println("Termrider5 Term "+term);
//	        ////System.out.println("Termrider5 PPT "+ppt);

	        int[] searchDataIndex=new int[]{0,1};

	        int[] requiredDataIndex=new int[]{2};

	        Reader rd=new Reader(this,searchData, searchDataIndex, "props/TermRider5/tr5_"+age+".txt", true, requiredDataIndex);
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
	    public double getTermRiderRate6(String age,String term,String ppt)
	    {
	        String[] searchData=new String[]{term,ppt};
//	        ////System.out.println("Termrider6 Age "+age);
//	        ////System.out.println("Termrider6 Term "+term);
//	        ////System.out.println("Termrider6 PPT "+ppt);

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
	    
	    public double getCriticalIllnessRate(String age,String term,String ppt)
	    {
	         String[] searchData=new String[]{term,ppt};
//	        ////System.out.println("CIR Age "+age);
//	        ////System.out.println("CIR Term "+term);
//	        ////System.out.println("CIR PPT "+ppt);

	        int[] searchDataIndex=new int[]{0,1};

	        int[] requiredDataIndex=new int[]{2};

	        Reader rd=new Reader(this,searchData, searchDataIndex, "props/CriticalIllness/ci"+age+".txt", true, requiredDataIndex);
	        rd.searchData();
	        Vector data=rd.getrequiredData();
	        String[] dataTemp=null;//=(String[])data.elementAt(a);
	        if(data.size()>0){
	                try{
	                dataTemp=(String[])data.elementAt(0);
	                return Double.parseDouble(dataTemp[0]);
	                }catch(Exception e)
	                {
	                    return 0.0D;
	                }
	        }
	        
	        return 0.0D;
	    }
	    
	    public double getPWBRate2(String age,String term)
	    {	        
	        if(term.equals("")){
	            return  0.0D;
	        }else{
	        	int[] returnColIndex=new int[]{0};
	        	Reader rd=new Reader(this);
	        	//System.out.println("File Name : " + "props/PWBCI2/pwbci2_"+age+".txt" + "Term " + term);
	            rd.getRangeFindRowColData("props/PWBCI2/pwbci2_"+age+".txt", 0, 1,Integer.parseInt(term),returnColIndex);
	            Vector data=rd.getrequiredData();
	            if(data.size()>0){               
	                try{
	                     String pwbRate=(String)data.elementAt(0);
	                     //System.out.println("props/PWBCI2/pwbci2 "+ pwbRate);
	                     return Double.parseDouble(pwbRate);
	                }catch(Exception e)
	                {
	                    return 0.0;
	                }
	            }else
	                return 0.0D;
	        }
	    }


	    public double getPWBRate1(String age,String term,String ppt)
	    {
	        String[] searchData=new String[]{term,ppt};       

	        int[] searchDataIndex=new int[]{0,1};

	        int[] requiredDataIndex=new int[]{2};

	        Reader rd=new Reader(this,searchData, searchDataIndex, "props/PWBCI3_RateCode1/pwb3_"+age+".txt", true, requiredDataIndex);
	        rd.searchData();
	        Vector data=rd.getrequiredData();
	        String[] dataTemp=null;//=(String[])data.elementAt(a);
	        if(data.size()>0){

	                try{
	                dataTemp=(String[])data.elementAt(0);
	                return Double.parseDouble(dataTemp[0]);
	                }catch(Exception e)
	                {
	                    return 0.0D;
	                }
	        }
	        return 0.0D;
	    }
	    
	    private void validatePWBforSingle()
	    {
             if(getFieldData(R.id.pptEditField).equals("1"))
             {
            	 removeField(R.id.pwbTextLabel);
            	 removeField(R.id.pwbSelection);	      
             }        
	    }
	 
		 public static double getHighSumRebate(long mSA)
		 {
		       Rebate=0.0;
		        
		        if((mSA >= 50001) && (mSA <= 100000))
		        {
		            Rebate = 1D;
		            return (mSA / 1000 * Rebate);
	
		        }else if (mSA >= 100001)
		        {
		            Rebate = 2.0D;
		            if(mSA >=10000000)
		            {                      
		                return ((mSA / 1000.0D)/ 1000.0D * Rebate);
		            }else
		            {
		                return (mSA / 1000 *Rebate);
		            }
		        }
		        return 0.0;
		 }
	 
	  public double getYearly(double mSA,double premiumRate,double yearly_rebate,double rsum)
	  {
	        return (mSA / 1000 * premiumRate - yearly_rebate / 100.0D * mSA / 1000 * premiumRate - rsum);
	  }
	 
	  public  double getHalfYearly(double mSA,double premiumRate,double halfyearly_rebate,double rsum)
	  {
	        return ((mSA / 1000 * premiumRate - halfyearly_rebate / 100.0D * mSA / 1000 * premiumRate) / 2.0D - rsum / 2.0D);
	  }

	  public  double  getQuarterly(double mSA,double premiumRate,double rsum)
	  {
	        return (mSA / 1000 * premiumRate / 4.0D - rsum / 4.0D);
	  }

	  public double  getMonthly(double mSA,double premiumRate,double rsum)
	  {
	        return ((mSA / 1000 * premiumRate + 0.050000000000000000D * mSA / 1000 * premiumRate) / 12.0D - rsum / 12.0D);
	  }

	  public  double  getSSS(double mSA,double premiumRate,double rsum)
	  {       
	        return ((mSA / 1000 * premiumRate / 12.0D - rsum / 12.0D));
	  }

	  public  double  getSingle(double mSA,double premiumRate,double rsum)
	  {
	        return (mSA / 1000 *  premiumRate- rsum);
	  }
	  
	  public String getResult()
	  {
		  	String name=getFieldData(R.id.nameEditField);
	        if(planNumber==189)
	        {
	            if ((name == null) || (name.equals("")))
	            {
	                return "";
	            }else
	            {
	                return "Dear " + name + ",";
	            }
	        }else
	        {
	            if ((name == null) || (name.equals("")))
	            {
	                return "" + "Your Premium";
	            } else {
	                return "Dear " + name + ", Your Premium";
	            }
	        }
	   }
	  
	   public String getFields()
	   {
		  EditText editField=(EditText)findViewById(R.id.pptEditField);			
		  if(editField.getVisibility() == View.VISIBLE)	      
	      {
	          ppt_val = Integer.parseInt(getFieldData(R.id.pptEditField));
	          
	      }else
	      {
	          ppt_val = Integer.parseInt(getFieldData(R.id.termEditField)); 
	         	
	      }
	     if(getFieldSelectedData(R.id.premiumModeSelection).equals("Single"))
	      {
	          ppt_val=1;
	      }     
	      return getFieldData(R.id.sumEditField) + " Term:" + getFieldData(R.id.termEditField) + " PPT:" + ppt_val + "";

	   }
	   
	   public int getBonusRate(int YlyBonuCode)
	   {
	       try
	       {
	           mbonusRates = new bonusRates();
	           
	           EditText editField=(EditText)findViewById(R.id.pptEditField);
	   		
			   if(editField.getVisibility() == View.VISIBLE)	          
	           {
	               ppt_val = Integer.parseInt(getFieldData(R.id.pptEditField));
	               term_val=Integer.parseInt(getFieldData(R.id.termEditField));
	           }else
	           {
	               ppt_val = Integer.parseInt(getFieldData(R.id.termEditField));
	               term_val = ppt_val;
	           }

	           if(planNumber==2 || planNumber ==5)
	           {
	             int age_val=Integer.parseInt(getFieldData(R.id.ageEditField));
	             term_val=80-age_val;
	             ppt_val=term_val;
	           }

	           for(int i=0; i< mbonusRates.bonusRates.length;i++)
	           {
	               if(YlyBonuCode == Integer.parseInt(mbonusRates.bonusRates[i][0]))
	               {
	                    if(planNumber==178)
	                    {
	                        //////System.out.println("In 178 condtn of Bonus.");
	                        if(term_val>= Integer.parseInt(mbonusRates.bonusRates[i][3]) && term_val <=Integer.parseInt(mbonusRates.bonusRates[i][4]))
	                        {
	                            this.bonus_rate=Integer.parseInt(mbonusRates.bonusRates[i][5]);
	                        }
	                    }
	                    else if((term_val>= Integer.parseInt(mbonusRates.bonusRates[i][1]) && term_val <=Integer.parseInt(mbonusRates.bonusRates[i][2])) &&
	                      (ppt_val>=Integer.parseInt(mbonusRates.bonusRates[i][3]) && ppt_val<=Integer.parseInt(mbonusRates.bonusRates[i][4])))
	                    {
	                        //////System.out.println("Generic Condtn of  Bonus.");
	                         this.bonus_rate=Integer.parseInt(mbonusRates.bonusRates[i][5]);
	                    }
	               }
	           }
	           return this.bonus_rate;
	       }catch(Exception e)
	       {
	           return 0;
	       }
	   }

	   
	   public long getBonus(int ylyBonuCode)
	   {
	       try
	       {
	           int cumBonus=0;
	           int YlyBonuCode = ylyBonuCode;
	           int term=0;
	           double bonus_amtnew=0.0;
	           long bonus_amt=0;
	           int bonus_term = 0;
	           term = Integer.parseInt(getFieldData(R.id.termEditField));

	           if(planNumber==162 || planNumber==167 || planNumber==184)
	           {
	               term= term - 5;
	               bonus_term=term;
	               bonus_rate=getBonusRate(YlyBonuCode);
	    //           // // //System.out...println("bonus rate......"+this.bonus_rate);
	               cumBonus=bonus_term * bonus_rate ;
	               bonus_amtnew=cumBonus*((Long.parseLong(getFieldData(R.id.sumEditField))/1000.0D)/1000.0D);
	    //           // // //System.out...println("bonus amt......"+ (double)this.bonus_amtnew);
	               bonus_amt=MathFunctions.concate(bonus_amtnew);
	    //           // // //System.out...println("Final bonus amt if ......"+this.bonus_amt);
	          }
	          else
	          {
	               if(planNumber==5)
	               {
	                   bonus_term=80-Integer.parseInt(getFieldData(R.id.ageEditField));
	               }else
	               {
	               bonus_term=term;
	               }
	               this.bonus_rate=  getBonusRate(YlyBonuCode);
	    //           // // //System.out...println("bonus rate......"+this.bonus_rate);
	               cumBonus=bonus_term * this.bonus_rate ;
	               bonus_amtnew=cumBonus*((Long.parseLong(getFieldData(R.id.sumEditField))/1000.0D)/1000.0D);
	            //   // // //System.out...println("bonus amt......"+ this.bonus_amtnew);
	               bonus_amt=MathFunctions.concate(bonus_amtnew);
	    //           // // //System.out...println("Final bonus amt......"+this.bonus_amt);
	          }
	          return bonus_amt;
	       }catch(Exception e)
	       {
	           return 0;
	       }
	  }
	   
	   public long getTermBonus(int termBonusCode)
	   {
	      try
	      {
	      String choice_term = "";
	      int termval;
	      int termbonurateval=0;
	      long termbonus_final=0;
	      if(planNumber==5)
	      {
	          termval=term_val;
	          choice_term=Integer.toString(termval);

	      }else
	      {
	           choice_term = getFieldData(R.id.termEditField);
	           termval=Integer.parseInt(choice_term);
	      }
	     

	      if(termBonusCode==1&& termval >40){
	           choice_term="40";
	      }else if(termBonusCode==2&& termval >25){
	           choice_term="25";
	      }
	      for (int i = 0; i < mbonusRates.termBonusRates.length; i++)
	      {
	        if(Integer.parseInt(mbonusRates.termBonusRates[i][0])==termBonusCode)
	        {
	           if(mbonusRates.termBonusRates[i][1].equals(choice_term))
	           {
	              int startsumval=Integer.parseInt(mbonusRates.termBonusRates[i][2]);
	              int endsumval=Integer.parseInt(mbonusRates.termBonusRates[i][3]);

	              long textsumval=Long.parseLong(getFieldData(R.id.sumEditField));
	              if(textsumval >= startsumval && textsumval <=endsumval)
	              {
	                  termbonurate=mbonusRates.termBonusRates[i][4];
//	                  // // //System.out...println("Term bonus Rate :: "+termbonurate);
	                  termbonurateval=Integer.parseInt(termbonurate);
	                  double termbonusnew=termbonurateval * ((textsumval/1000.0D)/1000.0D);
	                 // // // //System.out...println("term bonus is......"+termbonusnew);
	                  termbonus_final=MathFunctions.concate(termbonusnew);

	                  choice_term=Integer.toString(termval);
//	                  // // //System.out...println("Term bonus amt......"+termbonus_final);
	                  return termbonus_final;
	              }
	           }
	         }
	      }
	      return 0;
	      }catch(Exception e)
	      {
	          return 0;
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
	   
	   public long[] getCIRSum(int mCIRSA)
	    {
	        if(planNumber==192)
	        {
	            return new long[]{MathFunctions.normalround((mCIRSA/1000.0D)*(CIRate))};
	        }else
	        {
	            return new long[]{MathFunctions.normalround((mCIRSA/1000.0D)*(CIRate - (CIRate * (2/100.0D)))),
	                            MathFunctions.normalround(((mCIRSA/1000.0D)*(CIRate - (CIRate * (1/100.0D)))) / 2.0D),
	                            MathFunctions.normalround(((mCIRSA/1000.0D)*CIRate) / 4.0D),
	                            MathFunctions.normalround(((mCIRSA/1000.0D)*(CIRate + (CIRate * (5/100.0D)))) / 12.0D),
	                            MathFunctions.normalround(((mCIRSA/1000.0D)*CIRate) / 12.0D),
	                            MathFunctions.normalround((mCIRSA/1000.0D)*(CIRate1))
	            };
	        }
	    }
	  
	    public long[] getTermRiderSum(int mTermRiderSA)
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
	    
	    public String getProposerAgeRange(){ 
	    	String proposeAge="Proposer's Age";
	    	if(planNumber==159){
	    		return proposeAge+=" (From 20 to 50)";
			}else if(planNumber==184 || planNumber==185 || planNumber==178){
				return proposeAge+=" (From 18 to 55)";
			}else if(planNumber==102){
				return proposeAge+=" (From 18 to 50)";
			}
	    	return proposeAge;
	    }
	   
	    
	    public void addDataToHashTable()
	    {    
	    	 //Log.i(" PLAN no.",planNumber+"");
	         //Log.i(" Age",getFieldData(R.id.ageEditField)+"");
	         //Log.i(" Term",getFieldData(R.id.termEditField)+"");
	         //Log.i(" PPT",getFieldData(R.id.pptEditField)+"");
	         //Log.i(" Sum Assured",getFieldData(R.id.sumEditField)+"");
	         //Log.i(" Mode",getFieldSelectedData(R.id.premiumModeSelection)+"");
	         //Log.i(" Returns",getFieldSelectedData(R.id.calculateReturnsSelection)+"");
	         //Log.i(" Medical",getFieldSelectedData(R.id.mediRequirmentSelection)+"");
	         //Log.i(" PWBrider",getFieldSelectedData(R.id.pwbSelection)+"");
	         //Log.i(" PWB Rate",PWBRate+"");
	         //Log.i(" CIR SA",getFieldData(R.id.cirSumEditField)+"");
	         //Log.i(" Term Rider SA",getFieldData(R.id.riderSumEditField)+"");
	         //Log.i(" DAB SA",getFieldData(R.id.dabEditField)+"");
	       
	    	 userDetails = new UserDetails();
	    	 
	    //	 userDetails.put(UserDetails.NAME,getFieldData(R.id.Name));
	         userDetails.put(UserDetails.PLAN,planNumber+"");
	         userDetails.put(UserDetails.DATE_OF_BIRTH,getFieldData(R.id.ageEditField));
	         if(planNumber==89)
	         {
	                 userDetails.put(UserDetails.PARTNER_AGE,getFieldData(R.id.partnerAgeEditField));	            
	         }
	        
	         userDetails.put(UserDetails.PROPOSER_AGE,getFieldData(R.id.proposerAgeEditField));
	        	         
	         userDetails.put(UserDetails.TERM,getFieldData(R.id.termEditField));
	         
	     /*    if(editFieldPremAmt != null)
	         {
	             userDetails.put(UserDetails.PREMIUM_AMMOUNT,getFieldData(R.id.pre));
	         }*/
	         if(planNumber==171)
	         {
	             userDetails.put(UserDetails.PPT,"1");
	         }else
	         {
	             if(planNumber!=189)
	             {    
	                 EditText editField=(EditText)findViewById(R.id.pptEditField);
	         		
	          	     if(editField.getVisibility() == View.VISIBLE)	            
	                 {
	                       userDetails.put(UserDetails.PPT,getFieldData(R.id.pptEditField));
	                 }
	                 else
	                 {
	                     userDetails.put(UserDetails.PPT,getFieldData(R.id.termEditField));
	                 }	          	 
	             }
	         }

	         if(planNumber==165)
	         {
	            // userDetails.put(UserDetails.SUM_ASSURED,Long.toString(Long.parseLong(txtPremAmt.getString())*250));
	         }else if(planNumber==189)
	         {
	            // userDetails.put(UserDetails.SUM_ASSURED,txtPremiumBudget.getString());
	         }
	         else
	         {
	           //  if((editFieldSA != null))
	             userDetails.put(UserDetails.SUM_ASSURED,getFieldData(R.id.sumEditField));
	         }
	        /* if(chgPension != null)
	         {
	             userDetails.put(UserDetails.PENSION_OPTION,getPensionOption());
	         }*/
	     
	         userDetails.put(UserDetails.MODE,getFieldSelectedData(R.id.premiumModeSelection));
	       
	         if(planNumber!=189)
	         {	         
	        	 userDetails.put(UserDetails.DABSUM,dabSUM);
	      
	        	 userDetails.put(UserDetails.TERMRIDERSA,TRSA);
	      
	        
	      /*   if(CDBSA.equals("0"))
	         {
	             userDetails.put(UserDetails.CDBSA,"0");
	         }else
	         {
	             userDetails.put(UserDetails.CDBSA,txtCDB.getString());
	         }*/
	   
	         userDetails.put(UserDetails.CIRSA,CISA);
	     
	         userDetails.put(UserDetails.PWBRIDER,getFieldSelectedData(R.id.pwbSelection));  
	      
	         userDetails.put(UserDetails.CALCULATERETURNS,getFieldSelectedData(R.id.calculateReturnsSelection));
	  
	         userDetails.put(UserDetails.MEDICALREQUIREMENT,getFieldSelectedData(R.id.mediRequirmentSelection));
	       
	         //Log.i("PWB Rate ",PWBRate+"");
	         userDetails.put(UserDetails.PWBRIDERRATE,PWBRate+"");

	     /*    if(chgGrowthScenario!= null)
	         {
	             userDetails.put(UserDetails.LOYALITYRATE,chgGrowthScenario.getString(chgGrowthScenario.getSelectedIndex()));
	         }*/

	         if(planNumber==159)
	         {
	        	 //Log.i("In 159",TrRateY+"");
	             userDetails.put(UserDetails.TERMRIDERRATEY,Double.toString(TrRateY));
	             userDetails.put(UserDetails.TERMRIDERRATEH,Double.toString(TrRateH));
	             userDetails.put(UserDetails.TERMRIDERRATEQ,Double.toString(TrRateQ));
	             userDetails.put(UserDetails.TERMRIDERRATEM,Double.toString(TrRateM));
	             userDetails.put(UserDetails.TERMRIDERRATES,Double.toString(TrRateS));
	             userDetails.put(UserDetails.TERMRIDERRATEO,Double.toString(TrRateO));
	         }

	         //Log.i("In 159",TrRateY+"");
	         String s=",14,149,179,2,5,48,89,";
	         int age,term,ppt=0;
	         String termCeasing;
	         int ceasingAge=70;
	         age=Integer.parseInt(getFieldData(R.id.ageEditField));
	         term=Integer.parseInt(getFieldData(R.id.termEditField));
	       
	         EditText editField=(EditText)findViewById(R.id.pptEditField);
	 		
	  	     if(editField.getVisibility() == View.VISIBLE)
	         {
	         ppt=Integer.parseInt(getFieldData(R.id.pptEditField));
	         }
	         if(s.indexOf(","+planNumber+",")>=0)
	         {
	            if((ppt+age)> ceasingAge)
	            {
	                termCeasing=Integer.toString(ceasingAge-age);
	                userDetails.put(UserDetails.TERMCEASING,termCeasing);
	                userDetails.put(UserDetails.PPTCEASING,termCeasing);
	            }else
	            {
	                termCeasing=Integer.toString(0);
	                pptCeasing=Integer.toString(0);
	                userDetails.put(UserDetails.TERMCEASING,termCeasing);
	                userDetails.put(UserDetails.PPTCEASING,pptCeasing);
	            }

	            
	         }else if(planNumber==162)
	         {    
	            if((age+term)> ceasingAge)
	            {               
	                termCeasing=Integer.toString((age+term)-ceasingAge);
	                userDetails.put(UserDetails.TERMCEASING,termCeasing);
	                userDetails.put(UserDetails.PPTCEASING,pptCeasing);
	              
	            }else
	            {
	                termCeasing=Integer.toString(0);
	                pptCeasing=Integer.toString(0);
	                userDetails.put(UserDetails.TERMCEASING,termCeasing);
	                userDetails.put(UserDetails.PPTCEASING,pptCeasing);
	            }         
	         }
	      //   //Log.i("In 159",getResultString());
	         userDetails.put(UserDetails.RESULTSTRING,getResultString());
	      //  userDetails.put(UserDetails.RESULTSTRING,"");
	         //Log.i("end Result ",getResultString());
	         
	    }  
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

	        if(!CISA.equals("0"))
	        {
	            res = res + "CIR SA:" + CISA + ";";
	        }	      
	        //System.out.println("CIR Result " + res);
	        Spinner s=(Spinner)findViewById(R.id.pwbSelection);
	        if(s.getVisibility() == View.VISIBLE)
	        {
		        if(getFieldSelectedData(R.id.pwbSelection).equals("Yes"))
		        {
		            res = res + "PWB Selected";
		        }	     
	        }
	        //System.out.println("PWb Result " + res);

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
	        if(planNumber==149)
	        {                
	           long sa= Long.parseLong(getFieldData(R.id.sumEditField));
	           long diff = 500000 - Long.parseLong(dabSUM);

	           //////System.out.println("Prev SA :: "+dabSUM);
	           //////System.out.println("Diff :: "+diff);
	           if(diff > 0)
	           {               
	             return "DAB:" + Math.min(diff,sa) + ";";
	           }else
	           {
	               return "";
	           }
	        }else
	        {
	             if(!dabSUM.equals("0"))
	             {
	                return "DAB:" + dabSUM + ";";      
	             }else
	             {
	                 return "";
	             }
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
	    
	    public String displayMediReqments(String rs)
	    {
	    	  MedicalReqment mMedicalReqment;
	          String mMediReq=(String)userDetails.get(UserDetails.MEDICALREQUIREMENT);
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
	    
	    public Vector getSB(int table,String type,String[] SBYear,String[] SBRate)
	    {       
	       String[] retAges=new String[SBYear.length];
	       String[] retAmount=new String[SBYear.length];
	       Vector v= new Vector();
	      if(table==1)
	      {
	          if(type.equals("A"))
	          {
	               int age_val=Integer.parseInt(getFieldData(R.id.ageEditField));
	               for(int i=0;i<SBYear.length;i++)
	               {
	                   retAges[i]=Integer.toString(Integer.parseInt(SBYear[i])+age_val);
	                   retAmount[i]=Long.toString((Integer.parseInt(SBRate[i]))*((Long.parseLong(getFieldData(R.id.sumEditField)))/100));
	                   v.addElement(retAmount[i]);
	                   v.addElement(retAges[i]);                                 
	               }
	          }else if(type.equals("B"))
	          {
	              for(int i=0;i<SBYear.length;i++)
	              {
	                retAges[i]=SBYear[i];
	                retAmount[i]=Long.toString((Integer.parseInt(SBRate[i]))*(Long.parseLong(getFieldData(R.id.sumEditField)))/100);
	                v.addElement(retAmount[i]);
	                v.addElement(retAges[i]);
	              }
	          }else if(type.equals("C"))
	          {
	            int age_val=Integer.parseInt(getFieldData(R.id.ageEditField))+Integer.parseInt(getFieldData(R.id.termEditField));
	            for(int i=0;i<SBYear.length;i++)
	            {
	               retAges[i]= Integer.toString(age_val-Integer.parseInt(SBYear[i]));
	               retAmount[i]=Long.toString((Integer.parseInt(SBRate[i]))*((Long.parseLong(getFieldData(R.id.sumEditField)))/100));
	               // // //System.out...println("RetAmt :: "+ retAmount[i] );
	               v.addElement(retAmount[i]);
	               v.addElement(retAges[i]);
	            }
	          }else if(type.equals("E"))
	          {
	              int age_val=Integer.parseInt(getFieldData(R.id.ageEditField))+Integer.parseInt(getFieldData(R.id.termEditField));
	              for(int i=0;i<1;i++)
	              {
	                retAges[i]= Integer.toString(age_val);
	                retAmount[i]=Long.toString((int)(5.5*(Long.parseLong(getFieldData(R.id.sumEditField)))/100));
	                v.addElement(retAmount[i]);
	                v.addElement(retAges[i]);
	              }
	          }
	      }else if(table==2)
	      {
	           if(type.equals("A"))
	           {
	               for(int i=2;i<SBYear.length;i++)
	               {
	                //   // // //System.out...println("IN SBrate>>>>> "+SBRate[i]);
	                   retAges[i]=Integer.toString(Integer.parseInt(SBYear[i])+Integer.parseInt(getFieldData(R.id.ageEditField)));
//	                   // // //System.out...println("Ret Age"+retAges[i]);
	                   retAmount[i]=Double.toString((Integer.parseInt(SBRate[i]))*((Long.parseLong(getFieldData(R.id.sumEditField)))/100));
//	                   // //System.out..println("Ret Amount"+retAmount[i]);
	                   v.addElement(retAmount[i]);
	                   v.addElement(retAges[i]);
	               }
	           }
	      }
	      return v;
	      }
	    
	    public boolean contains(Vector temp)
	    {
	        String[] string = new String[temp.size()];
	      
	        for (int i = 0; i < temp.size(); i++)
	        { 
	         //   ////System.out.println("Temp ::"+temp.size());
	           String[] tmp=(String[]) temp.elementAt(i);
	           string[i]=tmp[0];
	           if(string[i].equals(getFieldData(R.id.pptEditField)))
	           {
	          //     ////System.out.println("Str ::"+string[i]);
	               return true;	            
	           }
	        }
	        return false;
	    }
	    
	    private void planModes(){
			ArrayList PremiumModes=new ArrayList();	
			
			Spinner spinner = (Spinner) findViewById(R.id.premiumModeSelection);
					
			if (planNumber==192){
				PremiumModes.add("Yearly");
				ArrayAdapter<String> spinnerArrayAdapter = new ArrayAdapter<String>(this,   android.R.layout.simple_spinner_item,PremiumModes);
		        spinnerArrayAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item); 
		        spinner.setAdapter(spinnerArrayAdapter);
							
			}
			if((planNumber==90) || (planNumber==103) || (planNumber==2)
		            || (planNumber==5) || (planNumber==14) || (planNumber==88)
		            || (planNumber==89) || (planNumber==91) || (planNumber==133)
		            || (planNumber==149) || (planNumber==75) || (planNumber==93)
		            || (planNumber==106) || (planNumber==107) || (planNumber==108)
		            || (planNumber==179))
		        {
		             PremiumModes.add("All");
		             PremiumModes.add("Yearly");
		             PremiumModes.add("Half-Yearly");
		             PremiumModes.add("Quarterly");
		             PremiumModes.add("Monthly");
		             PremiumModes.add("SSS");
		             ArrayAdapter<String> spinnerArrayAdapter = new ArrayAdapter<String>(this,   android.R.layout.simple_spinner_item,PremiumModes);
		 	        spinnerArrayAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item); 
		 	        spinner.setAdapter(spinnerArrayAdapter);
		        }
			if(planNumber==102)
	        {
	            PremiumModes.add("All");
	            PremiumModes.add("Yearly");
	            PremiumModes.add("Half-Yearly");
	            PremiumModes.add("Quarterly");
	            PremiumModes.add("Monthly");
	            PremiumModes.add("Single");
	            ArrayAdapter<String> spinnerArrayAdapter = new ArrayAdapter<String>(this,   android.R.layout.simple_spinner_item,PremiumModes);
	 	        spinnerArrayAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item); 
	 	        spinner.setAdapter(spinnerArrayAdapter);
	        }
			if((planNumber==168) || (planNumber==159) || (planNumber==48)
		            || (planNumber==178) || (planNumber==162))
		        {
		            PremiumModes.add("All");
		            PremiumModes.add("Yearly");
		            PremiumModes.add("Half-Yearly");
		            PremiumModes.add("Quarterly");
		            PremiumModes.add("Monthly");
		            PremiumModes.add("Single");
		            PremiumModes.add("SSS");
		            ArrayAdapter<String> spinnerArrayAdapter = new ArrayAdapter<String>(this,   android.R.layout.simple_spinner_item,PremiumModes);
		 	        spinnerArrayAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item); 
		 	        spinner.setAdapter(spinnerArrayAdapter);
		        }
			 if((planNumber==184) || (planNumber==185))
		        {
		            PremiumModes.add("All");
		            PremiumModes.add("Yearly");
		            PremiumModes.add("Half-Yearly");
		            PremiumModes.add("Quarterly");
		            PremiumModes.add("SSS");
		            ArrayAdapter<String> spinnerArrayAdapter = new ArrayAdapter<String>(this,   android.R.layout.simple_spinner_item,PremiumModes);
		 	        spinnerArrayAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item); 
		 	        spinner.setAdapter(spinnerArrayAdapter);
		        }
			 if((planNumber==164) || (planNumber==190))
		        {
		            PremiumModes.add("All");
		            PremiumModes.add("Yearly");
		            PremiumModes.add("Half-Yearly");
		            PremiumModes.add("Single");
		            ArrayAdapter<String> spinnerArrayAdapter = new ArrayAdapter<String>(this,   android.R.layout.simple_spinner_item,PremiumModes);
		 	        spinnerArrayAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item); 
		 	        spinner.setAdapter(spinnerArrayAdapter);
		        }
			 if((planNumber==167) || (planNumber==165) || (planNumber==189))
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
			 if(planNumber==186)
		        {
		            PremiumModes.add("All");
		            PremiumModes.add("Yearly");
		            PremiumModes.add("Half-Yearly");
		            ArrayAdapter<String> spinnerArrayAdapter = new ArrayAdapter<String>(this,   android.R.layout.simple_spinner_item,PremiumModes);
		 	        spinnerArrayAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item); 
		 	        spinner.setAdapter(spinnerArrayAdapter);
		        }
			 if((planNumber==171) || (planNumber==175))
		        {
		             PremiumModes.add("Single");
		             ArrayAdapter<String> spinnerArrayAdapter = new ArrayAdapter<String>(this,   android.R.layout.simple_spinner_item,PremiumModes);
		  	        spinnerArrayAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item); 
		  	        spinner.setAdapter(spinnerArrayAdapter);
		        }
		}
	    
	  //changed by anandp.start.....29/11/11
	    private void checkPWBAccorSA()
	    {
	    	Spinner selectionField=(Spinner)findViewById(R.id.pwbSelection);
			String fieldData1 = getFieldData(R.id.sumEditField);
			/*if (!((planNumber==102) || (planNumber==159) || (planNumber==178)
			|| (planNumber==184) || (planNumber==185) || (planNumber==165) || (planNumber==91))){*/
			String s=",102,159,178,184,185,165,";
            String t=","+planNumber+",";
            if(s.indexOf(t)<0)
            {
				if (!fieldData1.equals("") && PWBRate!=0.0)
				{
					if((Long.parseLong(fieldData1))>500000)
					{
						//System.out.println("In check pwb acc sa > 500000");
						if(selectionField.getVisibility()==View.VISIBLE)
						{
							removeField(R.id.pwbSelection);
							removeField(R.id.pwbTextLabel);
						}
					}
					else
					{
						//System.out.println("In check pwb acc sa < 500000");
						if(selectionField.getVisibility()!=View.VISIBLE)
						{
							setSpinnerSelectedData(R.id.pwbSelection,0);
							showField(R.id.pwbSelection);
							showField(R.id.pwbTextLabel);
						}				
					}
				}
			 }
		}
	  //changed by anandp.end.....29/11/11

	    
	    private boolean DABValidation(){
			String dabsa = getFieldData(R.id.dabEditField);
			String sa = getFieldData(R.id.sumEditField);
			if(planNumber!=149)
			{
			if(!dabsa.equals("") && !sa.equals(""))
	        {
				long value1=Long.parseLong(dabsa);

				if(planNumber==89)
				{
					if(Long.parseLong(dabsa)>((Long.parseLong(sa))*2) )
					{
	            // showAlert("DAB Sum cannot be more than Rs."+ (Long.parseLong(txtSA.getString()))*2);
						showAlertDialog(28, R.id.dabEditField, "DAB Sum cannot be more than Sum Assured");
						return true;
					}
					else if (Long.parseLong(dabsa)> 10000000 )
					{
						showAlertDialog(29, R.id.dabEditField, "DAB Sum cannot be more than Rs.10000000");
						return true;
					}
				}
				else 
				{
//	           if (Long.parseLong(fieldData1)>Long.parseLong(sa))
					if (Long.parseLong(dabsa)>Long.parseLong(sa))
					{	//System.out.println("DAB Sum cannot be more than Sum Assured");
						showAlertDialog(16, R.id.dabEditField, "DAB Sum cannot be more than Sum Assured");
//						showAlert("DAB Sum cannot be more than Sum Assured");
						return true;
					}
					if (Long.parseLong(dabsa)>5000000)
					{	//System.out.println("Maximum DAB Sum is Rs.5000000");
						showAlertDialog(17, R.id.dabEditField, "Maximum DAB Sum is Rs.5000000");
//						showAlert("Maximum DAB Sum is Rs.5000000");
						return true;
					}
				}

	       
				if(value1>0 && value1 <50000)
				{	//System.out.println("Minimum DAB Sum is Rs.50000");
					showAlertDialog(18, R.id.dabEditField, "Minimum DAB Sum is Rs.50000");
//					showAlert("Minimum DAB Sum is Rs."+50000);
					return true;
				}
	        }
			}
			return false;
		}
	    
	    private boolean CIRValidation()
	    {
			String fieldData = getFieldData(R.id.cirSumEditField);
			String fieldData1 = getFieldData(R.id.sumEditField);
			
			final Spinner spinner=(Spinner)findViewById(R.id.pwbSelection);
			if(fieldData.equals("")){
				spinner.setSelection(0);
			}
	         
			if(!(fieldData.equals("")) && !(fieldData1.equals("")))
	           {
	           long value1=Long.parseLong(fieldData);
	              if (Long.parseLong(fieldData)>Long.parseLong(fieldData1))
	              {
	            	  showAlertDialog(24, R.id.cirSumEditField, "CIR Sum cannot be more than Sum Assured");
//	                showAlert("CIR Sum cannot be more than Sum Assured");
	                  return true;
	              }
	              
	               if(Long.parseLong(fieldData)>500000)
	               {
	            	  showAlertDialog(25, R.id.cirSumEditField, "Maximum CIR Sum is Rs.500000"); 
//	                showAlert("Maximum CIR Sum is Rs.500000");
	                  return true;
	               }      

	           if(value1>0 && value1 <50000)
	           {
	        	   showAlertDialog(26, R.id.cirSumEditField, "Minimum CIR Sum is Rs.50000"); 
//	             showAlert("Minimum CIR Sum is Rs."+50000);
	               return true;
	           }
	         }
	           return false;
	    }
	    
	    
	    private boolean CDBValidation()  {
			String fieldData = getFieldData(R.id.riderSumEditField);
			String fieldData1 = getFieldData(R.id.sumEditField);
	        if(!(fieldData.equals("")) && !(fieldData1.equals("")))
	        {
	           long value1=Long.parseLong(fieldData);
	        
	           if (value1>Long.parseLong(fieldData1))
	           {
	        	   showAlertDialog(19, R.id.riderSumEditField, "CDB Rider Sum cannot be more than Sum Assured");               
	               return true;
	           }
	           
               if(value1>500000)
               {
            	   showAlertDialog(20, R.id.riderSumEditField, "Maximum CDB Rider Sum is Rs.500000");
            	   return true;
               }
	      
	           if(value1>0 && value1 <50000)
	           {
	            	showAlertDialog(23, R.id.riderSumEditField, "Minimum CDB Rider Sum is Rs.50000");            	
	                return true;
	           }
	       
	      }
	        return false;
		}
	    
	    private boolean TRValidation()  {
			
	    	if(planNumber==192)
	    	{
	    		return CDBValidation();
	    	}else
	    	{
		    	String fieldData = getFieldData(R.id.riderSumEditField);
				String fieldData1 = getFieldData(R.id.sumEditField);
		        if(!(fieldData.equals("")) && !(fieldData1.equals("")))
		        {
		        long value1=Long.parseLong(fieldData);
	
		         if(!(planNumber==162))
		         {
		           if (Long.parseLong(fieldData)>Long.parseLong(fieldData1))
		           {
		        	   showAlertDialog(19, R.id.riderSumEditField, "Term Rider Sum cannot be more than Sum Assured");               
		               return true;
		           }
		         }
	
		           if(planNumber==159)
		           {
		               if(Long.parseLong(fieldData)>100000)
		                {
		            	   showAlertDialog(20, R.id.riderSumEditField, "Maximum Term Rider Sum is Rs.100000");
		            	   return true;
		                }
	
		           }
		           else // Other plans
		           {
		                if(Long.parseLong(fieldData)>2500000)
		                {
		                	showAlertDialog(21, R.id.riderSumEditField, "Maximum Term Rider Sum is Rs.2500000");
		                    return true;
		                }
		           }
		      
		            if(value1>0 && value1 <100000 && planNumber!=159)
		            {
		            	showAlertDialog(23, R.id.riderSumEditField, "Minimum Term Rider Sum is Rs.100000");            	
		                return true;
		            }
		       
		      }
	    	}
	        return false;
		}
	    
	    private boolean CirPwbValidation(){
			
	    	
	    	final String fieldDataCir=getFieldData(R.id.cirSumEditField);
			final Spinner spinner=(Spinner)findViewById(R.id.pwbSelection);
			//System.out.println("CIR SA :: " + fieldDataCir);
			
			spinner.setOnItemSelectedListener(
	                new OnItemSelectedListener() {                

						@Override
						public void onItemSelected(AdapterView<?> arg0, View arg1,
								int arg2, long arg3) {
							// TODO Auto-generated method stub
							/*if(fieldDataPwb=="Yes"){
								
							}*/
//							String fieldDataPwb=getFieldSelectedData(R.id.pwbSelection);
							String fieldDataPwb=spinner.getSelectedItem().toString();
							
								{
//								showAlertDialog(28, R.id.pwbSelection,"Premium Waiver is available only with Critical Illness Rider !");
//								Toast.makeText(validatePlans.this, "AItem Selected "+fieldDataPwb , Toast.LENGTH_LONG).show();
								if((fieldDataPwb.equals("Yes") && fieldDataCir.equals("")))
								{
									//System.out.println("Printing inside Yes bracket"+fieldDataPwb);
									//Toast.makeText(validatePlans.this, "Yes Yes "+fieldDataPwb , Toast.LENGTH_LONG).show();
//									finalView view =LayoutInflater.from(DamageDoDamageActivity.this).inflate(R.layout.dialog_computedamage,null);
					                AlertDialog.Builder builder =new AlertDialog.Builder(validatePlans.this);
					               
					                builder.setMessage("Premium Waiver is available only with Critical Illness Rider !");
					                builder.setNegativeButton("OK", new DialogInterface.OnClickListener() {
										
										@Override
										public void onClick(DialogInterface dialog, int which) {
											// TODO Auto-generated method stub
											spinner.setFocusable(true);
											
										}
									});
					               builder.show();
					               spinner.setSelection(0);
					                                   	
					                    
								}
								/*else
								{
									//System.out.println("Printing inside No bracket"+fieldDataPwb);
									Toast.makeText(validatePlans.this, "No NO  "+fieldDataPwb , Toast.LENGTH_LONG).show();
								}*/
							}
						}

						@Override
						public void onNothingSelected(AdapterView<?> arg0) {
							// TODO Auto-generated method stub
							
						}
					
	                });
			return false;
			
		}

		@Override
		public void onItemSelected(AdapterView<?> arg0, View arg1, int arg2,
				long arg3) {
			// TODO Auto-generated method stub
			//System.out.println("On Item selected");
			//if(arg1 == findViewById(R.id.premiumModeSelection))
			//{
				//System.out.println("Inside on item selected");
				Spinner mode = (Spinner)findViewById(R.id.premiumModeSelection);
				String selectedMode = mode.getSelectedItem()+"";
				
				if(selectedMode.equals("Single"))
				{
					removeField(R.id.pwbTextLabel);
					removeField(R.id.pwbSelection);
				}else					
				{
					setSpinnerSelectedData(R.id.pwbSelection,0);
					showField(R.id.pwbTextLabel);
					showField(R.id.pwbSelection);
				}
			//}
			
		}

		@Override
		public void onNothingSelected(AdapterView<?> arg0) {
			// TODO Auto-generated method stub
			
		}
		
		private int getAgeRangefor89()
	    {
	        int mAge=0;
	        int mPartnerAge=0;
	        mAge=Integer.parseInt(getFieldData(R.id.ageEditField));
	        if(!(getFieldData(R.id.partnerAgeEditField).equals("")))
	        {
	        	mPartnerAge=Integer.parseInt(getFieldData(R.id.partnerAgeEditField));
	        }

	        int mAgeDiff,agefactor = 0;

	         mAgeDiff = mAge - mPartnerAge;
	         if(mAgeDiff<0)
	         {
	            mAgeDiff=mPartnerAge-mAge;
	         }

	         for (int i = 0; i < age_diff.length; i++)
	         {
	            if (mAgeDiff == Integer.parseInt(age_diff[i][0]))
	            {
	                agefactor = Integer.parseInt(age_diff[i][1]);
	            }
	         }

	         return (Math.min(mAge,mPartnerAge) + agefactor);
	    }
		
		//validateNamePWBRider() created in order to remove Spinner PWBRider
		private void validateNamePWBRider()
		{
			Spinner selectionField=(Spinner)findViewById(R.id.pwbSelection);
			 if(selectionField.getVisibility()==View.VISIBLE)
			 {
			//	 //System.out.println("In validateAge()...........START");
				 removeField(R.id.pwbTextLabel);
				 removeField(R.id.pwbSelection);
				// //System.out.println("In validateAge()...........END");
			 }
		}
		
		/*private void ageValidation()
		{
			String fieldData = getFieldData(R.id.ageEditField);
			if(fieldData.equals("")){
				showAlertDialog(1,R.id.ageEditField,"Age Field Cannot be empty");
				if(checkFurther==false){
					return true;
				}
				//showDialog(1);
				//return true;
			}else if(Integer.parseInt(fieldData)<ageMin){
				showAlertDialog(2,R.id.ageEditField,"Age cannot be less than "+ageMin);
				if(checkFurther==false){
					return true;
				}
			}else if(Integer.parseInt(fieldData)>ageMax){
				showAlertDialog(3,R.id.ageEditField,"Age cannot be greater than "+ageMax);
				if(checkFurther==false){
					return true;
				}
			}
		}*/

		private void spinnerPWB()
		{
			ArrayList<String> options=new ArrayList<String>();	
			final Spinner spinner = (Spinner) findViewById(R.id.pwbSelection);
			
			if((planNumber==102) || (planNumber==159) || (planNumber==184) || (planNumber==185))
			{
				options.add("Yes");
				options.add("No");
				ArrayAdapter<String> spinnerArrayAdapter = new ArrayAdapter<String>(this,   android.R.layout.simple_spinner_item,options);
				spinnerArrayAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item); 
				spinner.setAdapter(spinnerArrayAdapter);
			}
			else
			{
				options.add("No");
				options.add("Yes");
				ArrayAdapter<String> spinnerArrayAdapter = new ArrayAdapter<String>(this,   android.R.layout.simple_spinner_item,options);
				spinnerArrayAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item); 
				spinner.setAdapter(spinnerArrayAdapter);
				spinner.setOnItemSelectedListener(new OnItemSelectedListener() {

					public void onItemSelected(AdapterView<?> arg0, View arg1,
							int arg2, long arg3) {
						// TODO Auto-generated method stub
						String fieldDataPwb=spinner.getSelectedItem().toString();
						final String fieldDataCir=getFieldData(R.id.cirSumEditField);						
						{
							if((fieldDataPwb.equals("Yes") && fieldDataCir.equals("")));
						}
						{							
			                AlertDialog.Builder builder =new AlertDialog.Builder(validatePlans.this);
			              
			                builder.setMessage("Premium Waiver is available only with Critical Illness Rider !");
			                builder.setNegativeButton("OK", new DialogInterface.OnClickListener() 
			                {
								
								public void onClick(DialogInterface dialog, int which) {
									// TODO Auto-generated method stub
									spinner.setFocusable(true);
									
								}
							});
			               builder.show();
			               spinner.setSelection(0);		               			                    
						}						
					}

					public void onNothingSelected(AdapterView<?> arg0) {
						// TODO Auto-generated method stub
						
					}
				});
				
			}
		}
		//changed by anandp....end
		
		
   //changed by anandp....start 29/11/11
		private void validatePWB192()
	    {
	        PWBRate=getPWBRate2(getFieldData(R.id.ageEditField),getFieldData(R.id.termEditField));
	        
	        if(PWBRate == 0.0)
	        {
	        	removeField(R.id.pwbTextLabel);
				removeField(R.id.pwbSelection);
	        }
	        else
	        {
	        	if(getFieldData(R.id.sumEditField).equals(""))
	        	{
	        		showField(R.id.pwbTextLabel);
	        		showField(R.id.pwbSelection);
	        	}
	        	else
	        	{
	        		if(Long.parseLong(getFieldData(R.id.sumEditField)) <= 500000)
	        		{
	        			showField(R.id.pwbTextLabel);
		        		showField(R.id.pwbSelection);
	        		}
	        	}
	        }
	    }
		
		private void validateCDB()
	    {
	        if(Integer.parseInt(getFieldData(R.id.ageEditField)) > 35)
	        {
	        	removeField(R.id.riderSumTextLabel);
	        	removeField(R.id.riderSumEditField);
	        }
	        else if(Integer.parseInt(getFieldData(R.id.ageEditField)) >= 18 && Integer.parseInt(getFieldData(R.id.ageEditField)) <=35)
	        {
	        	showField(R.id.riderSumTextLabel);
	        	showField(R.id.riderSumEditField);
	        }
	    }
		
		private void validateCIR192()
	    {
	        CIRate=getCriticalIllnessRate(getFieldData(R.id.ageEditField),getFieldData(R.id.termEditField),getFieldData(R.id.termEditField));
	        
	        if(CIRate == 0.0)
	        {
	        	removeField(R.id.cirSumTextLabel);
	        	removeField(R.id.cirSumEditField);
	        }else
	        {
	        	showField(R.id.cirSumTextLabel);
	        	showField(R.id.cirSumEditField);
	        }
	    }
		
   //changed by anandp....end 29/11/11

	   public double premiumRate186_1()
	   {
	       return premiumRate186;
	   }
	   
	   private void calculatePremium()
	   {
				if(!checkNameEmptyFields() && !checkAgeEmptyFields() && !checkProposerAgeEmptyFields() 
				   && !checkPartnerAgeEmptyFields() && !checkTermEmptyFields() && !checkPPTEmptyFields()
				   && !checkSAEmptyFields() && !DABValidation() && !TRValidation() && !CIRValidation())
				{
					
					if(getFieldData(R.id.dabEditField).equals(""))
					{
						this.dabSUM = "0";
						//System.out.println("In If >>>>>>>");
					}
					else
					{
					   this.dabSUM = getFieldData(R.id.dabEditField);
					   //System.out.println("In Else >>>>>>>");
					}

					if(getFieldData(R.id.riderSumEditField).equals(""))
					{
						this.TRSA = "0";
					}
					else
					{
					   this.TRSA = getFieldData(R.id.riderSumEditField);
					}

					if(getFieldData(R.id.cirSumEditField).equals(""))
					{
						this.CISA = "0";
					}
					else
					{
					   this.CISA = getFieldData(R.id.cirSumEditField);
					}       
					
					addDataToHashTable();
					if(planNumber==90 || planNumber==102){
					/*	backView.setVisibility(View.INVISIBLE);
						plan90_102 plan90=new plan90_102(this);
						result=displayMediReqments(plan90.prem90_102(userDetails));
						displayResult(result);*/
									
						plan90_102 plan90=new plan90_102(this);
						result=displayMediReqments(plan90.prem90_102(userDetails));

						showResultPage();    			
				
					}else if(planNumber==103){
						/*backView.setVisibility(View.INVISIBLE);
						plan103 plan103=new plan103(this);    		
						result=displayMediReqments(plan103.prem103(userDetails));
						displayResult(result);*/
						plan103 plan103=new plan103(this);    		
						result=displayMediReqments(plan103.prem103(userDetails));
						showResultPage();
					}else if (planNumber==102){
					/*	backView.setVisibility(View.INVISIBLE);
						plan90_102 plan102=new plan90_102(this);
						result=displayMediReqments(plan102.prem90_102(userDetails));
						displayResult(result);*/
					}else if (planNumber==159){
//			    			backView.setVisibility(View.INVISIBLE);
//			    			plan159_168 plan159=new plan159_168(this);    		
//			    			result=displayMediReqments(plan159.prem159_168(userDetails));
//			    			displayResult(result);
						
						plan159_168 plan159=new plan159_168(this);    		
						result=displayMediReqments(plan159.prem159_168(userDetails));
						showResultPage();
					}else if(planNumber==168){
//			    			backView.setVisibility(View.INVISIBLE);
//			    			plan159_168 plan168=new plan159_168(this);    	
//			    			result=displayMediReqments(plan168.prem159_168(userDetails));
//			    			displayResult(result);
						
						plan159_168 plan168=new plan159_168(this);    		
						result=displayMediReqments(plan168.prem159_168(userDetails));
						showResultPage();
					}else if(planNumber==184){
//			    			backView.setVisibility(View.INVISIBLE);
//			    			plan184_185 plan184=new plan184_185(this);    		
//			    			result=displayMediReqments(plan184.prem184(userDetails));
//			    			displayResult(result);
						
						plan184_185 plan184=new plan184_185(this);    		
						result=displayMediReqments(plan184.prem184(userDetails));
						showResultPage();
					}else if(planNumber==185){
//			    			backView.setVisibility(View.INVISIBLE);
//			    			plan184_185 plan185=new plan184_185(this);    		
//			    			result=displayMediReqments(plan185.prem184(userDetails));
//			    			displayResult(result);
						
						plan184_185 plan185=new plan184_185(this);    		
						result=displayMediReqments(plan185.prem184(userDetails));
						showResultPage();
					}else if(planNumber==14){
//			    			backView.setVisibility(View.INVISIBLE);
//			    			plan14_48 plan14=new plan14_48(this);    		
//			    			result=displayMediReqments(plan14.prem14_48(userDetails));
//			    			displayResult(result);
						
						plan14_48 plan14=new plan14_48(this);
						result=displayMediReqments(plan14.prem14_48(userDetails));
						showResultPage();
					}else if(planNumber==48){
//			    			backView.setVisibility(View.INVISIBLE);
//			    			plan14_48 plan48=new plan14_48(this);    	
//			    			result=displayMediReqments(plan48.prem14_48(userDetails));
//			    			displayResult(result);
						
						plan14_48 plan48=new plan14_48(this);
						result=displayMediReqments(plan48.prem14_48(userDetails));
						showResultPage(); 
					}else if(planNumber==88){
//			    			backView.setVisibility(View.INVISIBLE);
//			    			plan88_89_91_133_149 plan88=new plan88_89_91_133_149(this);    		
//			    			result=displayMediReqments(plan88.prem88_91_133_149(userDetails));
//			    			displayResult(result);
						
						plan88_89_91_133_149 plan88=new plan88_89_91_133_149(this);
						result=displayMediReqments(plan88.prem88_91_133_149(userDetails));
						showResultPage(); 
					} else if(planNumber==89){
//			    			backView.setVisibility(View.INVISIBLE);
//			    			plan88_89_91_133_149 plan89=new plan88_89_91_133_149(this);    		
//			    			result=displayMediReqments(plan89.prem88_91_133_149(userDetails));
//			    			displayResult(result);
						
						plan88_89_91_133_149 plan89=new plan88_89_91_133_149(this);
						result=displayMediReqments(plan89.prem88_91_133_149(userDetails));
						showResultPage(); 
					}else if(planNumber==91){
//			    			backView.setVisibility(View.INVISIBLE);
//			    			plan88_89_91_133_149 plan91=new plan88_89_91_133_149(this);    		
//			    			result=displayMediReqments(plan91.prem88_91_133_149(userDetails));
//			    			displayResult(result);
						
						plan88_89_91_133_149 plan91=new plan88_89_91_133_149(this);
						result=displayMediReqments(plan91.prem88_91_133_149(userDetails));
						showResultPage();
					} else if(planNumber==133){
//			    			backView.setVisibility(View.INVISIBLE);
//			    			plan88_89_91_133_149 plan133=new plan88_89_91_133_149(this);    		
//			    			result=displayMediReqments(plan133.prem88_91_133_149(userDetails));
//			    			displayResult(result);
						plan88_89_91_133_149 plan133=new plan88_89_91_133_149(this);
						result=displayMediReqments(plan133.prem88_91_133_149(userDetails));
						showResultPage();
					} else if(planNumber==149){
//			    			backView.setVisibility(View.INVISIBLE);
//			    			plan88_89_91_133_149 plan149=new plan88_89_91_133_149(this);    		
//			    			result=displayMediReqments(plan149.prem88_91_133_149(userDetails));
//			    			displayResult(result);
						plan88_89_91_133_149 plan149=new plan88_89_91_133_149(this);
						result=displayMediReqments(plan149.prem88_91_133_149(userDetails));
						showResultPage();
					}
					
					//changed by anandp.....start
					else if(planNumber==75){
//			    			backView.setVisibility(View.INVISIBLE);
//			    			plan75_93 plan75=new plan75_93(this);    		
//			    			result=displayMediReqments(plan75.prem75_93(userDetails));
//			    			displayResult(result);
						
						plan75_93 plan75=new plan75_93(this);    		
						result=displayMediReqments(plan75.prem75_93(userDetails));
						showResultPage();
					}
					else if(planNumber==93){
//			    			backView.setVisibility(View.INVISIBLE);
//			    			plan75_93 plan93=new plan75_93(this);    		
//			    			result=displayMediReqments(plan93.prem75_93(userDetails));
//			    			displayResult(result);
						
						plan75_93 plan93=new plan75_93(this);    		
						result=displayMediReqments(plan93.prem75_93(userDetails));
						showResultPage();
					}
					else if(planNumber==106){
//			    			backView.setVisibility(View.INVISIBLE);
//			    			plan106_107_108 plan106=new plan106_107_108(this);    		
//			    			result=displayMediReqments(plan106.prem106(userDetails));
//			    			displayResult(result);
						
						plan106_107_108 plan106=new plan106_107_108(this);    		
						result=displayMediReqments(plan106.prem106(userDetails));
						showResultPage();
					}
					else if(planNumber==107){
//			    			backView.setVisibility(View.INVISIBLE);
//			    			plan106_107_108 plan106=new plan106_107_108(this);    		
//			    			result=displayMediReqments(plan106.prem106(userDetails));
//			    			displayResult(result);
						
						plan106_107_108 plan106=new plan106_107_108(this);    		
						result=displayMediReqments(plan106.prem106(userDetails));
						showResultPage();
					}
					else if(planNumber==108){
//			    			backView.setVisibility(View.INVISIBLE);
//			    			plan106_107_108 plan106=new plan106_107_108(this);    		
//			    			result=displayMediReqments(plan106.prem106(userDetails));
//			    			showResultPage();
						
						plan106_107_108 plan106=new plan106_107_108(this);    		
						result=displayMediReqments(plan106.prem106(userDetails));
						showResultPage();
					}
					else if(planNumber==178){
//			    			backView.setVisibility(View.INVISIBLE);
//			    			plan178 plan178=new plan178(this);    		
//			    			result=displayMediReqments(plan178.prem178(userDetails));
//			    			displayResult(result);
						
						plan178 plan178=new plan178(this);    		
						result=displayMediReqments(plan178.prem178(userDetails));
						showResultPage();
					}
					else if(planNumber==179){
//			    			backView.setVisibility(View.INVISIBLE);
//			    			plan179 plan179=new plan179(this);    		
//			    			result=displayMediReqments(plan179.prem179(userDetails));
//			    			displayResult(result);
						
						plan179 plan179=new plan179(this);    		
						result=displayMediReqments(plan179.prem179(userDetails));
						showResultPage();
					}
					//changed by anandp.....end
						//Changed by Pawan on 25-11-11 to add Command action.start
					else if(planNumber==162){
//			    			backView.setVisibility(View.INVISIBLE);
//			    			plan162 plan_162=new plan162(this);    		
//			    			result=displayMediReqments(plan_162.prem162(userDetails));
//			    			displayResult(result);
						
						plan162 plan_162=new plan162(this);
						result=displayMediReqments(plan_162.prem162(userDetails));
						showResultPage();
					}
					else if(planNumber==164){
//			    			backView.setVisibility(View.INVISIBLE);
//			    			plan164_190 plan_164=new plan164_190(this);    		
//			    			result=displayMediReqments(plan_164.prem164(userDetails));
//			    			displayResult(result);
						
						plan164_190 plan_164=new plan164_190(this);
						result=displayMediReqments(plan_164.prem164(userDetails));
						showResultPage();
					}
					else if(planNumber==167){
//			    			backView.setVisibility(View.INVISIBLE);
//			    			plan167 plan_167=new plan167(this);    		
//			    			result=displayMediReqments(plan_167.prem167(userDetails));
//			    			displayResult(result);
						
						plan167 plan_167=new plan167(this);
						result=displayMediReqments(plan_167.prem167(userDetails));
						showResultPage();
					}
					else if(planNumber==186){
//			    			backView.setVisibility(View.INVISIBLE);
//			    			plan186 plan_186=new plan186(this);    		
//			    			result=displayMediReqments(plan_186.prem186(userDetails));
//			    			displayResult(result);
						
						plan186 plan_186=new plan186(this);
						result=displayMediReqments(plan_186.prem186(userDetails));
						showResultPage();
					}
					else if(planNumber==190){
//			    			backView.setVisibility(View.INVISIBLE);
//			    			plan164_190 plan_190=new plan164_190(this);    		
//			    			result=displayMediReqments(plan_190.prem164(userDetails));
//			    			displayResult(result);
						
						plan164_190 plan_190=new plan164_190(this);
						result=displayMediReqments(plan_190.prem164(userDetails));
						showResultPage();
					}
					else if(planNumber==171){
//			    			backView.setVisibility(View.INVISIBLE);
//			    			plan171_175 plan_171=new plan171_175(this);    		
//			    			result=displayMediReqments(plan_171.prem171_175(userDetails));
//			    			displayResult(result);
						
						plan171_175 plan_171=new plan171_175(this);
						result=displayMediReqments(plan_171.prem171_175(userDetails));
						showResultPage();
					}
					else if(planNumber==175){
//			    			backView.setVisibility(View.INVISIBLE);
//			    			plan171_175 plan_175=new plan171_175(this);    		
//			    			result=displayMediReqments(plan_175.prem171_175(userDetails));
//			    			displayResult(result);
						
						plan171_175 plan_175=new plan171_175(this);    		
						result=displayMediReqments(plan_175.prem171_175(userDetails));
						showResultPage();
					}
					//Changed by Pawan on 25-11-11 to add Command action.end
						else if(planNumber==2){
//			    			backView.setVisibility(View.INVISIBLE);
//			    			plan2_5 plan2=new plan2_5(this);    		
//			    			result=displayMediReqments(plan2.prem2_5(userDetails));
//			    			displayResult(result);
						
						plan2_5 plan2=new plan2_5(this);
						result=displayMediReqments(plan2.prem2_5(userDetails));
						showResultPage();
					}
					else if(planNumber==5){
//			    			backView.setVisibility(View.INVISIBLE);
//			    			plan2_5 plan5=new plan2_5(this);    		
//			    			result=displayMediReqments(plan5.prem2_5(userDetails));
//			    			displayResult(result);
						
						plan2_5 plan5=new plan2_5(this);
						result=displayMediReqments(plan5.prem2_5(userDetails));
						showResultPage();
					}
					else if(planNumber==192){
//			    			backView.setVisibility(View.INVISIBLE);
//			    			plan192 plan192=new plan192(this);    		
//			    			result=displayMediReqments(plan192.prem192(userDetails));
//			    			displayResult(result);
						
						plan192 plan192=new plan192(this);    		
						result=displayMediReqments(plan192.prem192(userDetails));
						showResultPage();
					}
					//changed by anandp 29/11/11.....end
					
				}
	   }
}
