package com.expedia.offline.dagger;

import com.expedia.bookings.androidcommon.location.LocationProvider;
import com.expedia.bookings.platformfeatures.buildconfig.BuildConfigProvider;
import com.expedia.offline.TripsOfflineDataFetchHandler;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: LegacyDependencyProvider.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0004\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001e\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u00052\u0006\u0010\u0019\u001a\u00020\u000b2\u0006\u0010\u001a\u001a\u00020\u0011R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001a\u0010\n\u001a\u00020\u000bX\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0010\u001a\u00020\u0011X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015¨\u0006\u001b"}, m122960d2 = {"Lcom/expedia/offline/dagger/LegacyDependencyProvider;", "", "<init>", "()V", "sduiRepository", "Lcom/expedia/offline/TripsOfflineDataFetchHandler;", "getSduiRepository", "()Lcom/expedia/offline/TripsOfflineDataFetchHandler;", "setSduiRepository", "(Lcom/expedia/offline/TripsOfflineDataFetchHandler;)V", "buildConfigProvider", "Lcom/expedia/bookings/platformfeatures/buildconfig/BuildConfigProvider;", "getBuildConfigProvider", "()Lcom/expedia/bookings/platformfeatures/buildconfig/BuildConfigProvider;", "setBuildConfigProvider", "(Lcom/expedia/bookings/platformfeatures/buildconfig/BuildConfigProvider;)V", "locationProvider", "Lcom/expedia/bookings/androidcommon/location/LocationProvider;", "getLocationProvider", "()Lcom/expedia/bookings/androidcommon/location/LocationProvider;", "setLocationProvider", "(Lcom/expedia/bookings/androidcommon/location/LocationProvider;)V", "init", "", "sduiRepo", "configProvider", "location", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public final class LegacyDependencyProvider {
    public static BuildConfigProvider buildConfigProvider;
    public static LocationProvider locationProvider;
    public static TripsOfflineDataFetchHandler sduiRepository;

    @NotNull
    public static final LegacyDependencyProvider INSTANCE = new LegacyDependencyProvider();
    public static final int $stable = 8;

    private LegacyDependencyProvider() {
    }

    @NotNull
    public final BuildConfigProvider getBuildConfigProvider() {
        BuildConfigProvider buildConfigProvider2 = buildConfigProvider;
        if (buildConfigProvider2 != null) {
            return buildConfigProvider2;
        }
        Intrinsics.m123828w("buildConfigProvider");
        return null;
    }

    @NotNull
    public final LocationProvider getLocationProvider() {
        LocationProvider locationProvider2 = locationProvider;
        if (locationProvider2 != null) {
            return locationProvider2;
        }
        Intrinsics.m123828w("locationProvider");
        return null;
    }

    @NotNull
    public final TripsOfflineDataFetchHandler getSduiRepository() {
        TripsOfflineDataFetchHandler tripsOfflineDataFetchHandler = sduiRepository;
        if (tripsOfflineDataFetchHandler != null) {
            return tripsOfflineDataFetchHandler;
        }
        Intrinsics.m123828w("sduiRepository");
        return null;
    }

    public final void init(@NotNull TripsOfflineDataFetchHandler sduiRepo, @NotNull BuildConfigProvider configProvider, @NotNull LocationProvider location) {
        Intrinsics.checkNotNullParameter(sduiRepo, "sduiRepo");
        Intrinsics.checkNotNullParameter(configProvider, "configProvider");
        Intrinsics.checkNotNullParameter(location, "location");
        setSduiRepository(sduiRepo);
        setBuildConfigProvider(configProvider);
        setLocationProvider(location);
    }

    public final void setBuildConfigProvider(@NotNull BuildConfigProvider buildConfigProvider2) {
        Intrinsics.checkNotNullParameter(buildConfigProvider2, "<set-?>");
        buildConfigProvider = buildConfigProvider2;
    }

    public final void setLocationProvider(@NotNull LocationProvider locationProvider2) {
        Intrinsics.checkNotNullParameter(locationProvider2, "<set-?>");
        locationProvider = locationProvider2;
    }

    public final void setSduiRepository(@NotNull TripsOfflineDataFetchHandler tripsOfflineDataFetchHandler) {
        Intrinsics.checkNotNullParameter(tripsOfflineDataFetchHandler, "<set-?>");
        sduiRepository = tripsOfflineDataFetchHandler;
    }
}
