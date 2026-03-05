package com.datacom.special;

import com.datacom.mmpc.validatePlans;
import com.datacom.mmpc.MathFunctions;
import com.datacom.mmpc.UserDetails;

public class plan186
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
    private String mMediReq;
    private double yearly_rebate;
    private double halfyearly_rebate;
    private String rs;
    //private MedicalReqment mMedicalReqment;    
    private double Rebate;
    private double Rebate1;  
    private double premiumRate1;
    private long yprem1;
    private long hprem1;
    private String mReturns;
    private UserDetails mUserDetails;
    public final String filename186;
    private int flag;
    private double sum;

     public plan186(validatePlans midlet)
     {
        mAppMIDlet = midlet;
        this.filename186="props/Special Plans/plan186/plan186_";
     }

     public String prem186(UserDetails userDetails)
     {
         mUserDetails=userDetails;
        
         mAge=Integer.parseInt((String)userDetails.get(UserDetails.DATE_OF_BIRTH));
         mPPT=Integer.parseInt((String)userDetails.get(UserDetails.PPT));
         mTerm=Integer.parseInt((String)userDetails.get(UserDetails.TERM));
         mSA=Long.parseLong((String)userDetails.get(UserDetails.SUM_ASSURED));        
         mMode=(String)userDetails.get(UserDetails.MODE);
         mMediReq=(String)userDetails.get(UserDetails.MEDICALREQUIREMENT);
         mReturns=(String)userDetails.get(UserDetails.CALCULATERETURNS);

         this.yearly_rebate = 2.0D;
         this.halfyearly_rebate = 0D;
         
         getHighSumRebate();

         premiumRate=mAppMIDlet.premiumRate(Integer.toString(mAge),Integer.toString(mTerm),Integer.toString(mPPT)
                 ,filename186+Integer.toString(mAge)+".txt");
        
         premiumRate1=mAppMIDlet.premiumRate186_1();   

       //  System.out.println("Rate 1 : " + premiumRate + "Rate 2 : " + premiumRate1);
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

         //displayMediReqments();

         return this.rs;

    }

   public String getModePremium()
   {
        if(mMode.equals("Yearly"))
        {
           this.yprem=MathFunctions.concate(((premiumRate-(this.yearly_rebate/100.0D*premiumRate)-this.Rebate)* (sum) / 1000.0D),flag);
           this.yprem1=MathFunctions.concate(((premiumRate1-(this.yearly_rebate/100.0D*premiumRate1)-this.Rebate1)* (sum) / 1000.0D),flag);          
           checkResult();

           return "Yly(1st Yr)- Rs." + yprem + "\n" + "Yearly(sub Yr)- Rs." + yprem1;
        }else if(mMode.equals("Half-Yearly"))
        {
           this.hprem=MathFunctions.concate((((premiumRate-(this.halfyearly_rebate/100.0D*premiumRate)-this.Rebate)* (sum) /  1000.0D)/2.0D),flag);
           this.hprem1=MathFunctions.concate((((premiumRate1-(this.halfyearly_rebate/100.0D*premiumRate1)-this.Rebate1)*(sum)/  1000.0D)/2.0D),flag);
           checkResult();
           return  "Half-Yearly(1st Yr)- Rs." + hprem + "\n" + "Half-Yearly(sub Yr)- Rs." + hprem1;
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
        if(this.yprem1<1200){
            this.yprem1=1200;
        }
        if(this.hprem1<600){
            this.hprem1=600;
        }
        
   }

   private void getPremiumForAll()
   {
       if(mMode.equals("All"))
       {
                this.yprem=MathFunctions.concate(((premiumRate-(this.yearly_rebate/100.0D*premiumRate)-this.Rebate)* (sum) / 1000.0D),flag);

                this.hprem=MathFunctions.concate((((premiumRate-(this.halfyearly_rebate/100.0D*premiumRate)-this.Rebate)* (sum) /  1000.0D)/2.0D),flag);

                this.yprem1=MathFunctions.concate(((premiumRate1-(this.yearly_rebate/100.0D*premiumRate1)-this.Rebate1)* (sum) / 1000.0D),flag);

                this.hprem1=MathFunctions.concate((((premiumRate1-(this.halfyearly_rebate/100.0D*premiumRate1)-this.Rebate1)*(sum)/  1000.0D)/2.0D),flag);
        }
   }

   private void displayPremium()
   {
       if(mMode.equals("All"))
        {
            checkResult();
            if (mPPT != 1)
            {
                this.rs = mAppMIDlet.getResult() + " under JEEVAN AMRIT PLAN (Plan No.-186) for SA:" + mAppMIDlet.getFields()+ " will be" + "\n" + "Yly(1st Yr)- Rs." + this.yprem + "\n" + "Yly(sub Yr)- Rs." + this.yprem1 + "\n" + "Hly(1st Yr)- Rs." + this.hprem + "\n" + "Hly(sub Yr)- Rs." + this.hprem1 + "\n";
            }
        }else
        {
            String modePrem=getModePremium();           
            this.rs =mAppMIDlet.getResult()+ " under JEEVAN AMRIT PLAN (Plan No.-186) for SA:"   + mAppMIDlet.getFields() + " will be" + "\n"+ modePrem+"\n";
        }
    //changed by anandp.start....05/12/2011
       validatePlans.yrlyPremium186_1=this.yprem;
       validatePlans.yrlyPremium186_sub=this.yprem1;
       validatePlans.halfYrlyPremium186_1=this.hprem;
       validatePlans.halfYrlyPremium186_sub=this.hprem1;
   //changed by anandp.end....05/12/2011
   }

//   private void displayMediReqments()
//   {
//        if(mMediReq.equals("Yes"))
//        {
//             mMedicalReqment = new MedicalReqment(mUserDetails,mAppMIDlet);
//            this.rs=this.rs + mMedicalReqment.calcMedicalReqment(getPremiumPaid());
//        }
//   }
   private void displayReturns()
   {
        if(mReturns.equals("Yes"))
        {
             int term_end=mAge+mTerm;
             long prem=this.yprem;
             long cPrem=0,totalInterestL=0;
             double interest=0.0D;
             double totalInterest=0.0;
             int j=0;
             for(int i=0;i<mTerm;i++)
             {
                if (j<mPPT)
                {
                     cPrem=cPrem+prem;
                     prem=this.yprem1;
                     ++j;
                 }
                 interest=3.0D*(cPrem/100.0D);
                 totalInterest=totalInterest+(interest/1000.0D);
                 totalInterestL=MathFunctions.concate(totalInterest);
             }
             long total= totalInterestL+cPrem;
             this.rs=this.rs+"\n"+"Appr. Rtns at Age "+ term_end + "\n"+"Prem- "+ cPrem + "\n" + "Bonus- "+ totalInterestL+ "\n" + "Total- " +  total;
             
             validatePlans.yrlyPremium=cPrem;
             validatePlans.termEnd=term_end;
             validatePlans.bonus=totalInterestL;
             validatePlans.totalBonus=total;
        }
   }
    private void getHighSumRebate()
   {
       this.Rebate=0.0;
       this.Rebate1=0.0;     
        if ((mSA >= 200000) && (mSA <= 299999) && (mPPT == 3))
        {
            this.Rebate = 7.5D;           
        } else if ((mSA >= 300000) && (mSA <= 499999) && (mPPT == 3))
        {
            this.Rebate = 10.0D;           
        } else if ((mSA >= 500000) && (mSA <= 999999) && (mPPT == 3))
        {
            this.Rebate = 12.5D;         
        } else if (mSA >= 1000000)
        {
            this.Rebate = 15.0D;
        }

        if ((mSA >= 200000) && (mSA <= 299999) && (mPPT == 3))
        {
            this.Rebate1 = 3.75D;           

        } else if ((mSA >= 300000) && (mSA <= 499999) && (mPPT == 3))
        {
            this.Rebate1 = 5.0D;         

        } else if ((mSA >= 500000) && (mSA <= 999999) && (mPPT == 3))
        {
            this.Rebate1 = 6.25D;         
        } else if ((mSA >= 1000000) && (mPPT == 3))
        {     
            this.Rebate1 = 7.5D;
        }

        if ((mSA >= 200000) && (mSA <= 299999) && (mPPT == 4))
        {
            this.Rebate = 7.5D;         

        } else if ((mSA >= 300000) && (mSA <= 499999) && (mPPT == 4))
        {
            this.Rebate = 10.0D;          
        } else if ((mSA >= 500000) && (mSA <= 999999) && (mPPT == 4))
        {
            this.Rebate = 12.5D;          

        } else if ((mSA >= 1000000) && (mPPT == 4))
        {  
         this.Rebate = 15.0D;              
        }

        if ((mSA >= 200000) && (mSA <= 299999) && (mPPT == 4))
        {
            this.Rebate1 = 2.5D;        

        } else if ((mSA >= 300000) && (mSA <= 499999) && (mPPT == 4))
        {
            this.Rebate1 = 3.2999999999999998D;          

        } else if ((mSA >= 500000) && (mSA <= 999999) && (mPPT == 4))
        {
            this.Rebate1 = 4.1500000000000004D;          

        } else if ((mSA >= 1000000) && (mPPT == 4))
        {             
                this.Rebate1 = 5.0D;             
        }

        if ((mSA >= 200000) && (mSA <= 299999) && (mPPT == 5))
        {
            this.Rebate = 7.5D;        

        } else if ((mSA >= 300000) && (mSA <= 499999) && (mPPT == 5))
        {
            this.Rebate = 10.0D;          

        } else if ((mSA >= 500000) && (mSA <= 999999) && (mPPT == 5))
        {
            this.Rebate = 12.5D;         
        } else if ((mSA >= 1000000) && (mPPT == 5))
        {           
                this.Rebate = 15.0D;  
        } 

        if ((mSA >= 200000) && (mSA <= 299999) && (mPPT == 5))
        {
            this.Rebate1 = 1.8500000000000001D;         

        } else if ((mSA >= 300000) && (mSA <= 499999) && (mPPT == 5))
        {
            this.Rebate1 = 2.5D;          

        } else if ((mSA >= 500000) && (mSA <= 999999) && (mPPT == 5))
        {
            this.Rebate1 = 3.1000000000000001D;         

        } else if ((mSA >= 1000000) && (mPPT == 5))
        {          
          this.Rebate1 = 3.75D;    
        } 
   }
  private long getPremiumPaid()
  {
    if(mMode.equals("All") || mMode.equals("Yearly"))
    {
        return yprem;
    }else if(mMode.equals("Half-Yearly"))
    {
        return hprem;
    }
    return yprem;
  }

}
       

