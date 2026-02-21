package edu.unal.digitalsignature;
import java.io.*;
import java.security.*;
import java.security.spec.*;

public class VerSig {

    public static void main(String[] args) {

        /* Verify a DSA signature */

        if (args.length != 3) {
            System.out.println("Usage VerSig: Include 'Public key', 'Signature File' and 'Data File'");
        }
        else try {
            /* Read the public key */
            byte[] encKey = FileSistemUtils.ReadFileToBytes(args[0]);

            X509EncodedKeySpec pubKeySpec = new X509EncodedKeySpec(encKey);
            KeyFactory keyFactory = KeyFactory.getInstance("DSA", "SUN");
            PublicKey pubKey = keyFactory.generatePublic(pubKeySpec);

            byte[] sigToVerify = FileSistemUtils.ReadFileToBytes(args[1]);

            Signature sig = Signature.getInstance("SHA1withDSA", "SUN");
            sig.initVerify(pubKey);

            FileSistemUtils.UpdateSignatureFromFile(sig, args[2]);

            boolean verifies = sig.verify(sigToVerify);
            System.out.println("signature verifies: " + verifies);
        } catch (Exception e) {
            System.err.println("Caught exception " + e.toString());
        }
    }
}
