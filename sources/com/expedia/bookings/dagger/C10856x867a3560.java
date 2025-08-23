package com.expedia.bookings.dagger;

import com.expedia.bookings.itin.common.recyclerview.IViewAdapterDelegate;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.bookings.dagger.ItinConfirmationScreenModule_ProvideInsuranceOptionalityDelegate$trips_releaseFactory */
/* loaded from: classes4.dex */
public final class C10856x867a3560 implements InterfaceC86007c<IViewAdapterDelegate> {
    private final ItinConfirmationScreenModule module;

    public C10856x867a3560(ItinConfirmationScreenModule itinConfirmationScreenModule) {
        this.module = itinConfirmationScreenModule;
    }

    public static C10856x867a3560 create(ItinConfirmationScreenModule itinConfirmationScreenModule) {
        return new C10856x867a3560(itinConfirmationScreenModule);
    }

    public static IViewAdapterDelegate provideInsuranceOptionalityDelegate$trips_release(ItinConfirmationScreenModule itinConfirmationScreenModule) {
        return (IViewAdapterDelegate) C86010f.m270122e(itinConfirmationScreenModule.provideInsuranceOptionalityDelegate$trips_release());
    }

    @Override // xt3.InterfaceC83974a
    public IViewAdapterDelegate get() {
        return provideInsuranceOptionalityDelegate$trips_release(this.module);
    }
}
