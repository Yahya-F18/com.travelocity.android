package com.expedia.search.p140ui.blockcomposer;

import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class DealsEntryBlockComposer_Factory implements InterfaceC86007c<DealsEntryBlockComposer> {

    public static final class InstanceHolder {
        private static final DealsEntryBlockComposer_Factory INSTANCE = new DealsEntryBlockComposer_Factory();

        private InstanceHolder() {
        }
    }

    public static DealsEntryBlockComposer_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static DealsEntryBlockComposer newInstance() {
        return new DealsEntryBlockComposer();
    }

    @Override // xt3.InterfaceC83974a
    public DealsEntryBlockComposer get() {
        return newInstance();
    }
}
