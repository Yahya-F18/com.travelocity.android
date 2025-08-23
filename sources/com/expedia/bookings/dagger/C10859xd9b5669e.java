package com.expedia.bookings.dagger;

import com.expedia.bookings.itin.common.recyclerview.IViewAdapterDelegate;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.bookings.dagger.ItinConfirmationScreenModule_ProvideItinConfirmationDividerDelegate$trips_releaseFactory */
/* loaded from: classes4.dex */
public final class C10859xd9b5669e implements InterfaceC86007c<IViewAdapterDelegate> {
    private final ItinConfirmationScreenModule module;

    public C10859xd9b5669e(ItinConfirmationScreenModule itinConfirmationScreenModule) {
        this.module = itinConfirmationScreenModule;
    }

    public static C10859xd9b5669e create(ItinConfirmationScreenModule itinConfirmationScreenModule) {
        return new C10859xd9b5669e(itinConfirmationScreenModule);
    }

    public static IViewAdapterDelegate provideItinConfirmationDividerDelegate$trips_release(ItinConfirmationScreenModule itinConfirmationScreenModule) {
        return (IViewAdapterDelegate) C86010f.m270122e(itinConfirmationScreenModule.provideItinConfirmationDividerDelegate$trips_release());
    }

    @Override // xt3.InterfaceC83974a
    public IViewAdapterDelegate get() {
        return provideItinConfirmationDividerDelegate$trips_release(this.module);
    }
}
