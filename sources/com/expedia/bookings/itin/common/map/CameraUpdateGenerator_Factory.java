package com.expedia.bookings.itin.common.map;

import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class CameraUpdateGenerator_Factory implements InterfaceC86007c<CameraUpdateGenerator> {

    public static final class InstanceHolder {
        private static final CameraUpdateGenerator_Factory INSTANCE = new CameraUpdateGenerator_Factory();

        private InstanceHolder() {
        }
    }

    public static CameraUpdateGenerator_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static CameraUpdateGenerator newInstance() {
        return new CameraUpdateGenerator();
    }

    @Override // xt3.InterfaceC83974a
    public CameraUpdateGenerator get() {
        return newInstance();
    }
}
