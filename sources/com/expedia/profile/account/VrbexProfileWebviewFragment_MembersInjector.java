package com.expedia.profile.account;

import androidx.view.C4095g1;
import mr3.InterfaceC53110b;
import xt3.InterfaceC83974a;

/* loaded from: classes6.dex */
public final class VrbexProfileWebviewFragment_MembersInjector implements InterfaceC53110b<VrbexProfileWebviewFragment> {
    private final InterfaceC83974a<C4095g1.c> viewModelProvider;

    public VrbexProfileWebviewFragment_MembersInjector(InterfaceC83974a<C4095g1.c> interfaceC83974a) {
        this.viewModelProvider = interfaceC83974a;
    }

    public static InterfaceC53110b<VrbexProfileWebviewFragment> create(InterfaceC83974a<C4095g1.c> interfaceC83974a) {
        return new VrbexProfileWebviewFragment_MembersInjector(interfaceC83974a);
    }

    public static void injectViewModelProvider(VrbexProfileWebviewFragment vrbexProfileWebviewFragment, C4095g1.c cVar) {
        vrbexProfileWebviewFragment.viewModelProvider = cVar;
    }

    public void injectMembers(VrbexProfileWebviewFragment vrbexProfileWebviewFragment) {
        injectViewModelProvider(vrbexProfileWebviewFragment, this.viewModelProvider.get());
    }
}
