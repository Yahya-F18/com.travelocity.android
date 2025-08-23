package com.expedia.bookings.profile;

import com.expedia.bookings.androidcommon.navigation.ProfileNavigationEventProducer;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class NavigateToProfileActionHandlerImpl_Factory implements InterfaceC86007c<NavigateToProfileActionHandlerImpl> {
    private final InterfaceC83974a<ProfileNavigationEventProducer> profileNavigationEventProducerProvider;

    public NavigateToProfileActionHandlerImpl_Factory(InterfaceC83974a<ProfileNavigationEventProducer> interfaceC83974a) {
        this.profileNavigationEventProducerProvider = interfaceC83974a;
    }

    public static NavigateToProfileActionHandlerImpl_Factory create(InterfaceC83974a<ProfileNavigationEventProducer> interfaceC83974a) {
        return new NavigateToProfileActionHandlerImpl_Factory(interfaceC83974a);
    }

    public static NavigateToProfileActionHandlerImpl newInstance(ProfileNavigationEventProducer profileNavigationEventProducer) {
        return new NavigateToProfileActionHandlerImpl(profileNavigationEventProducer);
    }

    @Override // xt3.InterfaceC83974a
    public NavigateToProfileActionHandlerImpl get() {
        return newInstance(this.profileNavigationEventProducerProvider.get());
    }
}
