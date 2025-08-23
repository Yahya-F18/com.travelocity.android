package com.expedia.communications.fragment;

import androidx.view.C4095g1;
import com.expedia.bookings.platformfeatures.user.UserState;
import mr3.InterfaceC53110b;
import xt3.InterfaceC83974a;

/* loaded from: classes5.dex */
public final class CommunicationCenterMessagePreviewsFragment_MembersInjector implements InterfaceC53110b<CommunicationCenterMessagePreviewsFragment> {
    private final InterfaceC83974a<UserState> userStateProvider;
    private final InterfaceC83974a<C4095g1.c> viewModelFactoryProvider;

    public CommunicationCenterMessagePreviewsFragment_MembersInjector(InterfaceC83974a<C4095g1.c> interfaceC83974a, InterfaceC83974a<UserState> interfaceC83974a2) {
        this.viewModelFactoryProvider = interfaceC83974a;
        this.userStateProvider = interfaceC83974a2;
    }

    public static InterfaceC53110b<CommunicationCenterMessagePreviewsFragment> create(InterfaceC83974a<C4095g1.c> interfaceC83974a, InterfaceC83974a<UserState> interfaceC83974a2) {
        return new CommunicationCenterMessagePreviewsFragment_MembersInjector(interfaceC83974a, interfaceC83974a2);
    }

    public static void injectUserState(CommunicationCenterMessagePreviewsFragment communicationCenterMessagePreviewsFragment, UserState userState) {
        communicationCenterMessagePreviewsFragment.userState = userState;
    }

    public static void injectViewModelFactory(CommunicationCenterMessagePreviewsFragment communicationCenterMessagePreviewsFragment, C4095g1.c cVar) {
        communicationCenterMessagePreviewsFragment.viewModelFactory = cVar;
    }

    public void injectMembers(CommunicationCenterMessagePreviewsFragment communicationCenterMessagePreviewsFragment) {
        injectViewModelFactory(communicationCenterMessagePreviewsFragment, this.viewModelFactoryProvider.get());
        injectUserState(communicationCenterMessagePreviewsFragment, this.userStateProvider.get());
    }
}
