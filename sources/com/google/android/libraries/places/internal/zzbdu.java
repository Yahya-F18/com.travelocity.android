package com.google.android.libraries.places.internal;

import java.net.SocketAddress;
import java.util.List;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
final class zzbdu {
    private List zza;
    private int zzb;
    private int zzc;

    public zzbdu(List list) {
        this.zza = list;
    }

    public final boolean zza() {
        return this.zzb < this.zza.size();
    }

    public final boolean zzb() {
        return this.zzb == 0 && this.zzc == 0;
    }

    public final void zzc() {
        zzauo zzauoVar = (zzauo) this.zza.get(this.zzb);
        int i14 = this.zzc + 1;
        this.zzc = i14;
        if (i14 >= zzauoVar.zza().size()) {
            this.zzb++;
            this.zzc = 0;
        }
    }

    public final void zzd() {
        this.zzb = 0;
        this.zzc = 0;
    }

    public final SocketAddress zze() {
        return (SocketAddress) ((zzauo) this.zza.get(this.zzb)).zza().get(this.zzc);
    }

    public final zzatc zzf() {
        return ((zzauo) this.zza.get(this.zzb)).zzb();
    }

    public final void zzg(List list) {
        this.zza = list;
        zzd();
    }

    public final boolean zzh(SocketAddress socketAddress) {
        for (int i14 = 0; i14 < this.zza.size(); i14++) {
            int iIndexOf = ((zzauo) this.zza.get(i14)).zza().indexOf(socketAddress);
            if (iIndexOf != -1) {
                this.zzb = i14;
                this.zzc = iIndexOf;
                return true;
            }
        }
        return false;
    }
}
