package cr3;

import java.io.UnsupportedEncodingException;
import okio.ByteString;

/* compiled from: Credentials.java */
/* renamed from: cr3.l */
/* loaded from: classes11.dex */
public final class C20569l {
    /* renamed from: a */
    public static String m60151a(String str, String str2) {
        try {
            return "Basic " + ByteString.m181080of((str + ":" + str2).getBytes("ISO-8859-1")).base64();
        } catch (UnsupportedEncodingException unused) {
            throw new AssertionError();
        }
    }
}
