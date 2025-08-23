package com.expedia.bookings.dagger;

import com.expedia.bookings.itin.common.recyclerview.IViewAdapterDelegate;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.bookings.dagger.ItinConfirmationScreenModule_ProvideRightChevronCardViewDelegate$trips_releaseFactory */
/* loaded from: classes4.dex */
public final class C10898xb1053400 implements InterfaceC86007c<IViewAdapterDelegate> {
    private final ItinConfirmationScreenModule module;

    public C10898xb1053400(ItinConfirmationScreenModule itinConfirmationScreenModule) {
        this.module = itinConfirmationScreenModule;
    }

    public static C10898xb1053400 create(ItinConfirmationScreenModule itinConfirmationScreenModule) {
        return new C10898xb1053400(itinConfirmationScreenModule);
    }

    public static IViewAdapterDelegate provideRightChevronCardViewDelegate$trips_release(ItinConfirmationScreenModule itinConfirmationScreenModule) {
        return (IViewAdapterDelegate) C86010f.m270122e(itinConfirmationScreenModule.provideRightChevronCardViewDelegate$trips_release());
    }

    @Override // xt3.InterfaceC83974a
    public IViewAdapterDelegate get() {
        return provideRightChevronCardViewDelegate$trips_release(this.module);
    }
}
