package com.expedia.bookings.dagger;

import com.expedia.bookings.itin.common.recyclerview.IViewAdapterDelegate;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.bookings.dagger.ItinConfirmationScreenModule_ProvideCarOnlineCheckinMessageDelegate$trips_releaseFactory */
/* loaded from: classes4.dex */
public final class C10828x7d2ddef1 implements InterfaceC86007c<IViewAdapterDelegate> {
    private final ItinConfirmationScreenModule module;

    public C10828x7d2ddef1(ItinConfirmationScreenModule itinConfirmationScreenModule) {
        this.module = itinConfirmationScreenModule;
    }

    public static C10828x7d2ddef1 create(ItinConfirmationScreenModule itinConfirmationScreenModule) {
        return new C10828x7d2ddef1(itinConfirmationScreenModule);
    }

    public static IViewAdapterDelegate provideCarOnlineCheckinMessageDelegate$trips_release(ItinConfirmationScreenModule itinConfirmationScreenModule) {
        return (IViewAdapterDelegate) C86010f.m270122e(itinConfirmationScreenModule.provideCarOnlineCheckinMessageDelegate$trips_release());
    }

    @Override // xt3.InterfaceC83974a
    public IViewAdapterDelegate get() {
        return provideCarOnlineCheckinMessageDelegate$trips_release(this.module);
    }
}
