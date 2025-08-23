package com.google.android.libraries.places.internal;

import android.net.wifi.ScanResult;
import java.util.Comparator;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
final /* synthetic */ class zzec implements Comparator {
    static final /* synthetic */ zzec zza = new zzec();

    private /* synthetic */ zzec() {
    }

    @Override // java.util.Comparator
    public final /* synthetic */ int compare(Object obj, Object obj2) {
        int i14 = zzeb.zza;
        return ((ScanResult) obj2).level - ((ScanResult) obj).level;
    }
}
