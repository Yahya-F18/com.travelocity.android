package com.google.android.play.core.appupdate.internal;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;

/* compiled from: com.google.android.play:app-update@@2.1.0 */
/* renamed from: com.google.android.play.core.appupdate.internal.i */
/* loaded from: classes10.dex */
public final class C19138i extends C19127a implements InterfaceC19140k {
    public C19138i(IBinder iBinder) {
        super(iBinder, "com.google.android.play.core.appupdate.protocol.IAppUpdateService");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.play.core.appupdate.internal.InterfaceC19140k
    /* renamed from: u */
    public final void mo52173u(String str, Bundle bundle, InterfaceC19142m interfaceC19142m) throws RemoteException {
        Parcel parcelM52139S = m52139S();
        parcelM52139S.writeString(str);
        C19137h.m52172c(parcelM52139S, bundle);
        parcelM52139S.writeStrongBinder(interfaceC19142m);
        m52140T(2, parcelM52139S);
    }
}
