package com.google.android.gms.internal.common;

import java.util.Arrays;

/* compiled from: com.google.android.gms:play-services-basement@@18.5.0 */
/* loaded from: classes10.dex */
class zzae extends zzaf {
    Object[] zza = new Object[4];
    int zzb = 0;
    boolean zzc;

    public zzae(int i14) {
    }

    public final zzae zza(Object obj) {
        int i14;
        obj.getClass();
        int length = this.zza.length;
        int i15 = this.zzb;
        int i16 = i15 + 1;
        if (i16 < 0) {
            throw new IllegalArgumentException("cannot store more than MAX_VALUE elements");
        }
        if (i16 <= length) {
            i14 = length;
        } else {
            i14 = (length >> 1) + length + 1;
            if (i14 < i16) {
                int iHighestOneBit = Integer.highestOneBit(i15);
                i14 = iHighestOneBit + iHighestOneBit;
            }
            if (i14 < 0) {
                i14 = Integer.MAX_VALUE;
            }
        }
        if (i14 > length || this.zzc) {
            this.zza = Arrays.copyOf(this.zza, i14);
            this.zzc = false;
        }
        Object[] objArr = this.zza;
        int i17 = this.zzb;
        this.zzb = i17 + 1;
        objArr[i17] = obj;
        return this;
    }
}
