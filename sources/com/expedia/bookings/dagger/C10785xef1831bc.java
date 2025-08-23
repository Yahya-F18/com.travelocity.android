package com.expedia.bookings.dagger;

import com.expedia.bookings.androidcommon.checkout.WebCheckoutViewViewModel;
import xk0.C83133g;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.bookings.dagger.CheckoutWebViewModule_ProvidesCheckoutWebViewViewModel$project_travelocityReleaseFactory */
/* loaded from: classes4.dex */
public final class C10785xef1831bc implements InterfaceC86007c<WebCheckoutViewViewModel> {
    private final InterfaceC83974a<C83133g> implProvider;
    private final CheckoutWebViewModule module;

    public C10785xef1831bc(CheckoutWebViewModule checkoutWebViewModule, InterfaceC83974a<C83133g> interfaceC83974a) {
        this.module = checkoutWebViewModule;
        this.implProvider = interfaceC83974a;
    }

    public static C10785xef1831bc create(CheckoutWebViewModule checkoutWebViewModule, InterfaceC83974a<C83133g> interfaceC83974a) {
        return new C10785xef1831bc(checkoutWebViewModule, interfaceC83974a);
    }

    public static WebCheckoutViewViewModel providesCheckoutWebViewViewModel$project_travelocityRelease(CheckoutWebViewModule checkoutWebViewModule, C83133g c83133g) {
        return (WebCheckoutViewViewModel) C86010f.m270122e(checkoutWebViewModule.providesCheckoutWebViewViewModel$project_travelocityRelease(c83133g));
    }

    @Override // xt3.InterfaceC83974a
    public WebCheckoutViewViewModel get() {
        return providesCheckoutWebViewViewModel$project_travelocityRelease(this.module, this.implProvider.get());
    }
}
