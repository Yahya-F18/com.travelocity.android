package com.expedia.bookings.dagger;

import com.expedia.bookings.itin.common.recyclerview.IViewAdapterDelegate;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.bookings.dagger.ItinConfirmationScreenModule_ProvideLxCrossSellDelegate$trips_releaseFactory */
/* loaded from: classes4.dex */
public final class C10888x1c5a1e4c implements InterfaceC86007c<IViewAdapterDelegate> {
    private final ItinConfirmationScreenModule module;

    public C10888x1c5a1e4c(ItinConfirmationScreenModule itinConfirmationScreenModule) {
        this.module = itinConfirmationScreenModule;
    }

    public static C10888x1c5a1e4c create(ItinConfirmationScreenModule itinConfirmationScreenModule) {
        return new C10888x1c5a1e4c(itinConfirmationScreenModule);
    }

    public static IViewAdapterDelegate provideLxCrossSellDelegate$trips_release(ItinConfirmationScreenModule itinConfirmationScreenModule) {
        return (IViewAdapterDelegate) C86010f.m270122e(itinConfirmationScreenModule.provideLxCrossSellDelegate$trips_release());
    }

    @Override // xt3.InterfaceC83974a
    public IViewAdapterDelegate get() {
        return provideLxCrossSellDelegate$trips_release(this.module);
    }
}
