package com.expedia.communications.activity;

import androidx.view.C4095g1;
import com.expedia.bookings.platformfeatures.user.UserState;
import mr3.InterfaceC53110b;
import ns1.C55990j;
import xt3.InterfaceC83974a;

/* loaded from: classes5.dex */
public final class CommunicationCenterMessageDetailsActivity_MembersInjector implements InterfaceC53110b<CommunicationCenterMessageDetailsActivity> {
    private final InterfaceC83974a<C55990j> attachmentViewModelFactoryProvider;
    private final InterfaceC83974a<UserState> userStateProvider;
    private final InterfaceC83974a<C4095g1.c> viewModelFactoryProvider;

    public CommunicationCenterMessageDetailsActivity_MembersInjector(InterfaceC83974a<C4095g1.c> interfaceC83974a, InterfaceC83974a<C55990j> interfaceC83974a2, InterfaceC83974a<UserState> interfaceC83974a3) {
        this.viewModelFactoryProvider = interfaceC83974a;
        this.attachmentViewModelFactoryProvider = interfaceC83974a2;
        this.userStateProvider = interfaceC83974a3;
    }

    public static InterfaceC53110b<CommunicationCenterMessageDetailsActivity> create(InterfaceC83974a<C4095g1.c> interfaceC83974a, InterfaceC83974a<C55990j> interfaceC83974a2, InterfaceC83974a<UserState> interfaceC83974a3) {
        return new CommunicationCenterMessageDetailsActivity_MembersInjector(interfaceC83974a, interfaceC83974a2, interfaceC83974a3);
    }

    public static void injectAttachmentViewModelFactory(CommunicationCenterMessageDetailsActivity communicationCenterMessageDetailsActivity, C55990j c55990j) {
        communicationCenterMessageDetailsActivity.attachmentViewModelFactory = c55990j;
    }

    public static void injectUserState(CommunicationCenterMessageDetailsActivity communicationCenterMessageDetailsActivity, UserState userState) {
        communicationCenterMessageDetailsActivity.userState = userState;
    }

    public static void injectViewModelFactory(CommunicationCenterMessageDetailsActivity communicationCenterMessageDetailsActivity, C4095g1.c cVar) {
        communicationCenterMessageDetailsActivity.viewModelFactory = cVar;
    }

    public void injectMembers(CommunicationCenterMessageDetailsActivity communicationCenterMessageDetailsActivity) {
        injectViewModelFactory(communicationCenterMessageDetailsActivity, this.viewModelFactoryProvider.get());
        injectAttachmentViewModelFactory(communicationCenterMessageDetailsActivity, this.attachmentViewModelFactoryProvider.get());
        injectUserState(communicationCenterMessageDetailsActivity, this.userStateProvider.get());
    }
}
