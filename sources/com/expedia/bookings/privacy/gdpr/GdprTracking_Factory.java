package com.expedia.bookings.privacy.gdpr;

import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class GdprTracking_Factory implements InterfaceC86007c<GdprTracking> {

    public static final class InstanceHolder {
        private static final GdprTracking_Factory INSTANCE = new GdprTracking_Factory();

        private InstanceHolder() {
        }
    }

    public static GdprTracking_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static GdprTracking newInstance() {
        return new GdprTracking();
    }

    @Override // xt3.InterfaceC83974a
    public GdprTracking get() {
        return newInstance();
    }
}
