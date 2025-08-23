package com.google.android.gms.internal.measurement;

import java.io.IOException;
import java.util.List;
import java.util.Map;

/* compiled from: com.google.android.gms:play-services-measurement-base@@22.2.0 */
/* loaded from: classes10.dex */
interface zznl {
    int zza();

    @Deprecated
    void zza(int i14) throws IOException;

    void zza(int i14, double d14) throws IOException;

    void zza(int i14, float f14) throws IOException;

    void zza(int i14, int i15) throws IOException;

    void zza(int i14, long j14) throws IOException;

    void zza(int i14, zziy zziyVar) throws IOException;

    <K, V> void zza(int i14, zzlh<K, V> zzlhVar, Map<K, V> map) throws IOException;

    void zza(int i14, Object obj) throws IOException;

    @Deprecated
    void zza(int i14, Object obj, zzme zzmeVar) throws IOException;

    void zza(int i14, String str) throws IOException;

    void zza(int i14, List<zziy> list) throws IOException;

    @Deprecated
    void zza(int i14, List<?> list, zzme zzmeVar) throws IOException;

    void zza(int i14, List<Boolean> list, boolean z14) throws IOException;

    void zza(int i14, boolean z14) throws IOException;

    @Deprecated
    void zzb(int i14) throws IOException;

    void zzb(int i14, int i15) throws IOException;

    void zzb(int i14, long j14) throws IOException;

    void zzb(int i14, Object obj, zzme zzmeVar) throws IOException;

    void zzb(int i14, List<String> list) throws IOException;

    void zzb(int i14, List<?> list, zzme zzmeVar) throws IOException;

    void zzb(int i14, List<Double> list, boolean z14) throws IOException;

    void zzc(int i14, int i15) throws IOException;

    void zzc(int i14, long j14) throws IOException;

    void zzc(int i14, List<Integer> list, boolean z14) throws IOException;

    void zzd(int i14, int i15) throws IOException;

    void zzd(int i14, long j14) throws IOException;

    void zzd(int i14, List<Integer> list, boolean z14) throws IOException;

    void zze(int i14, int i15) throws IOException;

    void zze(int i14, long j14) throws IOException;

    void zze(int i14, List<Long> list, boolean z14) throws IOException;

    void zzf(int i14, int i15) throws IOException;

    void zzf(int i14, List<Float> list, boolean z14) throws IOException;

    void zzg(int i14, List<Integer> list, boolean z14) throws IOException;

    void zzh(int i14, List<Long> list, boolean z14) throws IOException;

    void zzi(int i14, List<Integer> list, boolean z14) throws IOException;

    void zzj(int i14, List<Long> list, boolean z14) throws IOException;

    void zzk(int i14, List<Integer> list, boolean z14) throws IOException;

    void zzl(int i14, List<Long> list, boolean z14) throws IOException;

    void zzm(int i14, List<Integer> list, boolean z14) throws IOException;

    void zzn(int i14, List<Long> list, boolean z14) throws IOException;
}
