package com.expedia.bookings.dagger;

import com.expedia.bookings.itin.common.recyclerview.IViewAdapterDelegate;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.bookings.dagger.ItinConfirmationScreenModule_ProvideProductAddressDelegate$trips_releaseFactory */
/* loaded from: classes4.dex */
public final class C10895x14f83dcf implements InterfaceC86007c<IViewAdapterDelegate> {
    private final ItinConfirmationScreenModule module;

    public C10895x14f83dcf(ItinConfirmationScreenModule itinConfirmationScreenModule) {
        this.module = itinConfirmationScreenModule;
    }

    public static C10895x14f83dcf create(ItinConfirmationScreenModule itinConfirmationScreenModule) {
        return new C10895x14f83dcf(itinConfirmationScreenModule);
    }

    public static IViewAdapterDelegate provideProductAddressDelegate$trips_release(ItinConfirmationScreenModule itinConfirmationScreenModule) {
        return (IViewAdapterDelegate) C86010f.m270122e(itinConfirmationScreenModule.provideProductAddressDelegate$trips_release());
    }

    @Override // xt3.InterfaceC83974a
    public IViewAdapterDelegate get() {
        return provideProductAddressDelegate$trips_release(this.module);
    }
}
