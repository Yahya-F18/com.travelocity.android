package com.quantummetric.instrument.internal;

import android.util.Base64;
import java.math.BigInteger;
import java.nio.charset.StandardCharsets;
import java.security.KeyFactory;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.PublicKey;
import java.security.SecureRandom;
import java.security.spec.MGF1ParameterSpec;
import java.security.spec.RSAPublicKeySpec;
import javax.crypto.BadPaddingException;
import javax.crypto.Cipher;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.OAEPParameterSpec;
import javax.crypto.spec.PSource;
import javax.crypto.spec.SecretKeySpec;
import org.json.JSONArray;

/* renamed from: com.quantummetric.instrument.internal.dg */
/* loaded from: classes11.dex */
public final class C19995dg {

    /* renamed from: b */
    private static final byte[] f67420b;

    /* renamed from: c */
    private static final IvParameterSpec f67421c;

    /* renamed from: g */
    private static boolean f67425g;

    /* renamed from: h */
    private static boolean f67426h;

    /* renamed from: a */
    private static final OAEPParameterSpec f67419a = new OAEPParameterSpec("SHA-256", "MGF1", MGF1ParameterSpec.SHA256, PSource.PSpecified.DEFAULT);

    /* renamed from: d */
    private static String f67422d = "";

    /* renamed from: e */
    private static String f67423e = "";

    /* renamed from: f */
    private static Cipher f67424f = null;

    static {
        byte[] bArr = {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0};
        f67420b = bArr;
        f67421c = new IvParameterSpec(bArr);
    }

    /* renamed from: a */
    public static String m56891a(String str) {
        return m56892a(str, f67424f);
    }

    /* renamed from: b */
    public static String m56896b(String str) throws NoSuchAlgorithmException {
        try {
            MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
            messageDigest.update(str.getBytes());
            return Base64.encodeToString(messageDigest.digest(), 2);
        } catch (NoSuchAlgorithmException e14) {
            e14.printStackTrace();
            return "";
        }
    }

    /* renamed from: c */
    public static String m56898c() {
        return f67423e;
    }

    /* renamed from: d */
    public static Cipher m56899d() {
        return f67424f;
    }

    /* renamed from: a */
    public static String m56892a(String str, Cipher cipher) {
        return !C20020ed.m57232b(str) ? C19973cm.f67152h ? m56893a(str.getBytes(StandardCharsets.UTF_16BE), cipher) : m56893a(str.getBytes(), cipher) : "";
    }

    /* renamed from: b */
    public static synchronized void m56897b() {
        if (f67425g) {
            f67425g = false;
            return;
        }
        try {
            JSONArray jSONArray = new JSONArray(new String(Base64.decode(f67422d, 2)));
            if (jSONArray.length() >= 2) {
                PublicKey publicKeyGeneratePublic = KeyFactory.getInstance("RSA").generatePublic(new RSAPublicKeySpec(new BigInteger(1, Base64.decode(jSONArray.getString(0), 2)), new BigInteger(1, Base64.decode(jSONArray.getString(1), 2))));
                byte[] bArr = new byte[32];
                new SecureRandom().nextBytes(bArr);
                Cipher cipher = Cipher.getInstance("RSA/NONE/OAEPPadding");
                cipher.init(1, publicKeyGeneratePublic, f67419a);
                byte[] bArrDoFinal = cipher.doFinal(bArr);
                Cipher cipher2 = Cipher.getInstance("AES/CBC/PKCS7Padding");
                cipher2.init(1, new SecretKeySpec(bArr, "AES"), f67421c);
                f67423e = Base64.encodeToString(bArrDoFinal, 2);
                if (C19973cm.f67152h) {
                    f67423e = "v2:" + f67423e;
                }
                f67424f = cipher2;
            }
        } catch (Exception unused) {
        }
    }

    /* renamed from: a */
    private static String m56893a(byte[] bArr, Cipher cipher) throws BadPaddingException, IllegalBlockSizeException {
        byte[] bArrDoFinal = new byte[0];
        if (cipher != null) {
            try {
                bArrDoFinal = cipher.doFinal(bArr);
            } catch (Exception unused) {
            }
        }
        if (bArrDoFinal.length == 0) {
            int length = bArr.length;
        }
        return Base64.encodeToString(bArrDoFinal, 2);
    }

    /* renamed from: a */
    public static void m56894a(C19973cm c19973cm) {
        f67422d = c19973cm.m56658d();
        if (!f67426h) {
            m56897b();
            f67425g = true;
        }
        f67426h = !C20020ed.m57232b(f67422d);
    }

    /* renamed from: a */
    public static boolean m56895a() {
        return f67424f != null;
    }
}
