package com.google.android.play.core.appupdate.internal;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* compiled from: com.google.android.play:app-update@@2.1.0 */
/* renamed from: com.google.android.play.core.appupdate.internal.a */
/* loaded from: classes10.dex */
public class C19127a implements IInterface {

    /* renamed from: e */
    public final IBinder f63246e;

    /* renamed from: f */
    public final String f63247f = "com.google.android.play.core.appupdate.protocol.IAppUpdateService";

    public C19127a(IBinder iBinder, String str) {
        this.f63246e = iBinder;
    }

    /* renamed from: S */
    public final Parcel m52139S() {
        Parcel parcelObtain = Parcel.obtain();
        parcelObtain.writeInterfaceToken(this.f63247f);
        return parcelObtain;
    }

    /* renamed from: T */
    public final void m52140T(int i14, Parcel parcel) throws RemoteException {
        try {
            this.f63246e.transact(i14, parcel, null, 1);
        } finally {
            parcel.recycle();
        }
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this.f63246e;
    }
}
