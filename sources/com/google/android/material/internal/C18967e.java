package com.google.android.material.internal;

/* compiled from: FadeThroughUtils.java */
/* renamed from: com.google.android.material.internal.e */
/* loaded from: classes10.dex */
public final class C18967e {
    /* renamed from: a */
    public static void m51074a(float f14, float[] fArr) {
        if (f14 <= 0.5f) {
            fArr[0] = 1.0f - (f14 * 2.0f);
            fArr[1] = 0.0f;
        } else {
            fArr[0] = 0.0f;
            fArr[1] = (f14 * 2.0f) - 1.0f;
        }
    }
}
