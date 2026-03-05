package com.datacom.endowment;

import com.datacom.mmpc.validatePlans;
import com.datacom.mmpc.MathFunctions;
import com.datacom.mmpc.UserDetails;

public class plan88_89_91_133_149 {
    private int termBonusCode;
    private int ylyBonusCode;
    private String rs;
    private int mAge;
    private int mPPT;
    private int mTerm;
    private long mSA;
    private int mCIRSA;
    private String mPWBRider;
    double TermRideRate;
    private double PWBRate;
    private long yprem;
    private long hprem;
    private long qprem;
    private long mprem;
    private long pprem;
//    private MedicalReqment mMedicalReqment;
    private int mDabSum;
    private String mMode;
//    private String mMediReq;
    private String mReturns;
    private double yearly_rebate;
    private double halfyearly_rebate;
    private final validatePlans mAppMIDlet;
    private double premiumRate;
    private double rsum;
    public int pwbtable;
//    private UserDetails mUserDetails;
    private String mResultStr;
    private int flag;
    private double sum;
    private long dabSUMY,dabSUMH,dabSUMQ,dabSUMM,dabSUMP;
    private long CIRPremY,CIRPremH,CIRPremQ,CIRPremM,CIRPremP;
    private long PwbPremY,PwbPremH,PwbPremQ,PwbPremM,PwbPremP;
    private int mPlan;
    private double rterm;
    private double Rebate;
    private boolean DABRider;
    private boolean CIRider;
    private boolean PWBRider;
    private String title;
    private int mPartnerAge;
    private int mAgeDiff;
    private long mPrevSA;
    private double dabRebate; 

    public plan88_89_91_133_149(validatePlans childrenplans){
        mAppMIDlet=childrenplans;       
    }

    public String getFileName(String plan){
        String fileName="";

        if(plan.equals("88"))
        {
            fileName="props/Endowment Plans/plan88/plan88_";
        }
        else if(plan.equals("89"))
        {
            fileName="props/Endowment Plans/plan89/plan89_";
        }
        else if(plan.equals("91"))
        {
            fileName="props/Endowment Plans/plan91/plan91_";
        }
        else if(plan.equals("133"))
        {
            fileName="props/Endowment Plans/plan133/plan133_";
        }
        else if(plan.equals("149"))
        {
            fileName="props/Endowment Plans/plan149/plan149_";
        }
        return fileName;

    }

    public int getPWBTable(String plan){
        int pwbTable=0;

        if(plan.equals("88") || plan.equals("89") || plan.equals("133") || plan.equals("149"))
        {
            pwbTable=2;
        }
        return pwbTable;

    }

    public String prem88_91_133_149(UserDetails userDetails){

//        mUserDetails=userDetails;
        mPlan=Integer.parseInt((String)userDetails.get(UserDetails.PLAN));
        mAge=Integer.parseInt((String)userDetails.get(UserDetails.DATE_OF_BIRTH));
        mPPT=Integer.parseInt((String)userDetails.get(UserDetails.PPT));
        mTerm=Integer.parseInt((String)userDetails.get(UserDetails.TERM));
        mSA=Long.parseLong((String)userDetails.get(UserDetails.SUM_ASSURED));
        mMode=(String)userDetails.get(UserDetails.MODE);
        mReturns=(String)userDetails.get(UserDetails.CALCULATERETURNS);
//        mMediReq=(String)userDetails.get(UserDetails.MEDICALREQUIREMENT);
        mResultStr=(String)userDetails.get(UserDetails.RESULTSTRING);

        this.yearly_rebate = 3.0D;
        this.halfyearly_rebate = 1.5D;

        if(mPlan ==  88)
        {

         title=" under JEEVAN MITRA (Double Cover) PLAN (Plan No.-88) for SA:";
         this.ylyBonusCode=5;
         this.termBonusCode=1;
         mDabSum=Integer.parseInt((String)userDetails.get(UserDetails.DABSUM));
         mCIRSA=Integer.parseInt((String)userDetails.get(UserDetails.CIRSA));
         mPWBRider=(String)userDetails.get(UserDetails.PWBRIDER);
         PWBRate=Double.parseDouble((String)userDetails.get(UserDetails.PWBRIDERRATE));
         premiumRate=mAppMIDlet.premiumRate(Integer.toString(mAge),Integer.toString(mTerm),Integer.toString(mPPT),
                 getFileName(mPlan+"")+Integer.toString(mAge)+".txt");
                 
         this.rsum=validatePlans.getHighSumRebate(mSA);

         DABRider = true;
         CIRider = true;
         PWBRider = true;

        }
        else if(mPlan ==  89)
        {
         title=" under JEEVAN SAATHI PLAN (Plan No.-89) for SA:";
         this.ylyBonusCode=5;
         this.termBonusCode=1;
         mPartnerAge=Integer.parseInt((String)userDetails.get(UserDetails.PARTNER_AGE));
         mDabSum=Integer.parseInt((String)userDetails.get(UserDetails.DABSUM));

         mAgeDiff = mAge - mPartnerAge;
         if(mAgeDiff<0)
         {
            mAgeDiff=mPartnerAge-mAge;
         }

         int agefactor=0;
         String[][] age_diff=getAgeDiff_89();
         for (int i = 0; i < age_diff.length; i++)
         {
            if (mAgeDiff == Integer.parseInt(age_diff[i][0]))
            {
                agefactor = Integer.parseInt(age_diff[i][1]);
            }
         }

         mAge = Math.min(mAge,mPartnerAge) + agefactor;

         this.rsum=validatePlans.getHighSumRebate(mSA);

         premiumRate=mAppMIDlet.premiumRate(Integer.toString(mAge),Integer.toString(mTerm),Integer.toString(mPPT),
                 getFileName(mPlan+"")+Integer.toString(mAge)+".txt");

         
         DABRider = true;
        }
        else if(mPlan == 91)
        {

         title=" under NEW JANARAKSHA POLICY PLAN (Plan No.-91) for SA:";
         this.ylyBonusCode=2;
         this.termBonusCode=1;
         premiumRate=mAppMIDlet.premiumRate(Integer.toString(mAge),Integer.toString(mTerm),Integer.toString(mPPT)
                 ,getFileName(mPlan+"")+Integer.toString(mAge)+".txt");
         this.rsum=validatePlans.getHighSumRebate(mSA);

        }
        else if(mPlan == 133)
        {

         title=" under JEEVAN MITRA-TRIPLE COVER (Plan No.-133) for SA:";
         this.ylyBonusCode=16;
         this.termBonusCode=1;
         mDabSum=Integer.parseInt((String)userDetails.get(UserDetails.DABSUM));
         mCIRSA=Integer.parseInt((String)userDetails.get(UserDetails.CIRSA));
         mPWBRider=(String)userDetails.get(UserDetails.PWBRIDER);
         PWBRate=Double.parseDouble((String)userDetails.get(UserDetails.PWBRIDERRATE));
         premiumRate=mAppMIDlet.premiumRate(Integer.toString(mAge),Integer.toString(mTerm),Integer.toString(mPPT)
                 ,getFileName(mPlan+"")+Integer.toString(mAge)+".txt");
         this.rsum=validatePlans.getHighSumRebate(mSA);

         DABRider = true;
         CIRider = true;
         PWBRider = true;

        }
        else if(mPlan == 149)
        {

         title=" under JEEVAN ANAND PLAN (Plan No.-149) for SA:";
         this.ylyBonusCode=6;
         this.termBonusCode=1;
         mPrevSA=Long.parseLong((String)userDetails.get(UserDetails.DABSUM));
         mCIRSA=Integer.parseInt((String)userDetails.get(UserDetails.CIRSA));
         mPWBRider=(String)userDetails.get(UserDetails.PWBRIDER);
         PWBRate=Double.parseDouble((String)userDetails.get(UserDetails.PWBRIDERRATE));
         premiumRate=mAppMIDlet.premiumRate(Integer.toString(mAge),Integer.toString(mTerm),Integer.toString(mPPT)
                 ,getFileName(mPlan+"")+Integer.toString(mAge)+".txt");
         getDABPremiumRebate();
         getHighSumRebate();

         CIRider = true;
         PWBRider = true;
//System.out.println("Prem SA : " + mPrevSA);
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

//        displayMediReqments();
        return this.rs;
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

             if(DABRider == true || CIRider == true || PWBRider == true){
                 getAllRiders();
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
                this.rs = mAppMIDlet.getResult() + title  + mAppMIDlet.getFields()+ mResultStr + "\n" + "Yly- Rs." + this.yprem + "\n" + "Hly- Rs." + this.hprem + "\n" + "Qly- Rs." + this.qprem + "\n" + "Mly- Rs." + this.mprem + "\n" + "SSS- Rs." + this.pprem + "\n" ;
            }
        }else
        {
            String modePrem=getModePremium();

            this.rs =mAppMIDlet.getResult()+ title  + mAppMIDlet.getFields() + mResultStr + "\n"+ modePrem+"\n";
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

//    private void displayMediReqments()
//    {
//         if(mMediReq.equals("Yes"))
//         {
//            mMedicalReqment = new MedicalReqment(mUserDetails,mAppMIDlet);
//            this.rs=this.rs + mMedicalReqment.calcMedicalReqment(mAppMIDlet.getPremiumPaid(mMode));
//         }
//    }
    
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
        return "";
    }
    private void getAllRiders() {
        dabSUMY=0;dabSUMH=0;dabSUMQ=0;dabSUMM=0;dabSUMP=0;
        CIRPremY=0;CIRPremH=0;CIRPremQ=0;CIRPremM=0;CIRPremP=0;
        PwbPremY=0;PwbPremH=0;PwbPremQ=0;PwbPremM=0;PwbPremP=0;

        if(DABRider == true && !(Integer.toString(mDabSum).equals("0")))
        {
           long[] d=mAppMIDlet.getDABRate1(mDabSum);
           dabSUMY=d[0];
           dabSUMH=d[1];
           dabSUMQ=d[2];
           dabSUMM=d[3];
           dabSUMP=d[4];
        }
        if(CIRider == true &&!(Integer.toString(mCIRSA).equals("0")))
        {
           long[] c=mAppMIDlet.getCIRSum(mCIRSA);
           CIRPremY=c[0];
           CIRPremH=c[1];
           CIRPremQ=c[2];
           CIRPremM=c[3];
           CIRPremP=c[4];
        }
        if(PWBRider == true && mPWBRider.equals("Yes"))
        {
           PwbPremY = MathFunctions.normalround(((yprem+dabSUMY)/100.0D)*PWBRate);
           PwbPremH = MathFunctions.normalround((((hprem+dabSUMH)/100.0D)*PWBRate));
           PwbPremQ = MathFunctions.normalround((((qprem+dabSUMQ)/100.0D)*PWBRate));
           PwbPremM = MathFunctions.normalround((((mprem+dabSUMM)/100.0D)*PWBRate));
           PwbPremP = MathFunctions.normalround((((pprem+dabSUMP)/100.0D)*PWBRate));
        }

       this.yprem =this.yprem + dabSUMY+CIRPremY+PwbPremY;
       this.hprem =this.hprem + dabSUMH+CIRPremH+PwbPremH;
       this.qprem =this.qprem + dabSUMQ+CIRPremQ+PwbPremQ;
       this.mprem =this.mprem + dabSUMM+CIRPremM+PwbPremM;
       this.pprem =this.pprem + dabSUMP+CIRPremP+PwbPremP;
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
   }
    private void getDABPremiumRebate()
    {        
        double extraDABSum=0; 
        if ((mTerm >= 5) && (mTerm <= 9))
        {
            this.dabRebate = 2.25D;
        }else if ((mTerm >= 10) && (mTerm <= 14))
        {
            this.dabRebate = 1.5D;
        }else if ((mTerm >= 15) && (mTerm <= 19))
        {
            this.dabRebate = 1.25D;
        }else if ((mTerm >= 20) && (mTerm <= 24))
        {
            this.dabRebate = 1.1499999999999999D;

        }else if (mTerm >= 25)
        {
            this.dabRebate = 1;
        }else
        {
            this.dabRebate = 0D;
        }

        if(mSA >= 10000000)
        {            
            int startSum = 500;
            if(((mSA/1000.0D)+(mPrevSA/1000.0D))<startSum)
            {
                extraDABSum = 0;
             //   System.out.println("Extra SUM:: " +extraDABSum);
            }else
            {
                extraDABSum = Math.min(((mSA/1000.0D)+(mPrevSA/1000.0D))-startSum,(mSA/1000.0D));
              //  System.out.println("DAB SUM :: " +((mSA/1000.0D)+(mPrevSA/1000.0D)));
             //   System.out.println("Start SUM :: " +startSum);
            }       

        }else
        {
            int startSum = 500000;
            if((mSA+mPrevSA)<startSum)
            {
                extraDABSum = 0;
            }else
            {
                extraDABSum = Math.min((mSA+mPrevSA)-startSum,mSA);
            }            

        }
      
        if(extraDABSum > 0)
        {
//            if(extraDABSum > 10000000)
//            {
//                
//                
//            }else
//            {
                this.rterm = (extraDABSum/1000.0D)*dabRebate;
             //   System.out.println("Dab premium Rebate :: " + this.rterm);
//            }
        }
//        if(mSA > 500000)
//        {
//            if(mSA >= 10000000)
//            {
//                if ((mTerm >= 5) && (mTerm <= 9))
//                {
//                    this.rterm = (((mSA/1000.0D) - 500) / 1000 * 2.25D);
//                }else if ((mTerm >= 10) && (mTerm <= 14))
//                {
//                    this.rterm = (((mSA/1000.0D) - 500) / 1000 * 1.5D);
//                }else if ((mTerm >= 15) && (mTerm <= 19))
//                {
//                    this.rterm = (((mSA/1000.0D) - 500) / 1000 * 1.25D);
//                }else if ((mTerm >= 20) && (mTerm <= 24))
//                {
//                    this.rterm = (((mSA/1000.0D) - 500) / 1000 * 1.1499999999999999D);
//
//                }else if (mTerm >= 25)
//                {
//                    this.rterm = (((mSA/1000.0D) - 500) / 1000 * 1);
//                }else
//                {
//                    this.rterm = 0D;
//                }
//                System.out.println("Dab premium Rebate :: " + this.rterm);
//            }else
//            {
//                if ((mTerm >= 5) && (mTerm <= 9))
//                {
//                    this.rterm = ((mSA - 500000) / 1000 * 2.25D);
//                }else if ((mTerm >= 10) && (mTerm <= 14))
//                {
//                    this.rterm = ((mSA - 500000) / 1000 * 1.5D);
//                }else if ((mTerm >= 15) && (mTerm <= 19))
//                {
//                    this.rterm = ((mSA - 500000) / 1000 * 1.25D);
//                }else if ((mTerm >= 20) && (mTerm <= 24))
//                {
//                    this.rterm = ((mSA - 500000) / 1000 * 1.1499999999999999D);
//
//                }else if (mTerm >= 25)
//                {
//                    this.rterm = ((mSA - 500000) / 1000 * 1);
//                }else
//                {
//                    this.rterm = 0D;
//                }
//            }
//        }
    }

    private void getHighSumRebate() {
        this.Rebate=0.0;
        this.rsum=0.0;
        if((mSA >= 300000) && (mSA <= 499999))
        {
            this.Rebate = 1D;
            this.rsum = (mSA / 1000 * this.Rebate);
        }else if ((mSA >= 500000) && (mSA <= 999999))
        {
            this.Rebate = 1.5D;
            this.rsum = (mSA / 1000 * this.Rebate);
        }else if (mSA >= 1000000)
        {
             if(mSA >= 10000000)
             {
                this.Rebate = 1.75D;
                this.rsum = (((mSA/1000) / 1000) * this.Rebate);
             }else
             {
                this.Rebate = 1.75D;
                this.rsum = (mSA / 1000 * this.Rebate);
             }
        }else
        {
            this.rsum = 0D;
        }
       // System.out.println("B4 Rebate :: " + this.rsum);
        this.rsum += this.rterm;
  //      System.out.println("Rebate Sum :: " + this.rsum);
    }

    public String[][] getAgeDiff_89() {
        String[][] age_diff=new String[][]
         {
            {"1","1"}, {"2","1"}, {"3","2"}, {"4","2"}, {"5","3"}, {"6","3"}, {"7","4"}, {"8","5"}, {"9","5"}, {"10","6"}, {"11","7"}, {"12","8"}, {"13","8"}, {"14","9"}, {"15","10"}, {"16","11"}, {"17","11"}, {"18","12"}, {"19","13"}, {"20","14"}, {"21","15"}, {"22","16"}, {"23","17"}, {"24","18"}, {"25","19"}, {"26","20"}, {"27","21"}, {"28","22"}, {"29","23"}, {"30","24"}, {"0","0"}

         };
        return age_diff;
    }


}
