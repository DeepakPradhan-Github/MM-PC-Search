package com.datacom.childrenPlans;

import com.datacom.mmpc.validatePlans;
import com.datacom.mmpc.MathFunctions;
import com.datacom.mmpc.UserDetails;
import java.util.Vector;

/**
 *
 * @author smitad
 */
public class plan184_185
{          
//    private final int maturitySA;
//    private final int ylyBonusCode;
    private final int termBonusCode;
    private final String type;
    private String rs;
    private String[] SBYear;
    private String[] SBRate;
    private double yearly_rebate;
    private double halfyearly_rebate;   
    private int mAge;
    private int mPPT;
    private int mTerm;
    private long mSA;   
    private String mMode;
    private String mReturns;
    //private String mMediReq;
    private double Rebate;
    private double rsum;
    private long yprem;
    private long hprem;
    private long qprem;
    private long pprem;
    private double premiumRate;
    private validatePlans mAppMIDlet;
    //private MedicalReqment mMedicalReqment;
    private String mPWBRider;
    private double PWBRate;   
    //private UserDetails mUserDetails;
    private String mResultStr;
    public final String filename184;
    private int flag;
    private double sum;
    private int mPlan;
    private String[][] SB;
    public final String filename185;
    private final int maturitySA184,maturitySA185;
    private final int ylyBonusCode185,ylyBonusCode184;

    public plan184_185(validatePlans childrenplans)
    {
        mAppMIDlet = childrenplans;

        this.maturitySA185=50;
        this.ylyBonusCode185=18;
        this.maturitySA184=15;
        this.ylyBonusCode184=17;
        this.termBonusCode=1;
        this.type="C";
        this.filename184="props/Children Plans/plan184/plan184_";
        this.filename185="props/Children Plans/plan185/plan185_";
    }
   
    public String prem184(UserDetails userDetails)
    {
        // mUserDetails=userDetails;
         mAge=Integer.parseInt((String)userDetails.get(UserDetails.DATE_OF_BIRTH));
         mPlan=Integer.parseInt((String)userDetails.get(UserDetails.PLAN));
         mPPT=Integer.parseInt((String)userDetails.get(UserDetails.PPT));
         mTerm=Integer.parseInt((String)userDetails.get(UserDetails.TERM));
         mSA=Long.parseLong((String)userDetails.get(UserDetails.SUM_ASSURED));
         mMode=(String)userDetails.get(UserDetails.MODE);
         mReturns=(String)userDetails.get(UserDetails.CALCULATERETURNS);
      //   mMediReq=(String)userDetails.get(UserDetails.MEDICALREQUIREMENT);
         mPWBRider=(String)userDetails.get(UserDetails.PWBRIDER);
         PWBRate=Double.parseDouble((String)userDetails.get(UserDetails.PWBRIDERRATE));
         mResultStr=(String)userDetails.get(UserDetails.RESULTSTRING);

         getSBYrRate();

         getHighSumRebate();

         this.yearly_rebate = 2.0D;
         this.halfyearly_rebate = 1D;

         if(mPlan==184)
         {
            premiumRate=mAppMIDlet.premiumRate(Integer.toString(mAge),Integer.toString(mTerm),Integer.toString(mPPT),filename184+Integer.toString(mAge)+".txt");
         }else
         {
            premiumRate=mAppMIDlet.premiumRate(Integer.toString(mAge),Integer.toString(mTerm),Integer.toString(mPPT),filename185+Integer.toString(mAge)+".txt");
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
         
         return this.rs;
    }

   public String getModePremium()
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
        }else if(mMode.equals("SSS"))
        {
            pprem=MathFunctions.concate(mAppMIDlet.getSSS(sum,premiumRate,rsum),flag);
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
        if(this.pprem<75){
        this.pprem=75;
        }
        
   }

   private void getSBYrRate()
   {
       if(mPlan==184)
       {
            this.SB=new String[][]
            {
                {"5","30"},{"4","15"}, {"3","15"},{"2","15"}, {"1","15"},
            };
       }else
       {
            this.SB=new String[][]
            {
                {"5","25"}, {"4","10"}, {"3","10"}, {"2","10"}, {"1","10"},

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

   private void getHighSumRebate()
   {
       this.Rebate=0.0;
        this.rsum=0.0;
        if ((mSA >= 300000) && (mSA <= 499999))
         {
            this.Rebate = 1.5D;
            this.rsum = (mSA / 1000 * this.Rebate);
         }else if (mSA >= 500000)
         {
            if(mSA>=10000000)
            {
                this.Rebate = 2.0D;
                this.rsum = ((mSA / 1000.0D) / 1000.0D * this.Rebate);
            }else
            {
                this.Rebate = 2.0D;
                this.rsum = (mSA / 1000 * this.Rebate);
            }
         }else
         {
            this.rsum = 0D;
         }
   }

   private void getPremiumForAll()
   {
        if(mMode.equals("All"))
         {
             this.yprem=MathFunctions.concate(mAppMIDlet.getYearly(sum,premiumRate,yearly_rebate,rsum),flag);
             this.hprem=MathFunctions.concate(mAppMIDlet.getHalfYearly(sum,premiumRate,halfyearly_rebate,rsum),flag);
             this.qprem=MathFunctions.concate(mAppMIDlet.getQuarterly(sum,premiumRate,rsum),flag);
             this.pprem=MathFunctions.concate(mAppMIDlet.getSSS(sum,premiumRate,rsum),flag);
             getAllRiders();
        }
   }

   private void displayPremium()
   {
       String title="";
       if(mPlan==184)
       {
           title=" under CHILD CAREER PLAN (with Profits) (Plan No.-184) for SA:";
       }else
       {
           title=" under CHILD FUTURE PLAN (Plan No.-185) for SA:" ;
       }
       if(mMode.equals("All"))
         {            
            if(mPPT != 1)
            {
                this.rs = mAppMIDlet.getResult() +title + mAppMIDlet.getFields()+ mResultStr + "\n"+ "Yly- Rs." + this.yprem + "\n" + "Hly- Rs." + this.hprem + "\n" + "Qly- Rs." + this.qprem + "\n" + "SSS- Rs." + this.pprem + "\n" ;
            }
         }else
         {
            String modePrem=getModePremium();
            
            this.rs =mAppMIDlet.getResult() +title+ mAppMIDlet.getFields()+ mResultStr + "\n"+ modePrem + "\n";
         }
        validatePlans.yrlyPremium=this.yprem;
        validatePlans.halfYrlyPremium=this.hprem;
        validatePlans.quaterlyPermium=this.qprem;
        validatePlans.SSLPremium=this.pprem;
   }

   private void displayReturns()
   {
        if(mPlan==184)
        {
            if(mReturns.equals("Yes"))
             {
            	long Bonus=0;
                 int term_end=mAge+mTerm;
                 Vector v= new Vector();
                 v = (Vector) mAppMIDlet.getSB(1,type,SBYear,SBRate);
                 this.rs=this.rs+"\n"+"Appr. Rtns as per Age " ;                

                 for(int i=0;i<SB.length*2;i++)
                 {
                    if(i == 0)
                    {
                        this.rs=this.rs+"\n" + ((Long.parseLong(v.elementAt(i).toString())) + (mAppMIDlet.getBonus(ylyBonusCode184)))+" at Age " + v.elementAt(i+1);
                        Bonus =(mAppMIDlet.getBonus(ylyBonusCode184));

                    }else
                    {
                        this.rs=this.rs+"\n"+ v.elementAt(i) + " at Age " + v.elementAt(i+1);
                    }
                    i++;
                 }  
                 
                 long termBonus = (mAppMIDlet.getTermBonus(termBonusCode));
                 
                 this.rs=this.rs+"\n"+ ((maturitySA184*(mSA/100))+ Long.toString(termBonus)) + " at age " + term_end + " as Maturity";                
                                  
                 validatePlans.termEnd=term_end;
                 validatePlans.bonus=Bonus;     
                 validatePlans.fab=termBonus;
                 validatePlans.maturityAmt=((maturitySA184*(mSA/100))+(mAppMIDlet.getTermBonus(termBonusCode)));
                 validatePlans.sb=v;
             }
        }else
        {
          if(mReturns.equals("Yes"))
          {
             int term_end=mAge+mTerm;
             Vector v= new Vector();
             v = (Vector) mAppMIDlet.getSB(1,type,SBYear,SBRate);
             this.rs=this.rs+"\n"+"Appr. Rtns as per Age " ;

             for(int i=0;i<SB.length*2;i++)
             {
                  this.rs=this.rs+"\n"+ v.elementAt(i) + " at Age " + v.elementAt(i+1);
                  i++;
             }
             long Bonus = mAppMIDlet.getBonus(ylyBonusCode185);
             long FAB = mAppMIDlet.getTermBonus(termBonusCode);
             long totalBonus=Bonus+FAB;
             if(FAB > 0)
             {
                 this.rs=this.rs+"\n"+ ((maturitySA185*((mSA)/100))+totalBonus)+" at age " + term_end+ " as Maturity ( Incl. Bonus- " + Bonus + " FAB- " + FAB + " )";
             }else
             {
                     this.rs=this.rs+"\n"+ ((maturitySA185*((mSA)/100))+totalBonus)+" at age " + term_end+ " as Maturity ( Incl. Bonus- " + Bonus + " )";
             }
             validatePlans.termEnd=term_end;
             validatePlans.bonus=Bonus;
             validatePlans.fab=FAB;
             validatePlans.maturityAmt=((maturitySA185*((mSA)/100))+totalBonus);
             validatePlans.sb=v;
          }
        }
   }

    private void getAllRiders()
    {
       if(mPWBRider.equals("Yes"))
       {         
           long PWBSUMY =MathFunctions.normalround(((PWBRate-(PWBRate*0.02))/100.0D)*this.yprem);  
           long PWBSUMH =MathFunctions.normalround(((PWBRate-(PWBRate*0.01))/100.0D)*this.hprem);
           long PWBSUMQ =MathFunctions.normalround((PWBRate * this.qprem)/100.0D);
           long PWBSUMS =MathFunctions.normalround((PWBRate * this.pprem)/100.0D);

           this.yprem = this.yprem + PWBSUMY;
           this.hprem =this.hprem + PWBSUMH;
           this.qprem =this.qprem + PWBSUMQ;
           this.pprem =this.pprem + PWBSUMS;
       }
       checkResult();
    }

}
