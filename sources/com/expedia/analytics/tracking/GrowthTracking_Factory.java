package com.expedia.analytics.tracking;

import yr3.InterfaceC86007c;

/* loaded from: classes3.dex */
public final class GrowthTracking_Factory implements InterfaceC86007c<GrowthTracking> {

    public static final class InstanceHolder {
        private static final GrowthTracking_Factory INSTANCE = new GrowthTracking_Factory();

        private InstanceHolder() {
        }
    }

    public static GrowthTracking_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static GrowthTracking newInstance() {
        return new GrowthTracking();
    }

    @Override // xt3.InterfaceC83974a
    public GrowthTracking get() {
        return newInstance();
    }
}
