package de0;

import android.net.Uri;

/* compiled from: MediaStoreUtil.java */
/* renamed from: de0.b */
/* loaded from: classes17.dex */
public final class C21679b {
    /* renamed from: a */
    public static boolean m63707a(Uri uri) {
        return m63708b(uri) && !m63711e(uri);
    }

    /* renamed from: b */
    public static boolean m63708b(Uri uri) {
        return uri != null && "content".equals(uri.getScheme()) && "media".equals(uri.getAuthority());
    }

    /* renamed from: c */
    public static boolean m63709c(Uri uri) {
        return m63708b(uri) && m63711e(uri);
    }

    /* renamed from: d */
    public static boolean m63710d(int i14, int i15) {
        return i14 != Integer.MIN_VALUE && i15 != Integer.MIN_VALUE && i14 <= 512 && i15 <= 384;
    }

    /* renamed from: e */
    public static boolean m63711e(Uri uri) {
        return uri.getPathSegments().contains("video");
    }
}
