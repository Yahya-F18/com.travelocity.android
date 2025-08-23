package com.google.android.gms.common;

import com.google.android.gms.common.internal.ShowFirstParty;

/* compiled from: com.google.android.gms:play-services-basement@@18.5.0 */
@ShowFirstParty
/* loaded from: classes10.dex */
public final class zzd {
    public static int zza(int i14) {
        int[] iArr = {1, 2, 3};
        for (int i15 = 0; i15 < 3; i15++) {
            int i16 = iArr[i15];
            int i17 = i16 - 1;
            if (i16 == 0) {
                throw null;
            }
            if (i17 == i14) {
                return i16;
            }
        }
        return 1;
    }
}
