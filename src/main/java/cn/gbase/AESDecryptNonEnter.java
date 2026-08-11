package cn.gbase;


import java.security.Key;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import javax.crypto.Cipher;

public class AESDecryptNonEnter
{
        private static final String KEY_ALGORITHM = "AES";
        private static final String DEFAULT_CIPHER_ALGORITHM = "AES/ECB/PKCS5Padding";

        /**
         * 替换回车、换行、tab特殊字符
         * @param fieldName
         * @return
         * @throws Exception
         */
        public static String decrypt_data_noEnter(String fieldName)
                    
        {
                String resultx  = "";
                String encrypt_str = "";
                Cipher decryptCipher = null;
                if((fieldName.toString()).indexOf("++") == 0){
                        encrypt_str = (fieldName.toString()).substring(2,(fieldName.toString()).length());
                }
                else{
                        encrypt_str = fieldName.toString();
                }
        // 密钥
                byte[] arrBTmp="abcdef0123456789".getBytes();
                int keyLength = 16;
                if (arrBTmp.length != keyLength) {

                      System.out.print("Key长度不是16 byte");
                      return null;
                }
                byte[] arrB = new byte[keyLength];
                for (int i = 0; i < arrBTmp.length && i < arrB.length; i++) {
                        arrB[i] = arrBTmp[i];
                }

                Key key = new javax.crypto.spec.SecretKeySpec(arrB, KEY_ALGORITHM);
                try {
                        decryptCipher = Cipher.getInstance(DEFAULT_CIPHER_ALGORITHM);
                
                decryptCipher.init(Cipher.DECRYPT_MODE, key);

                byte[] arrBx =  encrypt_str.getBytes();
                int iLen = arrBx.length;
                byte[] arrOut = new byte[iLen / 2];
                for (int i = 0; i < iLen; i = i + 2) {
                        String strTmp = new String(arrBx, i, 2);
                        arrOut[i / 2] = (byte) Integer.parseInt(strTmp, 16);
                }
                byte[] decrypt_in_str = arrOut;
                System.out.println(decryptCipher.doFinal(decrypt_in_str));
                resultx  = new String(decryptCipher.doFinal(decrypt_in_str),"GB18030");
                System.out.println(resultx);
                Pattern p = Pattern.compile("\t|\r|\n");
            Matcher m = p.matcher(resultx);
            resultx = m.replaceAll("");
                return resultx.replaceAll("[\\n\\r\\t]", "");
                } catch (Exception e) {
                        // TODO Auto-generated catch block
                        e.printStackTrace();
                        return resultx;
                }
        }
        public static void main(String[] args)
        {
                try {
                        //System.out.println(decrypt_data_noEnter("++RD9GRUBEQT06QA=="));
                        System.out.println(decrypt_data_noEnter("++7df99ba9abcdcd8d44145af2d01c3562"));
                        //System.out.println(decrypt_data_noEnter("++9eea3f2bc086b1a13c9e418d2408d779"));
                        //System.out.println(decrypt_data_noEnter("++ae34491b7e2c95ac72142467b844770ef83198ddd65cd28fe011add6899357daace4a8ce0a92648067837d51f6fed124"));
                } catch (Exception e) {
                        // TODO Auto-generated catch block
                        e.printStackTrace();
                        
                }
        }

}