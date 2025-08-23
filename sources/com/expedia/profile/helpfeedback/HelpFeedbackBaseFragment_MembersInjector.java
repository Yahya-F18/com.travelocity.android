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
public final class HelpFeedbackBaseFragment_MembersInjector implements InterfaceC53110b<HelpFeedbackBaseFragment> {
    private final InterfaceC83974a<HelpFeedbackActionHandler> actionHandlerProvider;
    private final InterfaceC83974a<BexApiContextInputProvider> contextInputProvider;
    private final InterfaceC83974a<EndpointProviderInterface> endPointProvider;
    private final InterfaceC83974a<SharedUIWrapper> uiWrapperProvider;
    private final InterfaceC83974a<UniversalProfileContextInput> universalProfileContextInputProvider;
    private final InterfaceC83974a<UniversalProfileContextProvider> upContextProvider;
    private final InterfaceC83974a<UrlUtil> urlUtilProvider;
    private final InterfaceC83974a<WebviewBuilderSource> webviewBuilderSourceProvider;

    public HelpFeedbackBaseFragment_MembersInjector(InterfaceC83974a<SharedUIWrapper> interfaceC83974a, InterfaceC83974a<BexApiContextInputProvider> interfaceC83974a2, InterfaceC83974a<UniversalProfileContextProvider> interfaceC83974a3, InterfaceC83974a<UniversalProfileContextInput> interfaceC83974a4, InterfaceC83974a<HelpFeedbackActionHandler> interfaceC83974a5, InterfaceC83974a<WebviewBuilderSource> interfaceC83974a6, InterfaceC83974a<EndpointProviderInterface> interfaceC83974a7, InterfaceC83974a<UrlUtil> interfaceC83974a8) {
        this.uiWrapperProvider = interfaceC83974a;
        this.contextInputProvider = interfaceC83974a2;
        this.upContextProvider = interfaceC83974a3;
        this.universalProfileContextInputProvider = interfaceC83974a4;
        this.actionHandlerProvider = interfaceC83974a5;
        this.webviewBuilderSourceProvider = interfaceC83974a6;
        this.endPointProvider = interfaceC83974a7;
        this.urlUtilProvider = interfaceC83974a8;
    }

    public static InterfaceC53110b<HelpFeedbackBaseFragment> create(InterfaceC83974a<SharedUIWrapper> interfaceC83974a, InterfaceC83974a<BexApiContextInputProvider> interfaceC83974a2, InterfaceC83974a<UniversalProfileContextProvider> interfaceC83974a3, InterfaceC83974a<UniversalProfileContextInput> interfaceC83974a4, InterfaceC83974a<HelpFeedbackActionHandler> interfaceC83974a5, InterfaceC83974a<WebviewBuilderSource> interfaceC83974a6, InterfaceC83974a<EndpointProviderInterface> interfaceC83974a7, InterfaceC83974a<UrlUtil> interfaceC83974a8) {
        return new HelpFeedbackBaseFragment_MembersInjector(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4, interfaceC83974a5, interfaceC83974a6, interfaceC83974a7, interfaceC83974a8);
    }

    public static void injectActionHandler(HelpFeedbackBaseFragment helpFeedbackBaseFragment, HelpFeedbackActionHandler helpFeedbackActionHandler) {
        helpFeedbackBaseFragment.actionHandler = helpFeedbackActionHandler;
    }

    public static void injectContextInputProvider(HelpFeedbackBaseFragment helpFeedbackBaseFragment, BexApiContextInputProvider bexApiContextInputProvider) {
        helpFeedbackBaseFragment.contextInputProvider = bexApiContextInputProvider;
    }

    public static void injectEndPointProvider(HelpFeedbackBaseFragment helpFeedbackBaseFragment, EndpointProviderInterface endpointProviderInterface) {
        helpFeedbackBaseFragment.endPointProvider = endpointProviderInterface;
    }

    public static void injectUniversalProfileContextInput(HelpFeedbackBaseFragment helpFeedbackBaseFragment, UniversalProfileContextInput universalProfileContextInput) {
        helpFeedbackBaseFragment.universalProfileContextInput = universalProfileContextInput;
    }

    public static void injectUpContextProvider(HelpFeedbackBaseFragment helpFeedbackBaseFragment, UniversalProfileContextProvider universalProfileContextProvider) {
        helpFeedbackBaseFragment.upContextProvider = universalProfileContextProvider;
    }

    public static void injectUrlUtil(HelpFeedbackBaseFragment helpFeedbackBaseFragment, UrlUtil urlUtil) {
        helpFeedbackBaseFragment.urlUtil = urlUtil;
    }

    public static void injectWebviewBuilderSource(HelpFeedbackBaseFragment helpFeedbackBaseFragment, WebviewBuilderSource webviewBuilderSource) {
        helpFeedbackBaseFragment.webviewBuilderSource = webviewBuilderSource;
    }

    public void injectMembers(HelpFeedbackBaseFragment helpFeedbackBaseFragment) {
        SharedUIFragment_MembersInjector.injectUiWrapper(helpFeedbackBaseFragment, this.uiWrapperProvider.get());
        injectContextInputProvider(helpFeedbackBaseFragment, this.contextInputProvider.get());
        injectUpContextProvider(helpFeedbackBaseFragment, this.upContextProvider.get());
        injectUniversalProfileContextInput(helpFeedbackBaseFragment, this.universalProfileContextInputProvider.get());
        injectActionHandler(helpFeedbackBaseFragment, this.actionHandlerProvider.get());
        injectWebviewBuilderSource(helpFeedbackBaseFragment, this.webviewBuilderSourceProvider.get());
        injectEndPointProvider(helpFeedbackBaseFragment, this.endPointProvider.get());
        injectUrlUtil(helpFeedbackBaseFragment, this.urlUtilProvider.get());
    }
}
