package com.expedia.communications.deeplink;

import android.content.Context;
import com.expedia.bookings.androidcommon.utils.WebViewLauncher;
import com.expedia.bookings.platformfeatures.user.IBaseUserStateManager;
import com.expedia.bookings.server.EndpointProviderInterface;
import com.expedia.bookings.tnl.TnLEvaluator;
import com.expedia.bookings.utils.navigation.INavUtilsWrapper;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class CommunicationCenterDeeplinkHandlerImpl_Factory implements InterfaceC86007c<CommunicationCenterDeeplinkHandlerImpl> {
    private final InterfaceC83974a<Context> contextProvider;
    private final InterfaceC83974a<EndpointProviderInterface> endpointProviderInterfaceProvider;
    private final InterfaceC83974a<INavUtilsWrapper> navUtilsProvider;
    private final InterfaceC83974a<TnLEvaluator> tnlEvaluatorProvider;
    private final InterfaceC83974a<IBaseUserStateManager> userStateManagerProvider;
    private final InterfaceC83974a<WebViewLauncher> webViewLauncherProvider;

    public CommunicationCenterDeeplinkHandlerImpl_Factory(InterfaceC83974a<INavUtilsWrapper> interfaceC83974a, InterfaceC83974a<Context> interfaceC83974a2, InterfaceC83974a<TnLEvaluator> interfaceC83974a3, InterfaceC83974a<WebViewLauncher> interfaceC83974a4, InterfaceC83974a<IBaseUserStateManager> interfaceC83974a5, InterfaceC83974a<EndpointProviderInterface> interfaceC83974a6) {
        this.navUtilsProvider = interfaceC83974a;
        this.contextProvider = interfaceC83974a2;
        this.tnlEvaluatorProvider = interfaceC83974a3;
        this.webViewLauncherProvider = interfaceC83974a4;
        this.userStateManagerProvider = interfaceC83974a5;
        this.endpointProviderInterfaceProvider = interfaceC83974a6;
    }

    public static CommunicationCenterDeeplinkHandlerImpl_Factory create(InterfaceC83974a<INavUtilsWrapper> interfaceC83974a, InterfaceC83974a<Context> interfaceC83974a2, InterfaceC83974a<TnLEvaluator> interfaceC83974a3, InterfaceC83974a<WebViewLauncher> interfaceC83974a4, InterfaceC83974a<IBaseUserStateManager> interfaceC83974a5, InterfaceC83974a<EndpointProviderInterface> interfaceC83974a6) {
        return new CommunicationCenterDeeplinkHandlerImpl_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4, interfaceC83974a5, interfaceC83974a6);
    }

    public static CommunicationCenterDeeplinkHandlerImpl newInstance(INavUtilsWrapper iNavUtilsWrapper, Context context, TnLEvaluator tnLEvaluator, WebViewLauncher webViewLauncher, IBaseUserStateManager iBaseUserStateManager, EndpointProviderInterface endpointProviderInterface) {
        return new CommunicationCenterDeeplinkHandlerImpl(iNavUtilsWrapper, context, tnLEvaluator, webViewLauncher, iBaseUserStateManager, endpointProviderInterface);
    }

    @Override // xt3.InterfaceC83974a
    public CommunicationCenterDeeplinkHandlerImpl get() {
        return newInstance(this.navUtilsProvider.get(), this.contextProvider.get(), this.tnlEvaluatorProvider.get(), this.webViewLauncherProvider.get(), this.userStateManagerProvider.get(), this.endpointProviderInterfaceProvider.get());
    }
}
