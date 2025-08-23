package androidx.media3.common.util;

import android.os.Trace;

/* compiled from: TraceUtil.java */
/* renamed from: androidx.media3.common.util.f0 */
/* loaded from: classes.dex */
public final class C4187f0 {
    /* renamed from: a */
    public static void m19144a(String str) {
        if (C4197k0.f23020a >= 18) {
            m19145b(str);
        }
    }

    /* renamed from: b */
    public static void m19145b(String str) {
        Trace.beginSection(str);
    }

    /* renamed from: c */
    public static void m19146c() {
        if (C4197k0.f23020a >= 18) {
            m19147d();
        }
    }

    /* renamed from: d */
    public static void m19147d() {
        Trace.endSection();
    }
}
