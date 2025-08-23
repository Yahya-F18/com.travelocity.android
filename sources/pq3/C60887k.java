package pq3;

import android.util.Log;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.math.BigInteger;
import java.security.MessageDigest;

/* renamed from: pq3.k */
/* loaded from: classes11.dex */
public class C60887k {
    /* renamed from: a */
    public static String m190258a(InputStream inputStream) throws IOException {
        StringBuilder sb4;
        StringBuilder sb5 = new StringBuilder();
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStream));
        while (true) {
            try {
                try {
                    String line = bufferedReader.readLine();
                    if (line == null) {
                        try {
                            break;
                        } catch (IOException e14) {
                            e = e14;
                            sb4 = new StringBuilder();
                            sb4.append("------ getStringFromInputStream ");
                            sb4.append(e.getMessage());
                            Log.e("DetailUtil", sb4.toString());
                            return sb5.toString();
                        }
                    }
                    sb5.append(line);
                    sb5.append("\n");
                } catch (IOException e15) {
                    Log.e("DetailUtil", "------ getStringFromInputStream " + e15.getMessage());
                    try {
                        bufferedReader.close();
                    } catch (IOException e16) {
                        e = e16;
                        sb4 = new StringBuilder();
                        sb4.append("------ getStringFromInputStream ");
                        sb4.append(e.getMessage());
                        Log.e("DetailUtil", sb4.toString());
                        return sb5.toString();
                    }
                }
            } catch (Throwable th4) {
                try {
                    bufferedReader.close();
                } catch (IOException e17) {
                    Log.e("DetailUtil", "------ getStringFromInputStream " + e17.getMessage());
                }
                throw th4;
            }
        }
        bufferedReader.close();
        return sb5.toString();
    }

    /* renamed from: b */
    public static String m190259b(String str) throws InterruptedException, IOException {
        try {
            Process processExec = Runtime.getRuntime().exec(str);
            String strM190258a = m190258a(processExec.getInputStream());
            try {
                try {
                    processExec.waitFor();
                    return strM190258a;
                } catch (Exception unused) {
                    return strM190258a;
                }
            } catch (Exception unused2) {
                processExec.destroy();
                return strM190258a;
            }
        } catch (IOException unused3) {
            return null;
        }
    }

    /* renamed from: c */
    public static String m190260c(byte[] bArr) {
        try {
            MessageDigest messageDigest = MessageDigest.getInstance("MD5");
            messageDigest.update(bArr);
            return String.format("%032x", new BigInteger(1, messageDigest.digest()));
        } catch (Throwable unused) {
            return null;
        }
    }

    /* renamed from: d */
    public static String m190261d(String str) {
        String[] strArrSplit;
        if (str == null || (strArrSplit = str.split("\n")) == null || strArrSplit.length < 1) {
            return null;
        }
        return strArrSplit[0];
    }
}
