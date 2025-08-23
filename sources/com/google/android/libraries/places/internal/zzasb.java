package com.google.android.libraries.places.internal;

import com.expedia.bookings.data.SuggestionResultType;
import com.google.android.libraries.places.api.model.PlaceTypes;
import java.lang.reflect.Field;
import java.nio.Buffer;
import java.security.AccessController;
import java.util.logging.Level;
import java.util.logging.Logger;
import sun.misc.Unsafe;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
final class zzasb {
    static final long zza;
    static final boolean zzb;
    private static final Unsafe zzc;
    private static final Class zzd;
    private static final boolean zze;
    private static final zzasa zzf;
    private static final boolean zzg;
    private static final boolean zzh;

    /* JADX WARN: Removed duplicated region for block: B:11:0x003d  */
    static {
        /*
            Method dump skipped, instructions count: 282
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.libraries.places.internal.zzasb.<clinit>():void");
    }

    private zzasb() {
    }

    private static int zzA(Class cls) {
        if (zzh) {
            return zzf.zza.arrayIndexScale(cls);
        }
        return -1;
    }

    private static Field zzB() {
        int i14 = zzaob.zza;
        Field fieldZzC = zzC(Buffer.class, "effectiveDirectAddress");
        if (fieldZzC != null) {
            return fieldZzC;
        }
        Field fieldZzC2 = zzC(Buffer.class, PlaceTypes.ADDRESS);
        if (fieldZzC2 == null || fieldZzC2.getType() != Long.TYPE) {
            return null;
        }
        return fieldZzC2;
    }

    private static Field zzC(Class cls, String str) {
        try {
            return cls.getDeclaredField(str);
        } catch (Throwable unused) {
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void zzD(Object obj, long j14, byte b14) {
        zzasa zzasaVar = zzf;
        long j15 = (-4) & j14;
        int i14 = zzasaVar.zza.getInt(obj, j15);
        int i15 = ((~((int) j14)) & 3) << 3;
        zzasaVar.zza.putInt(obj, j15, ((255 & b14) << i15) | (i14 & (~(SuggestionResultType.REGION << i15))));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void zzE(Object obj, long j14, byte b14) {
        zzasa zzasaVar = zzf;
        long j15 = (-4) & j14;
        int i14 = (((int) j14) & 3) << 3;
        zzasaVar.zza.putInt(obj, j15, ((255 & b14) << i14) | (zzasaVar.zza.getInt(obj, j15) & (~(SuggestionResultType.REGION << i14))));
    }

    public static boolean zza() {
        return zzh;
    }

    public static boolean zzb() {
        return zzg;
    }

    public static Object zzc(Class cls) {
        try {
            return zzc.allocateInstance(cls);
        } catch (InstantiationException e14) {
            throw new IllegalStateException(e14);
        }
    }

    public static int zzd(Object obj, long j14) {
        return zzf.zza.getInt(obj, j14);
    }

    public static void zze(Object obj, long j14, int i14) {
        zzf.zza.putInt(obj, j14, i14);
    }

    public static long zzf(Object obj, long j14) {
        return zzf.zza.getLong(obj, j14);
    }

    public static void zzg(Object obj, long j14, long j15) {
        zzf.zza.putLong(obj, j14, j15);
    }

    public static boolean zzh(Object obj, long j14) {
        return zzf.zzb(obj, j14);
    }

    public static void zzi(Object obj, long j14, boolean z14) {
        zzf.zzc(obj, j14, z14);
    }

    public static float zzj(Object obj, long j14) {
        return zzf.zzd(obj, j14);
    }

    public static void zzk(Object obj, long j14, float f14) {
        zzf.zze(obj, j14, f14);
    }

    public static double zzl(Object obj, long j14) {
        return zzf.zzf(obj, j14);
    }

    public static void zzm(Object obj, long j14, double d14) {
        zzf.zzg(obj, j14, d14);
    }

    public static Object zzn(Object obj, long j14) {
        return zzf.zza.getObject(obj, j14);
    }

    public static void zzo(Object obj, long j14, Object obj2) {
        zzf.zza.putObject(obj, j14, obj2);
    }

    public static void zzp(byte[] bArr, long j14, byte b14) {
        zzf.zza(bArr, zza + j14, b14);
    }

    public static Unsafe zzq() {
        try {
            return (Unsafe) AccessController.doPrivileged(new zzarx());
        } catch (Throwable unused) {
            return null;
        }
    }

    public static boolean zzr(Class cls) {
        int i14 = zzaob.zza;
        try {
            Class cls2 = zzd;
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

    public static /* synthetic */ boolean zzu(Object obj, long j14) {
        return ((byte) ((zzf.zza.getInt(obj, (-4) & j14) >>> ((int) (((~j14) & 3) << 3))) & SuggestionResultType.REGION)) != 0;
    }

    public static /* synthetic */ boolean zzv(Object obj, long j14) {
        return ((byte) ((zzf.zza.getInt(obj, (-4) & j14) >>> ((int) ((j14 & 3) << 3))) & SuggestionResultType.REGION)) != 0;
    }

    public static /* synthetic */ void zzy(Throwable th4) {
        Logger.getLogger(zzasb.class.getName()).logp(Level.WARNING, "com.google.protobuf.UnsafeUtil", "logMissingMethod", "platform method missing - proto runtime falling back to safer methods: ".concat(th4.toString()));
    }

    private static int zzz(Class cls) {
        if (zzh) {
            return zzf.zza.arrayBaseOffset(cls);
        }
        return -1;
    }
}
