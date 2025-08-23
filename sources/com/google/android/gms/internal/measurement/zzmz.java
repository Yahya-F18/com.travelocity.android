package com.google.android.gms.internal.measurement;

import com.expedia.bookings.data.SuggestionResultType;
import com.google.android.libraries.places.api.model.PlaceTypes;
import java.lang.reflect.Field;
import java.nio.Buffer;
import java.security.AccessController;
import java.util.logging.Level;
import java.util.logging.Logger;
import sun.misc.Unsafe;

/* compiled from: com.google.android.gms:play-services-measurement-base@@22.2.0 */
/* loaded from: classes10.dex */
final class zzmz {
    static final boolean zza;
    private static final Unsafe zzb;
    private static final Class<?> zzc;
    private static final boolean zzd;
    private static final boolean zze;
    private static final zzc zzf;
    private static final boolean zzg;
    private static final boolean zzh;
    private static final long zzi;

    /* compiled from: com.google.android.gms:play-services-measurement-base@@22.2.0 */
    public static final class zza extends zzc {
        public zza(Unsafe unsafe) {
            super(unsafe);
        }

        @Override // com.google.android.gms.internal.measurement.zzmz.zzc
        public final double zza(Object obj, long j14) {
            return Double.longBitsToDouble(zze(obj, j14));
        }

        @Override // com.google.android.gms.internal.measurement.zzmz.zzc
        public final float zzb(Object obj, long j14) {
            return Float.intBitsToFloat(zzd(obj, j14));
        }

        @Override // com.google.android.gms.internal.measurement.zzmz.zzc
        public final boolean zzc(Object obj, long j14) {
            return zzmz.zza ? zzmz.zzf(obj, j14) : zzmz.zzg(obj, j14);
        }

        @Override // com.google.android.gms.internal.measurement.zzmz.zzc
        public final void zza(Object obj, long j14, boolean z14) {
            if (zzmz.zza) {
                zzmz.zza(obj, j14, z14);
            } else {
                zzmz.zzb(obj, j14, z14);
            }
        }

        @Override // com.google.android.gms.internal.measurement.zzmz.zzc
        public final void zza(Object obj, long j14, byte b14) {
            if (!zzmz.zza) {
                zzmz.zzd(obj, j14, b14);
            } else {
                zzmz.zzc(obj, j14, b14);
            }
        }

        @Override // com.google.android.gms.internal.measurement.zzmz.zzc
        public final void zza(Object obj, long j14, double d14) {
            zza(obj, j14, Double.doubleToLongBits(d14));
        }

        @Override // com.google.android.gms.internal.measurement.zzmz.zzc
        public final void zza(Object obj, long j14, float f14) {
            zza(obj, j14, Float.floatToIntBits(f14));
        }
    }

    /* compiled from: com.google.android.gms:play-services-measurement-base@@22.2.0 */
    public static final class zzb extends zzc {
        public zzb(Unsafe unsafe) {
            super(unsafe);
        }

        @Override // com.google.android.gms.internal.measurement.zzmz.zzc
        public final double zza(Object obj, long j14) {
            return Double.longBitsToDouble(zze(obj, j14));
        }

        @Override // com.google.android.gms.internal.measurement.zzmz.zzc
        public final float zzb(Object obj, long j14) {
            return Float.intBitsToFloat(zzd(obj, j14));
        }

        @Override // com.google.android.gms.internal.measurement.zzmz.zzc
        public final boolean zzc(Object obj, long j14) {
            return zzmz.zza ? zzmz.zzf(obj, j14) : zzmz.zzg(obj, j14);
        }

        @Override // com.google.android.gms.internal.measurement.zzmz.zzc
        public final void zza(Object obj, long j14, boolean z14) {
            if (zzmz.zza) {
                zzmz.zza(obj, j14, z14);
            } else {
                zzmz.zzb(obj, j14, z14);
            }
        }

        @Override // com.google.android.gms.internal.measurement.zzmz.zzc
        public final void zza(Object obj, long j14, byte b14) {
            if (!zzmz.zza) {
                zzmz.zzd(obj, j14, b14);
            } else {
                zzmz.zzc(obj, j14, b14);
            }
        }

        @Override // com.google.android.gms.internal.measurement.zzmz.zzc
        public final void zza(Object obj, long j14, double d14) {
            zza(obj, j14, Double.doubleToLongBits(d14));
        }

        @Override // com.google.android.gms.internal.measurement.zzmz.zzc
        public final void zza(Object obj, long j14, float f14) {
            zza(obj, j14, Float.floatToIntBits(f14));
        }
    }

    /* compiled from: com.google.android.gms:play-services-measurement-base@@22.2.0 */
    public static abstract class zzc {
        Unsafe zza;

        public zzc(Unsafe unsafe) {
            this.zza = unsafe;
        }

        public abstract double zza(Object obj, long j14);

        public abstract void zza(Object obj, long j14, byte b14);

        public abstract void zza(Object obj, long j14, double d14);

        public abstract void zza(Object obj, long j14, float f14);

        public final void zza(Object obj, long j14, int i14) {
            this.zza.putInt(obj, j14, i14);
        }

        public abstract void zza(Object obj, long j14, boolean z14);

        public abstract float zzb(Object obj, long j14);

        public final boolean zzb() {
            Unsafe unsafe = this.zza;
            if (unsafe == null) {
                return false;
            }
            try {
                Class<?> cls = unsafe.getClass();
                cls.getMethod("objectFieldOffset", Field.class);
                cls.getMethod("getLong", Object.class, Long.TYPE);
                return zzmz.zze() != null;
            } catch (Throwable th4) {
                zzmz.zza(th4);
                return false;
            }
        }

        public abstract boolean zzc(Object obj, long j14);

        public final int zzd(Object obj, long j14) {
            return this.zza.getInt(obj, j14);
        }

        public final long zze(Object obj, long j14) {
            return this.zza.getLong(obj, j14);
        }

        public final void zza(Object obj, long j14, long j15) {
            this.zza.putLong(obj, j14, j15);
        }

        public final boolean zza() {
            Unsafe unsafe = this.zza;
            if (unsafe == null) {
                return false;
            }
            try {
                Class<?> cls = unsafe.getClass();
                cls.getMethod("objectFieldOffset", Field.class);
                cls.getMethod("arrayBaseOffset", Class.class);
                cls.getMethod("arrayIndexScale", Class.class);
                Class cls2 = Long.TYPE;
                cls.getMethod("getInt", Object.class, cls2);
                cls.getMethod("putInt", Object.class, cls2, Integer.TYPE);
                cls.getMethod("getLong", Object.class, cls2);
                cls.getMethod("putLong", Object.class, cls2, cls2);
                cls.getMethod("getObject", Object.class, cls2);
                cls.getMethod("putObject", Object.class, cls2, Object.class);
                return true;
            } catch (Throwable th4) {
                zzmz.zza(th4);
                return false;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x002e  */
    static {
        /*
            sun.misc.Unsafe r0 = zzb()
            com.google.android.gms.internal.measurement.zzmz.zzb = r0
            java.lang.Class r1 = com.google.android.gms.internal.measurement.zzir.zza()
            com.google.android.gms.internal.measurement.zzmz.zzc = r1
            java.lang.Class r1 = java.lang.Long.TYPE
            boolean r1 = zzd(r1)
            com.google.android.gms.internal.measurement.zzmz.zzd = r1
            java.lang.Class r2 = java.lang.Integer.TYPE
            boolean r2 = zzd(r2)
            com.google.android.gms.internal.measurement.zzmz.zze = r2
            if (r0 == 0) goto L2e
            if (r1 == 0) goto L26
            com.google.android.gms.internal.measurement.zzmz$zza r1 = new com.google.android.gms.internal.measurement.zzmz$zza
            r1.<init>(r0)
            goto L2f
        L26:
            if (r2 == 0) goto L2e
            com.google.android.gms.internal.measurement.zzmz$zzb r1 = new com.google.android.gms.internal.measurement.zzmz$zzb
            r1.<init>(r0)
            goto L2f
        L2e:
            r1 = 0
        L2f:
            com.google.android.gms.internal.measurement.zzmz.zzf = r1
            r0 = 0
            if (r1 != 0) goto L36
            r2 = r0
            goto L3a
        L36:
            boolean r2 = r1.zzb()
        L3a:
            com.google.android.gms.internal.measurement.zzmz.zzg = r2
            if (r1 != 0) goto L40
            r2 = r0
            goto L44
        L40:
            boolean r2 = r1.zza()
        L44:
            com.google.android.gms.internal.measurement.zzmz.zzh = r2
            java.lang.Class<byte[]> r2 = byte[].class
            int r2 = zzb(r2)
            long r2 = (long) r2
            com.google.android.gms.internal.measurement.zzmz.zzi = r2
            java.lang.Class<boolean[]> r2 = boolean[].class
            zzb(r2)
            zzc(r2)
            java.lang.Class<int[]> r2 = int[].class
            zzb(r2)
            zzc(r2)
            java.lang.Class<long[]> r2 = long[].class
            zzb(r2)
            zzc(r2)
            java.lang.Class<float[]> r2 = float[].class
            zzb(r2)
            zzc(r2)
            java.lang.Class<double[]> r2 = double[].class
            zzb(r2)
            zzc(r2)
            java.lang.Class<java.lang.Object[]> r2 = java.lang.Object[].class
            zzb(r2)
            zzc(r2)
            java.lang.reflect.Field r2 = zze()
            if (r2 == 0) goto L8d
            if (r1 != 0) goto L88
            goto L8d
        L88:
            sun.misc.Unsafe r1 = r1.zza
            r1.objectFieldOffset(r2)
        L8d:
            java.nio.ByteOrder r1 = java.nio.ByteOrder.nativeOrder()
            java.nio.ByteOrder r2 = java.nio.ByteOrder.BIG_ENDIAN
            if (r1 != r2) goto L96
            r0 = 1
        L96:
            com.google.android.gms.internal.measurement.zzmz.zza = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.measurement.zzmz.<clinit>():void");
    }

    private zzmz() {
    }

    private static int zzc(Class<?> cls) {
        if (zzh) {
            return zzf.zza.arrayIndexScale(cls);
        }
        return -1;
    }

    public static long zzd(Object obj, long j14) {
        return zzf.zze(obj, j14);
    }

    public static Object zze(Object obj, long j14) {
        return zzf.zza.getObject(obj, j14);
    }

    public static /* synthetic */ boolean zzf(Object obj, long j14) {
        return ((byte) (zzc(obj, (-4) & j14) >>> ((int) (((~j14) & 3) << 3)))) != 0;
    }

    public static /* synthetic */ boolean zzg(Object obj, long j14) {
        return ((byte) (zzc(obj, (-4) & j14) >>> ((int) ((j14 & 3) << 3)))) != 0;
    }

    public static boolean zzh(Object obj, long j14) {
        return zzf.zzc(obj, j14);
    }

    public static float zzb(Object obj, long j14) {
        return zzf.zzb(obj, j14);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void zzd(Object obj, long j14, byte b14) {
        long j15 = (-4) & j14;
        int i14 = (((int) j14) & 3) << 3;
        zza(obj, j15, ((255 & b14) << i14) | (zzc(obj, j15) & (~(SuggestionResultType.REGION << i14))));
    }

    public static double zza(Object obj, long j14) {
        return zzf.zza(obj, j14);
    }

    private static int zzb(Class<?> cls) {
        if (zzh) {
            return zzf.zza.arrayBaseOffset(cls);
        }
        return -1;
    }

    public static int zzc(Object obj, long j14) {
        return zzf.zzd(obj, j14);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static Field zze() {
        Field fieldZza = zza((Class<?>) Buffer.class, "effectiveDirectAddress");
        if (fieldZza != null) {
            return fieldZza;
        }
        Field fieldZza2 = zza((Class<?>) Buffer.class, PlaceTypes.ADDRESS);
        if (fieldZza2 == null || fieldZza2.getType() != Long.TYPE) {
            return null;
        }
        return fieldZza2;
    }

    public static <T> T zza(Class<T> cls) {
        try {
            return (T) zzb.allocateInstance(cls);
        } catch (InstantiationException e14) {
            throw new IllegalStateException(e14);
        }
    }

    public static void zzc(Object obj, long j14, boolean z14) {
        zzf.zza(obj, j14, z14);
    }

    private static boolean zzd(Class<?> cls) {
        try {
            Class<?> cls2 = zzc;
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

    public static Unsafe zzb() {
        try {
            return (Unsafe) AccessController.doPrivileged(new zzmy());
        } catch (Throwable unused) {
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void zzc(Object obj, long j14, byte b14) {
        long j15 = (-4) & j14;
        int iZzc = zzc(obj, j15);
        int i14 = ((~((int) j14)) & 3) << 3;
        zza(obj, j15, ((255 & b14) << i14) | (iZzc & (~(SuggestionResultType.REGION << i14))));
    }

    private static Field zza(Class<?> cls, String str) {
        try {
            return cls.getDeclaredField(str);
        } catch (Throwable unused) {
            return null;
        }
    }

    public static /* synthetic */ void zza(Throwable th4) {
        Logger.getLogger(zzmz.class.getName()).logp(Level.WARNING, "com.google.protobuf.UnsafeUtil", "logMissingMethod", "platform method missing - proto runtime falling back to safer methods: " + String.valueOf(th4));
    }

    public static /* synthetic */ void zzb(Object obj, long j14, boolean z14) {
        zzd(obj, j14, z14 ? (byte) 1 : (byte) 0);
    }

    public static boolean zzc() {
        return zzh;
    }

    public static /* synthetic */ void zza(Object obj, long j14, boolean z14) {
        zzc(obj, j14, z14 ? (byte) 1 : (byte) 0);
    }

    public static void zza(byte[] bArr, long j14, byte b14) {
        zzf.zza((Object) bArr, zzi + j14, b14);
    }

    public static void zza(Object obj, long j14, double d14) {
        zzf.zza(obj, j14, d14);
    }

    public static void zza(Object obj, long j14, float f14) {
        zzf.zza(obj, j14, f14);
    }

    public static void zza(Object obj, long j14, int i14) {
        zzf.zza(obj, j14, i14);
    }

    public static boolean zzd() {
        return zzg;
    }

    public static void zza(Object obj, long j14, long j15) {
        zzf.zza(obj, j14, j15);
    }

    public static void zza(Object obj, long j14, Object obj2) {
        zzf.zza.putObject(obj, j14, obj2);
    }
}
