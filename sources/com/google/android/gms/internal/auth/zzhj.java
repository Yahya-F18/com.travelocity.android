package com.google.android.gms.internal.auth;

import com.expedia.bookings.data.SuggestionResultType;
import com.google.android.libraries.places.api.model.PlaceTypes;
import java.lang.reflect.Field;
import java.nio.Buffer;
import java.security.AccessController;
import java.util.logging.Level;
import java.util.logging.Logger;
import sun.misc.Unsafe;

/* compiled from: com.google.android.gms:play-services-auth-base@@18.0.10 */
/* loaded from: classes10.dex */
final class zzhj {
    static final boolean zza;
    private static final Unsafe zzb;
    private static final Class zzc;
    private static final boolean zzd;
    private static final zzhi zze;
    private static final boolean zzf;
    private static final boolean zzg;

    /* JADX WARN: Removed duplicated region for block: B:11:0x003d  */
    static {
        /*
            Method dump skipped, instructions count: 278
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.auth.zzhj.<clinit>():void");
    }

    private zzhj() {
    }

    public static double zza(Object obj, long j14) {
        return zze.zza(obj, j14);
    }

    public static float zzb(Object obj, long j14) {
        return zze.zzb(obj, j14);
    }

    public static int zzc(Object obj, long j14) {
        return zze.zza.getInt(obj, j14);
    }

    public static long zzd(Object obj, long j14) {
        return zze.zza.getLong(obj, j14);
    }

    public static Object zze(Class cls) {
        try {
            return zzb.allocateInstance(cls);
        } catch (InstantiationException e14) {
            throw new IllegalStateException(e14);
        }
    }

    public static Object zzf(Object obj, long j14) {
        return zze.zza.getObject(obj, j14);
    }

    public static Unsafe zzg() {
        try {
            return (Unsafe) AccessController.doPrivileged(new zzhf());
        } catch (Throwable unused) {
            return null;
        }
    }

    public static /* bridge */ /* synthetic */ void zzh(Throwable th4) {
        Logger.getLogger(zzhj.class.getName()).logp(Level.WARNING, "com.google.protobuf.UnsafeUtil", "logMissingMethod", "platform method missing - proto runtime falling back to safer methods: ".concat(th4.toString()));
    }

    public static /* synthetic */ void zzi(Object obj, long j14, boolean z14) {
        zzhi zzhiVar = zze;
        long j15 = (-4) & j14;
        int i14 = zzhiVar.zza.getInt(obj, j15);
        int i15 = ((~((int) j14)) & 3) << 3;
        zzhiVar.zza.putInt(obj, j15, ((z14 ? 1 : 0) << i15) | ((~(SuggestionResultType.REGION << i15)) & i14));
    }

    public static /* synthetic */ void zzj(Object obj, long j14, boolean z14) {
        zzhi zzhiVar = zze;
        long j15 = (-4) & j14;
        int i14 = (((int) j14) & 3) << 3;
        zzhiVar.zza.putInt(obj, j15, ((z14 ? 1 : 0) << i14) | ((~(SuggestionResultType.REGION << i14)) & zzhiVar.zza.getInt(obj, j15)));
    }

    public static void zzk(Object obj, long j14, boolean z14) {
        zze.zzc(obj, j14, z14);
    }

    public static void zzl(Object obj, long j14, double d14) {
        zze.zzd(obj, j14, d14);
    }

    public static void zzm(Object obj, long j14, float f14) {
        zze.zze(obj, j14, f14);
    }

    public static void zzn(Object obj, long j14, int i14) {
        zze.zza.putInt(obj, j14, i14);
    }

    public static void zzo(Object obj, long j14, long j15) {
        zze.zza.putLong(obj, j14, j15);
    }

    public static void zzp(Object obj, long j14, Object obj2) {
        zze.zza.putObject(obj, j14, obj2);
    }

    public static /* bridge */ /* synthetic */ boolean zzq(Object obj, long j14) {
        return ((byte) ((zze.zza.getInt(obj, (-4) & j14) >>> ((int) (((~j14) & 3) << 3))) & SuggestionResultType.REGION)) != 0;
    }

    public static /* bridge */ /* synthetic */ boolean zzr(Object obj, long j14) {
        return ((byte) ((zze.zza.getInt(obj, (-4) & j14) >>> ((int) ((j14 & 3) << 3))) & SuggestionResultType.REGION)) != 0;
    }

    public static boolean zzs(Class cls) {
        int i14 = zzds.zza;
        try {
            Class cls2 = zzc;
            Class cls3 = Boolean.TYPE;
            cls2.getMethod("peekLong", cls, cls3);
            cls2.getMethod("pokeLong", cls, Long.TYPE, cls3);
            Class cls4 = Integer.TYPE;
            cls2.getMethod("pokeInt", cls, cls4, cls3);
            cls2.getMethod("peekInt", cls, cls3);
            cls2.getMethod("pokeByte", cls, Byte.TYPE);
            cls2.getMethod("peekByte", cls);
            cls2.getMethod("pokeByteArray", cls, byte[].class, cls4, cls4);
            cls2.getMethod("peekByteArray", cls, byte[].class, cls4, cls4);
            return true;
        } catch (Throwable unused) {
            return false;
        }
    }

    public static boolean zzt(Object obj, long j14) {
        return zze.zzf(obj, j14);
    }

    public static boolean zzu() {
        return zzg;
    }

    public static boolean zzv() {
        return zzf;
    }

    private static int zzw(Class cls) {
        if (zzg) {
            return zze.zza.arrayBaseOffset(cls);
        }
        return -1;
    }

    private static int zzx(Class cls) {
        if (zzg) {
            return zze.zza.arrayIndexScale(cls);
        }
        return -1;
    }

    private static Field zzy() {
        int i14 = zzds.zza;
        Field fieldZzz = zzz(Buffer.class, "effectiveDirectAddress");
        if (fieldZzz != null) {
            return fieldZzz;
        }
        Field fieldZzz2 = zzz(Buffer.class, PlaceTypes.ADDRESS);
        if (fieldZzz2 == null || fieldZzz2.getType() != Long.TYPE) {
            return null;
        }
        return fieldZzz2;
    }

    private static Field zzz(Class cls, String str) {
        try {
            return cls.getDeclaredField(str);
        } catch (Throwable unused) {
            return null;
        }
    }
}
