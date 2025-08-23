package wp3;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.google.android.gms.maps.model.LatLngBounds;
import com.google.android.gms.maps.model.MapStyleOptions;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: MapProperties.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0016\b\u0007\u0018\u00002\u00020\u0001Be\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0002\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t\u0012\b\b\u0002\u0010\f\u001a\u00020\u000b\u0012\b\b\u0002\u0010\u000e\u001a\u00020\r\u0012\b\b\u0002\u0010\u000f\u001a\u00020\r¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u001a\u0010\u0016\u001a\u00020\u00022\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0019\u001a\u00020\u0018H\u0016¢\u0006\u0004\b\u0019\u0010\u001aR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001f\u0010\u001c\u001a\u0004\b \u0010\u001eR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b!\u0010\u001c\u001a\u0004\b\"\u0010\u001eR\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b#\u0010\u001c\u001a\u0004\b$\u0010\u001eR\u0019\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b\u001b\u0010'R\u0019\u0010\n\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b\u001d\u0010(\u001a\u0004\b\u001f\u0010)R\u0017\u0010\f\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b \u0010*\u001a\u0004\b!\u0010+R\u0017\u0010\u000e\u001a\u00020\r8\u0006¢\u0006\f\n\u0004\b\"\u0010,\u001a\u0004\b#\u0010-R\u0017\u0010\u000f\u001a\u00020\r8\u0006¢\u0006\f\n\u0004\b$\u0010,\u001a\u0004\b%\u0010-¨\u0006."}, m122960d2 = {"Lwp3/l0;", "", "", "isBuildingEnabled", "isIndoorEnabled", "isMyLocationEnabled", "isTrafficEnabled", "Lcom/google/android/gms/maps/model/LatLngBounds;", "latLngBoundsForCameraTarget", "Lcom/google/android/gms/maps/model/MapStyleOptions;", "mapStyleOptions", "Lwp3/s0;", "mapType", "", "maxZoomPreference", "minZoomPreference", "<init>", "(ZZZZLcom/google/android/gms/maps/model/LatLngBounds;Lcom/google/android/gms/maps/model/MapStyleOptions;Lwp3/s0;FF)V", "", "toString", "()Ljava/lang/String;", "other", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Z", PhoneLaunchActivity.TAG, "()Z", "b", "g", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "h", "d", "i", "e", "Lcom/google/android/gms/maps/model/LatLngBounds;", "()Lcom/google/android/gms/maps/model/LatLngBounds;", "Lcom/google/android/gms/maps/model/MapStyleOptions;", "()Lcom/google/android/gms/maps/model/MapStyleOptions;", "Lwp3/s0;", "()Lwp3/s0;", "F", "()F", "maps-compose_release"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: wp3.l0, reason: from toString */
/* loaded from: classes10.dex */
public final class MapProperties {

    /* renamed from: j */
    public static final int f331319j = 0;

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final boolean isBuildingEnabled;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final boolean isIndoorEnabled;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final boolean isMyLocationEnabled;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final boolean isTrafficEnabled;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final LatLngBounds latLngBoundsForCameraTarget;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final MapStyleOptions mapStyleOptions;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    @NotNull
    public final EnumC80209s0 mapType;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    public final float maxZoomPreference;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    public final float minZoomPreference;

    public MapProperties() {
        this(false, false, false, false, null, null, null, 0.0f, 0.0f, 511, null);
    }

    /* renamed from: a, reason: from getter */
    public final LatLngBounds getLatLngBoundsForCameraTarget() {
        return this.latLngBoundsForCameraTarget;
    }

    /* renamed from: b, reason: from getter */
    public final MapStyleOptions getMapStyleOptions() {
        return this.mapStyleOptions;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final EnumC80209s0 getMapType() {
        return this.mapType;
    }

    /* renamed from: d, reason: from getter */
    public final float getMaxZoomPreference() {
        return this.maxZoomPreference;
    }

    /* renamed from: e, reason: from getter */
    public final float getMinZoomPreference() {
        return this.minZoomPreference;
    }

    public boolean equals(Object other) {
        if (!(other instanceof MapProperties)) {
            return false;
        }
        MapProperties mapProperties = (MapProperties) other;
        return this.isBuildingEnabled == mapProperties.isBuildingEnabled && this.isIndoorEnabled == mapProperties.isIndoorEnabled && this.isMyLocationEnabled == mapProperties.isMyLocationEnabled && this.isTrafficEnabled == mapProperties.isTrafficEnabled && Intrinsics.m123810e(this.latLngBoundsForCameraTarget, mapProperties.latLngBoundsForCameraTarget) && Intrinsics.m123810e(this.mapStyleOptions, mapProperties.mapStyleOptions) && this.mapType == mapProperties.mapType && this.maxZoomPreference == mapProperties.maxZoomPreference && this.minZoomPreference == mapProperties.minZoomPreference;
    }

    /* renamed from: f, reason: from getter */
    public final boolean getIsBuildingEnabled() {
        return this.isBuildingEnabled;
    }

    /* renamed from: g, reason: from getter */
    public final boolean getIsIndoorEnabled() {
        return this.isIndoorEnabled;
    }

    /* renamed from: h, reason: from getter */
    public final boolean getIsMyLocationEnabled() {
        return this.isMyLocationEnabled;
    }

    public int hashCode() {
        return Objects.hash(Boolean.valueOf(this.isBuildingEnabled), Boolean.valueOf(this.isIndoorEnabled), Boolean.valueOf(this.isMyLocationEnabled), Boolean.valueOf(this.isTrafficEnabled), this.latLngBoundsForCameraTarget, this.mapStyleOptions, this.mapType, Float.valueOf(this.maxZoomPreference), Float.valueOf(this.minZoomPreference));
    }

    /* renamed from: i, reason: from getter */
    public final boolean getIsTrafficEnabled() {
        return this.isTrafficEnabled;
    }

    @NotNull
    public String toString() {
        return "MapProperties(isBuildingEnabled=" + this.isBuildingEnabled + ", isIndoorEnabled=" + this.isIndoorEnabled + ", isMyLocationEnabled=" + this.isMyLocationEnabled + ", isTrafficEnabled=" + this.isTrafficEnabled + ", latLngBoundsForCameraTarget=" + this.latLngBoundsForCameraTarget + ", mapStyleOptions=" + this.mapStyleOptions + ", mapType=" + this.mapType + ", maxZoomPreference=" + this.maxZoomPreference + ", minZoomPreference=" + this.minZoomPreference + ')';
    }

    public MapProperties(boolean z14, boolean z15, boolean z16, boolean z17, LatLngBounds latLngBounds, MapStyleOptions mapStyleOptions, @NotNull EnumC80209s0 mapType, float f14, float f15) {
        Intrinsics.checkNotNullParameter(mapType, "mapType");
        this.isBuildingEnabled = z14;
        this.isIndoorEnabled = z15;
        this.isMyLocationEnabled = z16;
        this.isTrafficEnabled = z17;
        this.latLngBoundsForCameraTarget = latLngBounds;
        this.mapStyleOptions = mapStyleOptions;
        this.mapType = mapType;
        this.maxZoomPreference = f14;
        this.minZoomPreference = f15;
    }

    public /* synthetic */ MapProperties(boolean z14, boolean z15, boolean z16, boolean z17, LatLngBounds latLngBounds, MapStyleOptions mapStyleOptions, EnumC80209s0 enumC80209s0, float f14, float f15, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? false : z14, (i14 & 2) != 0 ? false : z15, (i14 & 4) != 0 ? false : z16, (i14 & 8) != 0 ? false : z17, (i14 & 16) != 0 ? null : latLngBounds, (i14 & 32) != 0 ? null : mapStyleOptions, (i14 & 64) != 0 ? EnumC80209s0.f331445f : enumC80209s0, (i14 & 128) != 0 ? 21.0f : f14, (i14 & 256) != 0 ? 3.0f : f15);
    }
}
