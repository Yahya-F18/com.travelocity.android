package com.expedia.bookings.utils;

import com.expedia.bookings.androidcommon.utils.BrandSpecificImages;
import com.expedia.bookings.platformfeatures.buildconfig.BuildConfigProvider;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: BrandSpecificImagesImpl.kt */
@Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\u0006\u001a\u00020\u0007H\u0016J\u0010\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0007H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\n"}, m122960d2 = {"Lcom/expedia/bookings/utils/BrandSpecificImagesImpl;", "Lcom/expedia/bookings/androidcommon/utils/BrandSpecificImages;", "buildConfigProvider", "Lcom/expedia/bookings/platformfeatures/buildconfig/BuildConfigProvider;", "<init>", "(Lcom/expedia/bookings/platformfeatures/buildconfig/BuildConfigProvider;)V", "getMediaHost", "", "getFlightDestinationImage", "destination", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class BrandSpecificImagesImpl implements BrandSpecificImages {
    public static final int $stable = 8;

    @NotNull
    private final BuildConfigProvider buildConfigProvider;

    public BrandSpecificImagesImpl(@NotNull BuildConfigProvider buildConfigProvider) {
        Intrinsics.checkNotNullParameter(buildConfigProvider, "buildConfigProvider");
        this.buildConfigProvider = buildConfigProvider;
    }

    @Override // com.expedia.bookings.androidcommon.utils.BrandSpecificImages
    @NotNull
    public String getFlightDestinationImage(@NotNull String destination) {
        Intrinsics.checkNotNullParameter(destination, "destination");
        return getMediaHost() + "/mobiata/mobile/apps/ExpediaBooking/FlightDestinations/images/" + destination + ".jpg";
    }

    @Override // com.expedia.bookings.androidcommon.utils.BrandSpecificImages
    @NotNull
    public String getMediaHost() {
        return this.buildConfigProvider.getMediaUrl();
    }
}
