package com.datacom.endowment;

import com.datacom.mmpc.validatePlans;
import com.datacom.mmpc.MathFunctions;
import com.datacom.mmpc.UserDetails;

/**
 *
 * @author smitad
 */
public class plan14_48
{    
    private validatePlans mAppMIDlet;
    private int ylyBonusCode;
    private final int termBonusCode;
    private String rs;
    private String mMode;
    private String mReturns;
  //  private String mMediReq;
    private int mDabSum;    
    private double rsum;
    private double yearly_rebate;
    private double halfyearly_rebate;
    private double premiumRate;
    private int mAge;
    private int mPPT;
    private int mTerm;
    private long mSA;   
    private int mTermRiderSA;
    private int mCIRSA;
    private String mPWBRider;  
    private double PWBRate;
    private long dabSUMY,dabSUMH,dabSUMQ,dabSUMM,dabSUMP; 
    private long yprem;
    private long hprem;
    private long qprem;
    private long mprem;
    private long pprem;
    private long sprem;  
  //  private MedicalReqment mMedicalReqment;
   // public int pwbtable;
  //  private UserDetails mUserDetails;
    private String mResultStr;  
    private int flag;
    private double sum;
    private long TrPremY,TrPremH,TrPremQ,TrPremM,TrPremP,TrPremS;
    private long CIRPremY,CIRPremH,CIRPremQ,CIRPremM,CIRPremP,CIRPremS;
    private long PwbPremY,PwbPremH,PwbPremQ,PwbPremM,PwbPremP;
    private int mPlan;
    public final String filename14;
    public final String filename48;
    private String title;

    public plan14_48(validatePlans childrenplans)
    {
      mAppMIDlet = childrenplans; 
      this.termBonusCode=1; 
      this.filename48="props/Endowment Plans/plan48/plan48_";
      this.filename14="props/Endowment Plans/plan14/plan14_";
    }

    public String prem14_48(UserDetails userDetails)
    {
       //  mUserDetails=userDetails;
         mAge=Integer.parseInt((String)userDetails.get(UserDetails.DATE_OF_BIRTH));
         mPlan=Integer.parseInt((String)userDetails.get(UserDetails.PLAN));
         mPPT=Integer.parseInt((String)userDetails.get(UserDetails.PPT));        
         mTerm=Integer.parseInt((String)userDetails.get(UserDetails.TERM));
         mSA=Long.parseLong((String)userDetails.get(UserDetails.SUM_ASSURED));
         mDabSum=Integer.parseInt((String)userDetails.get(UserDetails.DABSUM));         
         mMode=(String)userDetails.get(UserDetails.MODE);
         mReturns=(String)userDetails.get(UserDetails.CALCULATERETURNS);
      //   mMediReq=(String)userDetails.get(UserDetails.MEDICALREQUIREMENT);
         mTermRiderSA=Integer.parseInt((String)userDetails.get(UserDetails.TERMRIDERSA));
         mCIRSA=Integer.parseInt((String)userDetails.get(UserDetails.CIRSA));
         mPWBRider=(String)userDetails.get(UserDetails.PWBRIDER);        

         this.yearly_rebate = 3.0D;
         this.halfyearly_rebate = 1.5D;         
        
         PWBRate=Double.parseDouble((String)userDetails.get(UserDetails.PWBRIDERRATE));

         if(mPlan==14)
         {
              title=" under ENDOWMENT WITH PROFIT PLAN (Plan No.-14) for SA:";
             // this.pwbtable=2;
              this.ylyBonusCode=2;
              premiumRate=mAppMIDlet.premiumRate(Integer.toString(mAge),Integer.toString(mTerm),Integer.toString(mPPT),filename14+Integer.toString(mAge)+".txt");
         }else if(mPlan==48)
         {
             title=" under LIMITED PAYEMENT ENDOWMENT WITH PROFIT PLAN (Plan No.-48) for SA:";
           //  this.pwbtable=3;
             this.ylyBonusCode=5;
            premiumRate=mAppMIDlet.premiumRate(Integer.toString(mAge),Integer.toString(mTerm),Integer.toString(mPPT),(filename48+Integer.toString(mAge)+".txt"));
         }

         mResultStr=(String)userDetails.get(UserDetails.RESULTSTRING);
         this.rsum=validatePlans.getHighSumRebate(mSA);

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

        return rs;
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

             if(mPlan==48)
             {
                 premiumRate=mAppMIDlet.premiumRate(Integer.toString(mAge),Integer.toString(mTerm),"1",(filename48+Integer.toString(mAge)+".txt"));
                 this.sprem = MathFunctions.concate((((sum / 1000.0D) * premiumRate) - this.rsum),flag);
             }
             getAllRiders();
         }
    }

    private void displayPremium()
    {
        if (mMode.equals("All"))
        {   
            if(mPlan==14)
            {
                if(mPPT != 1)
                {
                    this.rs = mAppMIDlet.getResult()+ title + mAppMIDlet.getFields() + mResultStr  + "\nYly- Rs." + this.yprem + "\n" + "Hly- Rs." + this.hprem + "\n" + "Qly- Rs." + this.qprem + "\n" + "Mly- Rs." + this.mprem + "\n" + "SSS- Rs." + this.pprem + "\n" ;
                }
            }else
            {
               if(mPPT != 1)
                {
                    this.rs = mAppMIDlet.getResult() + title + mAppMIDlet.getFields() + mResultStr + "\n" + "Yly- Rs." + this.yprem + "\n" + "Hly- Rs." + this.hprem + "\n" + "Qly- Rs." + this.qprem + "\n" + "Mly- Rs." + this.mprem + "\n" + "SSS- Rs." + this.pprem + "\n" + "Sng- Rs." + this.sprem + "\n"  ;
                }else
                {
                    this.rs = mAppMIDlet.getResult() + title+ mAppMIDlet.getFields() + mResultStr + "\n" +"Sng- Rs." + this.sprem + "\n" ;
                } 
            }
        }else
        {
             String modePrem=getModePremium();
            
            this.rs = mAppMIDlet.getResult() + title+ mAppMIDlet.getFields() + mResultStr + "\n" + modePrem + "\n" ;
        }
        validatePlans.yrlyPremium=this.yprem;
        validatePlans.halfYrlyPremium=this.hprem;
        validatePlans.quaterlyPermium=this.qprem;
        validatePlans.monthlyPremium=this.mprem;
        validatePlans.singleModePremium=this.sprem;
        validatePlans.SSLPremium=this.pprem;
    }

    private void displayReturns()
    {
        if(mReturns.equals("Yes"))
        {
             int term_end=mAge+mTerm;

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
    private String getModePremium()
    {   
            if(mMode.equals("Yearly"))
            {
                yprem=MathFunctions.concate(mAppMIDlet.getYearly(sum,premiumRate,yearly_rebate,rsum),flag);                
                getAllRiders();
              
                return "Yly- Rs." + yprem;
            }else if(mMode.equals("Half-Yearly"))
            {
                 hprem=MathFunctions.concate(mAppMIDlet.getHalfYearly(sum,premiumRate,halfyearly_rebate,rsum),flag);                
                 getAllRiders();          
                 return  "Hly- Rs." + hprem;
            }else if(mMode.equals("Quarterly"))
            {
                qprem=MathFunctions.concate(mAppMIDlet.getQuarterly(sum,premiumRate,rsum),flag);              
                getAllRiders();
                return "Qly- Rs." + qprem;
            }else if(mMode.equals("Monthly"))
            {
                mprem=MathFunctions.concate(mAppMIDlet.getMonthly(sum,premiumRate,rsum),flag);              
                getAllRiders();             
                return  "Mly- Rs." + mprem;
            }else if(mMode.equals("SSS"))
            {
                pprem=MathFunctions.concate(mAppMIDlet.getSSS(sum,premiumRate,rsum),flag);                
                getAllRiders();              
                return  "SSS- Rs." + pprem;
            }
            else if(mMode.equals("Single"))
            {
                sprem=MathFunctions.concate(mAppMIDlet.getSingle(sum,premiumRate,rsum),flag);
                getAllRiders();              
                return  "Sng- Rs." + sprem;
            }
        return "";
    }

    private void getAllRiders()
    {
        dabSUMY=0;dabSUMH=0;dabSUMQ=0;dabSUMM=0;dabSUMP=0;
        TrPremY=0;TrPremH=0;TrPremQ=0;TrPremM=0;TrPremP=0;TrPremS=0;
        CIRPremY=0;CIRPremH=0;CIRPremQ=0;CIRPremM=0;CIRPremP=0;CIRPremS=0;
        PwbPremY=0;PwbPremH=0;PwbPremQ=0;PwbPremM=0;PwbPremP=0;

        if(!(Integer.toString(mDabSum).equals("0")))
        {
           long[] d=mAppMIDlet.getDABRate1(mDabSum);
           dabSUMY=d[0];
           dabSUMH=d[1];
           dabSUMQ=d[2];
           dabSUMM=d[3];
           dabSUMP=d[4];
        }
        if(!(Integer.toString(mTermRiderSA).equals("0")))
        {
          long[] t=mAppMIDlet.getTermRiderSum(mTermRiderSA);
          TrPremY=t[0];
          TrPremH=t[1];
          TrPremQ=t[2];
          TrPremM=t[3];
          TrPremP=t[4];
          TrPremS=t[5];
        }
     
        if(!(Integer.toString(mCIRSA).equals("0")))
        {
           long[] c=mAppMIDlet.getCIRSum(mCIRSA);
           CIRPremY=c[0];
           CIRPremH=c[1];
           CIRPremQ=c[2];
           CIRPremM=c[3];
           CIRPremP=c[4];
           CIRPremS=c[5];
        }
        if(mPWBRider.equals("Yes"))
        {
           PwbPremY= MathFunctions.normalround(((yprem+dabSUMY+TrPremY)/100.0D)*PWBRate);
           PwbPremH=MathFunctions.normalround((((hprem+dabSUMH+TrPremH)/100.0D)*PWBRate));
           PwbPremQ=MathFunctions.normalround((((qprem+dabSUMQ+TrPremQ)/100.0D)*PWBRate));
           PwbPremM= MathFunctions.normalround((((mprem+dabSUMM+TrPremM)/100.0D)*PWBRate));
           PwbPremP=MathFunctions.normalround((((pprem+dabSUMP+TrPremP)/100.0D)*PWBRate));
        }
       this.yprem =this.yprem + dabSUMY+TrPremY+CIRPremY+PwbPremY;
       this.hprem =this.hprem + dabSUMH+TrPremH+CIRPremH+PwbPremH;
       this.qprem =this.qprem + dabSUMQ+TrPremQ+CIRPremQ+PwbPremQ;
       this.mprem =this.mprem + dabSUMM+TrPremM+CIRPremM+PwbPremM;
       this.pprem =this.pprem + dabSUMP+TrPremP+CIRPremP+PwbPremP;
       if(mPlan==48)
       {
          this.sprem=this.sprem + dabSUMY+TrPremS+CIRPremS;
       }
       checkResult();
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
        if(this.sprem<75){
            this.sprem=75;
        }
   }

}


