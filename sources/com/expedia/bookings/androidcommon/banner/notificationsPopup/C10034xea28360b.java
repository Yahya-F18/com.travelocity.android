package com.expedia.bookings.androidcommon.banner.notificationsPopup;

import com.expedia.bookings.androidcommon.viewmodel.ViewModelFactory;
import xt3.InterfaceC83974a;
import yr3.C86010f;
import yr3.InterfaceC86007c;

/* renamed from: com.expedia.bookings.androidcommon.banner.notificationsPopup.NotificationsPopupModule_ProvideNotificationsPopupActivityViewModelFactory */
/* loaded from: classes3.dex */
public final class C10034xea28360b implements InterfaceC86007c<NotificationsPopupActivityViewModel> {
    private final InterfaceC83974a<NotificationsPopupActivity> activityProvider;
    private final NotificationsPopupModule module;
    private final InterfaceC83974a<ViewModelFactory> viewModelFactoryProvider;
    private final InterfaceC83974a<NotificationsPopupActivityViewModel> viewModelProvider;

    public C10034xea28360b(NotificationsPopupModule notificationsPopupModule, InterfaceC83974a<NotificationsPopupActivityViewModel> interfaceC83974a, InterfaceC83974a<ViewModelFactory> interfaceC83974a2, InterfaceC83974a<NotificationsPopupActivity> interfaceC83974a3) {
        this.module = notificationsPopupModule;
        this.viewModelProvider = interfaceC83974a;
        this.viewModelFactoryProvider = interfaceC83974a2;
        this.activityProvider = interfaceC83974a3;
    }

    public static C10034xea28360b create(NotificationsPopupModule notificationsPopupModule, InterfaceC83974a<NotificationsPopupActivityViewModel> interfaceC83974a, InterfaceC83974a<ViewModelFactory> interfaceC83974a2, InterfaceC83974a<NotificationsPopupActivity> interfaceC83974a3) {
        return new C10034xea28360b(notificationsPopupModule, interfaceC83974a, interfaceC83974a2, interfaceC83974a3);
    }

    public static NotificationsPopupActivityViewModel provideNotificationsPopupActivityViewModel(NotificationsPopupModule notificationsPopupModule, InterfaceC83974a<NotificationsPopupActivityViewModel> interfaceC83974a, ViewModelFactory viewModelFactory, NotificationsPopupActivity notificationsPopupActivity) {
        return (NotificationsPopupActivityViewModel) C86010f.m270122e(notificationsPopupModule.provideNotificationsPopupActivityViewModel(interfaceC83974a, viewModelFactory, notificationsPopupActivity));
    }

    @Override // xt3.InterfaceC83974a
    public NotificationsPopupActivityViewModel get() {
        return provideNotificationsPopupActivityViewModel(this.module, this.viewModelProvider, this.viewModelFactoryProvider.get(), this.activityProvider.get());
    }
}
