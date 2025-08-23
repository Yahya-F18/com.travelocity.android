package lk3;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* compiled from: BaseProxy.java */
/* renamed from: lk3.a */
/* loaded from: classes10.dex */
public class C44160a implements IInterface {

    /* renamed from: e */
    public final IBinder f177058e;

    /* renamed from: f */
    public final String f177059f = "com.google.android.finsky.externalreferrer.IGetInstallReferrerService";

    public C44160a(IBinder iBinder) {
        this.f177058e = iBinder;
    }

    /* renamed from: S */
    public final Parcel m138997S() {
        Parcel parcelObtain = Parcel.obtain();
        parcelObtain.writeInterfaceToken(this.f177059f);
        return parcelObtain;
    }

    /* renamed from: T */
    public final Parcel m138998T(Parcel parcel) throws RemoteException {
        Parcel parcelObtain = Parcel.obtain();
        try {
            try {
                this.f177058e.transact(1, parcel, parcelObtain, 0);
                parcelObtain.readException();
                return parcelObtain;
            } catch (RuntimeException e14) {
                parcelObtain.recycle();
                throw e14;
            }
        } finally {
            parcel.recycle();
        }
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this.f177058e;
    }
}
