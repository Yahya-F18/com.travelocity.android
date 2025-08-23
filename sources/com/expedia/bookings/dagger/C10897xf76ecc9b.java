package com.expedia.bookings.dagger;

import com.expedia.bookings.itin.common.recyclerview.IViewAdapterDelegate;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.bookings.dagger.ItinConfirmationScreenModule_ProvideProductVendorDelegate$trips_releaseFactory */
/* loaded from: classes4.dex */
public final class C10897xf76ecc9b implements InterfaceC86007c<IViewAdapterDelegate> {
    private final ItinConfirmationScreenModule module;

    public C10897xf76ecc9b(ItinConfirmationScreenModule itinConfirmationScreenModule) {
        this.module = itinConfirmationScreenModule;
    }

    public static C10897xf76ecc9b create(ItinConfirmationScreenModule itinConfirmationScreenModule) {
        return new C10897xf76ecc9b(itinConfirmationScreenModule);
    }

    public static IViewAdapterDelegate provideProductVendorDelegate$trips_release(ItinConfirmationScreenModule itinConfirmationScreenModule) {
        return (IViewAdapterDelegate) C86010f.m270122e(itinConfirmationScreenModule.provideProductVendorDelegate$trips_release());
    }

    @Override // xt3.InterfaceC83974a
    public IViewAdapterDelegate get() {
        return provideProductVendorDelegate$trips_release(this.module);
    }
}
