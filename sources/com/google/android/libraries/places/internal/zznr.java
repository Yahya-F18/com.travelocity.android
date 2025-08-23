package com.google.android.libraries.places.internal;

import java.util.Comparator;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
final class zznr implements Comparator {
    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        zznx zznxVarZza = zznx.zza(obj);
        zznx zznxVarZza2 = zznx.zza(obj2);
        if (zznxVarZza != zznxVarZza2) {
            return zznxVarZza.compareTo(zznxVarZza2);
        }
        int iOrdinal = zznxVarZza.ordinal();
        if (iOrdinal == 0) {
            return ((Boolean) obj).compareTo((Boolean) obj2);
        }
        if (iOrdinal == 1) {
            return ((String) obj).compareTo((String) obj2);
        }
        if (iOrdinal == 2) {
            return ((Long) obj).compareTo((Long) obj2);
        }
        if (iOrdinal == 3) {
            return ((Double) obj).compareTo((Double) obj2);
        }
        throw null;
    }
}
