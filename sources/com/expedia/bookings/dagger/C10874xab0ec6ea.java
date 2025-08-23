package com.expedia.bookings.dagger;

import com.expedia.bookings.itin.common.recyclerview.IViewAdapterDelegate;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.bookings.dagger.ItinConfirmationScreenModule_ProvideItinConfirmationTimingInfoHeaderDelegate$trips_releaseFactory */
/* loaded from: classes4.dex */
public final class C10874xab0ec6ea implements InterfaceC86007c<IViewAdapterDelegate> {
    private final ItinConfirmationScreenModule module;

    public C10874xab0ec6ea(ItinConfirmationScreenModule itinConfirmationScreenModule) {
        this.module = itinConfirmationScreenModule;
    }

    public static C10874xab0ec6ea create(ItinConfirmationScreenModule itinConfirmationScreenModule) {
        return new C10874xab0ec6ea(itinConfirmationScreenModule);
    }

    public static IViewAdapterDelegate provideItinConfirmationTimingInfoHeaderDelegate$trips_release(ItinConfirmationScreenModule itinConfirmationScreenModule) {
        return (IViewAdapterDelegate) C86010f.m270122e(itinConfirmationScreenModule.provideItinConfirmationTimingInfoHeaderDelegate$trips_release());
    }

    @Override // xt3.InterfaceC83974a
    public IViewAdapterDelegate get() {
        return provideItinConfirmationTimingInfoHeaderDelegate$trips_release(this.module);
    }
}
