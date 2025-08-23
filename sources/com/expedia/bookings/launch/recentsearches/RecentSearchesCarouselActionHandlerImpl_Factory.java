package com.expedia.bookings.launch.recentsearches;

import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class RecentSearchesCarouselActionHandlerImpl_Factory implements InterfaceC86007c<RecentSearchesCarouselActionHandlerImpl> {

    public static final class InstanceHolder {
        private static final RecentSearchesCarouselActionHandlerImpl_Factory INSTANCE = new RecentSearchesCarouselActionHandlerImpl_Factory();

        private InstanceHolder() {
        }
    }

    public static RecentSearchesCarouselActionHandlerImpl_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static RecentSearchesCarouselActionHandlerImpl newInstance() {
        return new RecentSearchesCarouselActionHandlerImpl();
    }

    @Override // xt3.InterfaceC83974a
    public RecentSearchesCarouselActionHandlerImpl get() {
        return newInstance();
    }
}
