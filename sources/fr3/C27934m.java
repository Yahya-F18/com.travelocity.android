package fr3;

import cr3.C20574q;
import cr3.C20578u;
import java.net.Proxy;

/* compiled from: RequestLine.java */
/* renamed from: fr3.m */
/* loaded from: classes11.dex */
public final class C27934m {
    /* renamed from: a */
    public static String m83218a(C20578u c20578u, Proxy.Type type) {
        StringBuilder sb4 = new StringBuilder();
        sb4.append(c20578u.m60288m());
        sb4.append(' ');
        if (m83219b(c20578u, type)) {
            sb4.append(c20578u.m60286k());
        } else {
            sb4.append(m83220c(c20578u.m60286k()));
        }
        sb4.append(" HTTP/1.1");
        return sb4.toString();
    }

    /* renamed from: b */
    public static boolean m83219b(C20578u c20578u, Proxy.Type type) {
        return !c20578u.m60287l() && type == Proxy.Type.HTTP;
    }

    /* renamed from: c */
    public static String m83220c(C20574q c20574q) {
        String strM60202m = c20574q.m60202m();
        String strM60204o = c20574q.m60204o();
        if (strM60204o == null) {
            return strM60202m;
        }
        return strM60202m + '?' + strM60204o;
    }
}
