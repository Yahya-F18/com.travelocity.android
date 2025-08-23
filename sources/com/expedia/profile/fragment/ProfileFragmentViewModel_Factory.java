package com.expedia.profile.fragment;

import com.expedia.bookings.androidcommon.snackbar.SnackbarSubject;
import com.expedia.bookings.data.sdui.transformer.SDUIElementConsumer;
import com.expedia.profile.personalinfo.EGCItemsFlowProvider;
import com.expedia.profile.personalinfo.EventSubscriber;
import com.expedia.profile.personalinfo.GQLFragmentCollector;
import com.expedia.profile.utils.ActivityFlowProvider;
import com.expedia.profile.utils.AnchoredViewsFlowProvider;
import com.expedia.profile.utils.NetworkDialogFlowProvider;
import com.expedia.profile.utils.SDUIComposableCreator;
import com.expedia.profile.utils.SDUiDialogFlowProvider;
import com.expedia.profile.utils.ScreenLoaderFlowProvider;
import com.expedia.profile.utils.ToolbarOptions;
import j23.C36070l;
import xt3.InterfaceC83974a;
import xv3.AbstractC84087k0;
import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class ProfileFragmentViewModel_Factory implements InterfaceC86007c<ProfileFragmentViewModel> {
    private final InterfaceC83974a<ActivityFlowProvider> activityFlowProvider;
    private final InterfaceC83974a<AnchoredViewsFlowProvider> anchoredViewsFlowProvider;
    private final InterfaceC83974a<GQLFragmentCollector> collectorProvider;
    private final InterfaceC83974a<SDUIElementConsumer> contentConsumerProvider;
    private final InterfaceC83974a<C36070l> egcAdapterProvider;
    private final InterfaceC83974a<EventSubscriber> eventSubscriberProvider;
    private final InterfaceC83974a<EGCItemsFlowProvider> flowProvider;
    private final InterfaceC83974a<AbstractC84087k0> mainCoroutineDispatcherProvider;
    private final InterfaceC83974a<NavigationFlowProvider> navigationProvider;
    private final InterfaceC83974a<NetworkDialogFlowProvider> networkDialogFlowProvider;
    private final InterfaceC83974a<Integer> recyclerViewSpacingProvider;
    private final InterfaceC83974a<ScreenLoaderFlowProvider> screenLoadFlowProvider;
    private final InterfaceC83974a<SDUiDialogFlowProvider> sdUiDialogFlowProvider;
    private final InterfaceC83974a<SDUIComposableCreator> sduiCreatorProvider;
    private final InterfaceC83974a<SnackbarSubject> snackbarSubjectProvider;
    private final InterfaceC83974a<ToolbarOptions> toolbarOptionsProvider;
    private final InterfaceC83974a<String> toolbarTitleProvider;

    public ProfileFragmentViewModel_Factory(InterfaceC83974a<C36070l> interfaceC83974a, InterfaceC83974a<Integer> interfaceC83974a2, InterfaceC83974a<EGCItemsFlowProvider> interfaceC83974a3, InterfaceC83974a<EventSubscriber> interfaceC83974a4, InterfaceC83974a<ScreenLoaderFlowProvider> interfaceC83974a5, InterfaceC83974a<SnackbarSubject> interfaceC83974a6, InterfaceC83974a<SDUIElementConsumer> interfaceC83974a7, InterfaceC83974a<AbstractC84087k0> interfaceC83974a8, InterfaceC83974a<String> interfaceC83974a9, InterfaceC83974a<NavigationFlowProvider> interfaceC83974a10, InterfaceC83974a<ToolbarOptions> interfaceC83974a11, InterfaceC83974a<SDUIComposableCreator> interfaceC83974a12, InterfaceC83974a<AnchoredViewsFlowProvider> interfaceC83974a13, InterfaceC83974a<NetworkDialogFlowProvider> interfaceC83974a14, InterfaceC83974a<SDUiDialogFlowProvider> interfaceC83974a15, InterfaceC83974a<GQLFragmentCollector> interfaceC83974a16, InterfaceC83974a<ActivityFlowProvider> interfaceC83974a17) {
        this.egcAdapterProvider = interfaceC83974a;
        this.recyclerViewSpacingProvider = interfaceC83974a2;
        this.flowProvider = interfaceC83974a3;
        this.eventSubscriberProvider = interfaceC83974a4;
        this.screenLoadFlowProvider = interfaceC83974a5;
        this.snackbarSubjectProvider = interfaceC83974a6;
        this.contentConsumerProvider = interfaceC83974a7;
        this.mainCoroutineDispatcherProvider = interfaceC83974a8;
        this.toolbarTitleProvider = interfaceC83974a9;
        this.navigationProvider = interfaceC83974a10;
        this.toolbarOptionsProvider = interfaceC83974a11;
        this.sduiCreatorProvider = interfaceC83974a12;
        this.anchoredViewsFlowProvider = interfaceC83974a13;
        this.networkDialogFlowProvider = interfaceC83974a14;
        this.sdUiDialogFlowProvider = interfaceC83974a15;
        this.collectorProvider = interfaceC83974a16;
        this.activityFlowProvider = interfaceC83974a17;
    }

    public static ProfileFragmentViewModel_Factory create(InterfaceC83974a<C36070l> interfaceC83974a, InterfaceC83974a<Integer> interfaceC83974a2, InterfaceC83974a<EGCItemsFlowProvider> interfaceC83974a3, InterfaceC83974a<EventSubscriber> interfaceC83974a4, InterfaceC83974a<ScreenLoaderFlowProvider> interfaceC83974a5, InterfaceC83974a<SnackbarSubject> interfaceC83974a6, InterfaceC83974a<SDUIElementConsumer> interfaceC83974a7, InterfaceC83974a<AbstractC84087k0> interfaceC83974a8, InterfaceC83974a<String> interfaceC83974a9, InterfaceC83974a<NavigationFlowProvider> interfaceC83974a10, InterfaceC83974a<ToolbarOptions> interfaceC83974a11, InterfaceC83974a<SDUIComposableCreator> interfaceC83974a12, InterfaceC83974a<AnchoredViewsFlowProvider> interfaceC83974a13, InterfaceC83974a<NetworkDialogFlowProvider> interfaceC83974a14, InterfaceC83974a<SDUiDialogFlowProvider> interfaceC83974a15, InterfaceC83974a<GQLFragmentCollector> interfaceC83974a16, InterfaceC83974a<ActivityFlowProvider> interfaceC83974a17) {
        return new ProfileFragmentViewModel_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4, interfaceC83974a5, interfaceC83974a6, interfaceC83974a7, interfaceC83974a8, interfaceC83974a9, interfaceC83974a10, interfaceC83974a11, interfaceC83974a12, interfaceC83974a13, interfaceC83974a14, interfaceC83974a15, interfaceC83974a16, interfaceC83974a17);
    }

    public static ProfileFragmentViewModel newInstance(C36070l c36070l, int i14, EGCItemsFlowProvider eGCItemsFlowProvider, EventSubscriber eventSubscriber, ScreenLoaderFlowProvider screenLoaderFlowProvider, SnackbarSubject snackbarSubject, SDUIElementConsumer sDUIElementConsumer, AbstractC84087k0 abstractC84087k0, String str, NavigationFlowProvider navigationFlowProvider, ToolbarOptions toolbarOptions, SDUIComposableCreator sDUIComposableCreator, AnchoredViewsFlowProvider anchoredViewsFlowProvider, NetworkDialogFlowProvider networkDialogFlowProvider, SDUiDialogFlowProvider sDUiDialogFlowProvider, GQLFragmentCollector gQLFragmentCollector, ActivityFlowProvider activityFlowProvider) {
        return new ProfileFragmentViewModel(c36070l, i14, eGCItemsFlowProvider, eventSubscriber, screenLoaderFlowProvider, snackbarSubject, sDUIElementConsumer, abstractC84087k0, str, navigationFlowProvider, toolbarOptions, sDUIComposableCreator, anchoredViewsFlowProvider, networkDialogFlowProvider, sDUiDialogFlowProvider, gQLFragmentCollector, activityFlowProvider);
    }

    @Override // xt3.InterfaceC83974a
    public ProfileFragmentViewModel get() {
        return newInstance(this.egcAdapterProvider.get(), this.recyclerViewSpacingProvider.get().intValue(), this.flowProvider.get(), this.eventSubscriberProvider.get(), this.screenLoadFlowProvider.get(), this.snackbarSubjectProvider.get(), this.contentConsumerProvider.get(), this.mainCoroutineDispatcherProvider.get(), this.toolbarTitleProvider.get(), this.navigationProvider.get(), this.toolbarOptionsProvider.get(), this.sduiCreatorProvider.get(), this.anchoredViewsFlowProvider.get(), this.networkDialogFlowProvider.get(), this.sdUiDialogFlowProvider.get(), this.collectorProvider.get(), this.activityFlowProvider.get());
    }
}
