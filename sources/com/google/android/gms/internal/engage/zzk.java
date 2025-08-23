package com.google.android.gms.internal.engage;

import android.os.IBinder;
import android.os.RemoteException;
import cl3.InterfaceC8377a;
import java.util.Iterator;

/* compiled from: com.google.android.engage:engage-core@@1.5.6 */
/* loaded from: classes10.dex */
final class zzk extends zze {
    final /* synthetic */ IBinder zza;
    final /* synthetic */ zzm zzb;

    public zzk(zzm zzmVar, IBinder iBinder) {
        this.zza = iBinder;
        this.zzb = zzmVar;
    }

    @Override // com.google.android.gms.internal.engage.zze
    public final void zza() throws RemoteException {
        this.zzb.zza.zzn = InterfaceC8377a.a.m34263S(this.zza);
        zzo.zzr(this.zzb.zza);
        this.zzb.zza.zzh = false;
        Iterator it = this.zzb.zza.zze.iterator();
        while (it.hasNext()) {
            ((Runnable) it.next()).run();
        }
        this.zzb.zza.zze.clear();
    }
}
