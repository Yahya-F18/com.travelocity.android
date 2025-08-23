package com.expedia.bookings.androidcommon.composer;

import yr3.InterfaceC86007c;

/* loaded from: classes3.dex */
public final class InsurtechProductCollectionComposer_Factory implements InterfaceC86007c<InsurtechProductCollectionComposer> {

    public static final class InstanceHolder {
        private static final InsurtechProductCollectionComposer_Factory INSTANCE = new InsurtechProductCollectionComposer_Factory();

        private InstanceHolder() {
        }
    }

    public static InsurtechProductCollectionComposer_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static InsurtechProductCollectionComposer newInstance() {
        return new InsurtechProductCollectionComposer();
    }

    @Override // xt3.InterfaceC83974a
    public InsurtechProductCollectionComposer get() {
        return newInstance();
    }
}
