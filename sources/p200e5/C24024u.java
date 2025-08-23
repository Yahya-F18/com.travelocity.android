package p200e5;

import java.util.HashSet;

/* compiled from: MediaLibraryInfo.java */
/* renamed from: e5.u */
/* loaded from: classes.dex */
public final class C24024u {

    /* renamed from: a */
    public static final HashSet<String> f84703a = new HashSet<>();

    /* renamed from: b */
    public static String f84704b = "media3.common";

    /* renamed from: a */
    public static synchronized void m70747a(String str) {
        if (f84703a.add(str)) {
            f84704b += ", " + str;
        }
    }

    /* renamed from: b */
    public static synchronized String m70748b() {
        return f84704b;
    }
}
