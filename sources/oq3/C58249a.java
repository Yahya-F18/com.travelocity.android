package oq3;

import android.content.Context;
import android.util.Base64;
import java.io.File;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.math.BigInteger;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Date;
import javax.crypto.Cipher;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import org.json.JSONObject;
import pq3.C60886j;

/* renamed from: oq3.a */
/* loaded from: classes11.dex */
public class C58249a {

    /* renamed from: a */
    public static final byte[] f231717a = {-3, 0, 10, 35, 40, 1, 42, 65, -3, 0, 10, 35, 40, 1, 42, 65};

    /* renamed from: b */
    public static final byte[] f231718b = {-103, -31, -7, 24, -103, -31, -7, 24, -103, -31, -7, 24, -103, -31, -7, 24};

    /* renamed from: a */
    public static String m182211a(byte[] bArr) throws NoSuchPaddingException, NoSuchAlgorithmException, InvalidKeyException, InvalidAlgorithmParameterException {
        byte[] bArrDecode = Base64.decode(bArr, 0);
        SecretKeySpec secretKeySpec = new SecretKeySpec(f231717a, "AES");
        Cipher cipher = Cipher.getInstance("AES/CBC/PKCS5Padding");
        cipher.init(2, secretKeySpec, new IvParameterSpec(f231718b));
        return new String(cipher.doFinal(bArrDecode), "UTF-8");
    }

    /* renamed from: b */
    public static void m182212b(String str) {
        String str2;
        C58250b c58250bM182215a = C58250b.m182215a();
        byte[] bytes = str.getBytes();
        try {
            MessageDigest messageDigest = MessageDigest.getInstance("SHA256");
            messageDigest.update(bytes);
            str2 = String.format("%032x", new BigInteger(1, messageDigest.digest()));
        } catch (Throwable unused) {
            str2 = null;
        }
        c58250bM182215a.f231721b.f231723b = str2;
        JSONObject jSONObject = new JSONObject(str);
        if (jSONObject.has("suloc")) {
            c58250bM182215a.f231721b.f231722a = jSONObject.getString("suloc").split(",");
        }
        if (jSONObject.has("applist")) {
            jSONObject.getString("applist").split(",");
            c58250bM182215a.f231721b.getClass();
        }
    }

    /* renamed from: c */
    public static void m182213c(String str, Context context, C60886j c60886j) throws IOException {
        if (str == null || str.isEmpty()) {
            return;
        }
        try {
            OutputStreamWriter outputStreamWriter = new OutputStreamWriter(context.openFileOutput("iovcfg", 0));
            outputStreamWriter.write(str);
            outputStreamWriter.close();
            m182212b(m182211a(str.getBytes("UTF-8")));
        } catch (Exception e14) {
            c60886j.f242406a.put("JCERR", e14.getMessage());
        }
    }

    /* renamed from: d */
    public static boolean m182214d(File file, Context context) {
        boolean zDeleteFile;
        Date date = new Date();
        Boolean.toString(file.canRead());
        Long.toString(file.length());
        if (date.getTime() - file.lastModified() > 60000) {
            zDeleteFile = context.deleteFile(file.getName());
            C58251c c58251c = C58250b.m182215a().f231721b;
            c58251c.f231722a = null;
            c58251c.f231723b = null;
        } else {
            zDeleteFile = false;
        }
        Boolean.toString(zDeleteFile);
        return zDeleteFile;
    }
}
