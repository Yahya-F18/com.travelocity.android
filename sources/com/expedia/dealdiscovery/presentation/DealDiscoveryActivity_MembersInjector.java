package com.expedia.dealdiscovery.presentation;

import com.expedia.bookings.androidcommon.navigation.DeepLinkIntentFactory;
import com.expedia.bookings.androidcommon.signin.SignInLauncher;
import mr3.InterfaceC53110b;
import xt3.InterfaceC83974a;

/* loaded from: classes5.dex */
public final class DealDiscoveryActivity_MembersInjector implements InterfaceC53110b<DealDiscoveryActivity> {
    private final InterfaceC83974a<DeepLinkIntentFactory> deepLinkIntentFactoryProvider;
    private final InterfaceC83974a<SignInLauncher> signInLauncherProvider;

    public DealDiscoveryActivity_MembersInjector(InterfaceC83974a<DeepLinkIntentFactory> interfaceC83974a, InterfaceC83974a<SignInLauncher> interfaceC83974a2) {
        this.deepLinkIntentFactoryProvider = interfaceC83974a;
        this.signInLauncherProvider = interfaceC83974a2;
    }

    public static InterfaceC53110b<DealDiscoveryActivity> create(InterfaceC83974a<DeepLinkIntentFactory> interfaceC83974a, InterfaceC83974a<SignInLauncher> interfaceC83974a2) {
        return new DealDiscoveryActivity_MembersInjector(interfaceC83974a, interfaceC83974a2);
    }

    public static void injectDeepLinkIntentFactory(DealDiscoveryActivity dealDiscoveryActivity, DeepLinkIntentFactory deepLinkIntentFactory) {
        dealDiscoveryActivity.deepLinkIntentFactory = deepLinkIntentFactory;
    }

    public static void injectSignInLauncher(DealDiscoveryActivity dealDiscoveryActivity, SignInLauncher signInLauncher) {
        dealDiscoveryActivity.signInLauncher = signInLauncher;
    }

    public void injectMembers(DealDiscoveryActivity dealDiscoveryActivity) {
        injectDeepLinkIntentFactory(dealDiscoveryActivity, this.deepLinkIntentFactoryProvider.get());
        injectSignInLauncher(dealDiscoveryActivity, this.signInLauncherProvider.get());
    }
}
