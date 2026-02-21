package edu.unal.digitalsignature;

import java.io.*;
import java.security.*;

class GenSig {
    public static void main(String[] args){
        /* Generates a DSA signature */
        if(args.length != 1){
            System.out.println("Usage GenSig: Include filename to sign");
        }
        else try{
            KeyPairGenerator keyGen = KeyPairGenerator.getInstance("DSA", "SUN");
            SecureRandom random = SecureRandom.getInstance("SHA1PRNG", "SUN");

            keyGen.initialize(1024, random);

            KeyPair pair = keyGen.generateKeyPair();
            PrivateKey priv = pair.getPrivate();
            PublicKey pub = pair.getPublic();

            Signature dsa = Signature.getInstance("SHA1withDSA", "SUN");
            dsa.initSign(priv);

            FileSistemUtils.UpdateSignatureFromFile(dsa, args[0]);

            FileSistemUtils.SaveBytesToFile(dsa.sign(), "signature");
            FileSistemUtils.SaveBytesToFile(pub.getEncoded(), "publickey");

        } catch (Exception e){
            System.err.println("Caught exception " + e.toString());
        }
    }
}
