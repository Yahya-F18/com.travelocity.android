package com.google.android.libraries.places.internal;

import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
import java.util.logging.Level;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
public final class zznm extends zznb {
    public static final /* synthetic */ int zza = 0;
    private static final Set zzb;
    private static final zzmu zzc;
    private static final zznk zzd;

    static {
        Set setUnmodifiableSet = Collections.unmodifiableSet(new HashSet(Arrays.asList(zzme.zza, zzmj.zza, zzmk.zza)));
        zzb = setUnmodifiableSet;
        zzc = zzmx.zza(setUnmodifiableSet).zzb();
        zzd = new zznk(null);
    }

    public /* synthetic */ zznm(String str, String str2, boolean z14, int i14, Level level, Set set, zzmu zzmuVar, byte[] bArr) {
        super(str2);
        if (str2.length() > 23) {
            int i15 = -1;
            for (int length = str2.length() - 1; length >= 0; length--) {
                char cCharAt = str2.charAt(length);
                if (cCharAt == '.' || cCharAt == '$') {
                    i15 = length;
                    break;
                }
            }
            str2 = str2.substring(i15 + 1);
        }
        String strConcat = "".concat(String.valueOf(str2));
        strConcat.substring(0, Math.min(strConcat.length(), 23));
    }

    public static zznk zzb() {
        return zzd;
    }
}
