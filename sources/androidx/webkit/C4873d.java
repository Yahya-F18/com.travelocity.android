package androidx.webkit;

import android.webkit.WebSettings;
import androidx.annotation.NonNull;
import p282h8.AbstractC31498a;
import p282h8.C31501d;
import p282h8.C31508k;
import p282h8.C31509l;
import p282h8.C31510m;

/* compiled from: WebSettingsCompat.java */
/* renamed from: androidx.webkit.d */
/* loaded from: classes12.dex */
public class C4873d {
    /* renamed from: a */
    public static C31508k m23257a(WebSettings webSettings) {
        return C31510m.m93706c().m93711b(webSettings);
    }

    /* renamed from: b */
    public static void m23258b(@NonNull WebSettings webSettings, boolean z14) {
        if (!C31509l.f118112P.mo93692c()) {
            throw C31509l.m93701a();
        }
        m23257a(webSettings).m93699a(z14);
    }

    @Deprecated
    /* renamed from: c */
    public static void m23259c(@NonNull WebSettings webSettings, int i14) {
        AbstractC31498a.h hVar = C31509l.f118115S;
        if (hVar.mo93691b()) {
            C31501d.m93695a(webSettings, i14);
        } else {
            if (!hVar.mo93692c()) {
                throw C31509l.m93701a();
            }
            m23257a(webSettings).m93700b(i14);
        }
    }
}
