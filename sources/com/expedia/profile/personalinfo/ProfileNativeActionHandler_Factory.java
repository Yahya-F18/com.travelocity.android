package com.expedia.profile.personalinfo;

import com.expedia.bookings.androidcommon.snackbar.SnackbarObserver;
import com.expedia.profile.utils.AnchoredViewsFlowProvider;
import com.expedia.profile.utils.PositionObserver;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class ProfileNativeActionHandler_Factory implements InterfaceC86007c<ProfileNativeActionHandler> {
    private final InterfaceC83974a<AnchoredViewsFlowProvider> anchoredViewsFlowProvider;
    private final InterfaceC83974a<PageLoader> pageLoaderProvider;
    private final InterfaceC83974a<PositionObserver> positionObserverProvider;
    private final InterfaceC83974a<SnackbarObserver> snackbarObserverProvider;

    public ProfileNativeActionHandler_Factory(InterfaceC83974a<PageLoader> interfaceC83974a, InterfaceC83974a<SnackbarObserver> interfaceC83974a2, InterfaceC83974a<PositionObserver> interfaceC83974a3, InterfaceC83974a<AnchoredViewsFlowProvider> interfaceC83974a4) {
        this.pageLoaderProvider = interfaceC83974a;
        this.snackbarObserverProvider = interfaceC83974a2;
        this.positionObserverProvider = interfaceC83974a3;
        this.anchoredViewsFlowProvider = interfaceC83974a4;
    }

    public static ProfileNativeActionHandler_Factory create(InterfaceC83974a<PageLoader> interfaceC83974a, InterfaceC83974a<SnackbarObserver> interfaceC83974a2, InterfaceC83974a<PositionObserver> interfaceC83974a3, InterfaceC83974a<AnchoredViewsFlowProvider> interfaceC83974a4) {
        return new ProfileNativeActionHandler_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4);
    }

    public static ProfileNativeActionHandler newInstance(PageLoader pageLoader, SnackbarObserver snackbarObserver, PositionObserver positionObserver, AnchoredViewsFlowProvider anchoredViewsFlowProvider) {
        return new ProfileNativeActionHandler(pageLoader, snackbarObserver, positionObserver, anchoredViewsFlowProvider);
    }

    @Override // xt3.InterfaceC83974a
    public ProfileNativeActionHandler get() {
        return newInstance(this.pageLoaderProvider.get(), this.snackbarObserverProvider.get(), this.positionObserverProvider.get(), this.anchoredViewsFlowProvider.get());
    }
}
