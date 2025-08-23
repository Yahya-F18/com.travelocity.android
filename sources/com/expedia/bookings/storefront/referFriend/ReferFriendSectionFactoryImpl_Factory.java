package com.expedia.bookings.storefront.referFriend;

import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class ReferFriendSectionFactoryImpl_Factory implements InterfaceC86007c<ReferFriendSectionFactoryImpl> {
    private final InterfaceC83974a<ReferFriendItemFactory> friendReferralDataItemFactoryProvider;

    public ReferFriendSectionFactoryImpl_Factory(InterfaceC83974a<ReferFriendItemFactory> interfaceC83974a) {
        this.friendReferralDataItemFactoryProvider = interfaceC83974a;
    }

    public static ReferFriendSectionFactoryImpl_Factory create(InterfaceC83974a<ReferFriendItemFactory> interfaceC83974a) {
        return new ReferFriendSectionFactoryImpl_Factory(interfaceC83974a);
    }

    public static ReferFriendSectionFactoryImpl newInstance(ReferFriendItemFactory referFriendItemFactory) {
        return new ReferFriendSectionFactoryImpl(referFriendItemFactory);
    }

    @Override // xt3.InterfaceC83974a
    public ReferFriendSectionFactoryImpl get() {
        return newInstance(this.friendReferralDataItemFactoryProvider.get());
    }
}
