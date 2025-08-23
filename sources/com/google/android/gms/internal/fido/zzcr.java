package com.google.android.gms.internal.fido;

/* compiled from: com.google.android.gms:play-services-fido@@21.0.0 */
/* loaded from: classes10.dex */
public final class zzcr {
    public static Object zza(Object obj, int i14) {
        if (obj != null) {
            return obj;
        }
        throw new NullPointerException("at index " + i14);
    }

    public static Object[] zzb(Object[] objArr, int i14) {
        for (int i15 = 0; i15 < i14; i15++) {
            zza(objArr[i15], i15);
        }
        return objArr;
    }
}
