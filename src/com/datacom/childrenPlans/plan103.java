package com.datacom.childrenPlans;

import java.util.Vector;

import com.datacom.mmpc.validatePlans;
import com.datacom.mmpc.MathFunctions;
import com.datacom.mmpc.UserDetails;

public class plan103
{  
    private final String[][] SB103;
    private final int maturitySA;
    private final int ylyBonusCode;
    private final int termBonusCode;
    private final String type;   
    private int mAge;    
    private int mPPT;
    private int mTerm;
    private long mSA;
    private int mDabSum;    
    private String mMode;
    private String mReturns;
    private String mMediReq;
    private String[] SBYear;
    private String[] SBRate;
    private double yearly_rebate;
    private double halfyearly_rebate;    
    private double rsum;
    private double premiumRate;
    private long yprem;
    private long hprem;
    private long qprem;
    private long mprem;
    private long pprem;
    private String rs;
//    private MedicalReqment mMedicalReqment;
//    private UserDetails mUserDetails;
    private String mResultStr;
    public final String filename103;
    private int flag;
    private double sum;
	//public String filename103;
	private validatePlans mappMIDlet;	

    public plan103(validatePlans childernPlan)
    {    	
    	this.mappMIDlet=childernPlan;
        this.SB103=new String[][]
        {
            {"3","25"}, {"2","25"},  {"1","25"},
        };
        this.maturitySA=25;
        this.ylyBonusCode=2;
        this.termBonusCode=1;
        this.type="C";
        this.filename103="props/Children Plans/plan103/plan103_";
    }   
    public String prem103(UserDetails userDetails)
    {
      //   mUserDetails= userDetails;
         mAge=Integer.parseInt((String)userDetails.get(UserDetails.DATE_OF_BIRTH));
         mPPT=Integer.parseInt((String)userDetails.get(UserDetails.PPT));
         mTerm=Integer.parseInt((String)userDetails.get(UserDetails.TERM));         
         mSA=Long.parseLong((String)userDetails.get(UserDetails.SUM_ASSURED));
         mDabSum=Integer.parseInt((String)userDetails.get(UserDetails.DABSUM));        
         mMode=(String)userDetails.get(UserDetails.MODE);
         mReturns=(String)userDetails.get(UserDetails.CALCULATERETURNS);
//       mMediReq=(String)userDetails.get(UserDetails.MEDICALREQUIREMENT);
         mResultStr=(String)userDetails.get(UserDetails.RESULTSTRING);

         getSBYrRate();
        
         this.yearly_rebate = 3.0D;
         this.halfyearly_rebate = 1.5D;

         this.rsum=validatePlans.getHighSumRebate(mSA);
   
         premiumRate=mappMIDlet.premiumRate(Integer.toString(mAge),Integer.toString(mTerm),Integer.toString(mPPT),"props/Children Plans/plan103/plan103_"+Integer.toString(mAge)+".txt");

         if(mSA>=10000000)
         {
            flag = 0;
            sum = (mSA/1000.0D);
         }else
         {
            flag = 1;
            sum = mSA;
         }
         getPremiumForAll();

         displayPremium();

         displayReturns();

//         displayMediReqments();
         
         return this.rs;
   }

   public String getModePremium()
   {
        if(mMode.equals("Yearly"))
        {
            yprem=MathFunctions.concate(mappMIDlet.getYearly(sum,premiumRate,yearly_rebate,rsum),flag);
            getAllRiders();          
            return "Yly- Rs." + yprem;
        }else if(mMode.equals("Half-Yearly"))
        {
             hprem=MathFunctions.concate(mappMIDlet.getHalfYearly(sum,premiumRate,halfyearly_rebate,rsum),flag);
             getAllRiders();            
             return  "Hly- Rs." + hprem;
        }else if(mMode.equals("Quarterly"))
        {
            qprem=MathFunctions.concate(mappMIDlet.getQuarterly(sum,premiumRate,rsum),flag);
            getAllRiders();          
            return "Qly- Rs." + qprem;
        }else if(mMode.equals("Monthly"))
        {
            mprem=MathFunctions.concate(mappMIDlet.getMonthly(sum,premiumRate,rsum),flag);
            getAllRiders();          
            return  "Mly- Rs." + mprem;
        }else if(mMode.equals("SSS"))
        {
            pprem=MathFunctions.concate(mappMIDlet.getSSS(sum,premiumRate,rsum),flag);
            getAllRiders();            
            return  "SSS- Rs." + pprem;
        }
         return "";
   }  

   public void checkResult()
   {
        if(this.yprem<1200){
            this.yprem=1200;
        }
        if(this.hprem<600){
            this.hprem=600;
        }
        if(this.qprem<300){
            this.qprem=300;
        }
        if(this.mprem<75){
            this.mprem=75;
        }
         if(this.pprem<75){
        this.pprem=75;
        }
   }

    private void getSBYrRate()
    {
         this.SBYear=new String[SB103.length];
         for(int i=0;i<SB103.length;i++)
         {
            SBYear[i]= SB103[i][0];
         }
         this.SBRate=new String[SB103.length];
         for(int i=0;i<SB103.length;i++)
         {
            SBRate[i]= SB103[i][1];
         }
    }

    private void getPremiumForAll()
    {
        if(mMode.equals("All"))
         {
             this.yprem=MathFunctions.concate(mappMIDlet.getYearly(sum,premiumRate,yearly_rebate,rsum),flag);
             this.hprem=MathFunctions.concate(mappMIDlet.getHalfYearly(sum,premiumRate,halfyearly_rebate,rsum),flag);
             this.qprem=MathFunctions.concate(mappMIDlet.getQuarterly(sum,premiumRate,rsum),flag);
             this.mprem=MathFunctions.concate(mappMIDlet.getMonthly(sum,premiumRate,rsum),flag);
             this.pprem=MathFunctions.concate(mappMIDlet.getSSS(sum,premiumRate,rsum),flag);
             getAllRiders();          
         }
    }

    private void displayPremium()
    {
        if (mMode.equals("All"))
         {           
            if (mPPT != 1)
            {
                this.rs = mappMIDlet.getResult() +  " under JEEVAN CHHAYA PLAN (Plan No.-103) for SA:" +
                          mappMIDlet.getFields()+ mResultStr + "\n"+ "Yly- Rs." + this.yprem + "\n" +
                          "Hly- Rs." + this.hprem + "\n" + "Qly- Rs." + this.qprem + "\n" + "Mly- Rs." +
                          this.mprem + "\n" + "SSS- Rs." + this.pprem + "\n" ;             
            }
         }else
         {
            String modePrem=getModePremium();
            
            this.rs =  mappMIDlet.getResult() + " under JEEVAN CHHAYA PLAN (Plan No.-103) for SA:" + mappMIDlet.getFields()+ mResultStr + "\n"+modePrem + "\n" ;
         }
        validatePlans.yrlyPremium=this.yprem;
        validatePlans.halfYrlyPremium=this.hprem;
        validatePlans.quaterlyPermium=this.qprem;
        validatePlans.monthlyPremium=this.mprem;
        validatePlans.SSLPremium=this.pprem;

    }

    private void displayReturns()
    {
        if(mReturns.equals("Yes"))
         {
             int term_end=mAge+mTerm;
             Vector v= new Vector();
             v = (Vector) mappMIDlet.getSB(1,type,SBYear,SBRate);            
             this.rs=this.rs+"\n"+"Appr. Rtns as per Age " ;
             for(int i=0;i<SB103.length*2;i++)
             {
                this.rs=this.rs+"\n"+ v.elementAt(i) + " at Age " + v.elementAt(i+1);
                i++;
             }
             long Bonus = mappMIDlet.getBonus(ylyBonusCode);
             long FAB = mappMIDlet.getTermBonus(termBonusCode);
             long totalBonus=Bonus+FAB;

             this.rs=this.rs+"\n"+ ((maturitySA*((mSA)/100))+totalBonus)+" at age " + term_end+ " as Maturity ( Incl. Bonus- " + Bonus + " FAB- " + FAB + " )";
             
             validatePlans.termEnd=term_end;
             validatePlans.bonus=Bonus;
             validatePlans.fab=FAB;
             validatePlans.maturityAmt=((maturitySA*((mSA)/100))+totalBonus);
             validatePlans.sb=v;
          
         }
    }
//
//    private void displayMediReqments()
//    {
//        if(mMediReq.equals("Yes"))
//         {
//             mMedicalReqment = new MedicalReqment(mUserDetails,mappMIDlet);
//             this.rs=this.rs + mMedicalReqment.calcMedicalReqment(mappMIDlet.getPremiumPaid(mMode));
//         }
//    }
    private void getAllRiders()
    {
        if(!(Integer.toString(mDabSum).equals("0")))
        {
           long[] d=mappMIDlet.getDABRate1(mDabSum);
           this.yprem =this.yprem + d[0];
           this.hprem =this.hprem + d[1];
           this.qprem =this.qprem + d[2];
           this.mprem =this.mprem + d[3];
           this.pprem =this.pprem + d[4];
        }
        checkResult();
    }
}

