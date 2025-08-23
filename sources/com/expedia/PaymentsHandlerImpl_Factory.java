package com.expedia;

import com.expedia.bookings.deeplink.VrboTripsDeepLinkParserHelperImpl;
import wt2.C80866a;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes3.dex */
public final class PaymentsHandlerImpl_Factory implements InterfaceC86007c<PaymentsHandlerImpl> {
    private final InterfaceC83974a<C80866a> mIntentLauncherProvider;
    private final InterfaceC83974a<VrboTripsDeepLinkParserHelperImpl> vrboDeepLinkParserHelperProvider;

    public PaymentsHandlerImpl_Factory(InterfaceC83974a<VrboTripsDeepLinkParserHelperImpl> interfaceC83974a, InterfaceC83974a<C80866a> interfaceC83974a2) {
        this.vrboDeepLinkParserHelperProvider = interfaceC83974a;
        this.mIntentLauncherProvider = interfaceC83974a2;
    }

    public static PaymentsHandlerImpl_Factory create(InterfaceC83974a<VrboTripsDeepLinkParserHelperImpl> interfaceC83974a, InterfaceC83974a<C80866a> interfaceC83974a2) {
        return new PaymentsHandlerImpl_Factory(interfaceC83974a, interfaceC83974a2);
    }

    public static PaymentsHandlerImpl newInstance(VrboTripsDeepLinkParserHelperImpl vrboTripsDeepLinkParserHelperImpl, C80866a c80866a) {
        return new PaymentsHandlerImpl(vrboTripsDeepLinkParserHelperImpl, c80866a);
    }

    @Override // xt3.InterfaceC83974a
    public PaymentsHandlerImpl get() {
        return newInstance(this.vrboDeepLinkParserHelperProvider.get(), this.mIntentLauncherProvider.get());
    }
}
