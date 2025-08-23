package com.google.android.gms.internal.measurement;

import android.os.Parcel;
import android.os.RemoteException;

/* compiled from: com.google.android.gms:play-services-measurement-base@@22.2.0 */
/* loaded from: classes10.dex */
public abstract class zzdu extends zzbx implements zzdr {
    public zzdu() {
        super("com.google.android.gms.measurement.api.internal.IDynamiteUploadBatchesCallback");
    }

    @Override // com.google.android.gms.internal.measurement.zzbx
    public final boolean zza(int i14, Parcel parcel, Parcel parcel2, int i15) throws RemoteException {
        if (i14 != 2) {
            return false;
        }
        mo49776a_();
        return true;
    }
}
