package lb;

import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import p668vb.C77523a;

/* renamed from: lb.f */
/* loaded from: classes12.dex */
public abstract class AbstractC43350f {

    /* renamed from: a */
    public static String f173378a = "";

    /* renamed from: a */
    public static String m136759a(String str) throws NoSuchAlgorithmException {
        MessageDigest messageDigest;
        try {
            if (str == null) {
                return "";
            }
            try {
                messageDigest = MessageDigest.getInstance("SHA-256");
            } catch (NoSuchAlgorithmException e14) {
                e14.printStackTrace();
                messageDigest = null;
            }
            messageDigest.reset();
            byte[] bArrDigest = messageDigest.digest(str.getBytes());
            StringBuilder sb4 = new StringBuilder(bArrDigest.length * 2);
            for (byte b14 : bArrDigest) {
                sb4.append(String.format("%02x", Integer.valueOf(b14 & 255)));
            }
            return sb4.toString();
        } catch (Exception unused) {
            return "";
        }
    }

    /* renamed from: b */
    public static void m136760b(ArrayList arrayList, String str, InterfaceC43348e interfaceC43348e) {
        try {
            arrayList.add(new C43351f0(str, interfaceC43348e.value()));
        } catch (Exception e14) {
            C77523a.f316094b.m243260b(6, "BaseSignalGroup", "Error in getting value for ".concat(str), new Throwable[0]);
            f173378a += str + ":" + e14.getMessage() + ";";
        }
    }
}
