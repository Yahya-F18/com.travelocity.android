package com.expedia.profile.legal;

import com.expedia.bookings.server.EndpointProviderInterface;
import com.expedia.bookings.services.graphql.BexApiContextInputProvider;
import com.expedia.profile.SharedUIWrapper;
import com.expedia.profile.dashboard.UniversalProfileContextProvider;
import com.expedia.profile.fragment.SharedUIFragment_MembersInjector;
import com.expedia.profile.legal.actionhandler.LegalActionHandler;
import com.expedia.profile.utils.UrlUtil;
import com.expedia.profile.webview.WebviewBuilderSource;
import md0.UniversalProfileAdditionalTravelerContextInput;
import mr3.InterfaceC53110b;
import xt3.InterfaceC83974a;

/* loaded from: classes6.dex */
public final class LegalInfoFragment_MembersInjector implements InterfaceC53110b<LegalInfoFragment> {
    private final InterfaceC83974a<LegalActionHandler> actionHandlerProvider;
    private final InterfaceC83974a<BexApiContextInputProvider> contextInputProvider;
    private final InterfaceC83974a<EndpointProviderInterface> endPointProvider;
    private final InterfaceC83974a<SharedUIWrapper> uiWrapperProvider;
    private final InterfaceC83974a<UniversalProfileAdditionalTravelerContextInput> upAdditionalTravelerContextInputProvider;
    private final InterfaceC83974a<UniversalProfileContextProvider> upContextProvider;
    private final InterfaceC83974a<UrlUtil> urlUtilProvider;
    private final InterfaceC83974a<WebviewBuilderSource> webviewBuilderSourceProvider;

    public LegalInfoFragment_MembersInjector(InterfaceC83974a<SharedUIWrapper> interfaceC83974a, InterfaceC83974a<LegalActionHandler> interfaceC83974a2, InterfaceC83974a<BexApiContextInputProvider> interfaceC83974a3, InterfaceC83974a<UniversalProfileContextProvider> interfaceC83974a4, InterfaceC83974a<UniversalProfileAdditionalTravelerContextInput> interfaceC83974a5, InterfaceC83974a<WebviewBuilderSource> interfaceC83974a6, InterfaceC83974a<EndpointProviderInterface> interfaceC83974a7, InterfaceC83974a<UrlUtil> interfaceC83974a8) {
        this.uiWrapperProvider = interfaceC83974a;
        this.actionHandlerProvider = interfaceC83974a2;
        this.contextInputProvider = interfaceC83974a3;
        this.upContextProvider = interfaceC83974a4;
        this.upAdditionalTravelerContextInputProvider = interfaceC83974a5;
        this.webviewBuilderSourceProvider = interfaceC83974a6;
        this.endPointProvider = interfaceC83974a7;
        this.urlUtilProvider = interfaceC83974a8;
    }

    public static InterfaceC53110b<LegalInfoFragment> create(InterfaceC83974a<SharedUIWrapper> interfaceC83974a, InterfaceC83974a<LegalActionHandler> interfaceC83974a2, InterfaceC83974a<BexApiContextInputProvider> interfaceC83974a3, InterfaceC83974a<UniversalProfileContextProvider> interfaceC83974a4, InterfaceC83974a<UniversalProfileAdditionalTravelerContextInput> interfaceC83974a5, InterfaceC83974a<WebviewBuilderSource> interfaceC83974a6, InterfaceC83974a<EndpointProviderInterface> interfaceC83974a7, InterfaceC83974a<UrlUtil> interfaceC83974a8) {
        return new LegalInfoFragment_MembersInjector(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4, interfaceC83974a5, interfaceC83974a6, interfaceC83974a7, interfaceC83974a8);
    }

    public static void injectActionHandler(LegalInfoFragment legalInfoFragment, LegalActionHandler legalActionHandler) {
        legalInfoFragment.actionHandler = legalActionHandler;
    }

    public static void injectContextInputProvider(LegalInfoFragment legalInfoFragment, BexApiContextInputProvider bexApiContextInputProvider) {
        legalInfoFragment.contextInputProvider = bexApiContextInputProvider;
    }

    public static void injectEndPointProvider(LegalInfoFragment legalInfoFragment, EndpointProviderInterface endpointProviderInterface) {
        legalInfoFragment.endPointProvider = endpointProviderInterface;
    }

    public static void injectUpAdditionalTravelerContextInput(LegalInfoFragment legalInfoFragment, UniversalProfileAdditionalTravelerContextInput universalProfileAdditionalTravelerContextInput) {
        legalInfoFragment.upAdditionalTravelerContextInput = universalProfileAdditionalTravelerContextInput;
    }

    public static void injectUpContextProvider(LegalInfoFragment legalInfoFragment, UniversalProfileContextProvider universalProfileContextProvider) {
        legalInfoFragment.upContextProvider = universalProfileContextProvider;
    }

    public static void injectUrlUtil(LegalInfoFragment legalInfoFragment, UrlUtil urlUtil) {
        legalInfoFragment.urlUtil = urlUtil;
    }

    public static void injectWebviewBuilderSource(LegalInfoFragment legalInfoFragment, WebviewBuilderSource webviewBuilderSource) {
        legalInfoFragment.webviewBuilderSource = webviewBuilderSource;
    }

    public void injectMembers(LegalInfoFragment legalInfoFragment) {
        SharedUIFragment_MembersInjector.injectUiWrapper(legalInfoFragment, this.uiWrapperProvider.get());
        injectActionHandler(legalInfoFragment, this.actionHandlerProvider.get());
        injectContextInputProvider(legalInfoFragment, this.contextInputProvider.get());
        injectUpContextProvider(legalInfoFragment, this.upContextProvider.get());
        injectUpAdditionalTravelerContextInput(legalInfoFragment, this.upAdditionalTravelerContextInputProvider.get());
        injectWebviewBuilderSource(legalInfoFragment, this.webviewBuilderSourceProvider.get());
        injectEndPointProvider(legalInfoFragment, this.endPointProvider.get());
        injectUrlUtil(legalInfoFragment, this.urlUtilProvider.get());
    }
}
