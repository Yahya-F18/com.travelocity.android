package gm3;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;

/* compiled from: com.google.android.play:review@@2.0.1 */
/* renamed from: gm3.d */
/* loaded from: classes10.dex */
public final class C30371d extends C30368a implements InterfaceC30373f {
    public C30371d(IBinder iBinder) {
        super(iBinder, "com.google.android.play.core.inappreview.protocol.IInAppReviewService");
    }

    @Override // gm3.InterfaceC30373f
    /* renamed from: d */
    public final void mo90734d(String str, Bundle bundle, InterfaceC30375h interfaceC30375h) throws RemoteException {
        Parcel parcelM90727S = m90727S();
        parcelM90727S.writeString(str);
        C30370c.m90732c(parcelM90727S, bundle);
        C30370c.m90733d(parcelM90727S, interfaceC30375h);
        m90728T(2, parcelM90727S);
    }
}
