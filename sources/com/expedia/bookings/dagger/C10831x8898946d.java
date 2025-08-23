package com.expedia.bookings.dagger;

import com.expedia.bookings.itin.common.recyclerview.IViewAdapterDelegate;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.bookings.dagger.ItinConfirmationScreenModule_ProvideCelebratoryHeaderDelegate$trips_releaseFactory */
/* loaded from: classes4.dex */
public final class C10831x8898946d implements InterfaceC86007c<IViewAdapterDelegate> {
    private final ItinConfirmationScreenModule module;

    public C10831x8898946d(ItinConfirmationScreenModule itinConfirmationScreenModule) {
        this.module = itinConfirmationScreenModule;
    }

    public static C10831x8898946d create(ItinConfirmationScreenModule itinConfirmationScreenModule) {
        return new C10831x8898946d(itinConfirmationScreenModule);
    }

    public static IViewAdapterDelegate provideCelebratoryHeaderDelegate$trips_release(ItinConfirmationScreenModule itinConfirmationScreenModule) {
        return (IViewAdapterDelegate) C86010f.m270122e(itinConfirmationScreenModule.provideCelebratoryHeaderDelegate$trips_release());
    }

    @Override // xt3.InterfaceC83974a
    public IViewAdapterDelegate get() {
        return provideCelebratoryHeaderDelegate$trips_release(this.module);
    }
}
