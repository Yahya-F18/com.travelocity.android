package com.expedia.bookings.dagger;

import com.expedia.bookings.itin.common.recyclerview.IViewAdapterDelegate;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.bookings.dagger.ItinConfirmationScreenModule_ProvidePaidBagErrorInfoDelegateView$trips_releaseFactory */
/* loaded from: classes4.dex */
public final class C10894xa810ae75 implements InterfaceC86007c<IViewAdapterDelegate> {
    private final ItinConfirmationScreenModule module;

    public C10894xa810ae75(ItinConfirmationScreenModule itinConfirmationScreenModule) {
        this.module = itinConfirmationScreenModule;
    }

    public static C10894xa810ae75 create(ItinConfirmationScreenModule itinConfirmationScreenModule) {
        return new C10894xa810ae75(itinConfirmationScreenModule);
    }

    public static IViewAdapterDelegate providePaidBagErrorInfoDelegateView$trips_release(ItinConfirmationScreenModule itinConfirmationScreenModule) {
        return (IViewAdapterDelegate) C86010f.m270122e(itinConfirmationScreenModule.providePaidBagErrorInfoDelegateView$trips_release());
    }

    @Override // xt3.InterfaceC83974a
    public IViewAdapterDelegate get() {
        return providePaidBagErrorInfoDelegateView$trips_release(this.module);
    }
}
