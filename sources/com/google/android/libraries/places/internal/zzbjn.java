package com.google.android.libraries.places.internal;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
final class zzbjn extends zzbjl {
    private zzbjn() {
        throw null;
    }

    @Override // com.google.android.libraries.places.internal.zzbjl
    public final boolean zza(zzbjo zzbjoVar, int i14, int i15) {
        synchronized (zzbjoVar) {
            try {
                if (zzbjoVar.zza() != 0) {
                    return false;
                }
                zzbjoVar.zzb(-1);
                return true;
            } catch (Throwable th4) {
                throw th4;
            }
        }
    }

    @Override // com.google.android.libraries.places.internal.zzbjl
    public final void zzb(zzbjo zzbjoVar, int i14) {
        synchronized (zzbjoVar) {
            zzbjoVar.zzb(0);
        }
    }

    public /* synthetic */ zzbjn(byte[] bArr) {
        super(null);
    }
}
