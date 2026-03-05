package com.datacom.singlePremium;

import java.util.Vector;

import com.datacom.mmpc.validatePlans;
import com.datacom.mmpc.MathFunctions;
import com.datacom.mmpc.UserDetails;

public class plan171_175 {
    public String LA;
    public String type;
    private int mAge;
    private int mPPT;
    private int mTerm;
    private long mSA;
 //   private String mMode;
    private String mReturns;
  //  private String mMediReq;
    private String[] SBYear;
    private String[] SBRate;
    private double Rebate;
    private double rsum;
    private double premiumRate;
    private String rs;
  //  private MedicalReqment mMedicalReqment;
    private long sprem;
    private final validatePlans mappMIDlet;
    private String[] retAges;
    private String[] retAmount;
//    private UserDetails mUserDetails;
    private String[][] SB;
    private int flag;
    private double sum;
    public final String filename175;
    private int mPlan;
    private int mTermRiderSA;
    private double termRiderSUM;
    private String mResultStr;
    private long GAmount;
    private String title;

    public plan171_175(validatePlans midlet)
    {
        mappMIDlet = midlet;
        this.LA="Loyalty Add.(as appl.)";
        this.filename175="props/Single Premium Plans/plan175/plan175_";
    }

     public String prem171_175(UserDetails userDetails)
     {

        //  mUserDetails=userDetails;
          mPlan=Integer.parseInt((String)userDetails.get(UserDetails.PLAN));
          mAge=Integer.parseInt((String)userDetails.get(UserDetails.DATE_OF_BIRTH));
          mTerm=Integer.parseInt((String)userDetails.get(UserDetails.TERM));
          mSA=Long.parseLong((String)userDetails.get(UserDetails.SUM_ASSURED));
       //   mMode=(String)userDetails.get(UserDetails.MODE);
      //    mMediReq=(String)userDetails.get(UserDetails.MEDICALREQUIREMENT);
          if(mPlan == 171 )
          {
             this.type=null;
             title =" under BIMA NIVESH - 2005 PLAN (Plan No.-171) for SA:";
             mTermRiderSA=Integer.parseInt((String)userDetails.get(UserDetails.TERMRIDERSA));
             mResultStr=(String)userDetails.get(UserDetails.RESULTSTRING);
             if(mTerm==5)
             {
                  this.GAmount=MathFunctions.normalround(((MathFunctions.pow(1.05,mTerm))-1)*mSA) ;
             }else if(mTerm==10)
             {
                  this.GAmount=MathFunctions.normalround(((MathFunctions.pow(1.055,mTerm))-1)*mSA) ;
             }
          }
          else if(mPlan == 175)
          {
             this.type="A";
             title =" under BIMA BACHAT PLAN (Plan No.-175) for SA:" ;
             mPPT=Integer.parseInt((String)userDetails.get(UserDetails.PPT));
             mReturns=(String)userDetails.get(UserDetails.CALCULATERETURNS);
             premiumRate=mappMIDlet.premiumRate(Integer.toString(mAge),Integer.toString(mTerm),Integer.toString(mPPT)
                 ,filename175+Integer.toString(mAge)+".txt");
             getHighSumRebate();
          }
          if(mSA>=10000000)
          {
            flag = 0;
            sum = (mSA/1000.0D);
          }
          else
          {
            flag = 1;
            sum = mSA;
          }

          getPremiumForAll();

          displayPremium();

          displayReturns();

//          displayMediReqments();
         return this.rs;
     }

     private void getPremiumForAll() {
        if(mPlan == 171 ){
            this.sprem=0;
            if(mTerm==10)
            {
                premiumRate = 976;
            }else if(mTerm == 5)
            {
                premiumRate = 995;
            }
            this.sprem=MathFunctions.concate((sum / 1000.0D * premiumRate ),flag);

            if((this.sprem > 50000.0D) && (this.sprem <= 100000.0D))
            {
                this.sprem = MathFunctions.roundOF(this.sprem - (((this.sprem - 50000.0D) * 1D) / 100.0D));

            }else if (this.sprem > 100000.0D)
            {
                if(this.sprem >=10000000)
                {
                    this.sprem=MathFunctions.concate(((int)sprem / 1000) - ((((((int)sprem / 1000) - 100) * 1.5D) / 100.0D) + 0.5));
                }else
                {
                    this.sprem = MathFunctions.roundOF(this.sprem - ((((this.sprem - 100001.0D) * 1.5D) / 100.0D) + 500.0D));
                }
            }
            if(!(Integer.toString(mTermRiderSA).equals("0")))
            {
                 getTermRiderSum();
            }
            
        }
        else if(mPlan == 175 ){

            this.sprem=MathFunctions.concate((sum / 1000.0D * premiumRate - this.rsum),flag);

        }
    }

    private void displayPremium() {
        checkResult();
        if(mPlan == 171 ){
            this.rs = mappMIDlet.getResult() +  title  +
                  mappMIDlet.getFields()+ mResultStr + "\n"+ "Sng- Rs." + this.sprem + "\n";
        }else if(mPlan == 175){
            this.rs = mappMIDlet.getResult() +  title  +
                   mappMIDlet.getFields()+ " will be" + "\n"+ "Sng- Rs." + this.sprem + "\n";
        }
        validatePlans.singleModePremium=this.sprem;
    }

    private void displayReturns() {
        if(mPlan == 171 )
        {
            int term_end=mAge+mTerm;
            this.rs=this.rs+"\n"+"Appr. Rtns at Age  " +term_end ;
            this.rs=this.rs+"\n"+"SA- "+mSA+ "\n"+"GA- "+ this.GAmount+ "\n" +"Total- "+(mSA+GAmount)+ " + LA";
            
            validatePlans.termEnd=term_end;
            validatePlans.bonus=GAmount;
            validatePlans.totalBonus=mSA+GAmount;
        }
        else if(mPlan == 175 )
        {
            if(mReturns.equals("Yes"))
            {
	             int term_end=mAge+mTerm;
	             long maturitySA= this.sprem ;
	             Vector v= new Vector();
	             getSBYrRate();
	
	             getSB(2,type,SBYear,SBRate);
	
	             this.rs=this.rs+"\n"+"Appr. Rtns as per Age " ;
	             for(int i=0;i<retAges.length;i++)
	             {
	                this.rs=this.rs+"\n"+ retAmount[i]+" at age " +retAges[i];
	                v.addElement(retAmount[i]);
	                v.addElement(retAges[i]);
	             }
	             this.rs=this.rs+"\n"+ maturitySA+" at age " + term_end+ " (as Maturity) "+ "+ LA ";
	             
	             validatePlans.termEnd=term_end;
	             validatePlans.maturityAmt=maturitySA;
	             validatePlans.sb=v;
            }
        }
    }

//    private void displayMediReqments()
//    {
//         if(mMediReq.equals("Yes"))
//         {
//            mMedicalReqment = new MedicalReqment(mUserDetails,mappMIDlet);
//            this.rs=this.rs + mMedicalReqment.calcMedicalReqment(mappMIDlet.getPremiumPaid(mMode));
//
//         }
//    }
    private void getSBYrRate()
    {
        Vector year=new Vector();
        Vector rate=new Vector();

        this.SB=new String[][]
        {
             {"9","1","3","15"}, {"9","1","6","15"}, {"12","1","3","15"}, {"12","1","6","15"}, {"12","1","9","15"}, {"15","1","3","15"}, {"15","1","6","15"}, {"15","1","9","15"}, {"15","1","12","15"},
        };
         for (int i = 0; i < this.SB.length; ++i)
         {
            if ((this.SB[i][0].equals(Integer.toString(mTerm))) && (this.SB[i][1].equals(Integer.toString(mPPT))) )
            {
               year.addElement(this.SB[i][2]);
               rate.addElement(this.SB[i][3]);
            }
         }
        SBYear=convertVectorintoString(year);
        SBRate=convertVectorintoString(rate);

    }

    public String[] convertVectorintoString(Vector temp)
    {
        String[] string = new String[temp.size()];
        for (int i = 0; i < temp.size(); i++)
        {
            string[i] = (String) temp.elementAt(i);
        }
        return string;
    }

     private void getHighSumRebate()
    {
        this.Rebate=0.0;
        this.rsum=0.0;
         if ((mSA >= 50000) && (mSA <= 99999))
         {
            this.Rebate = 5.0D;
            this.rsum = (this.Rebate / 100.0D * mSA / 1000 * premiumRate);

        } else if ((mSA >= 100000) && (mSA <= 199999))
        {
            this.Rebate = 7.0D;

            this.rsum = (this.Rebate / 100.0D * mSA / 1000 * premiumRate);

        } else if (mSA >= 200000)
        {
            if(mSA>=10000000)
            {
               this.Rebate = 8.0D;
               this.rsum = (this.Rebate / 100.0D * (mSA / 1000.0D) / 1000.0D * premiumRate);
             }else
             {
                this.Rebate = 8.0D;
                this.rsum = (this.Rebate / 100.0D * mSA / 1000 * premiumRate);
             }
        }
    }

     public void getSB(int table,String type,String[] SBYear,String[] SBRate)
    {
        retAges=new String[SBYear.length];
        retAmount=new String[SBYear.length];

         for(int i=0;i<SBYear.length;i++)
         {
             retAges[i]=Integer.toString(Integer.parseInt(SBYear[i])+mAge);
             retAmount[i]=Integer.toString((int)((Integer.parseInt(SBRate[i])) * (mSA / 100)));
         }
    }


    private void getTermRiderSum()
    {
        this.termRiderSUM=mappMIDlet.getTermRiderSum(mTermRiderSA)[0] ;
       this.sprem =this.sprem + MathFunctions.normalround(termRiderSUM);
    }

    private void checkResult() {
        if(this.sprem<75)
         {
            this.sprem=1200;
         }
    }




}

