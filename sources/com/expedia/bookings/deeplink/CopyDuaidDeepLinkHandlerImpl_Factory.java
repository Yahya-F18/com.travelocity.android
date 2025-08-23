package com.expedia.bookings.deeplink;

import com.expedia.bookings.androidcommon.utils.ClipboardManager;
import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import com.expedia.bookings.platformfeatures.duaid.DeviceUserAgentIdProvider;
import com.expedia.bookings.utils.IToaster;
import com.expedia.bookings.utils.navigation.NavUtilsWrapper;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class CopyDuaidDeepLinkHandlerImpl_Factory implements InterfaceC86007c<CopyDuaidDeepLinkHandlerImpl> {
    private final InterfaceC83974a<ClipboardManager> clipboardManagerProvider;
    private final InterfaceC83974a<DeviceUserAgentIdProvider> deviceUserAgentIdProvider;
    private final InterfaceC83974a<NavUtilsWrapper> navUtilsWrapperProvider;
    private final InterfaceC83974a<StringSource> stringSourceProvider;
    private final InterfaceC83974a<IToaster> toasterProvider;

    public CopyDuaidDeepLinkHandlerImpl_Factory(InterfaceC83974a<ClipboardManager> interfaceC83974a, InterfaceC83974a<DeviceUserAgentIdProvider> interfaceC83974a2, InterfaceC83974a<StringSource> interfaceC83974a3, InterfaceC83974a<IToaster> interfaceC83974a4, InterfaceC83974a<NavUtilsWrapper> interfaceC83974a5) {
        this.clipboardManagerProvider = interfaceC83974a;
        this.deviceUserAgentIdProvider = interfaceC83974a2;
        this.stringSourceProvider = interfaceC83974a3;
        this.toasterProvider = interfaceC83974a4;
        this.navUtilsWrapperProvider = interfaceC83974a5;
    }

    public static CopyDuaidDeepLinkHandlerImpl_Factory create(InterfaceC83974a<ClipboardManager> interfaceC83974a, InterfaceC83974a<DeviceUserAgentIdProvider> interfaceC83974a2, InterfaceC83974a<StringSource> interfaceC83974a3, InterfaceC83974a<IToaster> interfaceC83974a4, InterfaceC83974a<NavUtilsWrapper> interfaceC83974a5) {
        return new CopyDuaidDeepLinkHandlerImpl_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4, interfaceC83974a5);
    }

    public static CopyDuaidDeepLinkHandlerImpl newInstance(ClipboardManager clipboardManager, DeviceUserAgentIdProvider deviceUserAgentIdProvider, StringSource stringSource, IToaster iToaster, NavUtilsWrapper navUtilsWrapper) {
        return new CopyDuaidDeepLinkHandlerImpl(clipboardManager, deviceUserAgentIdProvider, stringSource, iToaster, navUtilsWrapper);
    }

    @Override // xt3.InterfaceC83974a
    public CopyDuaidDeepLinkHandlerImpl get() {
        return newInstance(this.clipboardManagerProvider.get(), this.deviceUserAgentIdProvider.get(), this.stringSourceProvider.get(), this.toasterProvider.get(), this.navUtilsWrapperProvider.get());
    }
}
