package com.expedia.account.util;

import com.expedia.bookings.androidcommon.utils.EGWebViewLauncher;
import com.expedia.bookings.androidcommon.utils.fetchresource.IFetchResources;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes3.dex */
public final class ClickableSpanUtil_Factory implements InterfaceC86007c<ClickableSpanUtil> {
    private final InterfaceC83974a<EGWebViewLauncher> egWebViewLauncherProvider;
    private final InterfaceC83974a<IFetchResources> fetchResourcesProvider;
    private final InterfaceC83974a<com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource> stringSourceProvider;

    public ClickableSpanUtil_Factory(InterfaceC83974a<com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource> interfaceC83974a, InterfaceC83974a<IFetchResources> interfaceC83974a2, InterfaceC83974a<EGWebViewLauncher> interfaceC83974a3) {
        this.stringSourceProvider = interfaceC83974a;
        this.fetchResourcesProvider = interfaceC83974a2;
        this.egWebViewLauncherProvider = interfaceC83974a3;
    }

    public static ClickableSpanUtil_Factory create(InterfaceC83974a<com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource> interfaceC83974a, InterfaceC83974a<IFetchResources> interfaceC83974a2, InterfaceC83974a<EGWebViewLauncher> interfaceC83974a3) {
        return new ClickableSpanUtil_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3);
    }

    public static ClickableSpanUtil newInstance(com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource stringSource, IFetchResources iFetchResources, EGWebViewLauncher eGWebViewLauncher) {
        return new ClickableSpanUtil(stringSource, iFetchResources, eGWebViewLauncher);
    }

    @Override // xt3.InterfaceC83974a
    public ClickableSpanUtil get() {
        return newInstance(this.stringSourceProvider.get(), this.fetchResourcesProvider.get(), this.egWebViewLauncherProvider.get());
    }
}
