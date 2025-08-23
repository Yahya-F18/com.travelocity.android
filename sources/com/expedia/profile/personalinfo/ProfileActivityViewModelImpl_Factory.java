package com.expedia.profile.personalinfo;

import com.expedia.bookings.androidcommon.snackbar.SnackbarSubject;
import com.expedia.profile.utils.PositionObserver;
import com.expedia.profile.utils.PositionProvider;
import com.expedia.profile.utils.ScreenLoaderFlowProvider;
import j23.C36070l;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class ProfileActivityViewModelImpl_Factory implements InterfaceC86007c<ProfileActivityViewModelImpl> {
    private final InterfaceC83974a<C36070l> egcAdapterProvider;
    private final InterfaceC83974a<EventHandler> eventHandlerProvider;
    private final InterfaceC83974a<EventSubscriber> eventSubscriberProvider;
    private final InterfaceC83974a<EGCItemsFlowProvider> flowProvider;
    private final InterfaceC83974a<PositionObserver> positionObserverProvider;
    private final InterfaceC83974a<PositionProvider> positionProvider;
    private final InterfaceC83974a<Integer> recyclerViewSpacingProvider;
    private final InterfaceC83974a<ScreenLoaderFlowProvider> screenLoadFlowProvider;
    private final InterfaceC83974a<SnackbarSubject> snackbarSubjectProvider;
    private final InterfaceC83974a<String> toolbarTitleProvider;

    public ProfileActivityViewModelImpl_Factory(InterfaceC83974a<C36070l> interfaceC83974a, InterfaceC83974a<String> interfaceC83974a2, InterfaceC83974a<Integer> interfaceC83974a3, InterfaceC83974a<EGCItemsFlowProvider> interfaceC83974a4, InterfaceC83974a<EventSubscriber> interfaceC83974a5, InterfaceC83974a<ScreenLoaderFlowProvider> interfaceC83974a6, InterfaceC83974a<EventHandler> interfaceC83974a7, InterfaceC83974a<SnackbarSubject> interfaceC83974a8, InterfaceC83974a<PositionObserver> interfaceC83974a9, InterfaceC83974a<PositionProvider> interfaceC83974a10) {
        this.egcAdapterProvider = interfaceC83974a;
        this.toolbarTitleProvider = interfaceC83974a2;
        this.recyclerViewSpacingProvider = interfaceC83974a3;
        this.flowProvider = interfaceC83974a4;
        this.eventSubscriberProvider = interfaceC83974a5;
        this.screenLoadFlowProvider = interfaceC83974a6;
        this.eventHandlerProvider = interfaceC83974a7;
        this.snackbarSubjectProvider = interfaceC83974a8;
        this.positionObserverProvider = interfaceC83974a9;
        this.positionProvider = interfaceC83974a10;
    }

    public static ProfileActivityViewModelImpl_Factory create(InterfaceC83974a<C36070l> interfaceC83974a, InterfaceC83974a<String> interfaceC83974a2, InterfaceC83974a<Integer> interfaceC83974a3, InterfaceC83974a<EGCItemsFlowProvider> interfaceC83974a4, InterfaceC83974a<EventSubscriber> interfaceC83974a5, InterfaceC83974a<ScreenLoaderFlowProvider> interfaceC83974a6, InterfaceC83974a<EventHandler> interfaceC83974a7, InterfaceC83974a<SnackbarSubject> interfaceC83974a8, InterfaceC83974a<PositionObserver> interfaceC83974a9, InterfaceC83974a<PositionProvider> interfaceC83974a10) {
        return new ProfileActivityViewModelImpl_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4, interfaceC83974a5, interfaceC83974a6, interfaceC83974a7, interfaceC83974a8, interfaceC83974a9, interfaceC83974a10);
    }

    public static ProfileActivityViewModelImpl newInstance(C36070l c36070l, String str, int i14, EGCItemsFlowProvider eGCItemsFlowProvider, EventSubscriber eventSubscriber, ScreenLoaderFlowProvider screenLoaderFlowProvider, EventHandler eventHandler, SnackbarSubject snackbarSubject, PositionObserver positionObserver, PositionProvider positionProvider) {
        return new ProfileActivityViewModelImpl(c36070l, str, i14, eGCItemsFlowProvider, eventSubscriber, screenLoaderFlowProvider, eventHandler, snackbarSubject, positionObserver, positionProvider);
    }

    @Override // xt3.InterfaceC83974a
    public ProfileActivityViewModelImpl get() {
        return newInstance(this.egcAdapterProvider.get(), this.toolbarTitleProvider.get(), this.recyclerViewSpacingProvider.get().intValue(), this.flowProvider.get(), this.eventSubscriberProvider.get(), this.screenLoadFlowProvider.get(), this.eventHandlerProvider.get(), this.snackbarSubjectProvider.get(), this.positionObserverProvider.get(), this.positionProvider.get());
    }
}
