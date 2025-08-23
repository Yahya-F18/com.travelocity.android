package com.expedia.bookings.engagement.google;

import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class GoogleEngageSourceAttacher_Factory implements InterfaceC86007c<GoogleEngageSourceAttacher> {

    public static final class InstanceHolder {
        private static final GoogleEngageSourceAttacher_Factory INSTANCE = new GoogleEngageSourceAttacher_Factory();

        private InstanceHolder() {
        }
    }

    public static GoogleEngageSourceAttacher_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static GoogleEngageSourceAttacher newInstance() {
        return new GoogleEngageSourceAttacher();
    }

    @Override // xt3.InterfaceC83974a
    public GoogleEngageSourceAttacher get() {
        return newInstance();
    }
}
