package com.expedia.travellerwallet.fragment;

import com.expedia.bookings.services.graphql.BexApiContextInputProvider;
import com.expedia.travellerwallet.SharedUIWrapper;
import mr3.InterfaceC53110b;
import xt3.InterfaceC83974a;

/* loaded from: classes6.dex */
public final class WalletLandingFragment_MembersInjector implements InterfaceC53110b<WalletLandingFragment> {
    private final InterfaceC83974a<BexApiContextInputProvider> contextInputProvider;
    private final InterfaceC83974a<SharedUIWrapper> uiWrapperProvider;

    public WalletLandingFragment_MembersInjector(InterfaceC83974a<SharedUIWrapper> interfaceC83974a, InterfaceC83974a<BexApiContextInputProvider> interfaceC83974a2) {
        this.uiWrapperProvider = interfaceC83974a;
        this.contextInputProvider = interfaceC83974a2;
    }

    public static InterfaceC53110b<WalletLandingFragment> create(InterfaceC83974a<SharedUIWrapper> interfaceC83974a, InterfaceC83974a<BexApiContextInputProvider> interfaceC83974a2) {
        return new WalletLandingFragment_MembersInjector(interfaceC83974a, interfaceC83974a2);
    }

    public static void injectContextInputProvider(WalletLandingFragment walletLandingFragment, BexApiContextInputProvider bexApiContextInputProvider) {
        walletLandingFragment.contextInputProvider = bexApiContextInputProvider;
    }

    public void injectMembers(WalletLandingFragment walletLandingFragment) {
        SharedUIFragment_MembersInjector.injectUiWrapper(walletLandingFragment, this.uiWrapperProvider.get());
        injectContextInputProvider(walletLandingFragment, this.contextInputProvider.get());
    }
}
