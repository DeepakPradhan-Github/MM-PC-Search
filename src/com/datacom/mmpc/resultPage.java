package com.datacom.mmpc;

import java.util.Vector;
import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.View.OnClickListener;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TableLayout;
import android.widget.TableRow;
import android.widget.TextView;
import android.widget.Toast;

public class resultPage extends Activity{
	int planNumber;
	View backView,newView;
	boolean ridersGray,premsGray,returnsGray;
	String DAB,termRiders,yprem,hprem,qprem,mprem,pprem,sprem;
	private boolean flagSBReturns;
	
	@Override
	protected void onCreate(Bundle savedInstanceState) {
		super.onCreate(savedInstanceState);
		setContentView(R.layout.quotation);
		resultProcess();
	}
	private void resultProcess() {
		Intent resultIntent=getIntent();
		Bundle planSlected=resultIntent.getExtras();
		planNumber=planSlected.getInt("PlanNumber");		
		
			String Age= planSlected.getString("Age");
			String Name=planSlected.getString("Name");
			String Term=planSlected.getString("Term");
			String Ppt=planSlected.getString("Ppt");
			String SA=planSlected.getString("SA");
			DAB=planSlected.getString("DAB");
			termRiders=planSlected.getString("termRiders");
			String cirSa=planSlected.getString("cirSa");
			String pwb=planSlected.getString("pwb");
			yprem=planSlected.getString("yprem");
			hprem=planSlected.getString("hprem");
			qprem=planSlected.getString("qprem");
			mprem=planSlected.getString("mprem");
			sprem=planSlected.getString("sprem");
			pprem=planSlected.getString("pprem");		
			String termEnd=planSlected.getString("termEnd");
			String bonus=planSlected.getString("bonus");
			String returnsSelected = planSlected.getString("ReturnSelected");
			String mediReqSelected = planSlected.getString("mediReqSelected");
			String fab=planSlected.getString("fab");
			String totalBonus=planSlected.getString("totalBonus");
			String dmr=planSlected.getString("dmr");
			String mediReq=planSlected.getString("mediReq");	
			String rs=planSlected.getString("rs");
			String mode=planSlected.getString("mode");
			String maturityAmt=planSlected.getString("maturitySA");
			Vector sb = validatePlans.sb;
			
			setContentView(R.layout.quotation);

			//setTextFieldData(R.id.Name, Name); 
			
			setTextFieldData(R.id.age, Age);
			setTextFieldData(R.id.term, Term);
			setTextFieldData(R.id.ppt, Ppt);
			setTextFieldData(R.id.sa, SA);
			setTextFieldData(R.id.saReturns, SA);
			setTextFieldData(R.id.dabText,"DAB");
			setTextFieldData(R.id.dab,DAB);
			setTextFieldData(R.id.termRider, termRiders);
			setTextFieldData(R.id.cirSa, cirSa);
			setTextFieldData(R.id.pwb, pwb);
			setTextFieldData(R.id.yprem, yprem);			
			setTextFieldData(R.id.hprem, hprem);
			setTextFieldData(R.id.qprem, qprem);
			setTextFieldData(R.id.mprem, mprem);
			setTextFieldData(R.id.sprem, sprem);
			setTextFieldData(R.id.termEnd, termEnd);
			setTextFieldData(R.id.bonus, bonus);			
			setTextFieldData(R.id.fab, fab);
			setTextFieldData(R.id.totalBonus, totalBonus);
			setTextFieldData(R.id.mprem, mprem);
			setTextFieldData(R.id.sprem, sprem);
			setTextFieldData(R.id.pprem, pprem);
			
			//System.out.println(":: DAB :: " + DAB);
			//System.out.println(":: CIR :: " + cirSa);
			//System.out.println(":: TerMRider :: " + termRiders);
			//System.out.println(":: PWB :: " + pwb);
			
			planNames();
						
			displayRiders(DAB,termRiders,cirSa,pwb);
			
			if(mode.equals("All"))
			{
				displayPlanModes(yprem,hprem,qprem,mprem,pprem,sprem);
			}
			else if(mode.equals("Yearly"))
			{
				if(planNumber==186)
				{
					removeField(R.id.qlyTableTow);
					removeField(R.id.mlyTableTow);
					removeField(R.id.sssTableTow);
					removeField(R.id.singleTableTow);
					displayYlyPrem(yprem);
					displayHlyPrem(hprem);
				}
				else
				{
					removeField(R.id.hlyTableTow);
					removeField(R.id.qlyTableTow);
					removeField(R.id.mlyTableTow);
					removeField(R.id.sssTableTow);
					removeField(R.id.singleTableTow);
					displayYlyPrem(yprem);
				}
			}else if(mode.equals("Half-Yearly"))
			{
				if(planNumber==186)
				{
					removeField(R.id.ylyTableTow);
					removeField(R.id.hlyTableTow);
					removeField(R.id.sssTableTow);
					removeField(R.id.singleTableTow);
					displayQlyPrem(qprem);	
					displayMlyPrem(mprem);
				}
				else
				{
					removeField(R.id.ylyTableTow);
					removeField(R.id.qlyTableTow);
					removeField(R.id.mlyTableTow);
					removeField(R.id.sssTableTow);
					removeField(R.id.singleTableTow);
					displayHlyPrem(hprem);	
				}
					
			}else if(mode.equals("Quarterly"))
			{
				removeField(R.id.ylyTableTow);
				removeField(R.id.hlyTableTow);
				removeField(R.id.mlyTableTow);
				removeField(R.id.sssTableTow);
				removeField(R.id.singleTableTow);
				displayQlyPrem(qprem);		
			}else if(mode.equals("Monthly"))
			{
				removeField(R.id.ylyTableTow);
				removeField(R.id.hlyTableTow);
				removeField(R.id.qlyTableTow);
				removeField(R.id.sssTableTow);
				removeField(R.id.singleTableTow);
				displayMlyPrem(mprem);		
			}else if(mode.equals("SSS"))
			{
				removeField(R.id.ylyTableTow);
				removeField(R.id.hlyTableTow);
				removeField(R.id.qlyTableTow);
				removeField(R.id.mlyTableTow);
				removeField(R.id.singleTableTow);
				displayPlyPrem(pprem);
			}else if(mode.equals("Single"))
			{
				removeField(R.id.ylyTableTow);
				removeField(R.id.hlyTableTow);
				removeField(R.id.qlyTableTow);
				removeField(R.id.mlyTableTow);
				removeField(R.id.sssTableTow);
				displaySlyPrem(sprem);
			}
			
			displayReturns(SA,bonus,fab,totalBonus,returnsSelected,sb,maturityAmt,termEnd);
			
			displayMedicalReq(mediReqSelected,dmr,mediReq);	
			
			final String MessageContent=rs;  
			
			

			Button smsButton =(Button)findViewById(R.id.SmsComposer);
			smsButton.setOnClickListener(new View.OnClickListener(){        	
	        	
			@Override
			public void onClick(View v) {			
				
				try{ 
					Intent sendIntent = new Intent(Intent.ACTION_VIEW);
					sendIntent.putExtra("sms_body",MessageContent);
					sendIntent.setType("vnd.android-dir/mms-sms");
					startActivity(sendIntent);
				}catch (Exception e){
					Toast.makeText(getBaseContext(), "SMS Composer not found in device", Toast.LENGTH_LONG).show();
				}
			}    	    	
	    });
	        Button callButton= (Button)findViewById(R.id.callButton);
	        callButton.setOnClickListener(new OnClickListener() {
	 		
	 		@Override
	 		public void onClick(View v) {
	 			try{
	 				Intent dial = new Intent();
	 				dial.setAction("android.intent.action.DIAL");
	 				String dial_number = "";
	 				dial.setData(Uri.parse("tel:"+dial_number));
	 				startActivity(dial);
	 			}catch(Exception e){
	 				Toast.makeText(getBaseContext(), "Call Facility not found in device", Toast.LENGTH_LONG).show();
	 			}
	 		}
	 	});
	      //Changed by Pawan on 30-12-11 to calculate commission.start
//	        Button calCommButton = (Button)findViewById(R.id.calCommButton);
//	        calCommButton.setOnClickListener(new OnClickListener() {
//	 		
//	 		@Override
//	 		public void onClick(View v) {
//	 			try{
//	 				//System.out.println("calculating commission");
//	 				//commissionPage commpg = new commissionPage();
//	 				//displayCommission(commpg.commissionDetails(validatePlans.userDetails));
//	 				//Intent commPageIntent=new Intent(resultPage.this, commissionPage.class);
//			        //startActivity(commPageIntent);
//			        
//			        Bundle bundle = new Bundle();
//		    		//bundle.putInt("planNumber", Integer.parseInt((String)validatePlans.userDetails.get(UserDetails.PLAN)));
//			        bundle.putInt("planNumber", planNumber);
//		    		Intent commPageIntent=new Intent(resultPage.this, commissionPage.class);
//		    		commPageIntent.putExtras(bundle); 
//		    		startActivity(commPageIntent);
//			        
//			        //setContentView(R.id.commissionform);
//			        
//	 			}catch(Exception e){
//	 				e.printStackTrace();
//	 			}
//	 		}
//	 	}); 
		//Changed by Pawan on 30-12-11 to calculate commission.end
			
		}
	
	private void displayMedicalReq(String mediReqSelected,String dmr,String mediReq) 
	{
		if(mediReqSelected.equals("No"))
		{
			TableLayout tlMediReq = (TableLayout) findViewById(R.id.mediReqTableLayout);
			tlMediReq.setPadding(0, 0, 0, 0);
			removeField(R.id.mediReqTablerow);
			removeField(R.id.mediReqTablerow1);
		}
		else
		{
			TextView t = (TextView) findViewById(R.id.medidmr);				
			if(dmr.equals("Yes"))
			{
				t.setText("DMR / TPA is APPLICABLE\n"+"Special Reports- "+mediReq);
				t.setGravity(10);
			}else
			{
				t.setText("DMR / TPA is not APPLICABLE\n"+"Special Reports- "+mediReq);
			}
			
			//TextView t1 = (TextView) findViewById(R.id.mediReqTextview);	
			//t1.setText(mediReq);
		}
	}
		
	private void displayReturns(String SA,String bonus,String fab,String totalBonus,String returnsSelected,Vector sb,String matAmt,String termEnd) 
	{
		if(planNumber==90 || planNumber==102 || planNumber==14 || planNumber==48 || planNumber==88 
			    || planNumber==89 || planNumber==91 || planNumber==133 || planNumber==149 || planNumber==162 
				|| planNumber==164 || planNumber==167 || planNumber==186 || planNumber==190 || planNumber==171 || planNumber==2
				|| planNumber==5 || planNumber==165)
		{
			flagSBReturns=false;
			if(planNumber!=165)
			{
				clearFields();
			}
			if(!SA.equals(""))
			{
				returnsGray=true; // Set when 				
				TableRow t = (TableRow) findViewById(R.id.saReturnsTableTow);				
			    t.setBackgroundResource(R.color.gray); 
			}
			
			if(!bonus.equals(""))
			{
				setBackgroundReturnsTableRow(R.id.bonusTableTow);
			}
			
			if(fab.equals("0"))
			{
				removeField(R.id.finalAddBonusTableTow);
			}
			else
			{
				setBackgroundReturnsTableRow(R.id.finalAddBonusTableTow);
			}
			
			if(!totalBonus.equals("0"))
			{
				setBackgroundReturnsTableRow(R.id.totalBonusTable);
			}
			
			if(returnsSelected.equals("No") || planNumber==164 || planNumber==190)
			{
				removeField(R.id.finalAddBonusTableTow);
				removeField(R.id.saReturnsTableTow);
				removeField(R.id.bonusTableTow);
				removeField(R.id.totalBonusTable);
				TableLayout tlRet1TableLayout = (TableLayout) findViewById(R.id.returnsTableLayout);
				tlRet1TableLayout.setPadding(0, 0, 0, 0);
				removeField(R.id.returns);
			}
			
			if(planNumber==162 || planNumber==167)
			{				
				setTextFieldData(R.id.bonusText, "GA");
				setTextFieldData(R.id.fabText, "Bonus");
				setTextFieldData(R.id.totalBonus, totalBonus+" + "+"LA");
			}
			if(planNumber==165)
			{
				if(validatePlans.growthScenario[0]==6 && validatePlans.isBothSelected==false)
				{
					clearFields165();
					setTextFieldData(R.id.approxText, "Approximate Returns at Age\nas per "+String.valueOf(validatePlans.growthScenario[0])+"% Scenario");
					setTextFieldData(R.id.bonusText, "MSA");
					setTextFieldData(R.id.fabText, "LA");
					setTextFieldData(R.id.totalBonus, totalBonus);				
				}
				else if(validatePlans.growthScenario[1]==10 && validatePlans.isBothSelected==false)
				{
					clearFields165();
					setTextFieldData(R.id.approxText, "Approximate Returns at Age\nas per "+String.valueOf(validatePlans.growthScenario[1])+"% Scenario");
					setTextFieldData(R.id.bonusText, "MSA");
					setTextFieldData(R.id.fabText, "LA");
					setTextFieldData(R.id.totalBonus, totalBonus);
				}
				else
				{
					if(!bonus.equals(""))
					{
						setBackgroundReturnsTableRow(R.id.bonusTableTow10);
					}
					
					if(fab.equals("0"))
					{
						removeField(R.id.finalAddBonusTableTow10);
					}
					else
					{
						setBackgroundReturnsTableRow(R.id.finalAddBonusTableTow10);
					}
					
					if(!totalBonus.equals("0"))
					{
						setBackgroundReturnsTableRow(R.id.totalBonusTable10);
					}
					
					clearFields165();
					setTextFieldData(R.id.approxText, "Approximate Returns at Age\nas per "+String.valueOf(validatePlans.growthScenario[0])+"% Scenario");
					setTextFieldData(R.id.bonusText, "MSA");
					setTextFieldData(R.id.fabText, "LA");
					setTextFieldData(R.id.totalBonus, totalBonus);
					
					setTextFieldData(R.id.approxText10, "as per "+String.valueOf(validatePlans.growthScenario[1])+"% Scenario");
					setTextFieldData(R.id.bonusText10, "MSA");
					setTextFieldData(R.id.bonus10, String.valueOf(validatePlans.bonus));
					
					setTextFieldData(R.id.fabText10, "LA");
					setTextFieldData(R.id.fab10, String.valueOf(validatePlans.fab165));
					
					setTextFieldData(R.id.totalBonus, totalBonus);
					setTextFieldData(R.id.totalBonus10, String.valueOf(validatePlans.totalBonus165));
				}
			}
			if(planNumber==171)
			{				
				setTextFieldData(R.id.bonusText, "GA");
				setTextFieldData(R.id.totalBonus, totalBonus+" + "+"LA");
				removeField(R.id.finalAddBonusTableTow);
			}
			if(planNumber==186)
			{				
				setTextFieldData(R.id.yearlyText,"Yearly(1st Year)");
				setTextFieldData(R.id.yprem,String.valueOf(validatePlans.yrlyPremium186_1));
				
				setTextFieldData(R.id.halfyearlyText,"Yearly(sub Year)");
				setTextFieldData(R.id.hprem,String.valueOf(validatePlans.yrlyPremium186_sub));
				
				setTextFieldData(R.id.quartelyText,"Half Yearly(1st Year)");
				setTextFieldData(R.id.qprem,String.valueOf(validatePlans.halfYrlyPremium186_1));
				
				setTextFieldData(R.id.monthlyText,"Half Yearly(sub Year)");
				setTextFieldData(R.id.mprem,String.valueOf(validatePlans.halfYrlyPremium186_sub));
				
				setTextFieldData(R.id.saText,"Prem");
				setTextFieldData(R.id.saReturns,String.valueOf(validatePlans.yrlyPremium));
			}
		}
		else
		{
			flagSBReturns=true;
			if(planNumber!=165)
			{
				clearFields();
			}
			
			if(returnsSelected.equals("No"))
			{				
				TableLayout tlRet3TableLayout = (TableLayout) findViewById(R.id.returns2TableLayout);
				tlRet3TableLayout.setPadding(0, 0, 0, 0);
				removeField(R.id.returns2);
				removeField(R.id.sbTablerow);
				removeField(R.id.sbTablerow1);
				removeField(R.id.sbTablerow2);
				removeField(R.id.sbTablerow3);
				removeField(R.id.sbTablerow4);
				removeField(R.id.sbTablerow5);
				removeField(R.id.sbTablerow6);
				removeField(R.id.maturitySumIncludsTableRow);
			}
			else
			{
				Vector amtVec = new Vector();
				Vector ageVec = new Vector();
				// Removing Returns of the other plan
				removeField(R.id.finalAddBonusTableTow);
				removeField(R.id.saReturnsTableTow);
				removeField(R.id.bonusTableTow);
				removeField(R.id.totalBonusTable);
				TableLayout tlRet1TableLayout = (TableLayout) findViewById(R.id.returnsTableLayout);
				tlRet1TableLayout.setPadding(0, 0, 0, 0);
				removeField(R.id.returns);
				
				//System.out.println("Size sb vec " + sb.size());
				for(int i=0;i<sb.size();i++)				
				{
					//System.out.println("SB amt ::: " + sb.elementAt(i));					
					//System.out.println("SB age ::: " + sb.elementAt(i+1));			
					
					if(planNumber==184 && i==0)
					{
						long amt1 = Long.parseLong(sb.elementAt(i).toString())+Long.parseLong(bonus);
						amtVec.addElement("**"+amt1);
					}
					else
					{
						amtVec.addElement(sb.elementAt(i));
					}
					ageVec.addElement(sb.elementAt(i+1));										
					i++;					
				}
				
				if(planNumber==184)
				{
					amtVec.addElement("##"+matAmt);
					ageVec.addElement(termEnd);
				}	
				else if(!(planNumber==178))
				{
					amtVec.addElement("**"+matAmt);
					ageVec.addElement(termEnd);
				}
				
				//System.out.println("Size age vec " + ageVec.size());
				//System.out.println("Size amt vec " + amtVec.size());
				
				int sbRow = ageVec.size();
				//System.out.println("Sb Row size:: " + sbRow);
				
				int sbSize = sb.size()+1;
				if(sbSize<6)
				{
					sbSize=6;
				}
				
				 for(int i=0;i<sbSize;i++)
	             {					
					 if(i==0)
					 {		
						if(i<sbRow)
						{
						returnsGray=true;
						setSB(R.id.age1,R.id.amt1,ageVec.elementAt(i).toString(),amtVec.elementAt(i).toString());
						TableRow t = (TableRow) findViewById(R.id.sbTablerow1);				
					    t.setBackgroundResource(R.color.gray);
						}else
						{
							removeField(R.id.sbTablerow1);
							
						}
					 }
					 else if(i==1)
					 {
						 if(i<sbRow)
						 {
						 setSB(R.id.age2,R.id.amt2,ageVec.elementAt(i).toString(),amtVec.elementAt(i).toString());
						 setBackgroundReturnsTableRow(R.id.sbTablerow2);
						 }else
						 {
							 removeField(R.id.sbTablerow2);
							 
						 }
					 }
					 else if(i==2)
					 {
						 if(i<sbRow)
						 {
						 setSB(R.id.age3,R.id.amt3,ageVec.elementAt(i).toString(),amtVec.elementAt(i).toString());
						 setBackgroundReturnsTableRow(R.id.sbTablerow3);
						 }else
						 {
							 removeField(R.id.sbTablerow3);
							 
						 }
					 }
					 else if(i==3)
					 {
						 if(i<sbRow)
						 {
						 setSB(R.id.age4,R.id.amt4,ageVec.elementAt(i).toString(),amtVec.elementAt(i).toString());
						 setBackgroundReturnsTableRow(R.id.sbTablerow4);
						 }else
						 {
							 removeField(R.id.sbTablerow4);
							 
						 }
					 }
					 else if(i==4)
					 {
						 if(i<sbRow)
						 {
						 setSB(R.id.age5,R.id.amt5,ageVec.elementAt(i).toString(),amtVec.elementAt(i).toString());
						 setBackgroundReturnsTableRow(R.id.sbTablerow5);
						 }else
						 {
							 removeField(R.id.sbTablerow5);
							
						 }
					 }
					 else if(i==5)
					 {
						 if(i<sbRow)
						 {
						 setSB(R.id.age6,R.id.amt6,ageVec.elementAt(i).toString(),amtVec.elementAt(i).toString());
						 setBackgroundReturnsTableRow(R.id.sbTablerow6);
						 }
						 else
						 {
							 removeField(R.id.sbTablerow6);
							
						 }
					 }
	             }
				 
				 TextView table = (TextView)findViewById(R.id.maturitySumIncludsTextView);
				 String matuSumIncludes="";
				 if(!(planNumber==159 || planNumber==175 || planNumber==179 || planNumber==178 || planNumber==184))
				 {
					 if(!fab.equals("0"))
					 {
						 matuSumIncludes = "(** includes of "+bonus+" as Bonus & "+fab+" as FAB)";
					 }
					 else
					 {
						 matuSumIncludes = "(** includes of "+bonus+" as Bonus)";
					 }
				 }
				 else if(planNumber==184)
				 {		 
					if(!fab.equals("0"))	 
					 {
						 matuSumIncludes="** include of "+bonus+" as Bonus ## includes of "+fab+" as FAB"; 
					 }
					else
					{
						matuSumIncludes="** include of "+bonus+" as Bonus";
					}
				 }
				 else if(planNumber==159 || planNumber==175 || planNumber==179)
				 {
					 matuSumIncludes = "** Additional LA will be paid";
				 }
				 else if (planNumber==178)
				 {
					 matuSumIncludes="** At age 100 additionally LA will  be paid";
				 }
				 table.setText(matuSumIncludes);
				 setBackgroundReturnsTableRow(R.id.maturitySumIncludsTableRow);
			}
		}	
		
	}
	
	private void setSB(int idAge, int idAmt, String age,
			String amt) {
		TextView tx = (TextView)findViewById(idAge);
		tx.setText(age);
		TextView tx1 = (TextView)findViewById(idAmt);
		tx1.setText(amt);
		
	}

	private void displayRiders(String DAB, String termRiders, String cirSa, String pwb)
	{
		if(DAB.equals("0"))
		{
			removeField(R.id.dabTableTow);				
		}else
		{
			ridersGray=true; // Set when 			
			TableRow t = (TableRow) findViewById(R.id.dabTableTow);			
		    t.setBackgroundResource(R.color.gray);	
		}
		if(termRiders.equals("0"))
		{
			removeField(R.id.termRiderTableTow);
		}
		else
		{
			if(planNumber==192)
			{
				TextView t = (TextView)findViewById(R.id.termRiderTextView);
				t.setText("CDB Rider");
			}
			setBackgroundRidersTableRow(R.id.termRiderTableTow);				
		}
		if(cirSa.equals("0"))
		{
			removeField(R.id.cirTableTow);
		}
		else
		{
			setBackgroundRidersTableRow(R.id.cirTableTow);			
		}
		if(pwb.equalsIgnoreCase("No"))
		{
			removeField(R.id.pwbTableTow);
		}
		else
		{
			setBackgroundRidersTableRow(R.id.pwbTableTow);				
		}
		
		if(DAB.equals("0") && termRiders.equals("0") && cirSa.equals("0") && pwb.equalsIgnoreCase("No"))
		{
			TableLayout tlRiders = (TableLayout) findViewById(R.id.ridersTableLayout);
			tlRiders.setPadding(0, 0, 0, 0);
			removeField(R.id.ridersTableTow);			
		}
	}
	
	private void displaySlyPrem(String sprem)
	{
		if(sprem.equals("0"))
		{
			removeField(R.id.singleTableTow);
		}else
		{
			setBackgroundPremsPayableTableRow(R.id.singleTableTow);
		}
	}
	
	private void displayPlyPrem(String pprem)
	{
		if(pprem.equals("0"))
		{
			removeField(R.id.sssTableTow);
		}else
		{
			setBackgroundPremsPayableTableRow(R.id.sssTableTow);
		}	
	}
	
	private void displayMlyPrem(String mprem) {
		if(mprem.equals("0"))
		{
			removeField(R.id.mlyTableTow);
		}else
		{
			setBackgroundPremsPayableTableRow(R.id.mlyTableTow);
		}
	}
	
	private void displayQlyPrem(String qprem) {
		if(qprem.equals("0"))
		{
			removeField(R.id.qlyTableTow);
			//System.out.println("Removed Qly........");
		}else
		{
			setBackgroundPremsPayableTableRow(R.id.qlyTableTow);
		}
	}
	
	private void displayHlyPrem(String hprem) {
		if(hprem.equals("0"))
		{
			removeField(R.id.hlyTableTow);
		}else
		{
			setBackgroundPremsPayableTableRow(R.id.hlyTableTow);
		}
	}
	
	private void displayYlyPrem(String yprem) {
		if(yprem.equals("0"))
		{
			removeField(R.id.ylyTableTow);
		}else
		{				
			premsGray=true; // Set when 				
			TableRow t = (TableRow) findViewById(R.id.ylyTableTow);				
		    t.setBackgroundResource(R.color.gray); 
		}
	}
	
	private void setPlanName(String planName) {
		TextView t = (TextView)findViewById(R.id.planNameTextview);
		t.setText(planName);
	}
	
	private void setBackgroundRidersTableRow(
		int tabletow) 
	{
		if(ridersGray==true)
		{				
			ridersGray=false;			
			TableRow t = (TableRow) findViewById(tabletow);		
			t.setBackgroundResource(R.color.skyBlue); 
		}else
		{
			ridersGray=true;
			//findViewById(R.id.termRiderTableTow).setBackgroundColor(R.color.gray);
			TableRow t = (TableRow) findViewById(tabletow);
		    t.setBackgroundResource(R.color.gray); 
		}		
	}
		
	private void setBackgroundPremsPayableTableRow(int tabletow) 
	{
		if(premsGray==true)
		{				
			premsGray=false;			
			TableRow t = (TableRow) findViewById(tabletow);		
			t.setBackgroundResource(R.color.skyBlue); 
		}else
		{
			premsGray=true;
			//findViewById(R.id.termRiderTableTow).setBackgroundColor(R.color.gray);
			TableRow t = (TableRow) findViewById(tabletow);
		    t.setBackgroundResource(R.color.gray); 
		}		
	}
	
	private void setBackgroundReturnsTableRow(int tabletow) 
	{
		if(returnsGray==true)
		{
			returnsGray=false;			
			TableRow t = (TableRow) findViewById(tabletow);		
			t.setBackgroundResource(R.color.skyBlue); 
		}else
		{
			returnsGray=true;
			//findViewById(R.id.termRiderTableTow).setBackgroundColor(R.color.gray);
			TableRow t = (TableRow) findViewById(tabletow);
		    t.setBackgroundResource(R.color.gray); 
		}		
	}
	private void removeField(int id)
	{
		View v=findViewById(id);
		if(v!=null){
			v.setVisibility(View.GONE);
		}
	}
	
	public void setTextFieldData(int editTextId,String value)
	{
		try {
			TextView textField=(TextView)findViewById(editTextId);
			if(value!=null && !value.equals("")){
				textField.setText(value);
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	@Override
	public void onBackPressed() {
		if(findViewById(R.id.resultFormL1)!=null){
			setContentView(backView);
			backView.setVisibility(View.VISIBLE);
		}else{
			super.onBackPressed();
		}
	}
	
	public void setEditFieldData(int editTextId,String value){
		try {
			EditText editField=(EditText)findViewById(editTextId);
			if(value!=null && !value.equals("")){
				editField.setText(value);
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	
	private void planNames()
	{
		if(planNumber==90)
		{
			setPlanName("MARRIAGE/EDUCATION ANNUITY WITH PROFIT PLAN (Plan No. 90)");
		}
		else if(planNumber==102)
		{
			setPlanName("JEEVAN KISHORE (Plan No. 102)");
		}
		else if(planNumber==14)
		{
			setPlanName("ENDOWMENT WITH PROFIT PLAN (Plan No. 14)");
		}
		else if(planNumber==48)
		{
			setPlanName("LIMITED PAYEMENT ENDOWMENT WITH PROFIT PLAN (Plan No. 48)");
		}
		else if(planNumber==88)
		{
			setPlanName("JEEVAN MITRA (Double Cover) PLAN (Plan No. 88)");
		}
		else if(planNumber==89)
		{
			setPlanName("JEEVAN SAATHI PLAN (Plan No. 89)");
		}
		else if(planNumber==91)
		{
			setPlanName("NEW JANARAKSHA POLICY PLAN (Plan No. 91)");
		}
		else if(planNumber==133)
		{
			setPlanName("JEEVAN MITRA-TRIPLE COVER (Plan No. 133)");
		}
		else if(planNumber==149)
		{
			setPlanName("JEEVAN ANAND PLAN (Plan No. 149)");
		}
		else if(planNumber==164)
		{
			setPlanName("ANMOL JEEVAN - I PLAN (Plan No. 164)");
		}
		else if(planNumber==190)
		{
			setPlanName("AMULYA JEEVAN-I PLAN (Plan No. 190)");
		}
		else if(planNumber==2)
		{
			setPlanName("WHOLE LIFE WITH PROFITS PLAN (Plan No. 2)");
		}
		else if(planNumber==5)
		{
			setPlanName("PAYMENT WHOLE LIFE WITH PROFITS PLAN (Plan No. 5)");
		}
		else if(planNumber==162)
		{
			setPlanName("JEEVAN SHREE-1 PLAN (Plan No. 162)");
		}
		else if(planNumber==167)
		{
			setPlanName("JEEVAN PRAMUKH PLAN (Plan No. 167)");
		}
		else if(planNumber==186)
		{
			setPlanName("JEEVAN AMRIT PLAN (Plan No. 186)");
		}
		else if(planNumber==171)
		{
			setPlanName("BIMA NIVESH - 2005 PLAN (Plan No. 171)");
		}
		else if(planNumber==165)
		{
			setPlanName("JEEVAN SARAL PLAN (Plan No. 165)");
		}
		else if(planNumber==103)
		{
			setPlanName("JEEVAN CHHAYA PLAN (Plan No. 103)");
		}
		else if(planNumber==159)
		{
			setPlanName("KOMAL JEEVAN PLAN (Plan No. 159)");
		}
		else if(planNumber==168)
		{
			setPlanName("JEEVAN ANURAG PLAN (Plan No. 168)");
		}
		else if(planNumber==75)
		{
			setPlanName("MONEY BACK PLAN (Plan No. 75)");
		}
		else if(planNumber==93)
		{
			setPlanName("NEW MONEY BACK PLAN (Plan No. 93)");
		}
		else if(planNumber==106)
		{
			setPlanName("JEEVAN SURABHI - 15 YEARS PLAN (Plan No. 106)");
		}
		else if(planNumber==107)
		{
			setPlanName("JEEVAN SURABHI - 20 YEARS PLAN (Plan No. 107)");
		}
		else if(planNumber==108)
		{
			setPlanName("JEEVAN SURABHI - 25 YEARS PLAN (Plan No. 108)");
		}
		else if(planNumber==175)
		{
			setPlanName("BIMA BACHAT PLAN (Plan No. 175)");
		}
		else if(planNumber==179)
		{
			setPlanName("NEW BIMA GOLD PLAN (Plan No. 179)");
		}
		else if(planNumber==192)
		{
			setPlanName("JEEVAN BHARTI -I PLAN (Plan No. 192)");
		}
		else if(planNumber==178)
		{
			setPlanName("JEEVAN TARANG PLAN (Plan No. 178)");
		}
		else if(planNumber==184)
		{
			setPlanName("CHILD CAREER PLAN (with Profits) (Plan No. 184)");
		}
		else if(planNumber==185)
		{
			setPlanName("CHILD FUTURE PLAN (Plan No. 185)");
		}
	}
	
	private void displayPlanModes(String yprem,String hprem,String qprem,String mprem,String pprem,String sprem)
	{
		if(planNumber==90 || planNumber==103 || planNumber==2 || planNumber==5 || planNumber==14 
			|| planNumber==88 || planNumber==89 || planNumber==91 || planNumber==133 || planNumber==149 
			|| planNumber==75 || planNumber==93 || planNumber==106 || planNumber==107 || planNumber==108
	        || planNumber==179)
		{
			displayYlyPrem(yprem);		
			displayHlyPrem(hprem);		
			displayQlyPrem(qprem);		
			displayMlyPrem(mprem);		
			displayPlyPrem(pprem);
			removeField(R.id.singleTableTow);
		}		
		if(planNumber==102)
		{
			displayYlyPrem(yprem);		
			displayHlyPrem(hprem);		
			displayQlyPrem(qprem);		
			displayMlyPrem(mprem);		
			//displayPlyPrem(pprem);
			displaySlyPrem(sprem);
			removeField(R.id.sssTableTow);
		}
		if(planNumber==168 || planNumber==159 || planNumber==48 || planNumber==178 || planNumber==162)
		{
			displayYlyPrem(yprem);		
			displayHlyPrem(hprem);		
			displayQlyPrem(qprem);		
			displayMlyPrem(mprem);		
			displayPlyPrem(pprem);
			displaySlyPrem(sprem);
		}
		if(planNumber==164 || planNumber==190)
		{
			displayYlyPrem(yprem);		
			displayHlyPrem(hprem);		
			displaySlyPrem(sprem);
			removeField(R.id.qlyTableTow);
			removeField(R.id.mlyTableTow);
			removeField(R.id.sssTableTow);
		}
		if(planNumber==167 || planNumber==189 || planNumber==165)
		{
			displayYlyPrem(yprem);		
			displayHlyPrem(hprem);		
			displayQlyPrem(qprem);		
			displayMlyPrem(mprem);		
			removeField(R.id.singleTableTow);
			removeField(R.id.sssTableTow);
		}
		if(planNumber==186)
		{
			displayYlyPrem(yprem);		
			displayHlyPrem(hprem);		
			displayQlyPrem(qprem);		
			displayMlyPrem(mprem);	
			removeField(R.id.singleTableTow);
			removeField(R.id.sssTableTow);
		}
		if(planNumber==171 || planNumber==175)
		{
			displayYlyPrem(sprem);
			removeField(R.id.ylyTableTow);
			removeField(R.id.hlyTableTow);
			removeField(R.id.qlyTableTow);
			removeField(R.id.mlyTableTow);
			removeField(R.id.sssTableTow);
		}
		if(planNumber==184 || planNumber==185)
		{
			//System.out.println("In 184 185 " + qprem);
			displayYlyPrem(yprem);		
			displayHlyPrem(hprem);		
			displayQlyPrem(qprem);		
			displayPlyPrem(pprem);
			removeField(R.id.mlyTableTow);
			removeField(R.id.singleTableTow);
		}
		if(planNumber==192)
		{
			displayYlyPrem(yprem);
			removeField(R.id.hlyTableTow);
			removeField(R.id.qlyTableTow);
			removeField(R.id.mlyTableTow);
			removeField(R.id.sssTableTow);
			removeField(R.id.singleTableTow);
		}
	}
	
	private void clearFields()
	{
		if(!(planNumber==165))
		{
			TableLayout tlRet2TableLayout = (TableLayout) findViewById(R.id.returns10TableLayout);
			tlRet2TableLayout.setPadding(0, 0, 0, 0);
			removeField(R.id.returns10);
			removeField(R.id.bonusTableTow10);
			removeField(R.id.finalAddBonusTableTow10);
			removeField(R.id.totalBonusTable10);
		}
		
		if(planNumber==186)
		{
			removeField(R.id.finalAddBonusTableTow);
		}
		
		if(flagSBReturns)
		{
			removeField(R.id.finalAddBonusTableTow);
			removeField(R.id.saReturnsTableTow);
			removeField(R.id.bonusTableTow);
			removeField(R.id.totalBonusTable);
			TableLayout tlRet1TableLayout = (TableLayout) findViewById(R.id.returnsTableLayout);
			tlRet1TableLayout.setPadding(0, 0, 0, 0);
			removeField(R.id.returns);
		}else
		{
			TableLayout tlRet3TableLayout = (TableLayout) findViewById(R.id.returns2TableLayout);
			tlRet3TableLayout.setPadding(0, 0, 0, 0);
			removeField(R.id.returns2);
			removeField(R.id.sbTablerow);
			removeField(R.id.sbTablerow1);
			removeField(R.id.sbTablerow2);
			removeField(R.id.sbTablerow3);
			removeField(R.id.sbTablerow4);
			removeField(R.id.sbTablerow5);
			removeField(R.id.sbTablerow6);
			removeField(R.id.maturitySumIncludsTableRow);
		}
	}
	
	private void clearFields165()
	{
		if(validatePlans.isBothSelected==false)
		{
			TableLayout tlRet2TableLayout = (TableLayout) findViewById(R.id.returns10TableLayout);
			tlRet2TableLayout.setPadding(0, 0, 0, 0);
			removeField(R.id.returns10);
			removeField(R.id.bonusTableTow10);
			removeField(R.id.finalAddBonusTableTow10);
			removeField(R.id.totalBonusTable10);
			
			removeField(R.id.pwbTableTow);
			removeField(R.id.singleTableTow);
			removeField(R.id.sssTableTow);
			removeField(R.id.saReturnsTableTow);
		}
		else
		{
			removeField(R.id.pwbTableTow);
			removeField(R.id.singleTableTow);
			removeField(R.id.sssTableTow);
			removeField(R.id.saReturnsTableTow);
		}
		
		// Removing SB returns
		TableLayout tlRet3TableLayout = (TableLayout) findViewById(R.id.returns2TableLayout);
		tlRet3TableLayout.setPadding(0, 0, 0, 0);
		removeField(R.id.returns2);
		removeField(R.id.sbTablerow);
		removeField(R.id.sbTablerow1);
		removeField(R.id.sbTablerow2);
		removeField(R.id.sbTablerow3);
		removeField(R.id.sbTablerow4);
		removeField(R.id.sbTablerow5);
		removeField(R.id.sbTablerow6);
		removeField(R.id.maturitySumIncludsTableRow);

		if(DAB.equals("0") && termRiders.equals("0"))
		{				
			removeField(R.id.ridersTableTow);			
		}
		displayYlyPrem(yprem);		
		displayHlyPrem(hprem);		
		displayQlyPrem(qprem);		
		displayMlyPrem(mprem);
	}
	
	public boolean onCreateOptionsMenu(Menu menu) {
    	// TODO Auto-generated method stub
    	MenuInflater inflater=getMenuInflater();
    	inflater.inflate(R.menu.menuitemplanform, menu);    	
    	return true;    	
    }
	
	@Override
	public boolean onPrepareOptionsMenu(Menu menu) {
		menu.clear();
		MenuInflater inflater=getMenuInflater();
        inflater.inflate(R.menu.menuitemplanform, menu);
		if(findViewById(R.id.resultPage)!=null)
		{
			menu.removeItem(R.id.Calculate);
			menu.removeItem(R.id.Back);
		}
		return true;
	}
    
    public boolean onOptionsItemSelected(MenuItem item){
    	int itemId=item.getItemId();
    	if (itemId==R.id.CalcCommission)
    	{
    		try
    		{		        
		        Bundle bundle = new Bundle();
		        bundle.putInt("planNumber", planNumber);
	    		Intent commPageIntent=new Intent(resultPage.this, commissionPage.class);
	    		commPageIntent.putExtras(bundle); 
	    		startActivity(commPageIntent);		        
		        //setContentView(R.id.commissionform);		        
 			}
    		catch(Exception e)
    		{
 				e.printStackTrace();
 			}
    	}    	
		return false;    	
    }
}
