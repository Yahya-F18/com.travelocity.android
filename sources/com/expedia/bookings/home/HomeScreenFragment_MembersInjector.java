package com.expedia.bookings.home;

import androidx.view.C4095g1;
import com.expedia.bookings.androidcommon.template.block.composer.LazyBlockComposer;
import mr3.InterfaceC53110b;
import xt3.InterfaceC83974a;

/* loaded from: classes4.dex */
public final class HomeScreenFragment_MembersInjector implements InterfaceC53110b<HomeScreenFragment> {
    private final InterfaceC83974a<LazyBlockComposer> blockComposerProvider;
    private final InterfaceC83974a<C4095g1.c> viewModelFactoryProvider;

    public HomeScreenFragment_MembersInjector(InterfaceC83974a<C4095g1.c> interfaceC83974a, InterfaceC83974a<LazyBlockComposer> interfaceC83974a2) {
        this.viewModelFactoryProvider = interfaceC83974a;
        this.blockComposerProvider = interfaceC83974a2;
    }

    public static InterfaceC53110b<HomeScreenFragment> create(InterfaceC83974a<C4095g1.c> interfaceC83974a, InterfaceC83974a<LazyBlockComposer> interfaceC83974a2) {
        return new HomeScreenFragment_MembersInjector(interfaceC83974a, interfaceC83974a2);
    }

    public static void injectBlockComposer(HomeScreenFragment homeScreenFragment, LazyBlockComposer lazyBlockComposer) {
        homeScreenFragment.blockComposer = lazyBlockComposer;
    }

    public static void injectViewModelFactory(HomeScreenFragment homeScreenFragment, C4095g1.c cVar) {
        homeScreenFragment.viewModelFactory = cVar;
    }

    public void injectMembers(HomeScreenFragment homeScreenFragment) {
        injectViewModelFactory(homeScreenFragment, this.viewModelFactoryProvider.get());
        injectBlockComposer(homeScreenFragment, this.blockComposerProvider.get());
    }
}
