package com.google.android.gms.internal.fido;

/* compiled from: com.google.android.gms:play-services-fido@@21.0.0 */
/* loaded from: classes10.dex */
public abstract class zzft {
    private static final char[] zza = "0123456789abcdef".toCharArray();
    public static final /* synthetic */ int zzb = 0;

    public final boolean equals(Object obj) {
        if (obj instanceof zzft) {
            zzft zzftVar = (zzft) obj;
            if (zzb() == zzftVar.zzb() && zzc(zzftVar)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        if (zzb() >= 32) {
            return zza();
        }
        byte[] bArrZze = zze();
        int i14 = bArrZze[0] & 255;
        for (int i15 = 1; i15 < bArrZze.length; i15++) {
            i14 |= (bArrZze[i15] & 255) << (i15 * 8);
        }
        return i14;
    }

    public final String toString() {
        byte[] bArrZze = zze();
        int length = bArrZze.length;
        StringBuilder sb4 = new StringBuilder(length + length);
        for (byte b14 : bArrZze) {
            char[] cArr = zza;
            sb4.append(cArr[(b14 >> 4) & 15]);
            sb4.append(cArr[b14 & 15]);
        }
        return sb4.toString();
    }

    public abstract int zza();

    public abstract int zzb();

    public abstract boolean zzc(zzft zzftVar);

    public abstract byte[] zzd();

    public byte[] zze() {
        throw null;
    }
}
