package com.expedia.communications.fragment;

import com.expedia.bookings.utils.navigation.DeepLinkActionHandler;
import com.expedia.bookings.utils.navigation.INavUtilsWrapper;
import com.expedia.communications.p109vm.CommunicationCenterViewModel;
import com.expedia.communications.p109vm.DeeplinkConversationDetailViewModelImpl;
import com.expedia.communications.p109vm.NormalConversationDetailViewModelImpl;
import com.expedia.communications.tracking.CommunicationCenterTracking;
import mr3.InterfaceC53110b;
import xt3.InterfaceC83974a;

/* loaded from: classes5.dex */
public final class CommunicationCenterFragment_MembersInjector implements InterfaceC53110b<CommunicationCenterFragment> {
    private final InterfaceC83974a<INavUtilsWrapper> navUtilsProvider;
    private final InterfaceC83974a<CommunicationCenterViewModel> p0Provider;
    private final InterfaceC83974a<DeepLinkActionHandler> p0Provider2;
    private final InterfaceC83974a<CommunicationCenterTracking> p0Provider3;
    private final InterfaceC83974a<NormalConversationDetailViewModelImpl.Companion.Factory> p0Provider4;
    private final InterfaceC83974a<DeeplinkConversationDetailViewModelImpl.Companion.Factory> p0Provider5;

    public CommunicationCenterFragment_MembersInjector(InterfaceC83974a<INavUtilsWrapper> interfaceC83974a, InterfaceC83974a<CommunicationCenterViewModel> interfaceC83974a2, InterfaceC83974a<DeepLinkActionHandler> interfaceC83974a3, InterfaceC83974a<CommunicationCenterTracking> interfaceC83974a4, InterfaceC83974a<NormalConversationDetailViewModelImpl.Companion.Factory> interfaceC83974a5, InterfaceC83974a<DeeplinkConversationDetailViewModelImpl.Companion.Factory> interfaceC83974a6) {
        this.navUtilsProvider = interfaceC83974a;
        this.p0Provider = interfaceC83974a2;
        this.p0Provider2 = interfaceC83974a3;
        this.p0Provider3 = interfaceC83974a4;
        this.p0Provider4 = interfaceC83974a5;
        this.p0Provider5 = interfaceC83974a6;
    }

    public static InterfaceC53110b<CommunicationCenterFragment> create(InterfaceC83974a<INavUtilsWrapper> interfaceC83974a, InterfaceC83974a<CommunicationCenterViewModel> interfaceC83974a2, InterfaceC83974a<DeepLinkActionHandler> interfaceC83974a3, InterfaceC83974a<CommunicationCenterTracking> interfaceC83974a4, InterfaceC83974a<NormalConversationDetailViewModelImpl.Companion.Factory> interfaceC83974a5, InterfaceC83974a<DeeplinkConversationDetailViewModelImpl.Companion.Factory> interfaceC83974a6) {
        return new CommunicationCenterFragment_MembersInjector(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4, interfaceC83974a5, interfaceC83974a6);
    }

    public static void injectNavUtils(CommunicationCenterFragment communicationCenterFragment, INavUtilsWrapper iNavUtilsWrapper) {
        communicationCenterFragment.navUtils = iNavUtilsWrapper;
    }

    public static void injectSetDeepLinkActionHandler(CommunicationCenterFragment communicationCenterFragment, DeepLinkActionHandler deepLinkActionHandler) {
        communicationCenterFragment.setDeepLinkActionHandler(deepLinkActionHandler);
    }

    public static void injectSetDeeplinkConversationFactory(CommunicationCenterFragment communicationCenterFragment, DeeplinkConversationDetailViewModelImpl.Companion.Factory factory) {
        communicationCenterFragment.setDeeplinkConversationFactory(factory);
    }

    public static void injectSetMainViewModel(CommunicationCenterFragment communicationCenterFragment, CommunicationCenterViewModel communicationCenterViewModel) {
        communicationCenterFragment.setMainViewModel(communicationCenterViewModel);
    }

    public static void injectSetNormalConversationFactory(CommunicationCenterFragment communicationCenterFragment, NormalConversationDetailViewModelImpl.Companion.Factory factory) {
        communicationCenterFragment.setNormalConversationFactory(factory);
    }

    public static void injectSetTracking(CommunicationCenterFragment communicationCenterFragment, CommunicationCenterTracking communicationCenterTracking) {
        communicationCenterFragment.setTracking(communicationCenterTracking);
    }

    public void injectMembers(CommunicationCenterFragment communicationCenterFragment) {
        injectNavUtils(communicationCenterFragment, this.navUtilsProvider.get());
        injectSetMainViewModel(communicationCenterFragment, this.p0Provider.get());
        injectSetDeepLinkActionHandler(communicationCenterFragment, this.p0Provider2.get());
        injectSetTracking(communicationCenterFragment, this.p0Provider3.get());
        injectSetNormalConversationFactory(communicationCenterFragment, this.p0Provider4.get());
        injectSetDeeplinkConversationFactory(communicationCenterFragment, this.p0Provider5.get());
    }
}
