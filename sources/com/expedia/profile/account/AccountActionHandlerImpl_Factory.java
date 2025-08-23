package com.expedia.profile.account;

import android.content.Context;
import com.expedia.account.user.IUserStateManager;
import com.expedia.bookings.androidcommon.navigation.DeepLinkIntentFactory;
import com.expedia.bookings.androidcommon.utils.UriProvider;
import com.expedia.bookings.p076di.RAFProviderSource;
import com.expedia.bookings.platformfeatures.featureconfig.BaseFeatureConfigurationInterface;
import com.expedia.bookings.server.EndpointProviderInterface;
import com.expedia.bookings.tnl.TnLEvaluator;
import com.expedia.bookings.utils.intent.EGIntentFactory;
import com.expedia.profile.transformer.upComposeElements.CopyrightDataProvider;
import com.expedia.profile.webview.WebviewBuilderSource;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class AccountActionHandlerImpl_Factory implements InterfaceC86007c<AccountActionHandlerImpl> {
    private final InterfaceC83974a<Context> contextProvider;
    private final InterfaceC83974a<CopyrightDataProvider> copyrightDataProvider;
    private final InterfaceC83974a<DebugActionHandler> debugActionHandlerProvider;
    private final InterfaceC83974a<DeepLinkIntentFactory> deepLinkIntentFactoryProvider;
    private final InterfaceC83974a<EndpointProviderInterface> endpointProvider;
    private final InterfaceC83974a<BaseFeatureConfigurationInterface> featureConfigProvider;
    private final InterfaceC83974a<EGIntentFactory> intentFactoryProvider;
    private final InterfaceC83974a<RAFProviderSource> rafProviderSourceProvider;
    private final InterfaceC83974a<TnLEvaluator> tnLEvaluatorProvider;
    private final InterfaceC83974a<UriProvider> uriProvider;
    private final InterfaceC83974a<IUserStateManager> userStateManagerProvider;
    private final InterfaceC83974a<WebviewBuilderSource> webViewBuilderProvider;

    public AccountActionHandlerImpl_Factory(InterfaceC83974a<IUserStateManager> interfaceC83974a, InterfaceC83974a<WebviewBuilderSource> interfaceC83974a2, InterfaceC83974a<BaseFeatureConfigurationInterface> interfaceC83974a3, InterfaceC83974a<EndpointProviderInterface> interfaceC83974a4, InterfaceC83974a<EGIntentFactory> interfaceC83974a5, InterfaceC83974a<Context> interfaceC83974a6, InterfaceC83974a<TnLEvaluator> interfaceC83974a7, InterfaceC83974a<DebugActionHandler> interfaceC83974a8, InterfaceC83974a<RAFProviderSource> interfaceC83974a9, InterfaceC83974a<DeepLinkIntentFactory> interfaceC83974a10, InterfaceC83974a<UriProvider> interfaceC83974a11, InterfaceC83974a<CopyrightDataProvider> interfaceC83974a12) {
        this.userStateManagerProvider = interfaceC83974a;
        this.webViewBuilderProvider = interfaceC83974a2;
        this.featureConfigProvider = interfaceC83974a3;
        this.endpointProvider = interfaceC83974a4;
        this.intentFactoryProvider = interfaceC83974a5;
        this.contextProvider = interfaceC83974a6;
        this.tnLEvaluatorProvider = interfaceC83974a7;
        this.debugActionHandlerProvider = interfaceC83974a8;
        this.rafProviderSourceProvider = interfaceC83974a9;
        this.deepLinkIntentFactoryProvider = interfaceC83974a10;
        this.uriProvider = interfaceC83974a11;
        this.copyrightDataProvider = interfaceC83974a12;
    }

    public static AccountActionHandlerImpl_Factory create(InterfaceC83974a<IUserStateManager> interfaceC83974a, InterfaceC83974a<WebviewBuilderSource> interfaceC83974a2, InterfaceC83974a<BaseFeatureConfigurationInterface> interfaceC83974a3, InterfaceC83974a<EndpointProviderInterface> interfaceC83974a4, InterfaceC83974a<EGIntentFactory> interfaceC83974a5, InterfaceC83974a<Context> interfaceC83974a6, InterfaceC83974a<TnLEvaluator> interfaceC83974a7, InterfaceC83974a<DebugActionHandler> interfaceC83974a8, InterfaceC83974a<RAFProviderSource> interfaceC83974a9, InterfaceC83974a<DeepLinkIntentFactory> interfaceC83974a10, InterfaceC83974a<UriProvider> interfaceC83974a11, InterfaceC83974a<CopyrightDataProvider> interfaceC83974a12) {
        return new AccountActionHandlerImpl_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4, interfaceC83974a5, interfaceC83974a6, interfaceC83974a7, interfaceC83974a8, interfaceC83974a9, interfaceC83974a10, interfaceC83974a11, interfaceC83974a12);
    }

    public static AccountActionHandlerImpl newInstance(IUserStateManager iUserStateManager, WebviewBuilderSource webviewBuilderSource, BaseFeatureConfigurationInterface baseFeatureConfigurationInterface, EndpointProviderInterface endpointProviderInterface, EGIntentFactory eGIntentFactory, Context context, TnLEvaluator tnLEvaluator, DebugActionHandler debugActionHandler, RAFProviderSource rAFProviderSource, DeepLinkIntentFactory deepLinkIntentFactory, UriProvider uriProvider, CopyrightDataProvider copyrightDataProvider) {
        return new AccountActionHandlerImpl(iUserStateManager, webviewBuilderSource, baseFeatureConfigurationInterface, endpointProviderInterface, eGIntentFactory, context, tnLEvaluator, debugActionHandler, rAFProviderSource, deepLinkIntentFactory, uriProvider, copyrightDataProvider);
    }

    @Override // xt3.InterfaceC83974a
    public AccountActionHandlerImpl get() {
        return newInstance(this.userStateManagerProvider.get(), this.webViewBuilderProvider.get(), this.featureConfigProvider.get(), this.endpointProvider.get(), this.intentFactoryProvider.get(), this.contextProvider.get(), this.tnLEvaluatorProvider.get(), this.debugActionHandlerProvider.get(), this.rafProviderSourceProvider.get(), this.deepLinkIntentFactoryProvider.get(), this.uriProvider.get(), this.copyrightDataProvider.get());
    }
}
