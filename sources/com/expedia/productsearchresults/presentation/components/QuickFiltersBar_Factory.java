package com.expedia.productsearchresults.presentation.components;

import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class QuickFiltersBar_Factory implements InterfaceC86007c<QuickFiltersBar> {

    public static final class InstanceHolder {
        private static final QuickFiltersBar_Factory INSTANCE = new QuickFiltersBar_Factory();

        private InstanceHolder() {
        }
    }

    public static QuickFiltersBar_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static QuickFiltersBar newInstance() {
        return new QuickFiltersBar();
    }

    @Override // xt3.InterfaceC83974a
    public QuickFiltersBar get() {
        return newInstance();
    }
}
