package com.expedia.android.egdirections;

import com.expedia.android.maps.BuildConfig;
import com.expedia.android.maps.api.EGLatLng;
import com.expedia.hotels.utils.HotelDetailConstants;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: NavigationResponse.kt */
@Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0081\b\u0018\u00002\u00020\u0001B\u001d\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0006HÆ\u0003J#\u0010\u000f\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0006HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0016"}, m122960d2 = {"Lcom/expedia/android/egdirections/NavigationRoute;", "", "navigationCoordinates", "", "Lcom/expedia/android/maps/api/EGLatLng;", HotelDetailConstants.LODGING_PDP_LOAD_VIEW_DURATION_KEY, "", "<init>", "(Ljava/util/List;I)V", "getNavigationCoordinates", "()Ljava/util/List;", "getDuration", "()I", "component1", "component2", "copy", "equals", "", "other", "hashCode", "toString", "", BuildConfig.LIBRARY_PACKAGE_NAME}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class NavigationRoute {
    public static final int $stable = 8;
    private final int duration;

    @NotNull
    private final List<EGLatLng> navigationCoordinates;

    public NavigationRoute(@NotNull List<EGLatLng> navigationCoordinates, int i14) {
        Intrinsics.checkNotNullParameter(navigationCoordinates, "navigationCoordinates");
        this.navigationCoordinates = navigationCoordinates;
        this.duration = i14;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ NavigationRoute copy$default(NavigationRoute navigationRoute, List list, int i14, int i15, Object obj) {
        if ((i15 & 1) != 0) {
            list = navigationRoute.navigationCoordinates;
        }
        if ((i15 & 2) != 0) {
            i14 = navigationRoute.duration;
        }
        return navigationRoute.copy(list, i14);
    }

    @NotNull
    public final List<EGLatLng> component1() {
        return this.navigationCoordinates;
    }

    /* renamed from: component2, reason: from getter */
    public final int getDuration() {
        return this.duration;
    }

    @NotNull
    public final NavigationRoute copy(@NotNull List<EGLatLng> navigationCoordinates, int duration) {
        Intrinsics.checkNotNullParameter(navigationCoordinates, "navigationCoordinates");
        return new NavigationRoute(navigationCoordinates, duration);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof NavigationRoute)) {
            return false;
        }
        NavigationRoute navigationRoute = (NavigationRoute) other;
        return Intrinsics.m123810e(this.navigationCoordinates, navigationRoute.navigationCoordinates) && this.duration == navigationRoute.duration;
    }

    public final int getDuration() {
        return this.duration;
    }

    @NotNull
    public final List<EGLatLng> getNavigationCoordinates() {
        return this.navigationCoordinates;
    }

    public int hashCode() {
        return (this.navigationCoordinates.hashCode() * 31) + Integer.hashCode(this.duration);
    }

    @NotNull
    public String toString() {
        return "NavigationRoute(navigationCoordinates=" + this.navigationCoordinates + ", duration=" + this.duration + ")";
    }
}
