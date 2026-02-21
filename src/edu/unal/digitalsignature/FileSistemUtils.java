package edu.unal.digitalsignature;

import java.io.*;
import java.security.*;
public class FileSistemUtils {

    public static void SaveBytesToFile(byte[] data, String filename){
        try{
            FileOutputStream fos = new FileOutputStream(filename);
            fos.write(data);
            fos.close();
        }catch (Exception e){
            System.out.println("Error saving file: " + e.toString());
        }
    }

    public static byte[] ReadFileToBytes(String filename){
        try {
            FileInputStream fis = new FileInputStream(filename);
            byte[] result = new byte[fis.available()];
            fis.read(result);
            fis.close();
            return result;
        }catch (Exception e){
            System.out.println("Error reading file: " + e.toString());
            return new byte[0];
        }
    }

    public static void UpdateSignatureFromFile(Signature sig, String filename){
        try{
            FileInputStream fis = new FileInputStream(filename);
            BufferedInputStream bufin = new BufferedInputStream(fis);
            byte[] buffer = new byte[1024];
            int len;
            while((len = bufin.read(buffer)) >= 0){
                sig.update(buffer, 0, len);
            }
            bufin.close();
        }catch (Exception e){
            System.out.println("Error updating signature: " + e.toString());
        }

    }
}
