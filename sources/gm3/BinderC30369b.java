package gm3;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* compiled from: com.google.android.play:review@@2.0.1 */
/* renamed from: gm3.b */
/* loaded from: classes10.dex */
public class BinderC30369b extends Binder implements IInterface {
    public BinderC30369b(String str) {
        attachInterface(this, "com.google.android.play.core.inappreview.protocol.IInAppReviewServiceCallback");
    }

    /* renamed from: S */
    public boolean mo90729S(int i14, Parcel parcel, Parcel parcel2, int i15) throws RemoteException {
        throw null;
    }

    @Override // android.os.Binder
    public final boolean onTransact(int i14, Parcel parcel, Parcel parcel2, int i15) throws RemoteException {
        if (i14 <= 16777215) {
            parcel.enforceInterface(getInterfaceDescriptor());
        } else if (super.onTransact(i14, parcel, parcel2, i15)) {
            return true;
        }
        return mo90729S(i14, parcel, parcel2, i15);
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this;
    }
}
