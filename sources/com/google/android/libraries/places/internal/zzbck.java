package com.google.android.libraries.places.internal;

import mm3.C52609q;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
public final class zzbck extends zzbgn {
    private boolean zzb;
    private final zzaxs zzc;
    private final zzazp zzd;
    private final zzats[] zze;

    public zzbck(zzaxs zzaxsVar, zzazp zzazpVar, zzats[] zzatsVarArr) {
        C52609q.m165284e(!zzaxsVar.zzj(), "error must not be OK");
        this.zzc = zzaxsVar;
        this.zzd = zzazpVar;
        this.zze = zzatsVarArr;
    }

    @Override // com.google.android.libraries.places.internal.zzbgn, com.google.android.libraries.places.internal.zzazo
    public final void zzf(zzazq zzazqVar) {
        C52609q.m165303x(!this.zzb, "already started");
        this.zzb = true;
        int i14 = 0;
        while (true) {
            zzats[] zzatsVarArr = this.zze;
            if (i14 >= zzatsVarArr.length) {
                zzazqVar.zzc(this.zzc, this.zzd, new zzawq());
                return;
            } else {
                zzats zzatsVar = zzatsVarArr[i14];
                i14++;
            }
        }
    }

    @Override // com.google.android.libraries.places.internal.zzbgn, com.google.android.libraries.places.internal.zzazo
    public final void zzn(zzbdg zzbdgVar) {
        zzbdgVar.zzb("error", this.zzc);
        zzbdgVar.zzb("progress", this.zzd);
    }
}
