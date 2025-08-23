package com.google.android.libraries.places.internal;

import java.util.Arrays;
import java.util.Locale;
import java.util.concurrent.TimeUnit;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
public final class zzauj implements Comparable {
    public static final /* synthetic */ int zza = 0;
    private static final zzauh zzb = new zzauh(null);
    private static final long zzc;
    private static final long zzd;
    private static final long zze;
    private final zzaui zzf;
    private final long zzg;
    private volatile boolean zzh;

    static {
        long nanos = TimeUnit.DAYS.toNanos(36500L);
        zzc = nanos;
        zzd = -nanos;
        zze = TimeUnit.SECONDS.toNanos(1L);
    }

    private zzauj(zzaui zzauiVar, long j14, long j15, boolean z14) {
        this.zzf = zzauiVar;
        long jMin = Math.min(zzc, Math.max(zzd, j15));
        this.zzg = j14 + jMin;
        this.zzh = jMin <= 0;
    }

    public static zzauj zza(long j14, TimeUnit timeUnit) {
        zzauh zzauhVar = zzb;
        if (timeUnit == null) {
            throw new NullPointerException("units");
        }
        return new zzauj(zzauhVar, System.nanoTime(), timeUnit.toNanos(j14), true);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof zzauj)) {
            return false;
        }
        zzauj zzaujVar = (zzauj) obj;
        return this.zzf == zzaujVar.zzf && this.zzg == zzaujVar.zzg;
    }

    public final int hashCode() {
        return Arrays.asList(this.zzf, Long.valueOf(this.zzg)).hashCode();
    }

    public final String toString() {
        long jZzc = zzc(TimeUnit.NANOSECONDS);
        long jAbs = Math.abs(jZzc);
        long j14 = zze;
        long j15 = jAbs / j14;
        long jAbs2 = Math.abs(jZzc) % j14;
        StringBuilder sb4 = new StringBuilder();
        if (jZzc < 0) {
            sb4.append('-');
        }
        sb4.append(j15);
        if (jAbs2 > 0) {
            sb4.append(String.format(Locale.US, ".%09d", Long.valueOf(jAbs2)));
        }
        sb4.append("s from now");
        zzaui zzauiVar = this.zzf;
        if (zzauiVar != zzb) {
            String string = zzauiVar.toString();
            StringBuilder sb5 = new StringBuilder(string.length() + 10);
            sb5.append(" (ticker=");
            sb5.append(string);
            sb5.append(")");
            sb4.append(sb5.toString());
        }
        return sb4.toString();
    }

    public final boolean zzb() {
        if (!this.zzh) {
            if (this.zzg - System.nanoTime() > 0) {
                return false;
            }
            this.zzh = true;
        }
        return true;
    }

    public final long zzc(TimeUnit timeUnit) {
        long jNanoTime = System.nanoTime();
        if (!this.zzh && this.zzg - jNanoTime <= 0) {
            this.zzh = true;
        }
        return timeUnit.convert(this.zzg - jNanoTime, TimeUnit.NANOSECONDS);
    }

    @Override // java.lang.Comparable
    /* renamed from: zzd, reason: merged with bridge method [inline-methods] */
    public final int compareTo(zzauj zzaujVar) {
        zzaui zzauiVar = this.zzf;
        if (zzauiVar == zzaujVar.zzf) {
            long j14 = this.zzg - zzaujVar.zzg;
            if (j14 < 0) {
                return -1;
            }
            return j14 > 0 ? 1 : 0;
        }
        String string = zzauiVar.toString();
        String string2 = zzaujVar.zzf.toString();
        StringBuilder sb4 = new StringBuilder(string.length() + 14 + string2.length() + 58);
        sb4.append("Tickers (");
        sb4.append(string);
        sb4.append(" and ");
        sb4.append(string2);
        sb4.append(") don't match. Custom Ticker should only be used in tests!");
        throw new AssertionError(sb4.toString());
    }
}
