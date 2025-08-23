package gm3;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* compiled from: com.google.android.play:review@@2.0.1 */
/* renamed from: gm3.a */
/* loaded from: classes10.dex */
public class C30368a implements IInterface {

    /* renamed from: e */
    public final IBinder f113642e;

    /* renamed from: f */
    public final String f113643f = "com.google.android.play.core.inappreview.protocol.IInAppReviewService";

    public C30368a(IBinder iBinder, String str) {
        this.f113642e = iBinder;
    }

    /* renamed from: S */
    public final Parcel m90727S() {
        Parcel parcelObtain = Parcel.obtain();
        parcelObtain.writeInterfaceToken(this.f113643f);
        return parcelObtain;
    }

    /* renamed from: T */
    public final void m90728T(int i14, Parcel parcel) throws RemoteException {
        try {
            this.f113642e.transact(2, parcel, null, 1);
        } finally {
            parcel.recycle();
        }
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this.f113642e;
    }
}
