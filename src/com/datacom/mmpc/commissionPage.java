package com.datacom.mmpc;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.TableRow;
import android.widget.TextView;

public class commissionPage extends Activity
{	
	private boolean commGray;

	@Override
	protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.commissionform);
        
        Intent resultIntent = getIntent();
		Bundle planSlected = resultIntent.getExtras();
		int planNumber = planSlected.getInt("planNumber");
		
		if( planNumber == 903 )
		{
			calCommissionDetails(validatePlan903.userDetails);
		}
		else if( planNumber == 189 )
		{
			calCommissionDetails(validatePlan189.userDetails);
		}
		else if( planNumber == 165 )
		{
			calCommissionDetails(validatePlans165.userDetails);
		}
		else
		{
			calCommissionDetails(validatePlans.userDetails);
		}
	}
	
	public commissionPage()
	{
	}
	
	public void calCommissionDetails(UserDetails userdetails) 
	{
		Bundle bundle=new Bundle();

		int  PPT=0;//=Integer.parseInt((String)mUserDetails.get(UserDetails.PPT));
		int plan_no = Integer.parseInt((String)userdetails.get(UserDetails.PLAN));
		
		long sa = 0; int term = 0;
		
		if( plan_no != 903 && plan_no != 189 )
		{
			sa = Long.parseLong((String)userdetails.get(UserDetails.SUM_ASSURED));
			term = Integer.parseInt((String)userdetails.get(UserDetails.TERM));
		}
		//int premium = 0;
		
		bundle.putInt("planNumber", plan_no);
		
		bundle.putLong("sa", sa );
		bundle.putInt("term", term );		
		
        if(plan_no==189 || plan_no==903) // Note: PPT not Reqd for plan 903,For going ahead set the condtn as ppt as 1
        {
            PPT=1;
        }
        else
        {
        	////System.out.println("PPT value........"+(String)mUserDetails.get(UserDetails.PPT));
            PPT=Integer.parseInt((String)userdetails.get(UserDetails.PPT));
        }
        bundle.putInt("ppt", PPT);
        
        String planMode="";
        if(plan_no==903)
        {
            planMode= validatePlan903.PremiumMode;
        }
        else
        {
            planMode=(String)userdetails.get(UserDetails.MODE);
        }
        
        int planNumber = 0;
        if(plan_no == 165)
        {
        	//planNumber = Integer.parseInt((String)userdetails.get(UserDetails.PLAN));
        	planNumber = validatePlans165.planNumber;
        }
        else if(plan_no == 189)
        {
        	planNumber = validatePlan189.planNumber;
        }
        else if(plan_no == 903)
        {
        	planNumber = validatePlan903.planNumber;
        }
        else
        {
        	planNumber = validatePlans.planNumber;
        }
        
        String commsssionDetails="";


        if(planNumber == 199 || planMode.equals("Single"))
        {
            long singlePremium=0;//=MMPCMIDlet.singleModePremium;
            if(planNumber==199)
            {
                singlePremium=validatePlans.premium_199;
            }
            else
                singlePremium=validatePlans.singleModePremium;
            long commAmount=singlePremium*2/100;
            commsssionDetails="Plan : "+planNumber+"\n"+
                              "Single Prem : "+singlePremium+"\n"+
                              "Comm Receivable : "+commAmount+"\n";
            
            bundle.putLong("singlePrem", singlePremium);
            bundle.putLong("commReceivable", commAmount);
            
        }
        else
        {
            Commission cm=new Commission();
            String[][] comm=cm.getCommissionParameters();
            for(int i=0 ; i<comm.length ; i++)
            {
            	////System.out.println("Plan Number:: "+planNumber);
            	////System.out.println("Plan Number from String Array:: "+comm[0][0]);
                if(comm[i][0].equalsIgnoreCase(String.valueOf(planNumber)))
                {
                       //selected plan
                       //find total no. slabs for this plan
                       int startPlanNumber=Integer.parseInt(comm[i][0]);
                       int startPlanTotalCounter=0;
                       int strtPPT=0;//PPT is in Range, with start range index as strtPPT
                       int strtPPT1=0;
                       int k=i;
                       while(startPlanNumber == Integer.parseInt(comm[k][0]))
                       {
                            startPlanTotalCounter++;
                            //get the start for the ppt term range entered
                            if(PPT >= Integer.parseInt(comm[k][1])
                                && PPT <= Integer.parseInt(comm[k][2]))
                            {
                                if(strtPPT1 == 0)
                                {
                                    strtPPT=k;
                                    strtPPT1=1;
                                }
                                else
                                {
                                    if(plan_no==903)
                                    {
                                        strtPPT1++;
                                    }
                                    else if((PPT >= Integer.parseInt(comm[k][3]) && PPT >= Integer.parseInt(comm[k][4]))
                                        || (PPT >= Integer.parseInt(comm[k][3]) && PPT <= Integer.parseInt(comm[k][4])))
                                    {
                                        strtPPT1++;
                                    }
                                }
                            }
                            k++;
                            if(k >= comm.length)
                            {
                                break;
                            }
                       }

                      String[] commData=new String[strtPPT1];
                      int[] commMultiplier=new int[strtPPT1];
                      float[] commRate=new float[strtPPT1];
                      boolean isFirstCommYr = true;
                      for(int k1=0 ; k1<strtPPT1 ; k1++)
                      {
                            int commStrtYr=Integer.parseInt(comm[strtPPT+k1][3]);
                            int commEndYr=Integer.parseInt(comm[strtPPT+k1][4]);
                            commRate[k1]=Float.parseFloat(comm[strtPPT+k1][5]);
                            if(commStrtYr == commEndYr)
                            {
                                //commData[k1]=commStrtYr+" Yr.";
                            	commData[k1]=commStrtYr+" year";
                                commMultiplier[k1]=commStrtYr;
                            }
                            else
                            {
                                if(plan_no==903)
                                {
                                    //commData[k1]=commStrtYr+","+commEndYr+ " Yr. ";
                                	commData[k1]=commStrtYr+"nd & "+commEndYr+ "rd year ";
                                    commMultiplier[k1]=commEndYr-commStrtYr+1;
                                    break;
                                }
                                if(commEndYr >= PPT){
                                    commEndYr=PPT;
                                }

                                if(commStrtYr == commEndYr)
                                {
                                    //commData[k1]=commStrtYr+" Yr.";
                                	commData[k1]=commStrtYr+" year";
                                    commMultiplier[k1]=1;
                                }else if(commEndYr-commStrtYr == 1)
                                {
                                    //commData[k1]=commStrtYr+","+commEndYr+ " Yr. ";
                                	//Changed by Pawan on 09-01-12 to fix bug.start
                                	//commData[k1]=commStrtYr+"nd & "+commEndYr+ "rd year ";
                                    //commMultiplier[k1]=commEndYr-commStrtYr+1;
                                	if(isFirstCommYr)
                                	{
	                                	commData[k1]=commStrtYr+"nd & "+commEndYr+ "rd year ";
	                                    commMultiplier[k1]=commEndYr-commStrtYr+1;
	                                    isFirstCommYr = false;
                                	}
                                	else
                                	{
                                		//commData[k1]=commStrtYr+"th & "+commEndYr+ "th year ";
	                                    //commMultiplier[k1]=commEndYr-commStrtYr+1;
                                		commData[k1]= getFormattedCommStr( commStrtYr, commEndYr, "&");
	                                    commMultiplier[k1]=commEndYr-commStrtYr+1;
                                	}
                                	//Changed by Pawan on 09-01-12 to fix bug.end
                                }
                                else
                                {
                                    //commData[k1]=commStrtYr+" to "+
                                        //commEndYr+" Yr.";
                                	//commData[k1]=commStrtYr+"th to "+ commEndYr+"th year";
                                	commData[k1] = getFormattedCommStr( commStrtYr, commEndYr, "to");
                                	commMultiplier[k1]=commEndYr-commStrtYr+1;
                                }

                            }
                      }
                      //final calculations
                      //Annual Premium
                      long annualPremium=0;
                      long annualPremium1=0;
                      long annualPremium2=0;
                      if(planMode.equals("All"))
                      {
                          if(planNumber == 186)
                          {
                              annualPremium1=validatePlans.yrlyPremium186_1;
                              annualPremium2=validatePlans.yrlyPremium186_sub;
                          }
                          else if(planNumber == 189)
                          {
                              annualPremium=Long.parseLong(validatePlan189.yrlyPremiumBudget);
                          }
                          else
                          {
                              annualPremium=validatePlans.yrlyPremium;
                          }
                      }
                      else if(planMode.equals("Yearly"))
                      {
                          if(planNumber == 186)
                          {
                              annualPremium1=validatePlans.yrlyPremium186_1;
                              annualPremium2=validatePlans.yrlyPremium186_sub;
                          }else if(planNumber == 189){
                              annualPremium=Long.parseLong(validatePlan189.yrlyPremiumBudget);
                          }else if(planNumber == 903){
                              annualPremium=validatePlan903.AnnualPrem;
                          }
                          else
                              annualPremium=validatePlans.yrlyPremium;

                      }
                      else if(planMode.equals("Half-Yearly"))
                      {
                          if(planNumber == 186)
                          {
                              annualPremium1=validatePlans.halfYrlyPremium186_1;
                              annualPremium2=validatePlans.halfYrlyPremium186_sub;
                          }else if(planNumber == 189){
                              annualPremium=Long.parseLong(validatePlan189.yrlyPremiumBudget);
                          }else if(planNumber == 903){
                              annualPremium=validatePlan903.AnnualPrem*2;
                          }else
                              annualPremium=validatePlans.halfYrlyPremium*2;
                      }
                      else if(planMode.equals("Quarterly"))
                      {
                          if(planNumber == 189){
                              annualPremium=Long.parseLong(validatePlan189.yrlyPremiumBudget);
                          }else if(planNumber == 903){
                              annualPremium=validatePlan903.AnnualPrem*4;
                          }else
                          annualPremium=validatePlans.quaterlyPermium*4;
                      }
                      else if(planMode.equals("Monthly"))
                      {
                          if(planNumber == 189){
                              annualPremium=Long.parseLong(validatePlan189.yrlyPremiumBudget);
                          }else if(planNumber == 903){
                              annualPremium=validatePlan903.AnnualPrem*12;
                          }else
                          annualPremium=validatePlans.monthlyPremium*12;
                      }
                      else if(planMode.equals("SSS"))
                      {
                          if(planNumber == 189){
                              annualPremium=Long.parseLong(validatePlan189.yrlyPremiumBudget);
                          }else
                           annualPremium=validatePlans.SSLPremium*12;
                      }

                      if(planNumber == 186)
                      {
                          commsssionDetails="Plan : "+planNumber+"  "+"PPT : "+PPT+"\n"+
                                                  "Annual Prem (1st Yr.): "+annualPremium1+"\n"+
                                                  "Annual Prem (Subsequent Yr.): "+annualPremium2+"\n";
                          bundle.putLong("annualPrem1stYr", annualPremium1);
                          bundle.putLong("annualPremSubseqYr", annualPremium2);
                      }
                      else if(planNumber == 903)
                      {
                            commsssionDetails="Plan : "+planNumber+"\n"+
                                                  "Annual Prem : "+annualPremium+"\n";
                            bundle.putLong("annualPrem", annualPremium);
                      }else
                      {
                          commsssionDetails="Plan : "+planNumber+"  "+"PPT : "+PPT+"\n"+
                                                  "Annual Prem : "+annualPremium+"\n";
                          //System.out.println("Commission Details :: " + annualPremium);
                          bundle.putLong("annualPrem", annualPremium);
                      }
                      	  String[] commArr = new String[strtPPT1];
                      	  
                          double totalBonusAmount=0;
                          for(int k1=0 ; k1<strtPPT1 ; k1++)
                          {
                              float bonusRate=Float.parseFloat(comm[strtPPT+k1][6]);
                              double commsssionWithYears=0;
                                if(k1 == 0)
                                {
                                    if(planNumber == 186)
                                    {
                                        annualPremium=annualPremium1;
                                    }
                                    commsssionWithYears =((commRate[k1])*(annualPremium/1000.0)*(commMultiplier[k1])/100);
                                    //commsssionDetails = commsssionDetails+commData[k1]+" Comm : "+
                                    commsssionDetails = commsssionDetails+commData[k1]+" : "+
                                            MathFunctions.concate((commRate[k1])*(annualPremium/1000.0)/100)+"\n";
                                    //commArr[k1] = commData[k1]+" Comm : "+ MathFunctions.concate((commRate[k1])*(annualPremium/1000.0)/100);
                                    commArr[k1] = commData[k1]+" : "+ MathFunctions.concate((commRate[k1])*(annualPremium/1000.0)/100);
                                    totalBonusAmount = commsssionWithYears*bonusRate/100;
                                    commsssionDetails = commsssionDetails+"Bonus Comm : "+MathFunctions.concate(totalBonusAmount)+"\n";
                                    bundle.putLong("bonusComm", MathFunctions.concate(totalBonusAmount) );
                                }
                                else
                                {
                                  if(planNumber == 186)
                                  {
                                        annualPremium=annualPremium2;
                                  }
                                  commsssionWithYears=((commRate[k1])*(annualPremium/1000.0)*(commMultiplier[k1])/100);
                                  //commsssionDetails=commsssionDetails+commData[k1]+" Comm : "+
                                  commsssionDetails=commsssionDetails+commData[k1]+" : "+
                                           MathFunctions.concate((commRate[k1])*(annualPremium/1000.0)/100)+"\n";
                                  //commArr[k1] = commData[k1]+" Comm : "+ MathFunctions.concate((commRate[k1])*(annualPremium/1000.0)/100);
                                  commArr[k1] = commData[k1]+" : "+ MathFunctions.concate((commRate[k1])*(annualPremium/1000.0)/100);
                                }
                                totalBonusAmount+=commsssionWithYears;
                          }
                          bundle.putStringArray("commission", commArr);
                          
                          if(planNumber != 903)
                          commsssionDetails+="\nTotal Comm During Policy Term : "+ MathFunctions.concate(totalBonusAmount);
                          bundle.putLong("totalComm", MathFunctions.concate(totalBonusAmount) );
                          //System.out.println("Commission Details:: "+commsssionDetails);
                          
                          bundle.putLong("premium", annualPremium );
                      //}
                       break;
               }
            }
        }
        //return commsssionDetails;
        showCommission(bundle );
	}
	
	private void showCommission( Bundle commDataBundle)
	{
		//setEditFieldData(R.id.commissionEditField, tempCommStr);
		
		int planName = commDataBundle.getInt("planNumber");
		long sa = commDataBundle.getLong("sa" );
		int term = commDataBundle.getInt("term");
		int ppt = commDataBundle.getInt("ppt");
		long premium = commDataBundle.getLong("premium");
		
		String[] commArr = commDataBundle.getStringArray("commission");
		
		setTextFieldData( R.id.commPlanName, "Commission Details for Plan No. "+String.valueOf(planName));
		setTextFieldData( R.id.commSA, String.valueOf(sa) );
		setTextFieldData( R.id.commTerm, String.valueOf(term) );
		setTextFieldData( R.id.commPPT, String.valueOf(ppt) );
        
		if( planName == 189 )
		{
			long premium1 = commDataBundle.getLong("annualPrem");
            
            long bonus = commDataBundle.getLong("bonusComm");
			long totalComm = commDataBundle.getLong("totalComm");
			
			//System.out.println("planName is "+planName+" bonus is : "+bonus);
			////System.out.println("commArr[0] is "+commArr[0]+" commArr[1] is : "+commArr[1]);
			
			setTextFieldData( R.id.commPremiumData1, String.valueOf(premium1) );
			
			removeField( R.id.commPremiumLabelRow2 );
			removeField(R.id.commTermRow);
			//removeField(R.id.commPPTRow);
			removeField(R.id.commSARow);
			
			commGray=true;
			setTextFieldData( R.id.firstCommData, commArr[0].substring( commArr[0].indexOf(":")+1, commArr[0].length() ) );
			TableRow t = (TableRow) findViewById(R.id.comm1stYrRow);				
		    t.setBackgroundResource(R.color.gray);
		    
		    setBackgroundReturnsTableRow(R.id.commBonusRow);
		    setTextFieldData( R.id.commBonus, "Bonus" );
			setTextFieldData( R.id.commBonusData, String.valueOf(bonus) );

			removeField(R.id.comm2ndRow);
			removeField(R.id.comm3rdRow);
			
			setBackgroundReturnsTableRow(R.id.totalCommRecRow);
			setTextFieldData( R.id.totalCommData, String.valueOf(totalComm) );
		}
		else if( planName == 903 )
        {
            long premium1 = commDataBundle.getLong("annualPrem");
            
            long bonus = commDataBundle.getLong("bonusComm");
			long totalComm = commDataBundle.getLong("totalComm");
			
			//System.out.println("planName is "+planName+" bonus is : "+bonus);
			//System.out.println("commArr[0] is "+commArr[0]+" commArr[1] is : "+commArr[1]);
			
			setTextFieldData( R.id.commPremiumData1, String.valueOf(premium1) );
			
			removeField( R.id.commPremiumLabelRow2 );
			removeField(R.id.commTermRow);
			removeField(R.id.commPPTRow);
			removeField(R.id.commSARow);
			
			commGray=true;
			setTextFieldData( R.id.firstCommData, commArr[0].substring( commArr[0].indexOf(":")+1, commArr[0].length() ) );
			TableRow t = (TableRow) findViewById(R.id.comm1stYrRow);				
		    t.setBackgroundResource(R.color.gray);
		    
		    setBackgroundReturnsTableRow(R.id.commBonusRow);
		    setTextFieldData( R.id.commBonus, "Bonus" );
			setTextFieldData( R.id.commBonusData, String.valueOf(bonus) );
			
			setBackgroundReturnsTableRow(R.id.comm2ndRow);
			setTextFieldData( R.id.secondComm, commArr[1].substring( 0, commArr[1].indexOf(":") )  );
			setTextFieldData( R.id.secondCommData, commArr[1].substring( commArr[1].indexOf(":")+1, commArr[1].length() )  );
			
			removeField(R.id.comm3rdRow);
			removeField(R.id.totalCommRecRow);
        }
		else if( planName == 186 )
        {
            long premium1 = commDataBundle.getLong("annualPrem1stYr");
            long premium2 = commDataBundle.getLong("annualPremSubseqYr");
            
            long bonus = commDataBundle.getLong("bonusComm");
			long totalComm = commDataBundle.getLong("totalComm");
			
			//System.out.println("planName is "+planName+" ppt is : "+ppt+" bonus is : "+bonus);
			//System.out.println("commArr[0] is "+commArr[0]+" commArr[1] is : "+commArr[1]);
			
			setTextFieldData( R.id.commPremiumData1, String.valueOf(premium1) );
			setTextFieldData( R.id.commPremiumData2, String.valueOf(premium2) );
			
			commGray=true;
			setTextFieldData( R.id.firstCommData, commArr[0].substring( commArr[0].indexOf(":")+1, commArr[0].length() ) );
			TableRow t = (TableRow) findViewById(R.id.comm1stYrRow);				
		    t.setBackgroundResource(R.color.gray);
		    
		    setBackgroundReturnsTableRow(R.id.commBonusRow);
		    setTextFieldData( R.id.commBonus, "Bonus" );
			setTextFieldData( R.id.commBonusData, String.valueOf(bonus) );
			
			setBackgroundReturnsTableRow(R.id.comm2ndRow);
			setTextFieldData( R.id.secondComm, commArr[1].substring( 0, commArr[1].indexOf(":") )  );
			setTextFieldData( R.id.secondCommData, commArr[1].substring( commArr[1].indexOf(":")+1, commArr[1].length() )  );
			
			removeField(R.id.comm3rdRow);
			
			setBackgroundReturnsTableRow(R.id.totalCommRecRow);
			setTextFieldData( R.id.totalCommData, String.valueOf(totalComm) );
        }
        else if( commArr != null ) // All mode
		{
			long bonus = commDataBundle.getLong("bonusComm");
			long totalComm = commDataBundle.getLong("totalComm");
			
			//System.out.println("planName is "+planName+" ppt is : "+ppt+" bonus is : "+bonus);
			////System.out.println("commArr[0] is "+commArr[0]+" commArr[1] is : "+commArr[1]+" commArr[2] is : "+commArr[2]);
			
			setTextFieldData( R.id.commPremiumData1, String.valueOf(premium) );
			removeField(R.id.commPremiumLabelRow2);
			
			commGray=true;
			setTextFieldData( R.id.firstCommData, commArr[0].substring( commArr[0].indexOf(":")+1, commArr[0].length() ) );
			TableRow t = (TableRow) findViewById(R.id.comm1stYrRow);				
		    t.setBackgroundResource(R.color.gray);
		    
		    setBackgroundReturnsTableRow(R.id.commBonusRow);
		    setTextFieldData( R.id.commBonus, "Bonus" );
			setTextFieldData( R.id.commBonusData, String.valueOf(bonus) );
			
			setBackgroundReturnsTableRow(R.id.comm2ndRow);
			setTextFieldData( R.id.secondComm, commArr[1].substring( 0, commArr[1].indexOf(":") )  );
			setTextFieldData( R.id.secondCommData, commArr[1].substring( commArr[1].indexOf(":")+1, commArr[1].length() )  );
			
			if( commArr.length >= 3 )
			{
				setBackgroundReturnsTableRow(R.id.comm3rdRow);
				setTextFieldData( R.id.thirdComm, commArr[2].substring( 0, commArr[2].indexOf(":") )   );
				setTextFieldData( R.id.thirdCommData, commArr[2].substring( commArr[2].indexOf(":")+1, commArr[2].length() )  );
			}
			else
			{
				removeField(R.id.comm3rdRow);
			}
			setBackgroundReturnsTableRow(R.id.totalCommRecRow);
			setTextFieldData( R.id.totalCommData, String.valueOf(totalComm) );
		}
		else if( commDataBundle.getLong("singlePrem") > 0 )
		{
			long singlePrem = commDataBundle.getLong("singlePrem");
			long commReceive = commDataBundle.getLong("commReceivable");
			
			setTextFieldData( R.id.commPremiumLabel1, "Premium" );
			
			setTextFieldData( R.id.commPremiumData1, String.valueOf(singlePrem) );
			
			commGray=true;
			setTextFieldData( R.id.firstCommData, String.valueOf(commReceive) );
			TableRow t = (TableRow) findViewById(R.id.comm1stYrRow);				
		    t.setBackgroundResource(R.color.gray);
		    
	        //setTextFieldData( R.id.firstCommData, String.valueOf(commReceive) );

		    removeField(R.id.commPremiumLabelRow2);
	        removeField(R.id.commBonusRow);
	        removeField(R.id.comm2ndRow);
	        removeField(R.id.comm3rdRow);
	        removeField(R.id.totalCommRecRow);
		}

	}
	
	
	public void setTextFieldData(int editTextId,String value){
		try {
			TextView textField=(TextView)findViewById(editTextId);
			if(value!=null && !value.equals("")){
				textField.setText(value);
			}
		} catch (Exception e) {
			e.printStackTrace();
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
	
	private void removeField(int id)
	{
		View v=findViewById(id);
		if(v!=null)
		{
			v.setVisibility(View.GONE);
		}
	}
	
	private void setBackgroundReturnsTableRow(int tabletow) 
	{
		if(commGray==true)
		{
			commGray=false;			
			TableRow t = (TableRow) findViewById(tabletow);		
			t.setBackgroundResource(R.color.skyBlue); 
		}else
		{
			commGray=true;
			//findViewById(R.id.termRiderTableTow).setBackgroundColor(R.color.gray);
			TableRow t = (TableRow) findViewById(tabletow);
		    t.setBackgroundResource(R.color.gray); 
		}		
		//System.out.println("commGray " + commGray);
	}
	
	private String getFormattedCommStr( int commStrtYr, int commEndYr, String separator )
	{
		String strFormatted = "";
		
		String commStrtYrStr = String.valueOf( commStrtYr );
		String commEndYrStr = String.valueOf( commEndYr );
		
		String lastCharStr = commEndYrStr.substring( commEndYrStr.length() - 1, commEndYrStr.length());
		
		//System.out.println("lastCharStr is : "+lastCharStr);
		if( commEndYr > 10 && commEndYr < 20 )
		{
			strFormatted = commStrtYrStr+"th "+separator+" "+commEndYrStr+ "th year ";
		}
		else if( lastCharStr.equals("1") )
		{
			strFormatted = commStrtYrStr+"th "+separator+" "+commEndYrStr+ "st year ";
		}
		else if( lastCharStr.equals("2") )
		{
			strFormatted = commStrtYrStr+"th "+separator+" "+commEndYrStr+ "nd year ";
		}
		else if( lastCharStr.equals("3") )
		{
			strFormatted = commStrtYrStr+"th "+separator+" "+commEndYrStr+ "rd year ";
		}
		else
		{
			strFormatted = commStrtYrStr+"th "+separator+" "+commEndYrStr+ "th year ";
		}
		//System.out.println("strFormatted is : "+strFormatted);
		return strFormatted;
		
	}
}
