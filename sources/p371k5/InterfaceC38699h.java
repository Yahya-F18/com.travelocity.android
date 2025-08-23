package p371k5;

import android.net.Uri;

/* compiled from: ContentMetadata.java */
/* renamed from: k5.h */
/* loaded from: classes.dex */
public interface InterfaceC38699h {
    /* renamed from: b */
    static Uri m115738b(InterfaceC38699h interfaceC38699h) {
        String str = interfaceC38699h.get("exo_redir", null);
        if (str == null) {
            return null;
        }
        return Uri.parse(str);
    }

    /* renamed from: c */
    static long m115739c(InterfaceC38699h interfaceC38699h) {
        return interfaceC38699h.mo115740a("exo_len", -1L);
    }

    /* renamed from: a */
    long mo115740a(String str, long j14);

    String get(String str, String str2);
}
