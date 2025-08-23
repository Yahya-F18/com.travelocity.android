package com.expedia.bookings.dagger;

import com.expedia.bookings.itin.common.recyclerview.IViewAdapterDelegate;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.bookings.dagger.ItinConfirmationScreenModule_ProvideCouponInfoDelegate$trips_releaseFactory */
/* loaded from: classes4.dex */
public final class C10837x84adaec0 implements InterfaceC86007c<IViewAdapterDelegate> {
    private final ItinConfirmationScreenModule module;

    public C10837x84adaec0(ItinConfirmationScreenModule itinConfirmationScreenModule) {
        this.module = itinConfirmationScreenModule;
    }

    public static C10837x84adaec0 create(ItinConfirmationScreenModule itinConfirmationScreenModule) {
        return new C10837x84adaec0(itinConfirmationScreenModule);
    }

    public static IViewAdapterDelegate provideCouponInfoDelegate$trips_release(ItinConfirmationScreenModule itinConfirmationScreenModule) {
        return (IViewAdapterDelegate) C86010f.m270122e(itinConfirmationScreenModule.provideCouponInfoDelegate$trips_release());
    }

    @Override // xt3.InterfaceC83974a
    public IViewAdapterDelegate get() {
        return provideCouponInfoDelegate$trips_release(this.module);
    }
}
