package com.expedia.bookings.dagger;

import com.expedia.bookings.itin.common.recyclerview.IViewAdapterDelegate;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.bookings.dagger.ItinConfirmationScreenModule_ProvideItineraryNumberTextDelegate$trips_releaseFactory */
/* loaded from: classes4.dex */
public final class C10884x4363bd31 implements InterfaceC86007c<IViewAdapterDelegate> {
    private final ItinConfirmationScreenModule module;

    public C10884x4363bd31(ItinConfirmationScreenModule itinConfirmationScreenModule) {
        this.module = itinConfirmationScreenModule;
    }

    public static C10884x4363bd31 create(ItinConfirmationScreenModule itinConfirmationScreenModule) {
        return new C10884x4363bd31(itinConfirmationScreenModule);
    }

    public static IViewAdapterDelegate provideItineraryNumberTextDelegate$trips_release(ItinConfirmationScreenModule itinConfirmationScreenModule) {
        return (IViewAdapterDelegate) C86010f.m270122e(itinConfirmationScreenModule.provideItineraryNumberTextDelegate$trips_release());
    }

    @Override // xt3.InterfaceC83974a
    public IViewAdapterDelegate get() {
        return provideItineraryNumberTextDelegate$trips_release(this.module);
    }
}
