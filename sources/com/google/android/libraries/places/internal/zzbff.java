package com.google.android.libraries.places.internal;

import java.util.ArrayList;
import java.util.Iterator;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
final class zzbff implements Runnable {
    final /* synthetic */ zzbfm zza;

    public zzbff(zzbfm zzbfmVar) {
        this.zza = zzbfmVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ArrayList arrayList;
        if (this.zza.zzf().get() == zzbfs.zzh) {
            this.zza.zzf().set(null);
        }
        zzbfs zzbfsVar = this.zza.zza;
        if (zzbfsVar.zzH() != null) {
            Iterator it = zzbfsVar.zzH().iterator();
            while (it.hasNext()) {
                ((zzbfl) it.next()).zzc("Channel is forcefully shutdown", null);
            }
        }
        zzbfr zzbfrVarZzL = this.zza.zza.zzL();
        zzaxs zzaxsVar = zzbfs.zzb;
        zzbfrVarZzL.zza(zzaxsVar);
        synchronized (zzbfrVarZzL.zza) {
            arrayList = new ArrayList(zzbfrVarZzL.zzb);
        }
        int size = arrayList.size();
        for (int i14 = 0; i14 < size; i14++) {
            ((zzazo) arrayList.get(i14)).zzl(zzaxsVar);
        }
        zzbfrVarZzL.zzd.zzK().zze(zzaxsVar);
    }
}
