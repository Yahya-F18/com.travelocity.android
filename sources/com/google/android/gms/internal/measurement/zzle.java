package com.google.android.gms.internal.measurement;

import java.io.IOException;

/* compiled from: com.google.android.gms:play-services-measurement-base@@22.2.0 */
/* loaded from: classes10.dex */
public final class zzle<K, V> {
    public static <K, V> int zza(zzlh<K, V> zzlhVar, K k14, V v14) {
        return zzjw.zza(zzlhVar.zza, 1, k14) + zzjw.zza(zzlhVar.zzc, 2, v14);
    }

    public static <K, V> void zza(zzjn zzjnVar, zzlh<K, V> zzlhVar, K k14, V v14) throws IOException {
        zzjw.zza(zzjnVar, zzlhVar.zza, 1, k14);
        zzjw.zza(zzjnVar, zzlhVar.zzc, 2, v14);
    }
}
