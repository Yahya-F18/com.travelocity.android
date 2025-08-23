package com.expedia.destination.utils;

import yr3.InterfaceC86007c;

/* loaded from: classes5.dex */
public final class PropertyRecommendationsHelperImpl_Factory implements InterfaceC86007c<PropertyRecommendationsHelperImpl> {

    public static final class InstanceHolder {
        private static final PropertyRecommendationsHelperImpl_Factory INSTANCE = new PropertyRecommendationsHelperImpl_Factory();

        private InstanceHolder() {
        }
    }

    public static PropertyRecommendationsHelperImpl_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static PropertyRecommendationsHelperImpl newInstance() {
        return new PropertyRecommendationsHelperImpl();
    }

    @Override // xt3.InterfaceC83974a
    public PropertyRecommendationsHelperImpl get() {
        return newInstance();
    }
}
