/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package login;

import javax.swing.JProgressBar;

/**
 *
 * @author ACER
 */
public class cargar extends Thread{
    JProgressBar progreso;
    public cargar(JProgressBar progreso){
        super();
        this.progreso=progreso;
    }
    @Override
    public void run(){
      for(int i=0;i<=300;i++){
          progreso.setValue(i);
          pausa(30);
      }  
    }public void pausa(int mlSeg){
        try{
            Thread.sleep(mlSeg);
        }
        catch(Exception e){
            
        }
    }
    
}
