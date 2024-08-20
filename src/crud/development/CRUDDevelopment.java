/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package crud.development;

import java.util.logging.Level;
import java.util.logging.Logger;

public class CRUDDevelopment {

    public static void main(String[] args) {
        SplashScreen sps = new SplashScreen();
        sps.setVisible(true);
        UserLogin login = new UserLogin();
        for(int s=0; s<=100; s++){
            try {
                Thread.sleep(100);
                sps.loader.setValue(s);
                sps.loadingpercentage.setText(s + "%");
                if(s == 25){
                    sps.loadingtext.setText("Turning on Modules ...");
                }
                if(s == 50){
                    sps.loadingtext.setText("Loading Modules ...");
                }
                if(s == 75){
                    sps.loadingtext.setText("Loading Database ...");
                }
                if (s == 100){
                    sps.loadingtext.setText("Application Started Successfully ...");
                    Thread.sleep(1000);
                    sps.dispose();
                    login.setVisible(true);   
                }
            } catch (InterruptedException ex) {
                Logger.getLogger(SplashScreen.class.getName()).log(Level.SEVERE, null, ex);
            }
        }
    }
    
}
