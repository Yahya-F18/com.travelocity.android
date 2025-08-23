package com.expedia.bookings.lodging;

import com.expedia.bookings.androidcommon.permissions.PermissionsCheckProvider;
import com.expedia.bookings.androidcommon.permissions.PermissionsCheckSource;
import com.expedia.bookings.platformfeatures.user.IBaseUserStateManager;
import com.expedia.bookings.platformfeatures.user.UserLoginStateChangeListener;
import com.expedia.bookings.utils.navigation.INavUtilsWrapper;
import kotlin.coroutines.CoroutineContext;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class LodgingPriceAlertsActionHandlerImpl_Factory implements InterfaceC86007c<LodgingPriceAlertsActionHandlerImpl> {
    private final InterfaceC83974a<CoroutineContext> dispatcherProvider;
    private final InterfaceC83974a<INavUtilsWrapper> navUtilsProvider;
    private final InterfaceC83974a<PermissionsCheckProvider> permissionsCheckProvider;
    private final InterfaceC83974a<PermissionsCheckSource> permissionsCheckSourceProvider;
    private final InterfaceC83974a<UserLoginStateChangeListener> userLoginStateChangeListenerProvider;
    private final InterfaceC83974a<IBaseUserStateManager> userStateManagerProvider;

    public LodgingPriceAlertsActionHandlerImpl_Factory(InterfaceC83974a<PermissionsCheckProvider> interfaceC83974a, InterfaceC83974a<IBaseUserStateManager> interfaceC83974a2, InterfaceC83974a<INavUtilsWrapper> interfaceC83974a3, InterfaceC83974a<PermissionsCheckSource> interfaceC83974a4, InterfaceC83974a<UserLoginStateChangeListener> interfaceC83974a5, InterfaceC83974a<CoroutineContext> interfaceC83974a6) {
        this.permissionsCheckProvider = interfaceC83974a;
        this.userStateManagerProvider = interfaceC83974a2;
        this.navUtilsProvider = interfaceC83974a3;
        this.permissionsCheckSourceProvider = interfaceC83974a4;
        this.userLoginStateChangeListenerProvider = interfaceC83974a5;
        this.dispatcherProvider = interfaceC83974a6;
    }

    public static LodgingPriceAlertsActionHandlerImpl_Factory create(InterfaceC83974a<PermissionsCheckProvider> interfaceC83974a, InterfaceC83974a<IBaseUserStateManager> interfaceC83974a2, InterfaceC83974a<INavUtilsWrapper> interfaceC83974a3, InterfaceC83974a<PermissionsCheckSource> interfaceC83974a4, InterfaceC83974a<UserLoginStateChangeListener> interfaceC83974a5, InterfaceC83974a<CoroutineContext> interfaceC83974a6) {
        return new LodgingPriceAlertsActionHandlerImpl_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3, interfaceC83974a4, interfaceC83974a5, interfaceC83974a6);
    }

    public static LodgingPriceAlertsActionHandlerImpl newInstance(PermissionsCheckProvider permissionsCheckProvider, IBaseUserStateManager iBaseUserStateManager, INavUtilsWrapper iNavUtilsWrapper, PermissionsCheckSource permissionsCheckSource, UserLoginStateChangeListener userLoginStateChangeListener, CoroutineContext coroutineContext) {
        return new LodgingPriceAlertsActionHandlerImpl(permissionsCheckProvider, iBaseUserStateManager, iNavUtilsWrapper, permissionsCheckSource, userLoginStateChangeListener, coroutineContext);
    }

    @Override // xt3.InterfaceC83974a
    public LodgingPriceAlertsActionHandlerImpl get() {
        return newInstance(this.permissionsCheckProvider.get(), this.userStateManagerProvider.get(), this.navUtilsProvider.get(), this.permissionsCheckSourceProvider.get(), this.userLoginStateChangeListenerProvider.get(), this.dispatcherProvider.get());
    }
}
