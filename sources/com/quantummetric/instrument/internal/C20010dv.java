package com.quantummetric.instrument.internal;

import androidx.annotation.NonNull;

/* renamed from: com.quantummetric.instrument.internal.dv */
/* loaded from: classes11.dex */
public final class C20010dv {
    @NonNull
    /* renamed from: a */
    public static C19991dc[] m57119a(C19991dc[] c19991dcArr, @NonNull C19991dc c19991dc) {
        int length = c19991dcArr != null ? 1 + c19991dcArr.length : 1;
        C19991dc[] c19991dcArr2 = new C19991dc[length];
        int i14 = length - 1;
        if (c19991dcArr != null) {
            System.arraycopy(c19991dcArr, 0, c19991dcArr2, 0, i14);
        }
        c19991dcArr2[i14] = c19991dc;
        return c19991dcArr2;
    }
}
