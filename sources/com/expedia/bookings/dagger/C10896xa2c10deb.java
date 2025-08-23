package com.expedia.bookings.dagger;

import com.expedia.bookings.itin.common.recyclerview.IViewAdapterDelegate;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.bookings.dagger.ItinConfirmationScreenModule_ProvideProductTitleDelegate$trips_releaseFactory */
/* loaded from: classes4.dex */
public final class C10896xa2c10deb implements InterfaceC86007c<IViewAdapterDelegate> {
    private final ItinConfirmationScreenModule module;

    public C10896xa2c10deb(ItinConfirmationScreenModule itinConfirmationScreenModule) {
        this.module = itinConfirmationScreenModule;
    }

    public static C10896xa2c10deb create(ItinConfirmationScreenModule itinConfirmationScreenModule) {
        return new C10896xa2c10deb(itinConfirmationScreenModule);
    }

    public static IViewAdapterDelegate provideProductTitleDelegate$trips_release(ItinConfirmationScreenModule itinConfirmationScreenModule) {
        return (IViewAdapterDelegate) C86010f.m270122e(itinConfirmationScreenModule.provideProductTitleDelegate$trips_release());
    }

    @Override // xt3.InterfaceC83974a
    public IViewAdapterDelegate get() {
        return provideProductTitleDelegate$trips_release(this.module);
    }
}
