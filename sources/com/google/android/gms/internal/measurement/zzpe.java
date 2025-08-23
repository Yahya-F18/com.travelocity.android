package com.google.android.gms.internal.measurement;

import mm3.C52617y;
import mm3.InterfaceC52616x;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@22.2.0 */
/* loaded from: classes10.dex */
public final class zzpe implements InterfaceC52616x<zzpd> {
    private static zzpe zza = new zzpe();
    private final InterfaceC52616x<zzpd> zzb = C52617y.m165339b(new zzpg());

    public static boolean zza() {
        return ((zzpd) zza.get()).zza();
    }

    public static boolean zzb() {
        return ((zzpd) zza.get()).zzb();
    }

    @Override // mm3.InterfaceC52616x
    public final /* synthetic */ zzpd get() {
        return this.zzb.get();
    }
}
