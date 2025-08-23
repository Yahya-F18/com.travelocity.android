package com.expedia.bookings.packages.deeplink;

import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class PackageDeepLinkIntentBuilder_Factory implements InterfaceC86007c<PackageDeepLinkIntentBuilder> {

    public static final class InstanceHolder {
        private static final PackageDeepLinkIntentBuilder_Factory INSTANCE = new PackageDeepLinkIntentBuilder_Factory();

        private InstanceHolder() {
        }
    }

    public static PackageDeepLinkIntentBuilder_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static PackageDeepLinkIntentBuilder newInstance() {
        return new PackageDeepLinkIntentBuilder();
    }

    @Override // xt3.InterfaceC83974a
    public PackageDeepLinkIntentBuilder get() {
        return newInstance();
    }
}
