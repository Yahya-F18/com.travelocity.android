package com.expedia.profile.action.handlers;

import com.expedia.profile.personalinfo.PageLoader;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class ReloadActionHandler_Factory implements InterfaceC86007c<ReloadActionHandler> {
    private final InterfaceC83974a<PageLoader> pageLoaderProvider;

    public ReloadActionHandler_Factory(InterfaceC83974a<PageLoader> interfaceC83974a) {
        this.pageLoaderProvider = interfaceC83974a;
    }

    public static ReloadActionHandler_Factory create(InterfaceC83974a<PageLoader> interfaceC83974a) {
        return new ReloadActionHandler_Factory(interfaceC83974a);
    }

    public static ReloadActionHandler newInstance(PageLoader pageLoader) {
        return new ReloadActionHandler(pageLoader);
    }

    @Override // xt3.InterfaceC83974a
    public ReloadActionHandler get() {
        return newInstance(this.pageLoaderProvider.get());
    }
}
