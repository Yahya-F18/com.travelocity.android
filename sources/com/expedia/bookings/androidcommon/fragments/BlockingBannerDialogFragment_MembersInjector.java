package com.expedia.bookings.androidcommon.fragments;

import androidx.view.C4095g1;
import mr3.InterfaceC53110b;
import xt3.InterfaceC83974a;

/* loaded from: classes3.dex */
public final class BlockingBannerDialogFragment_MembersInjector implements InterfaceC53110b<BlockingBannerDialogFragment> {
    private final InterfaceC83974a<C4095g1.c> viewModelFactoryProvider;

    public BlockingBannerDialogFragment_MembersInjector(InterfaceC83974a<C4095g1.c> interfaceC83974a) {
        this.viewModelFactoryProvider = interfaceC83974a;
    }

    public static InterfaceC53110b<BlockingBannerDialogFragment> create(InterfaceC83974a<C4095g1.c> interfaceC83974a) {
        return new BlockingBannerDialogFragment_MembersInjector(interfaceC83974a);
    }

    public static void injectViewModelFactory(BlockingBannerDialogFragment blockingBannerDialogFragment, C4095g1.c cVar) {
        blockingBannerDialogFragment.viewModelFactory = cVar;
    }

    public void injectMembers(BlockingBannerDialogFragment blockingBannerDialogFragment) {
        injectViewModelFactory(blockingBannerDialogFragment, this.viewModelFactoryProvider.get());
    }
}
