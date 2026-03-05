package com.datacom.special;

import com.datacom.mmpc.validatePlans;
import com.datacom.mmpc.MathFunctions;
import com.datacom.mmpc.UserDetails;

public class plan164_190
{    
    private final validatePlans mAppMIDlet;
    private double premiumRate;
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
    private String rs;
//    private MedicalReqment mMedicalReqment;
    private double rsum;   
    private long sprem;
//    private UserDetails mUserDetails;
    private String mResultStr;
    private int flag;
    private double sum;
    public  final String filename164;
    public  final String filename190;
    private int mPlan;
    private String title;

    public plan164_190(validatePlans midlet)
    {
         mAppMIDlet = midlet;
         this.filename164="props/Special Plans/plan164/plan164_";
         this.filename190="props/Special Plans/plan190/plan190_";
    }
   
    public String prem164(UserDetails userDetails)
    {
//         mUserDetails=userDetails;
         
         mAge=Integer.parseInt((String)userDetails.get(UserDetails.DATE_OF_BIRTH));
         mPPT=Integer.parseInt((String)userDetails.get(UserDetails.PPT));
         mPlan=Integer.parseInt((String)userDetails.get(UserDetails.PLAN));
         mTerm=Integer.parseInt((String)userDetails.get(UserDetails.TERM));
         mSA=Long.parseLong((String)userDetails.get(UserDetails.SUM_ASSURED)); 
         mMode=(String)userDetails.get(UserDetails.MODE);
         mResultStr=(String)userDetails.get(UserDetails.RESULTSTRING);
//         mMediReq=(String)userDetails.get(UserDetails.MEDICALREQUIREMENT);

               
         this.rsum=0;      

         if(mPlan==164)
         {
             title=" under ANMOL JEEVAN - I PLAN (Plan No.-164) for SA:";
             this.yearly_rebate = 1D;
             this.halfyearly_rebate = 0D;

                premiumRate=mAppMIDlet.premiumRate(Integer.toString(mAge),Integer.toString(mTerm),Integer.toString(mPPT)
                 ,filename164+Integer.toString(mAge)+".txt");
             
         }else if(mPlan==190)
         {
             title = " under AMULYA JEEVAN-I PLAN (Plan No.-190) for SA:";
             this.yearly_rebate = 0D;
             this.halfyearly_rebate = -2.0D;
                premiumRate=mAppMIDlet.premiumRate(Integer.toString(mAge),Integer.toString(mTerm),Integer.toString(mPPT)
                 ,filename190+Integer.toString(mAge)+".txt");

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

//         displayMediReqments();

         return this.rs;

    }   

   public String getModePremium()
   {       if(mMode.equals("Yearly"))
            {
                yprem=MathFunctions.concate(mAppMIDlet.getYearly(sum,premiumRate,yearly_rebate,rsum),flag);             
                 checkResult();               
                return "Yly- Rs." + yprem;
            }else if(mMode.equals("Half-Yearly"))
            {
                 hprem=MathFunctions.concate(mAppMIDlet.getHalfYearly(sum,premiumRate,halfyearly_rebate,rsum),flag);
                  checkResult();                 
                 return  "Hly- Rs." + hprem;
            }else if(mMode.equals("Single"))
            {
                if(mPlan==164)
                {
                this.mPPT=1;
                premiumRate=mAppMIDlet.premiumRate(Integer.toString(mAge), Integer.toString(mTerm),"1"
                        ,filename164+Integer.toString(mAge)+".txt");                
                }else if(mPlan==190)
                {
                     premiumRate=mAppMIDlet.premiumRate(Integer.toString(mAge),Integer.toString(mTerm),"1"
                         ,filename190+Integer.toString(mAge)+".txt");
                     if(mSA >= 10000000)
                     {
                      this.rsum = (mSA/1000.0D) / 1000.0D * 0.5D;
                     }                   
                }
                this.sprem= MathFunctions.concate(mAppMIDlet.getSingle(sum,premiumRate,rsum),flag);
                checkResult();
                return  "Sng- Rs." + sprem;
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
        if(this.sprem<75){
        this.sprem=75;
        }
   }
  
   private void getPremiumForAll()
   {
       if(mMode.equals("All"))
       {           
         this.yprem=MathFunctions.concate(mAppMIDlet.getYearly(sum,premiumRate,yearly_rebate,rsum),flag);
         this.hprem=MathFunctions.concate(mAppMIDlet.getHalfYearly(sum,premiumRate,halfyearly_rebate,rsum),flag);

         if(mPlan==164)
         {
          premiumRate=mAppMIDlet.premiumRate(Integer.toString(mAge), Integer.toString(mTerm),"1"
                  ,filename164+Integer.toString(mAge)+".txt");
          this.sprem= MathFunctions.concate(mAppMIDlet.getSingle(sum,premiumRate,rsum),flag);
         }else if(mPlan == 190)
         {
             premiumRate=mAppMIDlet.premiumRate(Integer.toString(mAge),Integer.toString(mTerm),"1"
                         ,filename190+Integer.toString(mAge)+".txt");

             if(mSA >= 10000000)
             {
              this.rsum = (mSA/1000.0D) / 1000.0D * 0.5D;
             }
             this.sprem=MathFunctions.concate(mAppMIDlet.getSingle(sum,premiumRate,rsum),flag);
         }
       }
   }

   private void displayPremium()
   {
       if(mMode.equals("All"))
        {
            checkResult();
            if (mPPT != 1)
            {
                this.rs = mAppMIDlet.getResult() + title+ mAppMIDlet.getFields()+ mResultStr + "\n" + "Yly- Rs." + this.yprem + "\n" + "Hly- Rs." + this.hprem + "\n" + "Sng- Rs." + this.sprem + "\n" ;
            }
        }else
        {
            String modePrem=getModePremium();
           
            this.rs =mAppMIDlet.getResult()+ title+ mAppMIDlet.getFields() + mResultStr + "\n"+ modePrem+"\n";
        }
       validatePlans.yrlyPremium=this.yprem;
       validatePlans.halfYrlyPremium=this.hprem;
       validatePlans.singleModePremium=this.sprem;
   }

//   private void displayMediReqments()
//   {
//        if(mMediReq.equals("Yes"))
//        {
//             mMedicalReqment = new MedicalReqment(mUserDetails,mAppMIDlet);
//            this.rs=this.rs + mMedicalReqment.calcMedicalReqment(mAppMIDlet.getPremiumPaid(mMode));
//        }
//   }

}

