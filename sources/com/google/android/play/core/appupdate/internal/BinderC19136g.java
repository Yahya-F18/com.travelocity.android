package com.google.android.play.core.appupdate.internal;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* compiled from: com.google.android.play:app-update@@2.1.0 */
/* renamed from: com.google.android.play.core.appupdate.internal.g */
/* loaded from: classes10.dex */
public class BinderC19136g extends Binder implements IInterface {
    public BinderC19136g(String str) {
        attachInterface(this, "com.google.android.play.core.appupdate.protocol.IAppUpdateServiceCallback");
    }

    /* renamed from: S */
    public boolean mo52169S(int i14, Parcel parcel, Parcel parcel2, int i15) throws RemoteException {
        throw null;
    }

    @Override // android.os.Binder
    public final boolean onTransact(int i14, Parcel parcel, Parcel parcel2, int i15) throws RemoteException {
        if (i14 <= 16777215) {
            parcel.enforceInterface(getInterfaceDescriptor());
        } else if (super.onTransact(i14, parcel, parcel2, i15)) {
            return true;
        }
        return mo52169S(i14, parcel, parcel2, i15);
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this;
    }
}
