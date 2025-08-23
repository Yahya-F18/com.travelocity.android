package com.google.android.libraries.places.internal;

import mm3.C52603k;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
abstract class zzaxi extends zzatl {
    public final String toString() {
        return C52603k.m165256c(this).m165261d("delegate", zzf()).toString();
    }

    @Override // com.google.android.libraries.places.internal.zzatl
    public void zzb(int i14) {
        throw null;
    }

    @Override // com.google.android.libraries.places.internal.zzatl
    public void zzc(String str, Throwable th4) {
        zzf().zzc(str, th4);
    }

    @Override // com.google.android.libraries.places.internal.zzatl
    public final void zzd() {
        zzf().zzd();
    }

    public abstract zzatl zzf();
}
