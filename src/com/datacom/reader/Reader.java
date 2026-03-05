/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */

package com.datacom.reader;

import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.Vector;
import android.content.Context;
import android.content.res.Resources;

/**
 *
 * @author nikunju
 */
public class Reader {
    private String[] searchData;
    private int[] index;
    private String filePath;
    private boolean matchOnce;
    private int[] requiredDataIndex;
    private Vector requiredData;
    private Vector multiSearchData;
    private int searchNo;
    private Context context;
    
    public Reader(Context context,String[] serchData,int[] indx,String  fileName,boolean mtchOnce,int[] requiredDataIndex){
    	this.context=context;
        searchData=serchData;
        index=indx;
        this.filePath=fileName;
        matchOnce=mtchOnce;
        this.requiredDataIndex=requiredDataIndex;
    }

    public Reader(Context context,Vector multiSerchData,int[] indx,String fileNme,int[] requiredDataIndex){
    	this.context=context;
        multiSearchData=multiSerchData;
        searchNo=multiSearchData.size();
        index=indx;
        filePath=fileNme;
        this.requiredDataIndex=requiredDataIndex;
    }

    public Reader(Context context) {
    	this.context=context;
    }

    public void searchData()
    {
        InputStream fis = null;
        boolean firstHeaderRecord = true;
        InputStreamReader reader = null;
        requiredData=new Vector();
        int searchNoTemp=0;
        try
        {	
        	Resources res=context.getResources();
        	InputStream is=res.getAssets().open(filePath);
        
            //InputStream is = getClass().getResourceAsStream(filePath);
            if(is!=null){
                reader = new InputStreamReader(is);
            String line = null;
            //Ignore Headerrecord
            if (firstHeaderRecord)
            {
                line = readLine(reader);
            }
            while (((line = readLine(reader)) != null))
            {
                String str[] = split(line);
                if(searchNo == 0 ){
                    if(findMatching(str)== true)
                    {
                        if(matchOnce == true )
                        {
                            break;
                        }
                    }
                }else{
                    if(searchNoTemp<searchNo)
                    {
                        searchData=(String[])multiSearchData.elementAt(searchNoTemp);
                    }else if(searchNoTemp == searchNo){
                        //done with search
                        break;
                    }
                    if(findMatching(str) == true)
                    {
                        searchNoTemp++;
                    }
                }
                
            }
            }
        } catch (Exception e)
        {
            //	//System.out.println(e);
            e.printStackTrace();
        } finally
        {
            try
            {
                if (reader != null)
                {
                    reader.close();
                }
                if (fis != null)
                {
                    fis.close();
                }

            } catch (IOException e)
            {
                //			//System.out.println(e);
                e.printStackTrace();
            }
        }
    }

    private String readLine(InputStreamReader reader) throws IOException
    {

        int readChar = reader.read();
        StringBuffer string = new StringBuffer();

        if (readChar == -1)
        {
            return null;
        }

        while (readChar != -1 && readChar != '\n')
        {
            if (readChar != '\r')
            {
                string.append((char) readChar);
            }
            readChar = reader.read();
        }
        return string.toString();
    }

    private String[] split(String readline) throws IOException
    {
        String[] str = new String[25];
        char[] chr = readline.toCharArray();
        StringBuffer str1 = new StringBuffer();
        int k = 0;
        for (int i = 0; i < chr.length; i++)
        {
            char chr1;
            if (((chr1 = chr[i]) != '\t') && chr1 != -1)
            {
                str1.append(chr1);
            } else
            {
                str[k] = str1.toString().trim();
                str1 = new StringBuffer();
                k++;
            }
        }


        str[k] = str1.toString().trim();
        str1 = null;
        return str;
    }

    public boolean findMatching(String[] str)
    {
       String[] fileData=new String[searchData.length];
       int foundMatch=0;
       for(int a=0;a<str.length;a++){
           if(a<index.length && a==index[a]){
               fileData[a]=str[a];
           }
       }
        for(int a=0;a<searchData.length;a++){
                if(searchData[a].equals(fileData[a])){
                    foundMatch++;
                }
        }

       String[] requiredTempData=new String[requiredDataIndex.length];
       if(foundMatch == searchData.length){
           int counter=0;
           for(int a=0;a<str.length;a++){
               for(int b=0;b<requiredDataIndex.length;b++){
                   if(a == requiredDataIndex[b]){
                        requiredTempData[counter]=str[a];
                        counter++;
                    }
               }
           }
           requiredData.addElement(requiredTempData);
           return true;
       }else{
           return false;
       }
    }
    public Vector getrequiredData(){
        return requiredData;
    }

    public void getRange(String fileName,int index){
        //gets the start and end of that column
        InputStream fis = null;
        String previousData="";
        boolean readAfterHeader=true;//after header
        boolean firstHeaderRecord = true;
        InputStreamReader reader = null;
        requiredData=new Vector();
        try
        {
        	Resources res=context.getResources();
        	InputStream is=res.getAssets().open(fileName);
            if(is!=null){
                reader = new InputStreamReader(is);
            String line = null;
            //Ignore Headerrecord
            if (firstHeaderRecord)
            {
                line = readLine(reader);
            }
            while (((line = readLine(reader)) != null))
            {
                String str[] = split(line);
                if(readAfterHeader == true ){
                    requiredData.addElement(str[index]);
                   // System.out.println("Start == "+ str[index]);
                    readAfterHeader=false;
                }else {
                    previousData=str[index];
                }
            }
            if(previousData.equals("")){
                //if there is only one element in the file, then start =  end
                String singleData=(String)requiredData.elementAt(0);
                previousData=singleData;
                requiredData.addElement(singleData);
            }else
                requiredData.addElement(previousData);//Store last data, of the column
          //  System.out.println("PreviousData == "+ previousData);
            }
        } catch (Exception e)
        {
            //	//System.out.println(e);
            e.printStackTrace();
        } finally
        {
            try
            {
                if (reader != null)
                {
                    reader.close();
                }
                if (fis != null)
                {
                    fis.close();
                }

            } catch (IOException e)
            {
                //			//System.out.println(e);
                e.printStackTrace();
            }
        }
    }

    public void getRowColData(String fileName,int rowIndex,int[] colIndex){
        int count=0;
        InputStream fis = null;
        InputStreamReader reader = null;
        requiredData=new Vector();
        try
        {
            Resources res=context.getResources();
        	InputStream is=res.getAssets().open(fileName);
            if(is!=null)
            {
                reader = new InputStreamReader(is);
                String line = null;
                while (((line = readLine(reader)) != null))
                {
                    String str[] = split(line);
                    if(count == rowIndex ){
                       for(int a=0;a<str.length;a++){
                           for(int b=0 ; b<colIndex.length ; b++){
                               if(a == colIndex[b]){
                                    requiredData.addElement(str[a]);
                                }
                           }
                       }
                    }
                    count++;
                }
            }
        }
        catch (Exception e)
        {
            //	//System.out.println(e);
            e.printStackTrace();
        } finally
        {
            try
            {
                if (reader != null)
                {
                    reader.close();
                }
                if (fis != null)
                {
                    fis.close();
                }

            } catch (IOException e)
            {
                //			//System.out.println(e);
                e.printStackTrace();
            }
        }
    }

    //rangeRowIndex < newRowIndex(calculated), so that newRowIndex data can be obtained
    //minRangeColIndex,get min
    //findDataFor, use to calculate newRowIndex
    //returnColIndex, return required column data
    public void getRangeFindRowColData(String fileName, int rangeRowIndex, int minRangeColIndex, int findDataFor, int[] returnColIndex) {
       
        int count=0;
        this.filePath=fileName;       
        InputStreamReader reader = null;
        requiredData=new Vector();
        try
        {
        	Resources res=this.context.getResources();
        	InputStream is=res.getAssets().open(filePath);
        	//System.out.println("FilePath " + filePath);
            if(is!=null)
            {
                reader = new InputStreamReader(is);
                String line = null;
                int newRowIndex=0;//newRowIndex,exact index in the text file
                while (((line = readLine(reader)) != null))
                {
                    String str[] = split(line);
                    if(count == rangeRowIndex )
                    {
                        //get Range min and max
                        int min=Integer.parseInt(str[minRangeColIndex]);
                        newRowIndex=findDataFor-min+2;
                      //  System.out.println("NewRowIndex "+ newRowIndex);
                    }
                    else if(count == newRowIndex ){
                       for(int a=0;a<str.length;a++){
                           for(int b=0 ; b<returnColIndex.length ; b++)
                           {
                               if(a == returnColIndex[b])
                               {
                                    requiredData.addElement(str[a]);
                               }
                           }
                       }
                    }else if(count > newRowIndex){
                        break;
                    }else if(newRowIndex < 0){
                        break;
                    }
                    count++;
                }
            }
        }
        catch (Exception e)
        {
            //	//System.out.println(e);
            e.printStackTrace();
        } finally
        {
            try
            {
                if (reader != null)
                {
                    reader.close();
                }              

            } catch (IOException e)
            {
                //			//System.out.println(e);
                e.printStackTrace();
            }
        }
    }
}
