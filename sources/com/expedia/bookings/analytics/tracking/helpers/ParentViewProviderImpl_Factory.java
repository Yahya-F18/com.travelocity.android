package com.expedia.bookings.analytics.tracking.helpers;

import yr3.InterfaceC86007c;

/* loaded from: classes3.dex */
public final class ParentViewProviderImpl_Factory implements InterfaceC86007c<ParentViewProviderImpl> {

    public static final class InstanceHolder {
        private static final ParentViewProviderImpl_Factory INSTANCE = new ParentViewProviderImpl_Factory();

        private InstanceHolder() {
        }
    }

    public static ParentViewProviderImpl_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static ParentViewProviderImpl newInstance() {
        return new ParentViewProviderImpl();
    }

    @Override // xt3.InterfaceC83974a
    public ParentViewProviderImpl get() {
        return newInstance();
    }
}
