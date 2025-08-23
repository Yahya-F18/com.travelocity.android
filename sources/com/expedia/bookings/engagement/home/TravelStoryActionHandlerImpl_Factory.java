package com.expedia.bookings.engagement.home;

import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class TravelStoryActionHandlerImpl_Factory implements InterfaceC86007c<TravelStoryActionHandlerImpl> {

    public static final class InstanceHolder {
        private static final TravelStoryActionHandlerImpl_Factory INSTANCE = new TravelStoryActionHandlerImpl_Factory();

        private InstanceHolder() {
        }
    }

    public static TravelStoryActionHandlerImpl_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static TravelStoryActionHandlerImpl newInstance() {
        return new TravelStoryActionHandlerImpl();
    }

    @Override // xt3.InterfaceC83974a
    public TravelStoryActionHandlerImpl get() {
        return newInstance();
    }
}
