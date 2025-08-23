package com.expedia.bookings.androidcommon.utils;

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.security.spec.InvalidKeySpecException;
import javax.crypto.Cipher;
import javax.crypto.CipherOutputStream;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.SecretKey;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.PBEKeySpec;
import javax.crypto.spec.PBEParameterSpec;
import org.msgpack.core.MessagePack;

/* loaded from: classes3.dex */
public class FileCipher {
    private static final String KEY_FACTORY = "PBEWITHSHA-256AND256BITAES-CBC-BC";
    private static final int KEY_ITERATION_COUNT = 100;
    private static final int KEY_LENGTH = 32;
    private static final byte[] SALT = {-92, 11, MessagePack.Code.EXT16, 52, MessagePack.Code.FIXEXT4, -107, -13, 18};
    private Cipher mDecryptCipher;
    private Cipher mEncryptCipher;
    private boolean mInitialized;

    public FileCipher() {
    }

    public boolean isInitialized() {
        return this.mInitialized;
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x005a A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.String loadSecureData(java.io.File r8) throws java.lang.Throwable {
        /*
            r7 = this;
            java.lang.String r0 = "Error opening BufferReader to load secure data."
            boolean r1 = r7.mInitialized
            r2 = 0
            java.lang.String r3 = "androidutils"
            if (r1 != 0) goto Lf
            java.lang.String r7 = "File cipher is not initialized."
            com.expedia.bookings.androidcommon.utils.Log.m40569w(r3, r7)
            return r2
        Lf:
            java.io.BufferedReader r1 = new java.io.BufferedReader     // Catch: java.lang.Throwable -> L45 java.io.IOException -> L47
            java.io.InputStreamReader r4 = new java.io.InputStreamReader     // Catch: java.lang.Throwable -> L45 java.io.IOException -> L47
            javax.crypto.CipherInputStream r5 = new javax.crypto.CipherInputStream     // Catch: java.lang.Throwable -> L45 java.io.IOException -> L47
            java.io.FileInputStream r6 = new java.io.FileInputStream     // Catch: java.lang.Throwable -> L45 java.io.IOException -> L47
            r6.<init>(r8)     // Catch: java.lang.Throwable -> L45 java.io.IOException -> L47
            javax.crypto.Cipher r7 = r7.mDecryptCipher     // Catch: java.lang.Throwable -> L45 java.io.IOException -> L47
            r5.<init>(r6, r7)     // Catch: java.lang.Throwable -> L45 java.io.IOException -> L47
            r4.<init>(r5)     // Catch: java.lang.Throwable -> L45 java.io.IOException -> L47
            r1.<init>(r4)     // Catch: java.lang.Throwable -> L45 java.io.IOException -> L47
            java.lang.StringBuffer r7 = new java.lang.StringBuffer     // Catch: java.lang.Throwable -> L34 java.io.IOException -> L37
            r7.<init>()     // Catch: java.lang.Throwable -> L34 java.io.IOException -> L37
        L2a:
            java.lang.String r8 = r1.readLine()     // Catch: java.lang.Throwable -> L34 java.io.IOException -> L37
            if (r8 == 0) goto L39
            r7.append(r8)     // Catch: java.lang.Throwable -> L34 java.io.IOException -> L37
            goto L2a
        L34:
            r7 = move-exception
            r2 = r1
            goto L58
        L37:
            r7 = move-exception
            goto L49
        L39:
            java.lang.String r7 = r7.toString()     // Catch: java.lang.Throwable -> L34 java.io.IOException -> L37
            r1.close()     // Catch: java.io.IOException -> L41
            return r7
        L41:
            com.expedia.bookings.androidcommon.utils.Log.m40556e(r3, r0)
            return r7
        L45:
            r7 = move-exception
            goto L58
        L47:
            r7 = move-exception
            r1 = r2
        L49:
            java.lang.String r8 = "Could not load secure data."
            com.expedia.bookings.androidcommon.utils.Log.m40557e(r3, r8, r7)     // Catch: java.lang.Throwable -> L34
            if (r1 == 0) goto L57
            r1.close()     // Catch: java.io.IOException -> L54
            goto L57
        L54:
            com.expedia.bookings.androidcommon.utils.Log.m40556e(r3, r0)
        L57:
            return r2
        L58:
            if (r2 == 0) goto L61
            r2.close()     // Catch: java.io.IOException -> L5e
            goto L61
        L5e:
            com.expedia.bookings.androidcommon.utils.Log.m40556e(r3, r0)
        L61:
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.expedia.bookings.androidcommon.utils.FileCipher.loadSecureData(java.io.File):java.lang.String");
    }

    public boolean saveSecureData(File file, String str) throws Throwable {
        BufferedWriter bufferedWriter;
        if (!this.mInitialized) {
            Log.m40569w(Params.LOGGING_TAG, "File cipher is not initialized.");
            return false;
        }
        File file2 = new File(file.getParentFile(), "tmp");
        BufferedWriter bufferedWriter2 = null;
        try {
            try {
                bufferedWriter = new BufferedWriter(new OutputStreamWriter(new CipherOutputStream(new FileOutputStream(file2), this.mEncryptCipher)));
            } catch (Throwable th4) {
                th = th4;
            }
        } catch (IOException e14) {
            e = e14;
        }
        try {
            bufferedWriter.write(str);
            bufferedWriter.close();
            try {
                bufferedWriter.close();
                return file2.renameTo(file);
            } catch (IOException unused) {
                Log.m40556e(Params.LOGGING_TAG, "Error opening the writer for saving secure data.");
                return false;
            }
        } catch (IOException e15) {
            e = e15;
            bufferedWriter2 = bufferedWriter;
            Log.m40557e(Params.LOGGING_TAG, "Could not save secure data.", e);
            if (bufferedWriter2 != null) {
                try {
                    bufferedWriter2.close();
                } catch (IOException unused2) {
                    Log.m40556e(Params.LOGGING_TAG, "Error opening the writer for saving secure data.");
                }
            }
            return false;
        } catch (Throwable th5) {
            th = th5;
            bufferedWriter2 = bufferedWriter;
            if (bufferedWriter2 != null) {
                try {
                    bufferedWriter2.close();
                } catch (IOException unused3) {
                    Log.m40556e(Params.LOGGING_TAG, "Error opening the writer for saving secure data.");
                    return false;
                }
            }
            throw th;
        }
    }

    public FileCipher(String str) throws InvalidKeySpecException, NoSuchPaddingException, NoSuchAlgorithmException, InvalidKeyException, InvalidAlgorithmParameterException {
        this.mInitialized = false;
        try {
            char[] charArray = str.toCharArray();
            byte[] bArr = SALT;
            SecretKey secretKeyGenerateSecret = SecretKeyFactory.getInstance(KEY_FACTORY).generateSecret(new PBEKeySpec(charArray, bArr, 100, 32));
            PBEParameterSpec pBEParameterSpec = new PBEParameterSpec(bArr, 100);
            Cipher cipher = Cipher.getInstance(KEY_FACTORY);
            this.mEncryptCipher = cipher;
            cipher.init(1, secretKeyGenerateSecret, pBEParameterSpec);
            Cipher cipher2 = Cipher.getInstance(KEY_FACTORY);
            this.mDecryptCipher = cipher2;
            cipher2.init(2, secretKeyGenerateSecret, pBEParameterSpec);
            this.mInitialized = true;
        } catch (Exception e14) {
            Log.m40570w(Params.LOGGING_TAG, "Could not create encryption/decryption ciphers.", e14);
        }
    }
}
