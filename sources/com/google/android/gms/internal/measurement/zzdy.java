package com.google.android.gms.internal.measurement;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;

/* compiled from: com.google.android.gms:play-services-measurement-base@@22.2.0 */
/* loaded from: classes10.dex */
public final class zzdy extends zzbu implements zzdw {
    public zzdy(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.measurement.api.internal.IEventHandlerProxy");
    }

    @Override // com.google.android.gms.internal.measurement.zzdw
    public final int zza() throws RemoteException {
        Parcel parcelZza = zza(2, m49775b_());
        int i14 = parcelZza.readInt();
        parcelZza.recycle();
        return i14;
    }

    @Override // com.google.android.gms.internal.measurement.zzdw
    public final void zza(String str, String str2, Bundle bundle, long j14) throws RemoteException {
        Parcel parcelM49775b_ = m49775b_();
        parcelM49775b_.writeString(str);
        parcelM49775b_.writeString(str2);
        zzbw.zza(parcelM49775b_, bundle);
        parcelM49775b_.writeLong(j14);
        zzb(1, parcelM49775b_);
    }
}
