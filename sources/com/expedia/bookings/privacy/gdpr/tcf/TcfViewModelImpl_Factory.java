package com.expedia.bookings.privacy.gdpr.tcf;

import aw3.InterfaceC5605i0;
import com.expedia.bookings.androidcommon.gdpr.tcf.GdprConsentManager;
import tj0.InterfaceC72640c0;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class TcfViewModelImpl_Factory implements InterfaceC86007c<TcfViewModelImpl> {
    private final InterfaceC83974a<InterfaceC5605i0<TcfEvent>> eventFlowProvider;
    private final InterfaceC83974a<GdprConsentManager> gdprConsentManagerProvider;
    private final InterfaceC83974a<InterfaceC72640c0> rumTrackerProvider;

    public TcfViewModelImpl_Factory(InterfaceC83974a<GdprConsentManager> interfaceC83974a, InterfaceC83974a<InterfaceC5605i0<TcfEvent>> interfaceC83974a2, InterfaceC83974a<InterfaceC72640c0> interfaceC83974a3) {
        this.gdprConsentManagerProvider = interfaceC83974a;
        this.eventFlowProvider = interfaceC83974a2;
        this.rumTrackerProvider = interfaceC83974a3;
    }

    public static TcfViewModelImpl_Factory create(InterfaceC83974a<GdprConsentManager> interfaceC83974a, InterfaceC83974a<InterfaceC5605i0<TcfEvent>> interfaceC83974a2, InterfaceC83974a<InterfaceC72640c0> interfaceC83974a3) {
        return new TcfViewModelImpl_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3);
    }

    public static TcfViewModelImpl newInstance(GdprConsentManager gdprConsentManager, InterfaceC5605i0<TcfEvent> interfaceC5605i0, InterfaceC72640c0 interfaceC72640c0) {
        return new TcfViewModelImpl(gdprConsentManager, interfaceC5605i0, interfaceC72640c0);
    }

    @Override // xt3.InterfaceC83974a
    public TcfViewModelImpl get() {
        return newInstance(this.gdprConsentManagerProvider.get(), this.eventFlowProvider.get(), this.rumTrackerProvider.get());
    }
}
