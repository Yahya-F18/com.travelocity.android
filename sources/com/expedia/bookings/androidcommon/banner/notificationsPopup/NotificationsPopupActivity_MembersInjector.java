package com.expedia.bookings.androidcommon.banner.notificationsPopup;

import mr3.InterfaceC53110b;
import xt3.InterfaceC83974a;

/* loaded from: classes3.dex */
public final class NotificationsPopupActivity_MembersInjector implements InterfaceC53110b<NotificationsPopupActivity> {
    private final InterfaceC83974a<NotificationsPopupActivityViewModel> viewModelProvider;

    public NotificationsPopupActivity_MembersInjector(InterfaceC83974a<NotificationsPopupActivityViewModel> interfaceC83974a) {
        this.viewModelProvider = interfaceC83974a;
    }

    public static InterfaceC53110b<NotificationsPopupActivity> create(InterfaceC83974a<NotificationsPopupActivityViewModel> interfaceC83974a) {
        return new NotificationsPopupActivity_MembersInjector(interfaceC83974a);
    }

    public static void injectViewModel(NotificationsPopupActivity notificationsPopupActivity, NotificationsPopupActivityViewModel notificationsPopupActivityViewModel) {
        notificationsPopupActivity.viewModel = notificationsPopupActivityViewModel;
    }

    public void injectMembers(NotificationsPopupActivity notificationsPopupActivity) {
        injectViewModel(notificationsPopupActivity, this.viewModelProvider.get());
    }
}
