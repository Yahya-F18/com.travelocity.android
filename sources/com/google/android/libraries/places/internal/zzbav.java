package com.google.android.libraries.places.internal;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
final class zzbav extends zzatk {
    private final zzatk zza;
    private volatile boolean zzb;
    private List zzc = new ArrayList();

    public zzbav(zzatk zzatkVar) {
        this.zza = zzatkVar;
    }

    private final void zzg(Runnable runnable) {
        synchronized (this) {
            try {
                if (this.zzb) {
                    runnable.run();
                } else {
                    this.zzc.add(runnable);
                }
            } catch (Throwable th4) {
                throw th4;
            }
        }
    }

    @Override // com.google.android.libraries.places.internal.zzatk
    public final void zza(zzawq zzawqVar) {
        if (this.zzb) {
            this.zza.zza(zzawqVar);
        } else {
            zzg(new zzbar(this, zzawqVar));
        }
    }

    @Override // com.google.android.libraries.places.internal.zzatk
    public final void zzb(Object obj) {
        if (this.zzb) {
            this.zza.zzb(obj);
        } else {
            zzg(new zzbas(this, obj));
        }
    }

    @Override // com.google.android.libraries.places.internal.zzatk
    public final void zzc(zzaxs zzaxsVar, zzawq zzawqVar) {
        zzg(new zzbat(this, zzaxsVar, zzawqVar));
    }

    @Override // com.google.android.libraries.places.internal.zzatk
    public final void zzd() {
        if (this.zzb) {
            this.zza.zzd();
        } else {
            zzg(new zzbau(this));
        }
    }

    public final void zze() {
        List list;
        List arrayList = new ArrayList();
        while (true) {
            synchronized (this) {
                try {
                    if (this.zzc.isEmpty()) {
                        this.zzc = null;
                        this.zzb = true;
                        return;
                    } else {
                        list = this.zzc;
                        this.zzc = arrayList;
                    }
                } catch (Throwable th4) {
                    throw th4;
                }
            }
            Iterator it = list.iterator();
            while (it.hasNext()) {
                ((Runnable) it.next()).run();
            }
            list.clear();
            arrayList = list;
        }
    }

    public final /* synthetic */ zzatk zzf() {
        return this.zza;
    }
}
