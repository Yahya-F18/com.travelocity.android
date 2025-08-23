package com.expedia.productdetails.presentation.components;

import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class LegalDisclaimerComponent_Factory implements InterfaceC86007c<LegalDisclaimerComponent> {

    public static final class InstanceHolder {
        private static final LegalDisclaimerComponent_Factory INSTANCE = new LegalDisclaimerComponent_Factory();

        private InstanceHolder() {
        }
    }

    public static LegalDisclaimerComponent_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static LegalDisclaimerComponent newInstance() {
        return new LegalDisclaimerComponent();
    }

    @Override // xt3.InterfaceC83974a
    public LegalDisclaimerComponent get() {
        return newInstance();
    }
}
