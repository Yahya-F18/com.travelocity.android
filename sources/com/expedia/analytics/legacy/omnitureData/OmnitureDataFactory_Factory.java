package com.expedia.analytics.legacy.omnitureData;

import yr3.InterfaceC86007c;

/* loaded from: classes3.dex */
public final class OmnitureDataFactory_Factory implements InterfaceC86007c<OmnitureDataFactory> {

    public static final class InstanceHolder {
        private static final OmnitureDataFactory_Factory INSTANCE = new OmnitureDataFactory_Factory();

        private InstanceHolder() {
        }
    }

    public static OmnitureDataFactory_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static OmnitureDataFactory newInstance() {
        return new OmnitureDataFactory();
    }

    @Override // xt3.InterfaceC83974a
    public OmnitureDataFactory get() {
        return newInstance();
    }
}
