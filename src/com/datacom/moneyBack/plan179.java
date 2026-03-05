package com.datacom.moneyBack;

import com.datacom.mmpc.validatePlans;
import com.datacom.mmpc.MathFunctions;
import com.datacom.mmpc.UserDetails;
import java.util.Vector;
public class plan179
{   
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
 //   private String mMediReq;
    private double yearly_rebate;
    private double halfyearly_rebate;
    private String rs;
  //  private MedicalReqment mMedicalReqment;
    private double Rebate;
    private double rsum;   
    private String[] SBYear;
    private String[] SBRate;    
    public String[][] SB179;
    private long yprem_withoutDAB;
    private final String type;
    private String[] retAges;
    private String[] retAmount;
  //  private UserDetails mUserDetails;
    private String mResultStr;
    private int flag;
    private double sum;
    public final String filename179;

    public plan179(validatePlans midlet)
    {
         mAppMIDlet = midlet;

         this.SB179 = new String[][]{
             {"12","12","4","15"}, {"12","12","8","15"}, {"16","16","4","15"}, {"16","16","8","15"}, {"16","16","12","15"}, {"20","20","4","10"}, {"20","20","8","10"}, {"20","20","12","10"}, {"20","20","16","10"},
         };
         this.type="A";
         this.filename179="props/Money Back Plans/plan179/plan179_";
    }
    
    public String prem179(UserDetails userDetails)
    {
        // mUserDetails=userDetails;
         mAge=Integer.parseInt((String)userDetails.get(UserDetails.DATE_OF_BIRTH));
         mPPT=Integer.parseInt((String)userDetails.get(UserDetails.PPT));
         mTerm=Integer.parseInt((String)userDetails.get(UserDetails.TERM));
         mSA=Long.parseLong((String)userDetails.get(UserDetails.SUM_ASSURED));
         mDabSum=Integer.parseInt((String)userDetails.get(UserDetails.DABSUM));        
         mMode=(String)userDetails.get(UserDetails.MODE);         
        // mMediReq=(String)userDetails.get(UserDetails.MEDICALREQUIREMENT);
         mResultStr=(String)userDetails.get(UserDetails.RESULTSTRING);

         this.yearly_rebate = 2.0D;
         this.halfyearly_rebate = 1D;

         getHighSumRebate();
      
         premiumRate=mAppMIDlet.premiumRate(Integer.toString(mAge),Integer.toString(mTerm),Integer.toString(mPPT),filename179+Integer.toString(mAge)+".txt");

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
                this.yprem_withoutDAB=this.yprem;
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

   private void getHighSumRebate()
   {
       this.Rebate=0.0;
        this.rsum=0.0;
       if((mSA >= 100000) && (mSA <= 199999))
       {
            this.Rebate = 5.0D;
            this.rsum = (mSA / 1000 * this.Rebate);
        }else if (mSA >= 200000)
        {
            if(mSA>=10000000)
            {
                this.Rebate = 7.5D;
                this.rsum = ((mSA / 1000.0D) / 1000.0D * this.Rebate);
             }else
             {
                this.Rebate = 7.5D;
                this.rsum = (mSA / 1000 * this.Rebate);
             }
        }
   }

   private void getPremiumForAll()
   {
       if(mMode.equals("All"))
         {
                 this.yprem=MathFunctions.concate(mAppMIDlet.getYearly(sum,premiumRate,yearly_rebate,rsum),flag);
                 this.yprem_withoutDAB=this.yprem;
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
                this.rs = mAppMIDlet.getResult() + " under NEW BIMA GOLD PLAN (Plan No.-179) for SA:"  + mAppMIDlet.getFields()+ mResultStr + "\n" + "Yly- Rs." + this.yprem + "\n" + "Hly- Rs." + this.hprem + "\n" + "Qly- Rs." + this.qprem + "\n" + "Mly- Rs." + this.mprem + "\n" + "SSS- Rs." + this.pprem + "\n" ;
            }
        }else
        {
            String modePrem=getModePremium();
           // checkResult();
            this.rs =mAppMIDlet.getResult()+ " under NEW BIMA GOLD PLAN (Plan No.-179) for SA:"   + mAppMIDlet.getFields() + mResultStr + "\n"+ modePrem+"\n";
        }
       validatePlans.yrlyPremium=this.yprem;
       validatePlans.halfYrlyPremium=this.hprem;
       validatePlans.quaterlyPermium=this.qprem;
       validatePlans.monthlyPremium=this.mprem;
       validatePlans.SSLPremium=this.pprem;
   }

   private void displayReturns()
   {
     int term_end=mAge+mTerm;    
     long maturitySA= (this.yprem_withoutDAB * mTerm);
     int temp=0;
     Vector v= new Vector();
     getSBYrRate();
     getSB(2,type,SBYear,SBRate);
     this.rs=this.rs+"\n"+"Appr. Rtns as per Age" ;
     int rs1=0;
     for(int i=0;i<retAges.length;i++)
     {
        this.rs=this.rs+"\n"+ retAmount[i]+" at age " +retAges[i];
        v.addElement(retAmount[i]);
        v.addElement(retAges[i]);
        temp=Integer.parseInt(retAmount[i]);
        rs1=rs1+temp;
     }
     maturitySA=maturitySA-rs1;
     this.rs=this.rs+"\n"+ maturitySA+" at age " + term_end+ " (as Maturity)" + " + LA" ;  
     
     validatePlans.termEnd=term_end;
     validatePlans.maturityAmt=maturitySA;
     validatePlans.sb=v;
   }

//   private void displayMediReqments()
//   {
//        if(mMediReq.equals("Yes"))
//        {
//            mMedicalReqment = new MedicalReqment(mUserDetails,mAppMIDlet);
//            this.rs=this.rs + mMedicalReqment.calcMedicalReqment(mAppMIDlet.getPremiumPaid(mMode));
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
        Vector year=new Vector();
        Vector rate=new Vector();

         for (int i = 0; i < this.SB179.length; ++i)
         {
            if ((this.SB179[i][0].equals(Integer.toString(mTerm))) && (this.SB179[i][1].equals(Integer.toString(mPPT))) )
            {
               year.addElement(this.SB179[i][2]);
               rate.addElement(this.SB179[i][3]);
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
   
}
