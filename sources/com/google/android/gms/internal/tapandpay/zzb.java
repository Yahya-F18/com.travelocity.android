package com.google.android.gms.internal.tapandpay;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* compiled from: com.google.android.gms:play-services-tapandpay@@18.3.3 */
/* loaded from: classes10.dex */
public class zzb extends Binder implements IInterface {
    public zzb(String str) {
        attachInterface(this, str);
    }

    public boolean dispatchTransaction(int i14, Parcel parcel, Parcel parcel2, int i15) throws RemoteException {
        return false;
    }

    @Override // android.os.Binder
    public final boolean onTransact(int i14, Parcel parcel, Parcel parcel2, int i15) throws RemoteException {
        if (i14 <= 16777215) {
            parcel.enforceInterface(getInterfaceDescriptor());
        } else if (super.onTransact(i14, parcel, parcel2, i15)) {
            return true;
        }
        return dispatchTransaction(i14, parcel, parcel2, i15);
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this;
    }
}
