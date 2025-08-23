package fr3;

import io.ably.lib.http.HttpConstants;

/* compiled from: HttpMethod.java */
/* renamed from: fr3.i */
/* loaded from: classes11.dex */
public final class C27930i {
    /* renamed from: a */
    public static boolean m83196a(String str) {
        return str.equals("POST") || str.equals("PATCH") || str.equals("PUT") || str.equals(HttpConstants.Methods.DELETE) || str.equals("MOVE");
    }

    /* renamed from: b */
    public static boolean m83197b(String str) {
        return m83199d(str) || str.equals("OPTIONS") || str.equals(HttpConstants.Methods.DELETE) || str.equals("PROPFIND") || str.equals("MKCOL") || str.equals("LOCK");
    }

    /* renamed from: c */
    public static boolean m83198c(String str) {
        return !str.equals("PROPFIND");
    }

    /* renamed from: d */
    public static boolean m83199d(String str) {
        return str.equals("POST") || str.equals("PUT") || str.equals("PATCH") || str.equals("PROPPATCH") || str.equals("REPORT");
    }
}
