package com.expedia.bookings.dagger;

import com.expedia.bookings.itin.common.recyclerview.IViewAdapterDelegate;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.bookings.dagger.ItinConfirmationScreenModule_ProvideItinConfirmationTimingInfoDelegate$trips_releaseFactory */
/* loaded from: classes4.dex */
public final class C10873xa8497577 implements InterfaceC86007c<IViewAdapterDelegate> {
    private final ItinConfirmationScreenModule module;

    public C10873xa8497577(ItinConfirmationScreenModule itinConfirmationScreenModule) {
        this.module = itinConfirmationScreenModule;
    }

    public static C10873xa8497577 create(ItinConfirmationScreenModule itinConfirmationScreenModule) {
        return new C10873xa8497577(itinConfirmationScreenModule);
    }

    public static IViewAdapterDelegate provideItinConfirmationTimingInfoDelegate$trips_release(ItinConfirmationScreenModule itinConfirmationScreenModule) {
        return (IViewAdapterDelegate) C86010f.m270122e(itinConfirmationScreenModule.provideItinConfirmationTimingInfoDelegate$trips_release());
    }

    @Override // xt3.InterfaceC83974a
    public IViewAdapterDelegate get() {
        return provideItinConfirmationTimingInfoDelegate$trips_release(this.module);
    }
}
