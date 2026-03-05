package com.datacom.special;

import com.datacom.mmpc.validatePlans;
import com.datacom.mmpc.MathFunctions;
import com.datacom.mmpc.UserDetails;

public class plan167
{   
    private final int ylyBonusCode;
    private final int termBonusCode;    
    private int GARate;    
    private long yprem;
    private long hprem;    
    private int mAge;
    private int mPPT;
    private int mTerm;
    private long mSA;    
    private String mMode;
//    private String mMediReq;
    private double yearly_rebate;
    private double halfyearly_rebate;
    private double  rsum;
    private final validatePlans mAppMIDlet;
    private String rs;
    private int GAterm;
    private long GAmount;
//    private MedicalReqment mMedicalReqment;
    private double Rebate;
    private double premiumRate;
    private long qprem;
    private long mprem;
    private String mReturns;
//    private UserDetails mUserDetails;
    private String mResultStr;
    private int flag;
    private double sum;
    public final String filename167;

     public plan167(validatePlans midlet)
     {
        mAppMIDlet = midlet;        
        this.ylyBonusCode=12;
        this.termBonusCode=0;      
        this.GARate=50;
        this.filename167="props/Special Plans/plan167/plan167_";
     }

     public String prem167(UserDetails userDetails)
    {
//         mUserDetails=userDetails;
         mAge=Integer.parseInt((String)userDetails.get(UserDetails.DATE_OF_BIRTH));
         mPPT=Integer.parseInt((String)userDetails.get(UserDetails.PPT));
         mTerm=Integer.parseInt((String)userDetails.get(UserDetails.TERM));
         mSA=Long.parseLong((String)userDetails.get(UserDetails.SUM_ASSURED));        
         mMode=(String)userDetails.get(UserDetails.MODE);
//         mMediReq=(String)userDetails.get(UserDetails.MEDICALREQUIREMENT);
         mReturns=(String)userDetails.get(UserDetails.CALCULATERETURNS);
         mResultStr=(String)userDetails.get(UserDetails.RESULTSTRING);

         this.GAterm=5;
         this.GARate=50;      
         this.GAmount=MathFunctions.normalround(GARate*GAterm*((mSA/1000.0D)/1000.0D)) ;
         this.GAmount=Long.parseLong(Long.toString(GAmount)+"000");

         this.yearly_rebate = 2.0D;
         this.halfyearly_rebate = 1D;

         getHighSumRebate();

         premiumRate=mAppMIDlet.premiumRate(Integer.toString(mAge),Integer.toString(mTerm),Integer.toString(mPPT)
                 ,"props/Special Plans/plan167/plan167_"+Integer.toString(mAge)+".txt");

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
            yprem=MathFunctions.concate(mAppMIDlet.getYearly(sum,premiumRate,yearly_rebate,rsum),flag);         
            checkResult();
            return "Yly- Rs." + yprem;
        }else if(mMode.equals("Half-Yearly"))
        {
             hprem=MathFunctions.concate(mAppMIDlet.getHalfYearly(sum,premiumRate,halfyearly_rebate,rsum),flag);
             checkResult();
             return  "Hly- Rs." + hprem;
        }else if(mMode.equals("Quarterly"))
        {
            qprem=MathFunctions.concate(mAppMIDlet.getQuarterly(sum,premiumRate,rsum),flag);
            checkResult();
            return "Qly- Rs." + qprem;
        }else if(mMode.equals("Monthly"))
        {
            this.mprem = MathFunctions.concate((sum / 1000.0D * premiumRate  / 12.0D - this.rsum / 12.0D),flag);
            checkResult();
            return  "Mly- Rs." + mprem;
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
   }

   private void getPremiumForAll()
   {
       if(mMode.equals("All"))
      {
         this.yprem=MathFunctions.concate(mAppMIDlet.getYearly(sum,premiumRate,yearly_rebate,rsum),flag);
         this.hprem=MathFunctions.concate(mAppMIDlet.getHalfYearly(sum,premiumRate,halfyearly_rebate,rsum),flag);
         this.qprem=MathFunctions.concate(mAppMIDlet.getQuarterly(sum,premiumRate,rsum),flag);
         this.mprem =MathFunctions.concate((sum / 1000.0D * premiumRate  / 12.0D - this.rsum / 12.0D),flag);
      }
   }

   private void displayPremium()
   {
       if(mMode.equals("All"))
        {
            checkResult();
            if (mPPT != 1)
            {
                this.rs = mAppMIDlet.getResult() +  " under JEEVAN PRAMUKH PLAN (Plan No.-167) for SA:"+ mAppMIDlet.getFields()+ mResultStr + "\n" + "Yly- Rs." + this.yprem + "\n" + "Hly- Rs." + this.hprem + "\n" + "Qly- Rs." + this.qprem + "\n" + "Mly- Rs." + this.mprem + "\n"  ;
            }
        }else
        {
            String modePrem=getModePremium();
            
            this.rs =mAppMIDlet.getResult()+  " under JEEVAN PRAMUKH PLAN (Plan No.-167) for SA:" + mAppMIDlet.getFields() + mResultStr + "\n"+ modePrem+"\n";
        }
       validatePlans.yrlyPremium=this.yprem;
       validatePlans.halfYrlyPremium=this.hprem;
       validatePlans.quaterlyPermium=this.qprem;
       validatePlans.monthlyPremium=this.mprem;
   }

//   private void displayMediReqments()
//   {
//        if(mMediReq.equals("Yes"))
//        {
//             mMedicalReqment = new MedicalReqment(mUserDetails,mAppMIDlet);
//            this.rs=this.rs + mMedicalReqment.calcMedicalReqment(mAppMIDlet.getPremiumPaid(mMode));
//        }
//   }

    private void getHighSumRebate()
    {
        this.Rebate=0.0;
        this.rsum=0.0;

         if(mSA >= 5000001)
         {
             if(mSA >= 10000000)
             {
                this.Rebate = 0.5D;
                this.rsum = (((mSA/1000) / 1000) * this.Rebate);
             }else
             {
                this.Rebate = 0.5D;
                this.rsum = (mSA / 1000 * this.Rebate);
             }
         }else
         {
             this.rsum = 0D;
         }
    }

    private void displayReturns()
    {
         if(mReturns.equals("Yes"))
         {
              int term_end=mAge+mTerm;

             long totalBonus=mAppMIDlet.getBonus(ylyBonusCode)+ mAppMIDlet.getTermBonus(termBonusCode);
             long total=mSA+ totalBonus+GAmount;
             this.rs=this.rs+"\n"+"Appr. Rtns at Age " +term_end ;
             this.rs=this.rs+"\n"+"SA- "+mSA+ "\n"+"GA- "+ this.GAmount+"\n"+ "Bonus- "+ totalBonus+ "\n"+ "Total- "+ total+ " + LA";
             
             validatePlans.termEnd=term_end;
             validatePlans.bonus=GAmount;
             validatePlans.fab=totalBonus;
             validatePlans.totalBonus=total;
         }
    }    
}

