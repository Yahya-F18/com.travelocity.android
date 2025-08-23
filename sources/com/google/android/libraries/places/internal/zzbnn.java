package com.google.android.libraries.places.internal;

import java.io.IOException;
import java.io.InputStream;
import java.lang.ref.Reference;
import java.lang.ref.WeakReference;
import mm3.C52609q;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
final class zzbnn implements zzaws {
    private static final ThreadLocal zza = new ThreadLocal();
    private final zzarb zzb;
    private final zzaqu zzc;

    public zzbnn(zzaqu zzaquVar, int i14) {
        this.zzc = (zzaqu) C52609q.m165297r(zzaquVar, "defaultInstance cannot be null");
        this.zzb = zzaquVar.zzbc();
    }

    @Override // com.google.android.libraries.places.internal.zzaws
    public final /* bridge */ /* synthetic */ InputStream zza(Object obj) {
        return new zzbnm((zzaqu) obj, this.zzb);
    }

    @Override // com.google.android.libraries.places.internal.zzaws
    public final /* bridge */ /* synthetic */ Object zzb(InputStream inputStream) throws IOException {
        zzaon zzaonVarZzD;
        byte[] bArr;
        if (inputStream instanceof zzbnm) {
            zzbnm zzbnmVar = (zzbnm) inputStream;
            if (zzbnmVar.zzc() == this.zzb) {
                try {
                    return zzbnmVar.zzb();
                } catch (IllegalStateException unused) {
                }
            }
        }
        try {
            if (inputStream instanceof zzavm) {
                int iAvailable = inputStream.available();
                if (iAvailable <= 0 || iAvailable > 4194304) {
                    if (iAvailable == 0) {
                        return this.zzc;
                    }
                    zzaonVarZzD = null;
                } else {
                    ThreadLocal threadLocal = zza;
                    Reference reference = (Reference) threadLocal.get();
                    if (reference == null || (bArr = (byte[]) reference.get()) == null || bArr.length < iAvailable) {
                        bArr = new byte[iAvailable];
                        threadLocal.set(new WeakReference(bArr));
                    }
                    int i14 = iAvailable;
                    while (i14 > 0) {
                        int i15 = inputStream.read(bArr, iAvailable - i14, i14);
                        if (i15 == -1) {
                            break;
                        }
                        i14 -= i15;
                    }
                    if (i14 != 0) {
                        int i16 = iAvailable - i14;
                        StringBuilder sb4 = new StringBuilder(String.valueOf(iAvailable).length() + 21 + String.valueOf(i16).length());
                        sb4.append("size inaccurate: ");
                        sb4.append(iAvailable);
                        sb4.append(" != ");
                        sb4.append(i16);
                        throw new RuntimeException(sb4.toString());
                    }
                    zzaonVarZzD = zzaon.zzE(bArr, 0, iAvailable);
                }
            } else {
                zzaonVarZzD = null;
            }
            if (zzaonVarZzD == null) {
                zzaonVarZzD = zzaon.zzD(inputStream, 4096);
            }
            zzaonVarZzD.zzG(Integer.MAX_VALUE);
            try {
                zzaqu zzaquVar = (zzaqu) this.zzb.zza(zzaonVarZzD, zzbno.zza);
                try {
                    zzaonVarZzD.zzb(0);
                    return zzaquVar;
                } catch (zzaqa e14) {
                    throw e14;
                }
            } catch (zzaqa e15) {
                throw new zzaxv(zzaxs.zzh.zze("Invalid protobuf byte sequence").zzd(e15), null);
            }
        } catch (IOException e16) {
            throw new RuntimeException(e16);
        }
    }
}
