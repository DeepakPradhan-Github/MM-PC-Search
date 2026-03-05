package com.datacom.wholeLife;

import com.datacom.mmpc.validatePlans;
import com.datacom.mmpc.MathFunctions;
import com.datacom.mmpc.UserDetails;

public class plan2_5
{
    private validatePlans mAppMIDlet;
    private String rs;       
    private final int ylyBonusCode;
    private final int termBonusCode;  
    private int mAge;
    private int mPPT;
    private int mTerm;
    private long mSA;   
    private String mMode;
    private String mReturns;
//    private String mMediReq;
    private double yearly_rebate;
    private double halfyearly_rebate;   
    private double rsum;
    private double premiumRate;
    private long yprem;
    private long hprem;
    private long qprem;
    private long mprem;
    private long pprem;
//    private MedicalReqment mMedicalReqment;
    private int mDabSum;
//    private UserDetails mUserDetails;
    private String mResultStr;
    private int flag;
    private double sum;
    public final String filename2;
    public final String filename5;
    private int mPlan;
    private String title;


    public plan2_5(validatePlans midlet)
    {
        mAppMIDlet = midlet; 
        this.ylyBonusCode=1;
        this.termBonusCode=1;
        this.filename2="props/Whole Life Plans/plan2/plan2.txt";
        this.filename5="props/Whole Life Plans/plan5/plan5_";
    }

   public String prem2_5(UserDetails userDetails)
   {
//         mUserDetails=userDetails;
      
         mAge=Integer.parseInt((String)userDetails.get(UserDetails.DATE_OF_BIRTH));
         mPlan=Integer.parseInt((String)userDetails.get(UserDetails.PLAN));
         mPPT=Integer.parseInt((String)userDetails.get(UserDetails.PPT));
         mTerm=Integer.parseInt((String)userDetails.get(UserDetails.TERM));
         mSA=Long.parseLong((String)userDetails.get(UserDetails.SUM_ASSURED));
         mDabSum=Integer.parseInt((String)userDetails.get(UserDetails.DABSUM));       
         mMode=(String)userDetails.get(UserDetails.MODE);
         mReturns=(String)userDetails.get(UserDetails.CALCULATERETURNS);
//         mMediReq=(String)userDetails.get(UserDetails.MEDICALREQUIREMENT);
         mResultStr=(String)userDetails.get(UserDetails.RESULTSTRING);

         this.yearly_rebate = 3.0D;
         this.halfyearly_rebate = 1.5D;

         this.rsum=validatePlans.getHighSumRebate(mSA);

         if(mPlan == 2){
            title=" under WHOLE LIFE WITH PROFITS PLAN (Plan No.-2) for SA:";
            premiumRate=mAppMIDlet.premiumRateAgeWise(Integer.toString(mAge),Integer.toString(mTerm),Integer.toString(mPPT)
                 ,filename2);
         }else if(mPlan == 5){
            title=" under LTD. PAYMENT WHOLE LIFE WITH PROFITS PLAN (Plan No.-5) for SA:";
            premiumRate=mAppMIDlet.premiumRate(Integer.toString(mAge),Integer.toString(mTerm),Integer.toString(mPPT)
                 ,"props/Whole Life Plans/plan5/plan5_"+Integer.toString(mAge)+".txt");  
         }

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
            getAllriders();
            return "Yly- Rs." + yprem;
        }else if(mMode.equals("Half-Yearly"))
        {
             hprem=MathFunctions.concate(mAppMIDlet.getHalfYearly(sum,premiumRate,halfyearly_rebate,rsum),flag);
             getAllriders();
             return  "Hly- Rs." + hprem;
        }else if(mMode.equals("Quarterly"))
        {
            qprem=MathFunctions.concate(mAppMIDlet.getQuarterly(sum,premiumRate,rsum),flag);
            getAllriders();
            return "Qly- Rs." + qprem;
        }else if(mMode.equals("Monthly"))
        {
            mprem=MathFunctions.concate(mAppMIDlet.getMonthly(sum,premiumRate,rsum),flag);
            getAllriders();
            return  "Mly- Rs." + mprem;
        }else if(mMode.equals("SSS"))
        {
            pprem=MathFunctions.concate(mAppMIDlet.getSSS(sum,premiumRate,rsum),flag);
            getAllriders();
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

  private void getPremiumForAll()
  {
     if(mMode.equals("All"))
     {
         this.yprem=MathFunctions.concate(mAppMIDlet.getYearly(sum,premiumRate,yearly_rebate,rsum),flag);
         this.hprem=MathFunctions.concate(mAppMIDlet.getHalfYearly(sum,premiumRate,halfyearly_rebate,rsum),flag);
         this.qprem=MathFunctions.concate(mAppMIDlet.getQuarterly(sum,premiumRate,rsum),flag);
         this.mprem=MathFunctions.concate(mAppMIDlet.getMonthly(sum,premiumRate,rsum),flag);
         this.pprem=MathFunctions.concate(mAppMIDlet.getSSS(sum,premiumRate,rsum),flag);

         getAllriders();
     }
  }

  private void displayPremium()
  {
       if(mMode.equals("All"))
        {            
            if(mPPT != 1)
            {
                this.rs = mAppMIDlet.getResult() + title  + mAppMIDlet.getFields() + mResultStr + "\n" + "Yly- Rs. " + this.yprem + "\n" + "Hly- Rs." + this.hprem + "\n" + "Qly- Rs." + this.qprem + "\n" + "Mly- Rs." + this.mprem + "\n" + "SSS- Rs." + this.pprem + "\n" ;
            }
        }else
        {
            String modePrem=getModePremium();
           
            this.rs = mAppMIDlet.getResult() +  title + mAppMIDlet.getFields() + mResultStr + "\n" + modePrem + "\n";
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
             int term_end=0;
             if(mPlan == 2){
                term_end=mAge+mTerm;
             }else if(mPlan == 5){
                term_end=mAge+(80-mAge);
             }
             long bonus = mAppMIDlet.getBonus(ylyBonusCode);
             long FAB = mAppMIDlet.getTermBonus(termBonusCode);

             long totalBonus=bonus + FAB;

             long total=mSA + totalBonus;
             if (FAB > 0)
             {
             this.rs=this.rs+"\n"+"Appr. Rtns at Age "+ term_end + "\n"+"SA- "+mSA+ "\n"+ "Bonus- "+bonus+ "\nFAB- " + FAB +"\n"+ "Total- " + total;
             }
             else
             {
             this.rs=this.rs+"\n"+"Appr. Rtns at Age "+ term_end + "\n"+"SA- "+mSA+ "\n"+ "Bonus- "+ bonus + "\n"+ "Total- " + total;
             }
             
             validatePlans.termEnd=term_end;
             validatePlans.bonus=bonus;
             validatePlans.fab=FAB;
             validatePlans.totalBonus=total;
       }
  }

//  private void displayMediReqments()
//  {
//       if(mMediReq.equals("Yes"))
//       {
//             mMedicalReqment = new MedicalReqment(mUserDetails,mAppMIDlet);
//            this.rs=this.rs + mMedicalReqment.calcMedicalReqment(mAppMIDlet.getPremiumPaid(mMode));
//       }
//  }
   private void getAllriders()
   {
      if(!(Integer.toString(mDabSum).equals("0")))
      {
          long[] d=mAppMIDlet.getDABRate1(mDabSum);
          this.yprem =this.yprem +d[0];
          this.hprem =this.hprem + d[1];
          this.qprem =this.qprem + d[2];
          this.mprem =this.mprem + d[3];
          this.pprem =this.pprem + d[4];
      }
      checkResult();
   }
}