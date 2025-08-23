package com.expedia.profile.helpfeedback;

import com.expedia.bookings.server.EndpointProviderInterface;
import com.expedia.bookings.services.graphql.BexApiContextInputProvider;
import com.expedia.profile.SharedUIWrapper;
import com.expedia.profile.dashboard.UniversalProfileContextProvider;
import com.expedia.profile.fragment.SharedUIFragment_MembersInjector;
import com.expedia.profile.helpfeedback.actionhandler.HelpFeedbackActionHandler;
import com.expedia.profile.utils.UrlUtil;
import com.expedia.profile.webview.WebviewBuilderSource;
import md0.UniversalProfileContextInput;
import mr3.InterfaceC53110b;
import xt3.InterfaceC83974a;

/* loaded from: classes6.dex */
public final class HelpCenterFragment_MembersInjector implements InterfaceC53110b<HelpCenterFragment> {
    private final InterfaceC83974a<HelpFeedbackActionHandler> actionHandlerProvider;
    private final InterfaceC83974a<BexApiContextInputProvider> contextInputProvider;
    private final InterfaceC83974a<EndpointProviderInterface> endPointProvider;
    private final InterfaceC83974a<SharedUIWrapper> uiWrapperProvider;
    private final InterfaceC83974a<UniversalProfileContextInput> universalProfileContextInputProvider;
    private final InterfaceC83974a<UniversalProfileContextProvider> upContextProvider;
    private final InterfaceC83974a<UrlUtil> urlUtilProvider;
    private final InterfaceC83974a<WebviewBuilderSource> webviewBuilderSourceProvider;

    public HelpCenterFragment_MembersInjector(InterfaceC83974a<SharedUIWrapper> interfaceC83974a, InterfaceC83974a<BexApiContextInputProvider> interfaceC83974a2, InterfaceC83974a<UniversalProfileContextProvider> interfaceC83974a3, InterfaceC83974a<UniversalProfileContextInput> interfaceC83974a4, InterfaceC83974a<HelpFeedbackActionHandler> interfaceC83974a5, InterfaceC83974a<UrlUtil> interfaceC83974a6, InterfaceC83974a<WebviewBuilderSource> interfaceC83974a7, InterfaceC83974a<EndpointProviderInterface> interfaceC83974a8) {
        this.uiWrapperProvider = interfaceC83974a;
        this.contextInputProvider = interfaceC83974a2;
        this.upContextProvider = interfaceC83974a3;
        this.universalProfileContextInputProvider = interfaceC83974a4;
        this.actionHandlerProvider = interfaceC83974a5;
        this.urlUtilProvider = interfaceC83974a6;
        this.webviewBuilderSourceProvider = interfaceC83974a7;
        this.endPointProvider = interfaceC83974a8;
    }

    public static InterfaceC53110b<HelpCenterFragment> create(InterfaceC83974a<SharedUIWrapper> interfaceC83974a, InterfaceC83974a<BexApiContextInputProvider> interfaceC83974a2, InterfaceC83974a<UniversalProfileContextProvider> interfaceC83974a3, InterfaceC83974a<UniversalProfileContextInput> interfaceC83974a4, InterfaceC83974a<HelpFeedbackActionHandler> interfaceC83974a5, InterfaceC83974a<UrlUtil> interfaceC83974a6, InterfaceC83974a<WebviewBuilderSource> interfaceC83974a7, InterfaceC83974a<EndpointProviderInterface> interfaceC83974a8) {
        return new HelpCenterFragment_MembersInjector(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4, interfaceC83974a5, interfaceC83974a6, interfaceC83974a7, interfaceC83974a8);
    }

    public static void injectActionHandler(HelpCenterFragment helpCenterFragment, HelpFeedbackActionHandler helpFeedbackActionHandler) {
        helpCenterFragment.actionHandler = helpFeedbackActionHandler;
    }

    public static void injectContextInputProvider(HelpCenterFragment helpCenterFragment, BexApiContextInputProvider bexApiContextInputProvider) {
        helpCenterFragment.contextInputProvider = bexApiContextInputProvider;
    }

    public static void injectEndPointProvider(HelpCenterFragment helpCenterFragment, EndpointProviderInterface endpointProviderInterface) {
        helpCenterFragment.endPointProvider = endpointProviderInterface;
    }

    public static void injectUniversalProfileContextInput(HelpCenterFragment helpCenterFragment, UniversalProfileContextInput universalProfileContextInput) {
        helpCenterFragment.universalProfileContextInput = universalProfileContextInput;
    }

    public static void injectUpContextProvider(HelpCenterFragment helpCenterFragment, UniversalProfileContextProvider universalProfileContextProvider) {
        helpCenterFragment.upContextProvider = universalProfileContextProvider;
    }

    public static void injectUrlUtil(HelpCenterFragment helpCenterFragment, UrlUtil urlUtil) {
        helpCenterFragment.urlUtil = urlUtil;
    }

    public static void injectWebviewBuilderSource(HelpCenterFragment helpCenterFragment, WebviewBuilderSource webviewBuilderSource) {
        helpCenterFragment.webviewBuilderSource = webviewBuilderSource;
    }

    public void injectMembers(HelpCenterFragment helpCenterFragment) {
        SharedUIFragment_MembersInjector.injectUiWrapper(helpCenterFragment, this.uiWrapperProvider.get());
        injectContextInputProvider(helpCenterFragment, this.contextInputProvider.get());
        injectUpContextProvider(helpCenterFragment, this.upContextProvider.get());
        injectUniversalProfileContextInput(helpCenterFragment, this.universalProfileContextInputProvider.get());
        injectActionHandler(helpCenterFragment, this.actionHandlerProvider.get());
        injectUrlUtil(helpCenterFragment, this.urlUtilProvider.get());
        injectWebviewBuilderSource(helpCenterFragment, this.webviewBuilderSourceProvider.get());
        injectEndPointProvider(helpCenterFragment, this.endPointProvider.get());
    }
}
