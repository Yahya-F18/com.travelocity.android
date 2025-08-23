package com.google.android.gms.internal.common;

import org.jspecify.annotations.NullMarked;

/* compiled from: com.google.android.gms:play-services-basement@@18.5.0 */
@NullMarked
/* loaded from: classes10.dex */
public final class zzal {
    public static Object[] zza(Object[] objArr, int i14) {
        for (int i15 = 0; i15 < i14; i15++) {
            if (objArr[i15] == null) {
                throw new NullPointerException("at index " + i15);
            }
        }
        return objArr;
    }
}
