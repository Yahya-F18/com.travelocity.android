package com.google.android.libraries.places.internal;

import com.google.common.annotations.GoogleInternal;
import java.util.concurrent.TimeUnit;
import java.util.logging.Level;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
public abstract class zzna {

    @GoogleInternal
    private static String zza = "com.google.android.libraries.places.internal.zzne";

    @GoogleInternal
    private static String zzb = "com.google.common.flogger.backend.google.GooglePlatform";
    private static String zzc = "com.google.common.flogger.backend.system.DefaultPlatform";
    private static final String[] zzd = {"com.google.android.libraries.places.internal.zzne", "com.google.common.flogger.backend.google.GooglePlatform", "com.google.common.flogger.backend.system.DefaultPlatform"};

    public static int zza() {
        return zzoc.zza();
    }

    public static zzmz zzb() {
        return zzmy.zza.zzc();
    }

    public static zzml zzd(String str) {
        return zzmy.zza.zze(str);
    }

    public static zznn zzf() {
        return zzmy.zza.zzg();
    }

    public static boolean zzh(String str, Level level, boolean z14) {
        zzf().zzb(str, level, z14);
        return false;
    }

    public static zzny zzi() {
        return zzf().zzc();
    }

    public static zzmn zzj() {
        return zzf().zzd();
    }

    public static long zzk() {
        return zzmy.zza.zzl();
    }

    public static String zzm() {
        return zzmy.zza.zzn();
    }

    public abstract zzmz zzc();

    public abstract zzml zze(String str);

    public zznn zzg() {
        return zznn.zze();
    }

    public long zzl() {
        return TimeUnit.MILLISECONDS.toNanos(System.currentTimeMillis());
    }

    public abstract String zzn();
}
