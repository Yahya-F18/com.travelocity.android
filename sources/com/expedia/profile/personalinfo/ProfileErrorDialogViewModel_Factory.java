package com.expedia.profile.personalinfo;

import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class ProfileErrorDialogViewModel_Factory implements InterfaceC86007c<ProfileErrorDialogViewModel> {
    private final InterfaceC83974a<EventHandler> eventHandlerProvider;
    private final InterfaceC83974a<StringSource> stringSourceProvider;

    public ProfileErrorDialogViewModel_Factory(InterfaceC83974a<StringSource> interfaceC83974a, InterfaceC83974a<EventHandler> interfaceC83974a2) {
        this.stringSourceProvider = interfaceC83974a;
        this.eventHandlerProvider = interfaceC83974a2;
    }

    public static ProfileErrorDialogViewModel_Factory create(InterfaceC83974a<StringSource> interfaceC83974a, InterfaceC83974a<EventHandler> interfaceC83974a2) {
        return new ProfileErrorDialogViewModel_Factory(interfaceC83974a, interfaceC83974a2);
    }

    public static ProfileErrorDialogViewModel newInstance(StringSource stringSource, EventHandler eventHandler) {
        return new ProfileErrorDialogViewModel(stringSource, eventHandler);
    }

    @Override // xt3.InterfaceC83974a
    public ProfileErrorDialogViewModel get() {
        return newInstance(this.stringSourceProvider.get(), this.eventHandlerProvider.get());
    }
}
