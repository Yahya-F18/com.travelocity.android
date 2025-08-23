package com.expedia.bookings.storefront.loyalty;

import com.expedia.bookings.androidcommon.signin.SignInLauncher;
import com.expedia.bookings.androidcommon.utils.EGWebViewLauncher;
import com.expedia.bookings.utils.intent.EGIntentFactory;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class OneKeyLoyaltyBannerActionHandlerImpl_Factory implements InterfaceC86007c<OneKeyLoyaltyBannerActionHandlerImpl> {
    private final InterfaceC83974a<EGWebViewLauncher> egWebViewLauncherProvider;
    private final InterfaceC83974a<EGIntentFactory> intentFactoryProvider;
    private final InterfaceC83974a<SignInLauncher> launcherProvider;

    public OneKeyLoyaltyBannerActionHandlerImpl_Factory(InterfaceC83974a<SignInLauncher> interfaceC83974a, InterfaceC83974a<EGWebViewLauncher> interfaceC83974a2, InterfaceC83974a<EGIntentFactory> interfaceC83974a3) {
        this.launcherProvider = interfaceC83974a;
        this.egWebViewLauncherProvider = interfaceC83974a2;
        this.intentFactoryProvider = interfaceC83974a3;
    }

    public static OneKeyLoyaltyBannerActionHandlerImpl_Factory create(InterfaceC83974a<SignInLauncher> interfaceC83974a, InterfaceC83974a<EGWebViewLauncher> interfaceC83974a2, InterfaceC83974a<EGIntentFactory> interfaceC83974a3) {
        return new OneKeyLoyaltyBannerActionHandlerImpl_Factory(interfaceC83974a, interfaceC83974a2, interfaceC83974a3);
    }

    public static OneKeyLoyaltyBannerActionHandlerImpl newInstance(SignInLauncher signInLauncher, EGWebViewLauncher eGWebViewLauncher, EGIntentFactory eGIntentFactory) {
        return new OneKeyLoyaltyBannerActionHandlerImpl(signInLauncher, eGWebViewLauncher, eGIntentFactory);
    }

    @Override // xt3.InterfaceC83974a
    public OneKeyLoyaltyBannerActionHandlerImpl get() {
        return newInstance(this.launcherProvider.get(), this.egWebViewLauncherProvider.get(), this.intentFactoryProvider.get());
    }
}
