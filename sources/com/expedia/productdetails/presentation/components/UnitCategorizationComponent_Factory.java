package com.expedia.productdetails.presentation.components;

import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class UnitCategorizationComponent_Factory implements InterfaceC86007c<UnitCategorizationComponent> {

    public static final class InstanceHolder {
        private static final UnitCategorizationComponent_Factory INSTANCE = new UnitCategorizationComponent_Factory();

        private InstanceHolder() {
        }
    }

    public static UnitCategorizationComponent_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static UnitCategorizationComponent newInstance() {
        return new UnitCategorizationComponent();
    }

    @Override // xt3.InterfaceC83974a
    public UnitCategorizationComponent get() {
        return newInstance();
    }
}
