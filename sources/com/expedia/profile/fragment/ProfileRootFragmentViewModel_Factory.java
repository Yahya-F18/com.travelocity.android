package com.expedia.profile.fragment;

import com.expedia.bookings.androidcommon.snackbar.SnackbarSubject;
import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import com.expedia.bookings.data.sdui.transformer.SDUIElementConsumer;
import com.expedia.profile.personalinfo.EGCItemsFlowProvider;
import com.expedia.profile.personalinfo.EventHandler;
import com.expedia.profile.personalinfo.EventSubscriber;
import com.expedia.profile.personalinfo.GQLFragmentCollector;
import com.expedia.profile.utils.ActivityFlowProvider;
import com.expedia.profile.utils.AnchoredViewsFlowProvider;
import com.expedia.profile.utils.NetworkDialogFlowProvider;
import com.expedia.profile.utils.PositionObserver;
import com.expedia.profile.utils.PositionProvider;
import com.expedia.profile.utils.SDUIComposableCreator;
import com.expedia.profile.utils.ScreenLoaderFlowProvider;
import j23.C36070l;
import xt3.InterfaceC83974a;
import xv3.AbstractC84087k0;
import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class ProfileRootFragmentViewModel_Factory implements InterfaceC86007c<ProfileRootFragmentViewModel> {
    private final InterfaceC83974a<ActivityFlowProvider> activityFlowProvider;
    private final InterfaceC83974a<AnchoredViewsFlowProvider> anchoredViewsFlowProvider;
    private final InterfaceC83974a<GQLFragmentCollector> collectorProvider;
    private final InterfaceC83974a<C36070l> egcAdapterProvider;
    private final InterfaceC83974a<SDUIElementConsumer> elementConsumerProvider;
    private final InterfaceC83974a<EventHandler> eventHandlerProvider;
    private final InterfaceC83974a<EventSubscriber> eventSubscriberProvider;
    private final InterfaceC83974a<EGCItemsFlowProvider> flowProvider;
    private final InterfaceC83974a<AbstractC84087k0> mainCoroutineDispatcherProvider;
    private final InterfaceC83974a<NavigationFlowProvider> navigationProvider;
    private final InterfaceC83974a<NetworkDialogFlowProvider> networkDialogFlowProvider;
    private final InterfaceC83974a<PositionObserver> positionObserverProvider;
    private final InterfaceC83974a<PositionProvider> positionProvider;
    private final InterfaceC83974a<Integer> recyclerViewSpacingProvider;
    private final InterfaceC83974a<ScreenLoaderFlowProvider> screenLoadFlowProvider;
    private final InterfaceC83974a<SDUIComposableCreator> sduiCreatorProvider;
    private final InterfaceC83974a<SnackbarSubject> snackbarSubjectProvider;
    private final InterfaceC83974a<StringSource> stringSourceProvider;
    private final InterfaceC83974a<String> toolbarTitleProvider;

    public ProfileRootFragmentViewModel_Factory(InterfaceC83974a<C36070l> interfaceC83974a, InterfaceC83974a<String> interfaceC83974a2, InterfaceC83974a<Integer> interfaceC83974a3, InterfaceC83974a<EGCItemsFlowProvider> interfaceC83974a4, InterfaceC83974a<EventSubscriber> interfaceC83974a5, InterfaceC83974a<SDUIElementConsumer> interfaceC83974a6, InterfaceC83974a<ScreenLoaderFlowProvider> interfaceC83974a7, InterfaceC83974a<EventHandler> interfaceC83974a8, InterfaceC83974a<SnackbarSubject> interfaceC83974a9, InterfaceC83974a<PositionObserver> interfaceC83974a10, InterfaceC83974a<PositionProvider> interfaceC83974a11, InterfaceC83974a<StringSource> interfaceC83974a12, InterfaceC83974a<NavigationFlowProvider> interfaceC83974a13, InterfaceC83974a<AbstractC84087k0> interfaceC83974a14, InterfaceC83974a<SDUIComposableCreator> interfaceC83974a15, InterfaceC83974a<AnchoredViewsFlowProvider> interfaceC83974a16, InterfaceC83974a<ActivityFlowProvider> interfaceC83974a17, InterfaceC83974a<NetworkDialogFlowProvider> interfaceC83974a18, InterfaceC83974a<GQLFragmentCollector> interfaceC83974a19) {
        this.egcAdapterProvider = interfaceC83974a;
        this.toolbarTitleProvider = interfaceC83974a2;
        this.recyclerViewSpacingProvider = interfaceC83974a3;
        this.flowProvider = interfaceC83974a4;
        this.eventSubscriberProvider = interfaceC83974a5;
        this.elementConsumerProvider = interfaceC83974a6;
        this.screenLoadFlowProvider = interfaceC83974a7;
        this.eventHandlerProvider = interfaceC83974a8;
        this.snackbarSubjectProvider = interfaceC83974a9;
        this.positionObserverProvider = interfaceC83974a10;
        this.positionProvider = interfaceC83974a11;
        this.stringSourceProvider = interfaceC83974a12;
        this.navigationProvider = interfaceC83974a13;
        this.mainCoroutineDispatcherProvider = interfaceC83974a14;
        this.sduiCreatorProvider = interfaceC83974a15;
        this.anchoredViewsFlowProvider = interfaceC83974a16;
        this.activityFlowProvider = interfaceC83974a17;
        this.networkDialogFlowProvider = interfaceC83974a18;
        this.collectorProvider = interfaceC83974a19;
    }

    public static ProfileRootFragmentViewModel_Factory create(InterfaceC83974a<C36070l> interfaceC83974a, InterfaceC83974a<String> interfaceC83974a2, InterfaceC83974a<Integer> interfaceC83974a3, InterfaceC83974a<EGCItemsFlowProvider> interfaceC83974a4, InterfaceC83974a<EventSubscriber> interfaceC83974a5, InterfaceC83974a<SDUIElementConsumer> interfaceC83974a6, InterfaceC83974a<ScreenLoaderFlowProvider> interfaceC83974a7, InterfaceC83974a<EventHandler> interfaceC83974a8, InterfaceC83974a<SnackbarSubject> interfaceC83974a9, InterfaceC83974a<PositionObserver> interfaceC83974a10, InterfaceC83974a<PositionProvider> interfaceC83974a11, InterfaceC83974a<StringSource> interfaceC83974a12, InterfaceC83974a<NavigationFlowProvider> interfaceC83974a13, InterfaceC83974a<AbstractC84087k0> interfaceC83974a14, InterfaceC83974a<SDUIComposableCreator> interfaceC83974a15, InterfaceC83974a<AnchoredViewsFlowProvider> interfaceC83974a16, InterfaceC83974a<ActivityFlowProvider> interfaceC83974a17, InterfaceC83974a<NetworkDialogFlowProvider> interfaceC83974a18, InterfaceC83974a<GQLFragmentCollector> interfaceC83974a19) {
        return new ProfileRootFragmentViewModel_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4, interfaceC83974a5, interfaceC83974a6, interfaceC83974a7, interfaceC83974a8, interfaceC83974a9, interfaceC83974a10, interfaceC83974a11, interfaceC83974a12, interfaceC83974a13, interfaceC83974a14, interfaceC83974a15, interfaceC83974a16, interfaceC83974a17, interfaceC83974a18, interfaceC83974a19);
    }

    public static ProfileRootFragmentViewModel newInstance(C36070l c36070l, String str, int i14, EGCItemsFlowProvider eGCItemsFlowProvider, EventSubscriber eventSubscriber, SDUIElementConsumer sDUIElementConsumer, ScreenLoaderFlowProvider screenLoaderFlowProvider, EventHandler eventHandler, SnackbarSubject snackbarSubject, PositionObserver positionObserver, PositionProvider positionProvider, StringSource stringSource, NavigationFlowProvider navigationFlowProvider, AbstractC84087k0 abstractC84087k0, SDUIComposableCreator sDUIComposableCreator, AnchoredViewsFlowProvider anchoredViewsFlowProvider, ActivityFlowProvider activityFlowProvider, NetworkDialogFlowProvider networkDialogFlowProvider, GQLFragmentCollector gQLFragmentCollector) {
        return new ProfileRootFragmentViewModel(c36070l, str, i14, eGCItemsFlowProvider, eventSubscriber, sDUIElementConsumer, screenLoaderFlowProvider, eventHandler, snackbarSubject, positionObserver, positionProvider, stringSource, navigationFlowProvider, abstractC84087k0, sDUIComposableCreator, anchoredViewsFlowProvider, activityFlowProvider, networkDialogFlowProvider, gQLFragmentCollector);
    }

    @Override // xt3.InterfaceC83974a
    public ProfileRootFragmentViewModel get() {
        return newInstance(this.egcAdapterProvider.get(), this.toolbarTitleProvider.get(), this.recyclerViewSpacingProvider.get().intValue(), this.flowProvider.get(), this.eventSubscriberProvider.get(), this.elementConsumerProvider.get(), this.screenLoadFlowProvider.get(), this.eventHandlerProvider.get(), this.snackbarSubjectProvider.get(), this.positionObserverProvider.get(), this.positionProvider.get(), this.stringSourceProvider.get(), this.navigationProvider.get(), this.mainCoroutineDispatcherProvider.get(), this.sduiCreatorProvider.get(), this.anchoredViewsFlowProvider.get(), this.activityFlowProvider.get(), this.networkDialogFlowProvider.get(), this.collectorProvider.get());
    }
}
