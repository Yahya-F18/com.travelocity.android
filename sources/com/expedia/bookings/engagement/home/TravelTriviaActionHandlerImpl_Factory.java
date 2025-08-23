package com.expedia.bookings.engagement.home;

import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class TravelTriviaActionHandlerImpl_Factory implements InterfaceC86007c<TravelTriviaActionHandlerImpl> {

    public static final class InstanceHolder {
        private static final TravelTriviaActionHandlerImpl_Factory INSTANCE = new TravelTriviaActionHandlerImpl_Factory();

        private InstanceHolder() {
        }
    }

    public static TravelTriviaActionHandlerImpl_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static TravelTriviaActionHandlerImpl newInstance() {
        return new TravelTriviaActionHandlerImpl();
    }

    @Override // xt3.InterfaceC83974a
    public TravelTriviaActionHandlerImpl get() {
        return newInstance();
    }
}
