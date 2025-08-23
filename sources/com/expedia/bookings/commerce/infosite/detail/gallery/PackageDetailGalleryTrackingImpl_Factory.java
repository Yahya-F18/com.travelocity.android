package com.expedia.bookings.commerce.infosite.detail.gallery;

import com.expedia.bookings.packages.tracking.PackageTrackingInterface;
import xt3.InterfaceC83974a;
import yr3.InterfaceC86007c;

/* loaded from: classes4.dex */
public final class PackageDetailGalleryTrackingImpl_Factory implements InterfaceC86007c<PackageDetailGalleryTrackingImpl> {
    private final InterfaceC83974a<PackageTrackingInterface> packagesTrackingProvider;

    public PackageDetailGalleryTrackingImpl_Factory(InterfaceC83974a<PackageTrackingInterface> interfaceC83974a) {
        this.packagesTrackingProvider = interfaceC83974a;
    }

    public static PackageDetailGalleryTrackingImpl_Factory create(InterfaceC83974a<PackageTrackingInterface> interfaceC83974a) {
        return new PackageDetailGalleryTrackingImpl_Factory(interfaceC83974a);
    }

    public static PackageDetailGalleryTrackingImpl newInstance(PackageTrackingInterface packageTrackingInterface) {
        return new PackageDetailGalleryTrackingImpl(packageTrackingInterface);
    }

    @Override // xt3.InterfaceC83974a
    public PackageDetailGalleryTrackingImpl get() {
        return newInstance(this.packagesTrackingProvider.get());
    }
}
