package com.expedia.p125lx.mapper;

import yr3.InterfaceC86007c;

/* loaded from: classes13.dex */
public final class LXResultsMapperImpl_Factory implements InterfaceC86007c<LXResultsMapperImpl> {

    public static final class InstanceHolder {
        private static final LXResultsMapperImpl_Factory INSTANCE = new LXResultsMapperImpl_Factory();

        private InstanceHolder() {
        }
    }

    public static LXResultsMapperImpl_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static LXResultsMapperImpl newInstance() {
        return new LXResultsMapperImpl();
    }

    @Override // xt3.InterfaceC83974a
    public LXResultsMapperImpl get() {
        return newInstance();
    }
}
