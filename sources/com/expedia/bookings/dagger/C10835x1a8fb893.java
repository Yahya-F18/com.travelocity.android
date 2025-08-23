package com.expedia.bookings.dagger;

import com.expedia.bookings.itin.common.recyclerview.IViewAdapterDelegate;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.bookings.dagger.ItinConfirmationScreenModule_ProvideConfirmationImageChevronBannerDelegate$trips_releaseFactory */
/* loaded from: classes4.dex */
public final class C10835x1a8fb893 implements InterfaceC86007c<IViewAdapterDelegate> {
    private final ItinConfirmationScreenModule module;

    public C10835x1a8fb893(ItinConfirmationScreenModule itinConfirmationScreenModule) {
        this.module = itinConfirmationScreenModule;
    }

    public static C10835x1a8fb893 create(ItinConfirmationScreenModule itinConfirmationScreenModule) {
        return new C10835x1a8fb893(itinConfirmationScreenModule);
    }

    public static IViewAdapterDelegate provideConfirmationImageChevronBannerDelegate$trips_release(ItinConfirmationScreenModule itinConfirmationScreenModule) {
        return (IViewAdapterDelegate) C86010f.m270122e(itinConfirmationScreenModule.provideConfirmationImageChevronBannerDelegate$trips_release());
    }

    @Override // xt3.InterfaceC83974a
    public IViewAdapterDelegate get() {
        return provideConfirmationImageChevronBannerDelegate$trips_release(this.module);
    }
}
