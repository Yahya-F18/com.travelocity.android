package com.expedia.bookings.launch.referral;

import com.expedia.bookings.utils.intent.EGIntentFactory;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class FriendReferralLauncherImpl_Factory implements InterfaceC86007c<FriendReferralLauncherImpl> {
    private final InterfaceC83974a<EGIntentFactory> intentFactoryProvider;

    public FriendReferralLauncherImpl_Factory(InterfaceC83974a<EGIntentFactory> interfaceC83974a) {
        this.intentFactoryProvider = interfaceC83974a;
    }

    public static FriendReferralLauncherImpl_Factory create(InterfaceC83974a<EGIntentFactory> interfaceC83974a) {
        return new FriendReferralLauncherImpl_Factory(interfaceC83974a);
    }

    public static FriendReferralLauncherImpl newInstance(EGIntentFactory eGIntentFactory) {
        return new FriendReferralLauncherImpl(eGIntentFactory);
    }

    @Override // xt3.InterfaceC83974a
    public FriendReferralLauncherImpl get() {
        return newInstance(this.intentFactoryProvider.get());
    }
}
