package com.expedia.profile.settings;

import com.expedia.bookings.androidcommon.Clearable;
import com.expedia.bookings.server.EndpointProviderInterface;
import com.expedia.bookings.tnl.TnLEvaluator;
import com.expedia.profile.common.NoHistoryBuilder;
import com.expedia.profile.common.UniversalProfileDefaultRouteHandler;
import com.expedia.profile.legal.actionhandler.LegalLinksRouteHandler;
import com.expedia.profile.webview.WebviewBuilderSource;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class SettingsBaseActionHandlerImpl_Factory implements InterfaceC86007c<SettingsBaseActionHandlerImpl> {
    private final InterfaceC83974a<Clearable> clearableProvider;
    private final InterfaceC83974a<UniversalProfileDefaultRouteHandler> defaultRouteHandlerProvider;
    private final InterfaceC83974a<EndpointProviderInterface> endPointProvider;
    private final InterfaceC83974a<LegalLinksRouteHandler> legalLinksRouteHandlerProvider;
    private final InterfaceC83974a<NoHistoryBuilder> noHistoryBuilderProvider;
    private final InterfaceC83974a<TnLEvaluator> tnLEvaluatorProvider;
    private final InterfaceC83974a<WebviewBuilderSource> webviewBuilderSourceProvider;

    public SettingsBaseActionHandlerImpl_Factory(InterfaceC83974a<WebviewBuilderSource> interfaceC83974a, InterfaceC83974a<EndpointProviderInterface> interfaceC83974a2, InterfaceC83974a<Clearable> interfaceC83974a3, InterfaceC83974a<NoHistoryBuilder> interfaceC83974a4, InterfaceC83974a<TnLEvaluator> interfaceC83974a5, InterfaceC83974a<LegalLinksRouteHandler> interfaceC83974a6, InterfaceC83974a<UniversalProfileDefaultRouteHandler> interfaceC83974a7) {
        this.webviewBuilderSourceProvider = interfaceC83974a;
        this.endPointProvider = interfaceC83974a2;
        this.clearableProvider = interfaceC83974a3;
        this.noHistoryBuilderProvider = interfaceC83974a4;
        this.tnLEvaluatorProvider = interfaceC83974a5;
        this.legalLinksRouteHandlerProvider = interfaceC83974a6;
        this.defaultRouteHandlerProvider = interfaceC83974a7;
    }

    public static SettingsBaseActionHandlerImpl_Factory create(InterfaceC83974a<WebviewBuilderSource> interfaceC83974a, InterfaceC83974a<EndpointProviderInterface> interfaceC83974a2, InterfaceC83974a<Clearable> interfaceC83974a3, InterfaceC83974a<NoHistoryBuilder> interfaceC83974a4, InterfaceC83974a<TnLEvaluator> interfaceC83974a5, InterfaceC83974a<LegalLinksRouteHandler> interfaceC83974a6, InterfaceC83974a<UniversalProfileDefaultRouteHandler> interfaceC83974a7) {
        return new SettingsBaseActionHandlerImpl_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4, interfaceC83974a5, interfaceC83974a6, interfaceC83974a7);
    }

    public static SettingsBaseActionHandlerImpl newInstance(WebviewBuilderSource webviewBuilderSource, EndpointProviderInterface endpointProviderInterface, Clearable clearable, NoHistoryBuilder noHistoryBuilder, TnLEvaluator tnLEvaluator, LegalLinksRouteHandler legalLinksRouteHandler, UniversalProfileDefaultRouteHandler universalProfileDefaultRouteHandler) {
        return new SettingsBaseActionHandlerImpl(webviewBuilderSource, endpointProviderInterface, clearable, noHistoryBuilder, tnLEvaluator, legalLinksRouteHandler, universalProfileDefaultRouteHandler);
    }

    @Override // xt3.InterfaceC83974a
    public SettingsBaseActionHandlerImpl get() {
        return newInstance(this.webviewBuilderSourceProvider.get(), this.endPointProvider.get(), this.clearableProvider.get(), this.noHistoryBuilderProvider.get(), this.tnLEvaluatorProvider.get(), this.legalLinksRouteHandlerProvider.get(), this.defaultRouteHandlerProvider.get());
    }
}
