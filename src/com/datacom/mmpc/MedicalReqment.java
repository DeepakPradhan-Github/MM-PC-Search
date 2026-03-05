/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */

package com.datacom.mmpc;

/**
 *
 * @author Smita Dolas
 */
public class MedicalReqment
{
    private UserDetails mUserDetails;
    
    private int mAge,mPlan;

    private String mDMR,MediReqment;

    private long mActualSumAssured;

    private String[][] mMedicalDetails;
    private long mtermRiderSA;
    private int mcirSA;
    private long mSA;
    private double mMediSA,PremPaid;
    private int mPPT;
    private String mMode;

    public MedicalReqment(UserDetails userDetails)
    {
        mUserDetails = userDetails;
    }

    public String calcMedicalReqment(long premiumAmt)
    {
         mPPT=Integer.parseInt((String)mUserDetails.get(UserDetails.PPT));
         mAge=Integer.parseInt((String)mUserDetails.get(UserDetails.DATE_OF_BIRTH));
         mPlan=Integer.parseInt((String)mUserDetails.get(UserDetails.PLAN));
         mSA=Long.parseLong((String)mUserDetails.get(UserDetails.SUM_ASSURED));
         mtermRiderSA=Long.parseLong((String)mUserDetails.get(UserDetails.TERMRIDERSA));
         mcirSA=Integer.parseInt((String)mUserDetails.get(UserDetails.CIRSA));
         mMode=(String)mUserDetails.get(UserDetails.MODE);

       
         if(mSA >= 10000000)
         {
             double tempMediSA=0;
             long mediSA;
             mMediSA= (mSA/1000) * getFactorSA();
             // System.out..println("Medi SA >>>> " + mMediSA);
             if(mPPT <= 5 && mPPT != 0)
             {
             //    PremPaid=((premiumAmt/1000)*MathFunctions.getAnnualModeFactor(mMode)*mPPT);
                 PremPaid=premiumAmt/1000.0D;
             }
             else
             {
                 PremPaid=0;
             }
           
             tempMediSA=(mMediSA - PremPaid);
          //    System.out.println("tempmedi SA:::"+tempMediSA);
             mediSA = MathFunctions.concate(tempMediSA);
            //  System.out.println("SuC :: ::::"+mediSA);

             if(mediSA < 0)
             {
                 // System.out..println("mMedi SA >>>>> Negative");
                  return "\n\nMedical by DMR/TPA- "+ "No" +"\nSpecial Reports- "+ "Not Applicable";
             }
              mActualSumAssured=mediSA+mtermRiderSA+mcirSA;
            //  System.out.println("Actual SA " + mActualSumAssured);
         }else
         {
             mMediSA= mSA * getFactorSA();
          
             if(mPPT <= 5 && mPPT != 0)
             {
               //  PremPaid=(premiumAmt*MathFunctions.getAnnualModeFactor(mMode)*mPPT);
                 PremPaid=premiumAmt;
            //     System.out.println("Premu amt  : " + premiumAmt + "annual mode factor " + MathFunctions.getAnnualModeFactor(mMode));
             }else
             {
                 PremPaid=0;
             }
             mMediSA = mMediSA - PremPaid;
           //  System.out.println("Mmedi SA : " + mMediSA);

             if(mMediSA < 0)
             {               
                  return "\n\nMedical by DMR/TPA- "+ "No" +"\nSpecial Reports- "+ "Not Applicable";
             }
              mActualSumAssured=MathFunctions.normalround(mMediSA)+mtermRiderSA+mcirSA;             
         }
       
         if(mActualSumAssured >= 2500000)
         {
             mDMR = "Yes";
         }
         else
         {
             mDMR = "No";
         }

         // Refer SLMediReqNew database from VMP
         if(mPlan != 901 && mPlan !=902)
         {
             if(mAge>=18)
             {                
                 initialiseMedicalDetails("A");
                 getMediReqments("A");
               // 'As per latest circular, Ref: U&R/4/2008 dated 15th Jan 2008, Whenever Critical Illness Rider is opted for,

              // 'for age at entry above 35 years, Rest ECG, Hb% and Fasting Blood Sugar (FBS) will be compulsory.

                 String textCompare1= ",Rest ECG,";
                 String textCompare2= ",Hb%,";
                 String textCompare3= ",FBS,";
                 String textCompare4=",Haemogram,";
                 String textCompare5=",BST,";
                 String textCompare6="Not Applicable,";
                 String mediReqment =","+MediReqment+",";
                 // System.out..println("Medical details:::"+mediReqment);

                 if(mcirSA !=0 && mAge > 35)
                 {
                     if(mediReqment.indexOf(textCompare1)<0)
                     {
                         MediReqment = MediReqment + ","+ "Rest ECG";
                         // System.out..println("In If 1 :::"+MediReqment);
                     }
                     if(mediReqment.indexOf(textCompare2)<0)
                     {
                         MediReqment = MediReqment + ","+ "Hb%";
                         // System.out..println("In If 2 :::"+MediReqment);
                     }
                     if(mediReqment.indexOf(textCompare3)<0)
                     {
                         MediReqment = MediReqment + ","+ "FBS";
                         // System.out..println("In If 3 :::"+MediReqment);
                     }

                     if(mediReqment.indexOf(textCompare6)>=0)
                     {
                         MediReqment= MediReqment.substring(15,MediReqment.length());
                     }
                 }

               //  'As per new circular dated 29th July 2008 (Ref: U&R/20/2008)

                 if(mPlan==192)
                 {
                     if(mediReqment.indexOf(textCompare1)<0)
                     {
                         MediReqment = MediReqment + ","+ "Rest ECG";
                         // System.out..println("Paln 192 1 :::"+MediReqment);
                     }
                     if(mediReqment.indexOf(textCompare4)<0)
                     {
                         MediReqment = MediReqment + ","+ "Haemogram";
                         // System.out..println("Paln 192 2 :::"+MediReqment);
                     }
                     if(mediReqment.indexOf(textCompare5)<0)
                     {
                         MediReqment = MediReqment + ","+ "BST";
                         // System.out..println("Paln 192 3 :::"+MediReqment);
                     }
                     if(mediReqment.indexOf(textCompare6)>=0)
                     {
                          MediReqment=MediReqment.substring(15,MediReqment.length());
                     }

                 }
             }
             else
             {
                 if(mPlan == 41 || mPlan == 50)
                 {
                     initialiseMedicalDetails("B");
                     getMediReqments("B");
                   //  // System.out..println("Age is less than 18 : Minor catagory B");
                 }
                 else if(mPlan == 102 || mPlan == 159)
                 {
                     initialiseMedicalDetails("C");
                     getMediReqments("C");
                   //  // System.out..println("Age is less than 18 : Minor catagory C");
                 }else
                 {
                      initialiseMedicalDetails("A");
                      getMediReqments("A");
                 }
             }
         }
         else
         {
             initialiseMedicalDetails("901");
             getMediReqments("901");
            // // System.out..println("catagory 901");
         }
         
         validatePlans.dmr=mDMR;
         validatePlans.mediReq=MediReqment;

        return "\n\nMedical by DMR/TPA- "+ mDMR +"\nSpecial Reports- "+ MediReqment;
    }

    public void getMediReqments(String planType)
    {
        MediReqment="";
        for(int i = 0; i<this.mMedicalDetails.length;i++)
        {           
            if(Long.parseLong(this.mMedicalDetails[i][1])==0)
            {
                if((mActualSumAssured >= Long.parseLong(this.mMedicalDetails[i][0])))
                {
                    if((mAge >= Long.parseLong(this.mMedicalDetails[i][2])) &&
                         (mAge <= Long.parseLong(this.mMedicalDetails[i][3])))
                     {
                         MediReqment = this.mMedicalDetails[i][4];
                        //  System.out.println("medical reqment>>>>>...."+MediReqment);
                     }

                }
            }
            else
            {
                if((mActualSumAssured >= Long.parseLong(this.mMedicalDetails[i][0]))
                   && (mActualSumAssured <= Long.parseLong(this.mMedicalDetails[i][1])))
                {
                     if((mAge >= Long.parseLong(this.mMedicalDetails[i][2])) &&
                         (mAge <= Long.parseLong(this.mMedicalDetails[i][3])))
                     {
                         MediReqment = this.mMedicalDetails[i][4];
                      //    System.out.println("medical reqment...."+MediReqment);
                     }
                }
            }

            if(MediReqment.length() == 0)
            {
                  MediReqment="Not Applicable";
               //   // System.out..println("medical reqment is null.."+MediReqment);
            }
        }
    }
    public void initialiseMedicalDetails(String planCate)
    {

        if(planCate.equals("A"))
        {
   //      System.out.println("In Plan Catagory A ");
            this.mMedicalDetails = new String[][]
            {
                {"0","200000","0","35","Not Applicable"},
                {"0","200000","36","45","Not Applicable"},
                {"0","200000","46","55","Not Applicable"},
                {"0","200000","56","99","Rest ECG,FBS"},
                {"200001","500000","0","35","Not Applicable"},
                {"200001","500000","36","45","Not Applicable"},
                {"200001","500000","46","55","Rest ECG,FBS"},
                {"200001","500000","56","99","Rest ECG,Lipidogram,FBS,RUA,Hb%"},
                {"500001","1000000","0","35","Not Applicable"},
                {"500001","1000000","36","45","Not Applicable"},
                {"500001","1000000","46","55","Rest ECG,Lipidogram,FBS,RUA,Hb%"},
                {"500001","1000000","56","99","Rest ECG,Lipidogram,FBS,RUA,Hb%"},
                {"1000001","1500000","0","35","Not Applicable"},
                {"1000001","1500000","36","45","Lipidogram,FBS,RUA,Elisa for HIV,Hb%"},
                {"1000001","1500000","46","55","Rest ECG,SBT-13,RUA,Hb%"},
                {"1000001","1500000","56","99","Rest ECG,Haemogram,SBT-13,RUA,CTMT"},
                {"1500001","3500000","0","35","FBS,Lipidogram,Elisa for HIV,Hb%"},
                {"1500001","3500000","36","45","Rest ECG,SBT-13,RUA,Hb%"},
                {"1500001","3500000","46","55","Rest ECG,Haemogram,SBT-13,RUA,CTMT"},
                {"1500001","3500000","56","99","Rest ECG,Haemogram,SBT-13,RUA,CTMT,HbA1c"},
                {"3500001","5000000","0","35","Rest ECG,SBT-13,RUA,Hb%"},
                {"3500001","5000000","36","45","Rest ECG,Haemogram,SBT-13,RUA,CTMT"},
                {"3500001","5000000","46","55","Rest ECG,Haemogram,SBT-13,RUA,CTMT,HbA1c"},
                {"3500001","5000000","56","99","Rest ECG,Haemogram,SBT-13,RUA,CTMT,HbA1c,Chest X-Ray"},
                {"5000001","0","0","35","Rest ECG,Haemogram,SBT-13,RUA"},
                {"5000001","0","36","45","Rest ECG,Haemogram,SBT-13,RUA,CTMT,HbA1c"},
                {"5000001","0","46","55","Rest ECG,Haemogram,SBT-13,RUA,CTMT,HbA1c,Chest X-Ray"},
                {"5000001","0","56","99","Rest ECG,Haemogram,SBT-13,RUA,CTMT,HbA1c,Chest X-Ray"},
            };

        }else if(planCate.equals("B"))
        {
          //  // System.out..println("In Plan Catagory B ");
            this.mMedicalDetails = new String[][]
            {
                {"0","10000000","0","4","Not Applicable"},
                {"0","10000000","5","9","Height and weight to be mentioned in the ACR, Copy of latest school report"},
                {"0","10000000","10","17","Height and weight to be mentioned in the ACR, Copy of latest school report"},
                {"10000001","0","0","4","Juvenile FMR, Immunization record of the child, Copy of latest school report if attending school"},
                {"10000001","0","5","9","Juvenile FMR, Copy of latest school report"} ,
                {"10000001","0","10","17","Juvenile FMR, Haemogram, SBT-13, Rest ECG, Copy of latest school report"} ,
            };

        }else if(planCate.equals("C"))
        {
         //  // System.out..println("In Plan Catagory C");
            this.mMedicalDetails = new String[][]
            {
                {"0","800000","0","4","Not Applicable"} ,
                {"0","800000","5","9","Height and Weight to be mentioned in the ACR, Copy of latest school report"} ,
                {"0","800000","10","17","Height and weight to be mentioned in the ACR, Copy of latest school report"} ,
                {"800001","2500000","0","4","Immunization record of the child"} ,
                {"800001","2500000","5","9","Height and Weight to be mentioned in the ACR, Copy of latest school report"} ,
                {"800001","2500000","10","17","Juvenile FMR, Copy of latest school report"} ,
                {"2500001","4999999","0","4","Juvenile FMR, Immunization record of the child, Copy of latest school report if attending school"} ,
                {"2500001","4999999","5","9","Juvenile FMR, Copy of latest school report"} ,
                {"2500001","4999999","10","17","Juvenile FMR, Copy of latest school report"} ,
                {"5000000","0","0","4","Juvenile FMR, Immunization record of the child, Copy of latest school report if attending school"},
                {"5000000","0","5","9","Juvenile FMR, Rest ECG, Haemogram, Serum Creatinine, RUA, Elisa test for HIV, HbsAg, Copy of latest school report"},
                {"5000000","0","10","17","Juvenile FMR, Rest ECG, Haemogram, SBT-13, Copy of latest school report"}
            };
        }
        else if(planCate.equals("901"))
        {
        //   // System.out..println("In Plan Catagory 901 ");
            this.mMedicalDetails = new String[][]
            {
                {"50000","100000","0","35","FMR"} ,
                {"50000","100000","36","45","FMR"},
                {"50000","100000","46","50","FMR"} ,
                {"50000","100000","51","55","FMR, FBS, RUA"},
                {"100001","200000","0","35","FMR"} ,
                {"100001","200000","36","45","FMR"},
                {"100001","200000","46","50","FMR, FBS, RUA"},
                {"100001","200000","51","55","FMR, FBS, ECG, RUA, HbA1c"},
                {"200001","300000","0","35","FMR"},
                {"200001","300000","36","45","FMR, FBS, RUA"},
                {"200001","300000","46","50","FMR, FBS, ECG, RUA,HbA1c"},
                {"200001","300000","51","55","FMR, FBS, ECG, RUA,HbA1c"},
                {"300001","0","0","35","FMR"} ,
                {"300001","0","36","45","FMR, FBS, ECG, RUA,HbA1c "},
                {"300001","0","46","50","FMR, FBS, ECG, RUA,HbA1c"},
                {"300001","0","51","55","FMR, FBS, ECG, RUA,HbA1c, CTMT"},
            };
        }

    }  

    private double getFactorSA()
    {
        if(mPlan==88)
        {
            return 2;
        }else if(mPlan==103)
        {
            return 1.5;
        }else if(mPlan==133)
        {
            return 3;
        }else if(mPlan==168)
        {
            return 1.5;
        }else
        {
            return 1;
        }
    }
}

