package com.expedia.bookings.dagger;

import com.expedia.bookings.itin.common.recyclerview.IViewAdapterDelegate;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.bookings.dagger.ItinConfirmationScreenModule_ProvideitinSlimConfirmationTextViewDelegate$trips_releaseFactory */
/* loaded from: classes4.dex */
public final class C10902x6b30c540 implements InterfaceC86007c<IViewAdapterDelegate> {
    private final ItinConfirmationScreenModule module;

    public C10902x6b30c540(ItinConfirmationScreenModule itinConfirmationScreenModule) {
        this.module = itinConfirmationScreenModule;
    }

    public static C10902x6b30c540 create(ItinConfirmationScreenModule itinConfirmationScreenModule) {
        return new C10902x6b30c540(itinConfirmationScreenModule);
    }

    public static IViewAdapterDelegate provideitinSlimConfirmationTextViewDelegate$trips_release(ItinConfirmationScreenModule itinConfirmationScreenModule) {
        return (IViewAdapterDelegate) C86010f.m270122e(itinConfirmationScreenModule.provideitinSlimConfirmationTextViewDelegate$trips_release());
    }

    @Override // xt3.InterfaceC83974a
    public IViewAdapterDelegate get() {
        return provideitinSlimConfirmationTextViewDelegate$trips_release(this.module);
    }
}
