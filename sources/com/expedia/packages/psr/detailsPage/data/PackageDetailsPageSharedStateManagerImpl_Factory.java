package com.expedia.packages.psr.detailsPage.data;

import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class PackageDetailsPageSharedStateManagerImpl_Factory implements InterfaceC86007c<PackageDetailsPageSharedStateManagerImpl> {

    public static final class InstanceHolder {
        private static final PackageDetailsPageSharedStateManagerImpl_Factory INSTANCE = new PackageDetailsPageSharedStateManagerImpl_Factory();

        private InstanceHolder() {
        }
    }

    public static PackageDetailsPageSharedStateManagerImpl_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static PackageDetailsPageSharedStateManagerImpl newInstance() {
        return new PackageDetailsPageSharedStateManagerImpl();
    }

    @Override // xt3.InterfaceC83974a
    public PackageDetailsPageSharedStateManagerImpl get() {
        return newInstance();
    }
}
