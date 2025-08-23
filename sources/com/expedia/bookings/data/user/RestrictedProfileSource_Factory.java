package com.expedia.bookings.data.user;

import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class RestrictedProfileSource_Factory implements InterfaceC86007c<RestrictedProfileSource> {

    public static final class InstanceHolder {
        private static final RestrictedProfileSource_Factory INSTANCE = new RestrictedProfileSource_Factory();

        private InstanceHolder() {
        }
    }

    public static RestrictedProfileSource_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static RestrictedProfileSource newInstance() {
        return new RestrictedProfileSource();
    }

    @Override // xt3.InterfaceC83974a
    public RestrictedProfileSource get() {
        return newInstance();
    }
}
