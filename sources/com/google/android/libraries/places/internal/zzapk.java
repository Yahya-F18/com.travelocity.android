package com.google.android.libraries.places.internal;

import java.io.IOException;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
public final class zzapk extends zzanz {
    private final zzapo zza;

    public zzapk(zzapo zzapoVar) {
        this.zza = zzapoVar;
    }

    @Override // com.google.android.libraries.places.internal.zzarb
    public final /* synthetic */ Object zzb(zzaon zzaonVar, zzapa zzapaVar) throws zzaqa {
        int i14 = zzapo.zzd;
        zzapo zzapoVarZzbd = this.zza.zzbd();
        try {
            zzarh zzarhVarZzb = zzard.zza().zzb(zzapoVarZzbd.getClass());
            zzarhVarZzb.zzg(zzapoVarZzbd, zzaoo.zza(zzaonVar), zzapaVar);
            zzarhVarZzb.zzh(zzapoVarZzbd);
            return zzapoVarZzbd;
        } catch (zzaqa e14) {
            if (e14.zzb()) {
                throw new zzaqa(e14);
            }
            throw e14;
        } catch (zzart e15) {
            throw e15.zza();
        } catch (IOException e16) {
            if (e16.getCause() instanceof zzaqa) {
                throw ((zzaqa) e16.getCause());
            }
            throw new zzaqa(e16);
        } catch (RuntimeException e17) {
            if (e17.getCause() instanceof zzaqa) {
                throw ((zzaqa) e17.getCause());
            }
            throw e17;
        }
    }
}
