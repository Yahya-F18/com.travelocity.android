package com.expedia.productdetails.presentation.components;

import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class DefaultProductDetailsComponent_Factory implements InterfaceC86007c<DefaultProductDetailsComponent> {

    public static final class InstanceHolder {
        private static final DefaultProductDetailsComponent_Factory INSTANCE = new DefaultProductDetailsComponent_Factory();

        private InstanceHolder() {
        }
    }

    public static DefaultProductDetailsComponent_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static DefaultProductDetailsComponent newInstance() {
        return new DefaultProductDetailsComponent();
    }

    @Override // xt3.InterfaceC83974a
    public DefaultProductDetailsComponent get() {
        return newInstance();
    }
}
