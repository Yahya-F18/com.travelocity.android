package com.google.android.play.core.appupdate.internal;

import android.os.Bundle;
import android.os.Parcel;
import android.os.RemoteException;

/* compiled from: com.google.android.play:app-update@@2.1.0 */
/* renamed from: com.google.android.play.core.appupdate.internal.l */
/* loaded from: classes10.dex */
public abstract class AbstractBinderC19141l extends BinderC19136g implements InterfaceC19142m {
    public AbstractBinderC19141l() {
        super("com.google.android.play.core.appupdate.protocol.IAppUpdateServiceCallback");
    }

    @Override // com.google.android.play.core.appupdate.internal.BinderC19136g
    /* renamed from: S */
    public final boolean mo52169S(int i14, Parcel parcel, Parcel parcel2, int i15) throws RemoteException {
        if (i14 == 2) {
            Bundle bundle = (Bundle) C19137h.m52170a(parcel, Bundle.CREATOR);
            C19137h.m52171b(parcel);
            mo52176o(bundle);
            return true;
        }
        if (i14 != 3) {
            return false;
        }
        Bundle bundle2 = (Bundle) C19137h.m52170a(parcel, Bundle.CREATOR);
        C19137h.m52171b(parcel);
        mo52175a(bundle2);
        return true;
    }
}
