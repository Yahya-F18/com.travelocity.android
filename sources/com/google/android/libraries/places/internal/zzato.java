package com.google.android.libraries.places.internal;

import com.appsflyer.AppsFlyerProperties;
import java.util.Iterator;
import java.util.List;
import mm3.C52609q;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
public final class zzato {
    public static zzath zza(zzath zzathVar, List list) {
        C52609q.m165297r(zzathVar, AppsFlyerProperties.CHANNEL);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            zzathVar = new zzatn(zzathVar, (zzatm) it.next(), null);
        }
        return zzathVar;
    }
}
