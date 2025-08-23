package com.google.android.libraries.places.internal;

import com.expedia.bookings.growth.providers.GrowthMobileProviderImpl;
import java.io.IOException;
import java.io.InputStream;
import mm3.C52609q;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
public abstract class zzayn implements zzbjz {
    public abstract zzbcr zzh();

    @Override // com.google.android.libraries.places.internal.zzbjz
    public boolean zzm() {
        throw null;
    }

    public abstract zzaym zzp();

    @Override // com.google.android.libraries.places.internal.zzbjz
    public final void zzr() {
        zzp().zzl();
    }

    @Override // com.google.android.libraries.places.internal.zzbjz
    public final void zzs(int i14) {
        zzaym zzaymVarZzp = zzp();
        zzaymVarZzp.zzy(new zzayl(zzaymVarZzp, zzbom.zzb(), 2));
    }

    @Override // com.google.android.libraries.places.internal.zzbjz
    public final void zzt(InputStream inputStream) throws IOException {
        C52609q.m165297r(inputStream, GrowthMobileProviderImpl.MESSAGE);
        try {
            if (!zzh().zzc()) {
                zzh().zza(inputStream);
            }
        } finally {
            zzbda.zzh(inputStream);
        }
    }

    @Override // com.google.android.libraries.places.internal.zzbjz
    public final void zzu() {
        if (zzh().zzc()) {
            return;
        }
        zzh().zzb();
    }

    @Override // com.google.android.libraries.places.internal.zzbjz
    public final void zzv(zzatx zzatxVar) {
        zzh().zze((zzatx) C52609q.m165297r(zzatxVar, "compressor"));
    }

    public final void zzw(int i14) {
        zzp().zzw(i14);
    }
}
