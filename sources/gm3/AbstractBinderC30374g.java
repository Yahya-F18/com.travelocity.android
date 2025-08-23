package gm3;

import android.os.Bundle;
import android.os.Parcel;
import android.os.RemoteException;

/* compiled from: com.google.android.play:review@@2.0.1 */
/* renamed from: gm3.g */
/* loaded from: classes10.dex */
public abstract class AbstractBinderC30374g extends BinderC30369b implements InterfaceC30375h {
    public AbstractBinderC30374g() {
        super("com.google.android.play.core.inappreview.protocol.IInAppReviewServiceCallback");
    }

    @Override // gm3.BinderC30369b
    /* renamed from: S */
    public final boolean mo90729S(int i14, Parcel parcel, Parcel parcel2, int i15) throws RemoteException {
        if (i14 != 2) {
            return false;
        }
        Bundle bundle = (Bundle) C30370c.m90730a(parcel, Bundle.CREATOR);
        C30370c.m90731b(parcel);
        mo52215a(bundle);
        return true;
    }
}
