package com.expedia.bookings.androidcommon.composer;

import yr3.InterfaceC86007c;

/* loaded from: classes3.dex */
public final class AirAttachComposer_Factory implements InterfaceC86007c<AirAttachComposer> {

    public static final class InstanceHolder {
        private static final AirAttachComposer_Factory INSTANCE = new AirAttachComposer_Factory();

        private InstanceHolder() {
        }
    }

    public static AirAttachComposer_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static AirAttachComposer newInstance() {
        return new AirAttachComposer();
    }

    @Override // xt3.InterfaceC83974a
    public AirAttachComposer get() {
        return newInstance();
    }
}
