package com.expedia.bookings.activity;

import com.expedia.bookings.notification.FirebaseTokenKeeper;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes3.dex */
public final class TravelerChatActivityViewModel_Factory implements InterfaceC86007c<TravelerChatActivityViewModel> {
    private final InterfaceC83974a<FirebaseTokenKeeper> firebaseTokenKeeperProvider;

    public TravelerChatActivityViewModel_Factory(InterfaceC83974a<FirebaseTokenKeeper> interfaceC83974a) {
        this.firebaseTokenKeeperProvider = interfaceC83974a;
    }

    public static TravelerChatActivityViewModel_Factory create(InterfaceC83974a<FirebaseTokenKeeper> interfaceC83974a) {
        return new TravelerChatActivityViewModel_Factory(interfaceC83974a);
    }

    public static TravelerChatActivityViewModel newInstance(FirebaseTokenKeeper firebaseTokenKeeper) {
        return new TravelerChatActivityViewModel(firebaseTokenKeeper);
    }

    @Override // xt3.InterfaceC83974a
    public TravelerChatActivityViewModel get() {
        return newInstance(this.firebaseTokenKeeperProvider.get());
    }
}
