package com.expedia.packages.psr.common.tracking;

import yr3.InterfaceC86007c;

/* loaded from: classes6.dex */
public final class PackageSearchResultsPageLoadOmnitureTrackingImpl_Factory implements InterfaceC86007c<PackageSearchResultsPageLoadOmnitureTrackingImpl> {

    public static final class InstanceHolder {
        private static final PackageSearchResultsPageLoadOmnitureTrackingImpl_Factory INSTANCE = new PackageSearchResultsPageLoadOmnitureTrackingImpl_Factory();

        private InstanceHolder() {
        }
    }

    public static PackageSearchResultsPageLoadOmnitureTrackingImpl_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static PackageSearchResultsPageLoadOmnitureTrackingImpl newInstance() {
        return new PackageSearchResultsPageLoadOmnitureTrackingImpl();
    }

    @Override // xt3.InterfaceC83974a
    public PackageSearchResultsPageLoadOmnitureTrackingImpl get() {
        return newInstance();
    }
}
