package androidx.webkit;

import android.webkit.CookieManager;
import androidx.annotation.NonNull;
import java.util.List;
import p282h8.C31503f;
import p282h8.C31509l;
import p282h8.C31510m;

/* compiled from: CookieManagerCompat.java */
/* renamed from: androidx.webkit.a */
/* loaded from: classes12.dex */
public class C4870a {
    /* renamed from: a */
    public static C31503f m23254a(CookieManager cookieManager) {
        return C31510m.m93706c().m93710a(cookieManager);
    }

    @NonNull
    /* renamed from: b */
    public static List<String> m23255b(@NonNull CookieManager cookieManager, @NonNull String str) {
        if (C31509l.f118122Z.mo93692c()) {
            return m23254a(cookieManager).m93696a(str);
        }
        throw C31509l.m93701a();
    }
}
