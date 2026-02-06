/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package komunikacija;

import java.io.EOFException;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.net.Socket;

/**
 *
 * @author anastankovic
 */
public class Komunikacija extends Thread{
    
    
   private Socket s;
   
   private static Komunikacija instance;

    private Komunikacija() {
        
           try {
           s= new Socket("localhost", 9000);
           
           
       } catch (IOException ex) {
           System.getLogger(Komunikacija.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
       }
        
    }

    public static Komunikacija getInstance() {
        
        if(instance==null){
            
            instance=new Komunikacija();
        }
        
        return instance;
    }

    
    public Socket getS() {
        return s;
    }
    
    
    
    

    
    
    
       public ServerskiOdgovor primiOdgovor() {
        
        try {
            ObjectInputStream ois = new ObjectInputStream(s.getInputStream());
            
            return (ServerskiOdgovor) ois.readObject();
        }
        catch(EOFException ex){
            return null;
        }
        
        catch (IOException ex) {
            System.getLogger(Komunikacija.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        } catch (ClassNotFoundException ex) {
            System.getLogger(Komunikacija.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        }
        return null;
    }
    
    public void posaljiZahtev(KlijentskiZahtev kz){
        
        try {
            ObjectOutputStream oos = new ObjectOutputStream(s.getOutputStream());
            
            oos.writeObject(kz);
            
            oos.flush();
        } catch (IOException ex) {
            System.getLogger(Komunikacija.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        }
        
        
    }
    
    
    
    
}
