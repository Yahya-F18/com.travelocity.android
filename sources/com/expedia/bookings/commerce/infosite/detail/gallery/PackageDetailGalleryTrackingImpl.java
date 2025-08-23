package com.expedia.bookings.commerce.infosite.detail.gallery;

import com.expedia.bookings.packages.tracking.PackageTrackingInterface;
import com.expedia.hotels.infosite.gallery.data.ImageDownloadStatus;
import com.expedia.hotels.infosite.gallery.util.DetailGalleryTracking;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: PackageDetailGalleryTrackingImpl.kt */
@Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0018\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u000e"}, m122960d2 = {"Lcom/expedia/bookings/commerce/infosite/detail/gallery/PackageDetailGalleryTrackingImpl;", "Lcom/expedia/hotels/infosite/gallery/util/DetailGalleryTracking;", "packagesTracking", "Lcom/expedia/bookings/packages/tracking/PackageTrackingInterface;", "<init>", "(Lcom/expedia/bookings/packages/tracking/PackageTrackingInterface;)V", "getPackagesTracking", "()Lcom/expedia/bookings/packages/tracking/PackageTrackingInterface;", "track", "", "downloadStatus", "Lcom/expedia/hotels/infosite/gallery/data/ImageDownloadStatus;", "fromRoomDetails", "", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class PackageDetailGalleryTrackingImpl implements DetailGalleryTracking {
    public static final int $stable = 8;

    @NotNull
    private final PackageTrackingInterface packagesTracking;

    public PackageDetailGalleryTrackingImpl(@NotNull PackageTrackingInterface packagesTracking) {
        Intrinsics.checkNotNullParameter(packagesTracking, "packagesTracking");
        this.packagesTracking = packagesTracking;
    }

    @NotNull
    public final PackageTrackingInterface getPackagesTracking() {
        return this.packagesTracking;
    }

    @Override // com.expedia.hotels.infosite.gallery.util.DetailGalleryTracking
    public void track(@NotNull ImageDownloadStatus downloadStatus, boolean fromRoomDetails) {
        Intrinsics.checkNotNullParameter(downloadStatus, "downloadStatus");
        this.packagesTracking.trackImageLoadLatency(downloadStatus.getDownloadTimeInSec());
    }
}
