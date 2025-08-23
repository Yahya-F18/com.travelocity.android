package com.google.android.libraries.places.internal;

import java.io.IOException;
import java.util.logging.Level;
import java.util.logging.Logger;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
public abstract class zzaot extends zzaod {
    private static final Logger zza = Logger.getLogger(zzaot.class.getName());
    private static final boolean zzb = zzasb.zza();
    public static final /* synthetic */ int zzf = 0;
    zzaou zze;

    private zzaot() {
        throw null;
    }

    public static int zzA(long j14) {
        return (640 - (Long.numberOfLeadingZeros(j14) * 9)) >>> 6;
    }

    public static int zzB(String str) {
        int length;
        try {
            length = zzase.zza(str);
        } catch (zzasd unused) {
            length = str.getBytes(zzapy.zza).length;
        }
        return zzz(length) + length;
    }

    public static int zzC(zzaqu zzaquVar, zzarh zzarhVar) {
        int iZzaY = ((zzanx) zzaquVar).zzaY(zzarhVar);
        return zzz(iZzaY) + iZzaY;
    }

    @Deprecated
    public static int zzF(int i14, zzaqu zzaquVar, zzarh zzarhVar) {
        int iZzz = zzz(i14 << 3);
        return iZzz + iZzz + ((zzanx) zzaquVar).zzaY(zzarhVar);
    }

    public static zzaot zzy(byte[] bArr, int i14, int i15) {
        return new zzaoq(bArr, i14, i15);
    }

    public static int zzz(int i14) {
        return (352 - (Integer.numberOfLeadingZeros(i14) * 9)) >>> 6;
    }

    public final void zzD() {
        if (zzc() != 0) {
            throw new IllegalStateException("Did not write as much data as expected.");
        }
    }

    public final void zzE(String str, zzasd zzasdVar) throws IOException {
        zza.logp(Level.WARNING, "com.google.protobuf.CodedOutputStream", "inefficientWriteStringNoTag", "Converting ill-formed UTF-16. Your Protocol Buffer will not round trip correctly!", (Throwable) zzasdVar);
        byte[] bytes = str.getBytes(zzapy.zza);
        try {
            int length = bytes.length;
            zzr(length);
            zza(bytes, 0, length);
        } catch (IndexOutOfBoundsException e14) {
            throw new zzaor(e14);
        }
    }

    public abstract void zzJ(int i14, int i15) throws IOException;

    public abstract void zzK(int i14, int i15) throws IOException;

    public abstract void zzL(int i14, int i15) throws IOException;

    public abstract void zzM(int i14, int i15) throws IOException;

    public abstract void zzN(int i14, long j14) throws IOException;

    @Override // com.google.android.libraries.places.internal.zzaod
    public abstract void zza(byte[] bArr, int i14, int i15) throws IOException;

    public abstract int zzc();

    public abstract void zzi(int i14, long j14) throws IOException;

    public abstract void zzj(int i14, boolean z14) throws IOException;

    public abstract void zzk(int i14, String str) throws IOException;

    public abstract void zzl(int i14, zzaok zzaokVar) throws IOException;

    public abstract void zzm(int i14, zzaqu zzaquVar, zzarh zzarhVar) throws IOException;

    public abstract void zzn(int i14, zzaqu zzaquVar) throws IOException;

    public abstract void zzo(int i14, zzaok zzaokVar) throws IOException;

    public abstract void zzp(byte b14) throws IOException;

    public abstract void zzq(int i14) throws IOException;

    public abstract void zzr(int i14) throws IOException;

    public abstract void zzs(int i14) throws IOException;

    public abstract void zzt(long j14) throws IOException;

    public abstract void zzu(long j14) throws IOException;

    public abstract void zzx() throws IOException;

    public /* synthetic */ zzaot(byte[] bArr) {
    }
}
