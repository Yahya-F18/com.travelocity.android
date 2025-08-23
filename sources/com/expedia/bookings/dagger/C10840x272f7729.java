package com.expedia.bookings.dagger;

import com.expedia.bookings.itin.common.recyclerview.IViewAdapterDelegate;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.bookings.dagger.ItinConfirmationScreenModule_ProvideFailedSplitTicketDelegate$trips_releaseFactory */
/* loaded from: classes4.dex */
public final class C10840x272f7729 implements InterfaceC86007c<IViewAdapterDelegate> {
    private final ItinConfirmationScreenModule module;

    public C10840x272f7729(ItinConfirmationScreenModule itinConfirmationScreenModule) {
        this.module = itinConfirmationScreenModule;
    }

    public static C10840x272f7729 create(ItinConfirmationScreenModule itinConfirmationScreenModule) {
        return new C10840x272f7729(itinConfirmationScreenModule);
    }

    public static IViewAdapterDelegate provideFailedSplitTicketDelegate$trips_release(ItinConfirmationScreenModule itinConfirmationScreenModule) {
        return (IViewAdapterDelegate) C86010f.m270122e(itinConfirmationScreenModule.provideFailedSplitTicketDelegate$trips_release());
    }

    @Override // xt3.InterfaceC83974a
    public IViewAdapterDelegate get() {
        return provideFailedSplitTicketDelegate$trips_release(this.module);
    }
}
