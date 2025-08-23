package com.google.android.libraries.places.internal;

import io.ably.lib.util.AgentHeaderCreator;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
final class zzblb implements zzayg {
    final /* synthetic */ zzbld zza;

    public zzblb(zzbld zzbldVar) {
        this.zza = zzbldVar;
    }

    @Override // com.google.android.libraries.places.internal.zzayg
    public final void zza(zzawq zzawqVar, byte[] bArr) {
        int i14 = zzbom.zza;
        String strZzb = this.zza.zzE().zzb();
        StringBuilder sb4 = new StringBuilder(String.valueOf(strZzb).length() + 1);
        sb4.append(AgentHeaderCreator.AGENT_DIVIDER);
        sb4.append(strZzb);
        String string = sb4.toString();
        synchronized (this.zza.zzI().zzO()) {
            this.zza.zzI().zzN(zzawqVar, string);
        }
    }

    @Override // com.google.android.libraries.places.internal.zzayg
    public final void zzb(zzbkj zzbkjVar, boolean z14, boolean z15, int i14) {
        zzbov zzbovVarZze;
        int i15 = zzbom.zza;
        if (zzbkjVar == null) {
            zzbovVarZze = zzbld.zzb;
        } else {
            zzbovVarZze = ((zzblt) zzbkjVar).zze();
            int zzb = (int) zzbovVarZze.getZzb();
            if (zzb > 0) {
                this.zza.zzw(zzb);
            }
        }
        synchronized (this.zza.zzI().zzO()) {
            this.zza.zzI().zzM(zzbovVarZze, z14, z15);
            this.zza.zzo().zzc(i14);
        }
    }

    @Override // com.google.android.libraries.places.internal.zzayg
    public final void zzc(zzaxs zzaxsVar) {
        int i14 = zzbom.zza;
        synchronized (this.zza.zzI().zzO()) {
            this.zza.zzI().zzL(zzaxsVar, true, null);
        }
    }
}
