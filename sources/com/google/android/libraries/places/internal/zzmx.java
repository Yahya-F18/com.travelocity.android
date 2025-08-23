package com.google.android.libraries.places.internal;

import java.util.Iterator;
import java.util.Set;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
public final class zzmx {
    private static final zzmt zza = new zzmv();
    private static final zzms zzb = new zzmw();

    public static zzmq zza(Set set) {
        zzmq zzmqVar = new zzmq(zza, null);
        Iterator it = set.iterator();
        while (it.hasNext()) {
            zzmqVar.zza((zzmh) it.next());
        }
        return zzmqVar;
    }
}
