package com.google.android.gms.measurement.internal;

import android.content.SharedPreferences;
import android.util.Pair;
import com.google.android.gms.common.internal.Preconditions;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@22.2.0 */
/* loaded from: classes10.dex */
public final class zzhe {
    private final String zza;
    private final String zzb;
    private final String zzc;
    private final long zzd;
    private final /* synthetic */ zzha zze;

    private final long zzb() {
        return this.zze.zzg().getLong(this.zza, 0L);
    }

    private final void zzc() {
        this.zze.zzv();
        long jCurrentTimeMillis = this.zze.zzb().currentTimeMillis();
        SharedPreferences.Editor editorEdit = this.zze.zzg().edit();
        editorEdit.remove(this.zzb);
        editorEdit.remove(this.zzc);
        editorEdit.putLong(this.zza, jCurrentTimeMillis);
        editorEdit.apply();
    }

    public final Pair<String, Long> zza() {
        long jAbs;
        this.zze.zzv();
        this.zze.zzv();
        long jZzb = zzb();
        if (jZzb == 0) {
            zzc();
            jAbs = 0;
        } else {
            jAbs = Math.abs(jZzb - this.zze.zzb().currentTimeMillis());
        }
        long j14 = this.zzd;
        if (jAbs < j14) {
            return null;
        }
        if (jAbs > (j14 << 1)) {
            zzc();
            return null;
        }
        String string = this.zze.zzg().getString(this.zzc, null);
        long j15 = this.zze.zzg().getLong(this.zzb, 0L);
        zzc();
        return (string == null || j15 <= 0) ? zzha.zza : new Pair<>(string, Long.valueOf(j15));
    }

    private zzhe(zzha zzhaVar, String str, long j14) {
        this.zze = zzhaVar;
        Preconditions.checkNotEmpty(str);
        Preconditions.checkArgument(j14 > 0);
        this.zza = str + ":start";
        this.zzb = str + ":count";
        this.zzc = str + ":value";
        this.zzd = j14;
    }

    public final void zza(String str, long j14) {
        this.zze.zzv();
        if (zzb() == 0) {
            zzc();
        }
        if (str == null) {
            str = "";
        }
        long j15 = this.zze.zzg().getLong(this.zzb, 0L);
        if (j15 <= 0) {
            SharedPreferences.Editor editorEdit = this.zze.zzg().edit();
            editorEdit.putString(this.zzc, str);
            editorEdit.putLong(this.zzb, 1L);
            editorEdit.apply();
            return;
        }
        long j16 = j15 + 1;
        boolean z14 = (this.zze.zzs().zzw().nextLong() & Long.MAX_VALUE) < Long.MAX_VALUE / j16;
        SharedPreferences.Editor editorEdit2 = this.zze.zzg().edit();
        if (z14) {
            editorEdit2.putString(this.zzc, str);
        }
        editorEdit2.putLong(this.zzb, j16);
        editorEdit2.apply();
    }
}
