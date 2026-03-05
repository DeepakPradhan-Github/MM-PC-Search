package com.datacom.moneyBack;

import com.datacom.mmpc.validatePlans;
import com.datacom.mmpc.MathFunctions;
import com.datacom.mmpc.UserDetails;
import java.util.Vector;

public class plan106_107_108
{    
    public String[][] termRange;
    private final validatePlans mAppMIDlet;   
    private double premiumRate;
    private long yprem;
    private long hprem;
    private long qprem;
    private long mprem;
    private long pprem;    
    private int mAge;
    private int mPPT;
    private int mTerm;
    private long mSA;
    private int mDabSum;    
    private String mMode;
    private String mReturns;
 //   private String mMediReq;
    private double yearly_rebate;
    private double halfyearly_rebate;
    private String rs;
 //   private MedicalReqment mMedicalReqment;
    private double rsum;   
    private final String type;
    private final int maturitySA;
    private final int ylyBonusCode;
    private final int termBonusCode;
    private String[] SBYear;
    private String[] SBRate;
 //   private UserDetails mUserDetails;
    private String mResultStr;
    private int flag;
    private double sum;
    private int mPlan;
    private String[][] SB;
    private String title;
    public final String filename106; 
    public final String filename107; 
    public final String filename108;
    
    public plan106_107_108(validatePlans midlet)
    {
         mAppMIDlet = midlet;             
         this.maturitySA=0;
         this.ylyBonusCode=4;
         this.termBonusCode=3;
         this.type="A";
         this.filename106="props/Money Back Plans/plan106/plan106_";
         this.filename107="props/Money Back Plans/plan106/plan107_";
         this.filename108="props/Money Back Plans/plan106/plan106_";
    }
   
    public String prem106(UserDetails userDetails)
    {
  //       mUserDetails=userDetails;
         mAge=Integer.parseInt((String)userDetails.get(UserDetails.DATE_OF_BIRTH));
         mPlan=Integer.parseInt((String)userDetails.get(UserDetails.PLAN));
         mPPT=Integer.parseInt((String)userDetails.get(UserDetails.PPT));
         mTerm=Integer.parseInt((String)userDetails.get(UserDetails.TERM));
         mSA=Long.parseLong((String)userDetails.get(UserDetails.SUM_ASSURED));
         mDabSum=Integer.parseInt((String)userDetails.get(UserDetails.DABSUM));        
         mMode=(String)userDetails.get(UserDetails.MODE);
         mReturns=(String)userDetails.get(UserDetails.CALCULATERETURNS);
  //       mMediReq=(String)userDetails.get(UserDetails.MEDICALREQUIREMENT);
         mResultStr=(String)userDetails.get(UserDetails.RESULTSTRING);        
         
         this.yearly_rebate = 3.0D;
         this.halfyearly_rebate = 1.5D;             

         this.rsum=validatePlans.getHighSumRebate(mSA);
//changed by anandp
         if(mPlan==106)
         {
            title=" under JEEVAN SURABHI - 15 YEARS PLAN (Plan No.-106) for SA:";
            premiumRate=mAppMIDlet.premiumRateAgeWise(Integer.toString(mAge),Integer.toString(mTerm),Integer.toString(mPPT),"props/Money Back Plans/plan106/plan106.txt");
         }else if(mPlan==107)
         {
             title=" under JEEVAN SURABHI - 20 YEARS PLAN (Plan No.-107) for SA:";
             premiumRate=mAppMIDlet.premiumRateAgeWise(Integer.toString(mAge),Integer.toString(mTerm),Integer.toString(mPPT),"props/Money Back Plans/plan107/plan107.txt");
         }else if(mPlan==108)
         {
             title=" under JEEVAN SURABHI - 25 YEARS PLAN (Plan No.-108) for SA:" ;
             premiumRate=mAppMIDlet.premiumRateAgeWise(Integer.toString(mAge),Integer.toString(mTerm),Integer.toString(mPPT),"props/Money Back Plans/plan108/plan108.txt");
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
            if (mPPT != 1)
            {
                this.rs = mAppMIDlet.getResult() + title + mAppMIDlet.getFields()+ mResultStr + "\n" + "Yly- Rs." + this.yprem + "\n" + "Hly- Rs." + this.hprem + "\n" + "Qly- Rs." + this.qprem + "\n" + "Mly- Rs." + this.mprem + "\n" + "SSS- Rs." + this.pprem + "\n" ;
            }
        }else
        {
            String modePrem=getModePremium();
            
            this.rs =mAppMIDlet.getResult()+ title + mAppMIDlet.getFields() + mResultStr + "\n"+ modePrem+"\n";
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
             getSBYrRate();
             int term_end=mAge+mTerm;

             Vector v= new Vector();
             v = (Vector) mAppMIDlet.getSB(1,type,SBYear,SBRate);             

             this.rs=this.rs+"\n"+"Appr. Rtns as per Age " ;
             for(int i=0;i<SB.length*2;i++)
             {
                this.rs=this.rs+"\n"+ v.elementAt(i) + " at Age " + v.elementAt(i+1);
                i++;
             }
             long Bonus = mAppMIDlet.getBonus(ylyBonusCode);
             long FAB = mAppMIDlet.getTermBonus(termBonusCode);
             long totalBonus=Bonus+FAB;

             this.rs=this.rs+"\n"+ ((maturitySA*((mSA)/100))+totalBonus)+" at age " + term_end+ " as Maturity ( Incl. Bonus- " + Bonus + " FAB- " + FAB + " )";
             
             validatePlans.termEnd=term_end;
             validatePlans.bonus=Bonus;
             validatePlans.fab=FAB;
             validatePlans.maturityAmt=((maturitySA*((mSA)/100))+totalBonus);
             validatePlans.sb=v;
             // System.out..println("Result  ::: "+this.rs);
        }
   }

//   private void displayMediReqments()
//   {
//        if(mMediReq.equals("Yes"))
//        {
//             mMedicalReqment = new MedicalReqment(mUserDetails,mAppMIDlet);
//             this.rs=this.rs + mMedicalReqment.calcMedicalReqment(mAppMIDlet.getPremiumPaid(mMode));
//        }
//   }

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

    private void getSBYrRate()
    {
         if(mPlan==106)
         {
             this.SB=new String[][]
             {
                 {"4","30"},{"8","30"}, {"12","40"},
             };
         }else if(mPlan==107)
         {
             this.SB=new String[][]
             {
                {"4","25"}, {"8","25"}, {"12","25"},  {"15","25"},
             };
         }else if(mPlan==108)
         {
             this.SB=new String[][]
             {
                {"4","20"},{"8","20"},   {"12","20"},  {"15","20"}, {"18","20"},
             };
         }

         this.SBYear=new String[SB.length];
         for(int i=0;i<SB.length;i++)
         {
            SBYear[i]= SB[i][0];
         }
         this.SBRate=new String[SB.length];
         for(int i=0;i<SB.length;i++)
         {
            SBRate[i]= SB[i][1];
         }
    }

}
