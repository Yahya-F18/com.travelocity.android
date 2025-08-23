package com.google.android.libraries.places.internal;

import java.util.ArrayList;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
public final class zzbdg {
    private final ArrayList zza = new ArrayList();

    public final String toString() {
        return this.zza.toString();
    }

    public final zzbdg zza(Object obj) {
        this.zza.add(String.valueOf(obj));
        return this;
    }

    public final zzbdg zzb(String str, Object obj) {
        String strValueOf = String.valueOf(obj);
        StringBuilder sb4 = new StringBuilder(str.length() + 1 + strValueOf.length());
        sb4.append(str);
        sb4.append("=");
        sb4.append(strValueOf);
        this.zza.add(sb4.toString());
        return this;
    }
}
