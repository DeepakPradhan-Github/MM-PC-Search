/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */

package com.datacom.mmpc;

/**
 *
 * @author smitad
 */
public class EncryptKey
{
   public EncryptKey()
   {}

   public String encryptUnlockKey(String unlockKey)
   {
        String assign,encryptedUnlockKey="";
         for(int i=0;i<unlockKey.length();i++)
         {         
             switch(unlockKey.charAt(i))
             {
                case '0':
                    for(int j=0;j<unlockKey.length();j++)
                    {
                       switch(unlockKey.charAt(j))
                       {
                         case '0':
                                    assign="y";
                                    encryptedUnlockKey = encryptedUnlockKey
                                                        + assign;
                                    break;

                         case '1':

                                assign="9";
                                encryptedUnlockKey = encryptedUnlockKey
                                                     + assign;
                                break;

                         case '2':

                                assign="z";
                                encryptedUnlockKey = encryptedUnlockKey
                                                     + assign;
                                break;

                         case '3':

                                assign="m";
                                encryptedUnlockKey = encryptedUnlockKey
                                                     + assign;
                                break;

                         case '4':

                                assign="d";
                                encryptedUnlockKey = encryptedUnlockKey
                                                    + assign;
                                break;

                         case '5':

                                assign="5";
                                encryptedUnlockKey = encryptedUnlockKey
                                                     + assign;
                                break;

                         case '6':

                                assign="k";
                                encryptedUnlockKey = encryptedUnlockKey
                                                     + assign;
                                break;

                         case '7':

                                assign="t";
                                encryptedUnlockKey = encryptedUnlockKey
                                                    + assign;
                                break;

                         case '8':

                                assign="j";
                                encryptedUnlockKey= encryptedUnlockKey
                                                    + assign;
                                break;

                         case '9':
                                assign="c";
                                encryptedUnlockKey=encryptedUnlockKey
                                                    + assign;
                                break;
                                default:

                        }
               }
               break;

                 case '1':
                    for(int j=0;j<unlockKey.length();j++)
                    {
                       switch(unlockKey.charAt(j))
                       {
                         case '0':
                                    assign="6";
                                    encryptedUnlockKey = encryptedUnlockKey
                                                        + assign;
                                    break;

                         case '1':

                                assign="j";
                                encryptedUnlockKey = encryptedUnlockKey
                                                     + assign;
                                break;

                         case '2':

                                assign="w";
                                encryptedUnlockKey = encryptedUnlockKey
                                                     + assign;
                                break;

                         case '3':

                                assign="3";
                                encryptedUnlockKey = encryptedUnlockKey
                                                     + assign;
                                break;

                         case '4':

                                assign="a";
                                encryptedUnlockKey = encryptedUnlockKey
                                                    + assign;
                                break;

                         case '5':

                                assign="5";
                                encryptedUnlockKey = encryptedUnlockKey
                                                     + assign;
                                break;

                         case '6':

                                assign="s";
                                encryptedUnlockKey = encryptedUnlockKey
                                                     + assign;
                                break;

                         case '7':

                                assign="b";
                                encryptedUnlockKey = encryptedUnlockKey
                                                    + assign;
                                break;

                         case '8':

                                assign="q";
                                encryptedUnlockKey= encryptedUnlockKey
                                                    + assign;
                                break;

                         case '9':
                                assign="4";
                                encryptedUnlockKey=encryptedUnlockKey
                                                    + assign;
                                break;
                                default:

                        }
               }
               break;

                 case '2':
                    for(int j=0;j<unlockKey.length();j++)
                    {
                       switch(unlockKey.charAt(j))
                       {
                         case '0':
                                    assign="b";
                                    encryptedUnlockKey = encryptedUnlockKey
                                                        + assign;
                                    break;

                         case '1':

                                assign="m";
                                encryptedUnlockKey = encryptedUnlockKey
                                                     + assign;
                                break;

                         case '2':

                                assign="4";
                                encryptedUnlockKey = encryptedUnlockKey
                                                     + assign;
                                break;

                         case '3':

                                assign="t";
                                encryptedUnlockKey = encryptedUnlockKey
                                                     + assign;
                                break;

                         case '4':

                                assign="1";
                                encryptedUnlockKey = encryptedUnlockKey
                                                    + assign;
                                break;

                         case '5':

                                assign="z";
                                encryptedUnlockKey = encryptedUnlockKey
                                                     + assign;
                                break;

                         case '6':

                                assign="e";
                                encryptedUnlockKey = encryptedUnlockKey
                                                     + assign;
                                break;

                         case '7':

                                assign="3";
                                encryptedUnlockKey = encryptedUnlockKey
                                                    + assign;
                                break;

                         case '8':

                                assign="v";
                                encryptedUnlockKey= encryptedUnlockKey
                                                    + assign;
                                break;

                         case '9':
                                assign="5";
                                encryptedUnlockKey=encryptedUnlockKey
                                                    + assign;
                                break;
                                default:

                        }
               }
               break;

                 case '3':
                    for(int j=0;j<unlockKey.length();j++)
                    {
                       switch(unlockKey.charAt(j))
                       {
                         case '0':
                                    assign="6";
                                    encryptedUnlockKey = encryptedUnlockKey
                                                        + assign;
                                    break;

                         case '1':

                                assign="3";
                                encryptedUnlockKey = encryptedUnlockKey
                                                     + assign;
                                break;

                         case '2':

                                assign="g";
                                encryptedUnlockKey = encryptedUnlockKey
                                                     + assign;
                                break;

                         case '3':

                                assign="h";
                                encryptedUnlockKey = encryptedUnlockKey
                                                     + assign;
                                break;

                         case '4':

                                assign="r";
                                encryptedUnlockKey = encryptedUnlockKey
                                                    + assign;
                                break;

                         case '5':

                                assign="7";
                                encryptedUnlockKey = encryptedUnlockKey
                                                     + assign;
                                break;

                         case '6':

                                assign="k";
                                encryptedUnlockKey = encryptedUnlockKey
                                                     + assign;
                                break;

                         case '7':

                                assign="5";
                                encryptedUnlockKey = encryptedUnlockKey
                                                    + assign;
                                break;

                         case '8':

                                assign="f";
                                encryptedUnlockKey= encryptedUnlockKey
                                                    + assign;
                                break;

                         case '9':
                                assign="e";
                                encryptedUnlockKey=encryptedUnlockKey
                                                    + assign;
                                break;
                                default:

                        }
               }
               break;

                 case '4':
                    for(int j=0;j<unlockKey.length();j++)
                    {
                       switch(unlockKey.charAt(j))
                       {
                         case '0':
                                    assign="9";
                                    encryptedUnlockKey = encryptedUnlockKey
                                                        + assign;
                                    break;

                         case '1':

                                assign="e";
                                encryptedUnlockKey = encryptedUnlockKey
                                                     + assign;
                                break;

                         case '2':

                                assign="2";
                                encryptedUnlockKey = encryptedUnlockKey
                                                     + assign;
                                break;

                         case '3':

                                assign="t";
                                encryptedUnlockKey = encryptedUnlockKey
                                                     + assign;
                                break;

                         case '4':

                                assign="p";
                                encryptedUnlockKey = encryptedUnlockKey
                                                    + assign;
                                break;

                         case '5':

                                assign="5";
                                encryptedUnlockKey = encryptedUnlockKey
                                                     + assign;
                                break;

                         case '6':

                                assign="w";
                                encryptedUnlockKey = encryptedUnlockKey
                                                     + assign;
                                break;

                         case '7':

                                assign="n";
                                encryptedUnlockKey = encryptedUnlockKey
                                                    + assign;
                                break;

                         case '8':

                                assign="u";
                                encryptedUnlockKey= encryptedUnlockKey
                                                    + assign;
                                break;

                         case '9':
                                assign="y";
                                encryptedUnlockKey=encryptedUnlockKey
                                                    + assign;
                                break;
                                default:
                        }
               }
               break;

                 case '5':
                    for(int j=0;j<unlockKey.length();j++)
                    {
                       switch(unlockKey.charAt(j))
                       {
                         case '0':
                                    assign="4";
                                    encryptedUnlockKey = encryptedUnlockKey
                                                        + assign;
                                    break;

                         case '1':

                                assign="1";
                                encryptedUnlockKey = encryptedUnlockKey
                                                     + assign;
                                break;

                         case '2':

                                assign="i";
                                encryptedUnlockKey = encryptedUnlockKey
                                                     + assign;
                                break;

                         case '3':

                                assign="f";
                                encryptedUnlockKey = encryptedUnlockKey
                                                     + assign;
                                break;

                         case '4':

                                assign="d";
                                encryptedUnlockKey = encryptedUnlockKey
                                                    + assign;
                                break;

                         case '5':

                                assign="3";
                                encryptedUnlockKey = encryptedUnlockKey
                                                     + assign;
                                break;

                         case '6':

                                assign="m";
                                encryptedUnlockKey = encryptedUnlockKey
                                                     + assign;
                                break;

                         case '7':

                                assign="x";
                                encryptedUnlockKey = encryptedUnlockKey
                                                    + assign;
                                break;

                         case '8':

                                assign="j";
                                encryptedUnlockKey= encryptedUnlockKey
                                                    + assign;
                                break;

                         case '9':
                                assign="8";
                                encryptedUnlockKey=encryptedUnlockKey
                                                    + assign;
                                break;
                                default:

                        }
               }
               break;

                 case '6':
                    for(int j=0;j<unlockKey.length();j++)
                    {
                       switch(unlockKey.charAt(j))
                       {
                         case '0':
                                    assign="4";
                                    encryptedUnlockKey = encryptedUnlockKey
                                                        + assign;
                                    break;

                         case '1':

                                assign="s";
                                encryptedUnlockKey = encryptedUnlockKey
                                                     + assign;
                                break;

                         case '2':

                                assign="v";
                                encryptedUnlockKey = encryptedUnlockKey
                                                     + assign;
                                break;

                         case '3':

                                assign="d";
                                encryptedUnlockKey = encryptedUnlockKey
                                                     + assign;
                                break;

                         case '4':

                                assign="1";
                                encryptedUnlockKey = encryptedUnlockKey
                                                    + assign;
                                break;

                         case '5':

                                assign="b";
                                encryptedUnlockKey = encryptedUnlockKey
                                                     + assign;
                                break;

                         case '6':

                                assign="5";
                                encryptedUnlockKey = encryptedUnlockKey
                                                     + assign;
                                break;

                         case '7':

                                assign="j";
                                encryptedUnlockKey = encryptedUnlockKey
                                                    + assign;
                                break;

                         case '8':

                                assign="e";
                                encryptedUnlockKey= encryptedUnlockKey
                                                    + assign;
                                break;

                         case '9':
                                assign="8";
                                encryptedUnlockKey=encryptedUnlockKey
                                                    + assign;
                                break;
                                default:

                        }
               }
               break;

                 case '7':
                    for(int j=0;j<unlockKey.length();j++)
                    {
                       switch(unlockKey.charAt(j))
                       {
                         case '0':
                                    assign="3";
                                    encryptedUnlockKey = encryptedUnlockKey
                                                        + assign;
                                    break;

                         case '1':

                                assign="1";
                                encryptedUnlockKey = encryptedUnlockKey
                                                     + assign;
                                break;

                         case '2':

                                assign="m";
                                encryptedUnlockKey = encryptedUnlockKey
                                                     + assign;
                                break;

                         case '3':

                                assign="g";
                                encryptedUnlockKey = encryptedUnlockKey
                                                     + assign;
                                break;

                         case '4':

                                assign="d";
                                encryptedUnlockKey = encryptedUnlockKey
                                                    + assign;
                                break;

                         case '5':

                                assign="4";
                                encryptedUnlockKey = encryptedUnlockKey
                                                     + assign;
                                break;

                         case '6':

                                assign="a";
                                encryptedUnlockKey = encryptedUnlockKey
                                                     + assign;
                                break;

                         case '7':

                                assign="t";
                                encryptedUnlockKey = encryptedUnlockKey
                                                    + assign;
                                break;

                         case '8':

                                assign="9";
                                encryptedUnlockKey= encryptedUnlockKey
                                                    + assign;
                                break;

                         case '9':
                                assign="r";
                                encryptedUnlockKey=encryptedUnlockKey
                                                    + assign;
                                break;
                                default:

                        }
               }
               break;

                 case '8':
                    for(int j=0;j<unlockKey.length();j++)
                    {
                       switch(unlockKey.charAt(j))
                       {
                         case '0':
                                    assign="6";
                                    encryptedUnlockKey = encryptedUnlockKey
                                                        + assign;
                                    break;

                         case '1':

                                assign="2";
                                encryptedUnlockKey = encryptedUnlockKey
                                                     + assign;
                                break;

                         case '2':

                                assign="h";
                                encryptedUnlockKey = encryptedUnlockKey
                                                     + assign;
                                break;

                         case '3':

                                assign="s";
                                encryptedUnlockKey = encryptedUnlockKey
                                                     + assign;
                                break;

                         case '4':

                                assign="9";
                                encryptedUnlockKey = encryptedUnlockKey
                                                    + assign;
                                break;

                         case '5':

                                assign="j";
                                encryptedUnlockKey = encryptedUnlockKey
                                                     + assign;
                                break;

                         case '6':

                                assign="1";
                                encryptedUnlockKey = encryptedUnlockKey
                                                     + assign;
                                break;

                         case '7':

                                assign="f";
                                encryptedUnlockKey = encryptedUnlockKey
                                                    + assign;
                                break;

                         case '8':

                                assign="n";
                                encryptedUnlockKey= encryptedUnlockKey
                                                    + assign;
                                break;

                         case '9':
                                assign="e";
                                encryptedUnlockKey=encryptedUnlockKey
                                                    + assign;
                                break;
                                default:

                        }
               }
               break;


               case '9':
                    for(int j=0;j<unlockKey.length();j++)
                    {
                       switch(unlockKey.charAt(j))
                       {
                         case '0':
                                    assign="z";
                                    encryptedUnlockKey = encryptedUnlockKey
                                                        + assign;
                                    break;

                         case '1':

                                assign="7";
                                encryptedUnlockKey = encryptedUnlockKey
                                                     + assign;
                                break;

                         case '2':

                                assign="u";
                                encryptedUnlockKey = encryptedUnlockKey
                                                     + assign;
                                break;

                         case '3':

                                assign="3";
                                encryptedUnlockKey = encryptedUnlockKey
                                                     + assign;
                                break;

                         case '4':

                                assign="6";
                                encryptedUnlockKey = encryptedUnlockKey
                                                    + assign;
                                break;

                         case '5':

                                assign="8";
                                encryptedUnlockKey = encryptedUnlockKey
                                                     + assign;
                                break;

                         case '6':

                                assign="k";
                                encryptedUnlockKey = encryptedUnlockKey
                                                     + assign;
                                break;

                         case '7':

                                assign="e";
                                encryptedUnlockKey = encryptedUnlockKey
                                                    + assign;
                                break;

                         case '8':

                                assign="b";
                                encryptedUnlockKey= encryptedUnlockKey
                                                    + assign;
                                break;

                         case '9':
                                assign="q";
                                encryptedUnlockKey=encryptedUnlockKey
                                                    + assign;
                                break;
                                default:

                        }
               }
               default:
          }
          break;

       }
       return encryptedUnlockKey;


    }

   public int key2SendForDecryption(char key)
   {
  //     System.out.println("Key is  :: " + key);
       switch(key)
       {
           case '0':
               return 3;
           case '1':
               return 5;
           case '2':
               return 8;
           case '3':
               return 7;
           case '4':
               return 1;
           case '5':
               return 2;
           case '6':
               return 9;
           case '7':
               return 4;
           case '8':
               return 6;
           case '9':
               return 0;
           default:
       }
       return key;
   }
}
