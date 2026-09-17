/*Contributor 17 feb question2 memo
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package question2116term1;
import javax.swing.*;
/**
 *
 * @author Contributor
 */
public class Question2116term1 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
      
        String sent = "";
        sent = JOptionPane.showInputDialog("Enter the sentence.");
        int qcount = 0;
        int zcount = 0;
        int bif = 0;
      
        int len = 0;
          len = sent.length();
        
         for (bif =0; bif <= len -1; bif=bif+1) {
        /*if (sent.charAt(0) == 'q'|| (sent.charAt(0) == 'Q'))
        {
            qcount = qcount +1;
        } else {
            
            
           
            }
            
            
        }*/
        
             switch (sent.charAt(bif)) {
                 case 'q': qcount = qcount+1; 
                 case 'Q':     
                     break;
                    case 'z': zcount = zcount+1; 
                 case 'Z':     
                     break;  
                     
                     
                     
                 default:
                     
             }
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
         }
         
         System.out.println("Number of z's " + zcount + " number of q's" + qcount);
         
         
    
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
    }
    
}
