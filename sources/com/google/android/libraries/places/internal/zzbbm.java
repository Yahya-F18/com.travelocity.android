package com.google.android.libraries.places.internal;

import java.io.InputStream;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
final class zzbbm implements Runnable {
    final /* synthetic */ InputStream zza;
    final /* synthetic */ zzbbv zzb;

    public zzbbm(zzbbv zzbbvVar, InputStream inputStream) {
        this.zza = inputStream;
        this.zzb = zzbbvVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.zzb.zzp().zzt(this.zza);
    }
}
