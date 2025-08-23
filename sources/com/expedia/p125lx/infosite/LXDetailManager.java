package com.expedia.p125lx.infosite;

import com.expedia.bookings.androidcommon.itin.ItinFiltersSource;
import com.expedia.bookings.androidcommon.itin.ItinSource;
import com.expedia.bookings.androidcommon.map.utils.MapUtils;
import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import com.expedia.bookings.data.ApiError;
import com.expedia.bookings.data.p075lx.LocationType;
import com.expedia.bookings.extensions.DisposableExtensionsKt;
import com.expedia.bookings.itin.tripstore.data.Itin;
import com.expedia.bookings.utils.DateTimeSource;
import com.expedia.p125lx.common.HotelItin;
import com.expedia.p125lx.common.LXUtils;
import com.expedia.p125lx.common.SuggestionLocation;
import com.expedia.p125lx.dependency.LXDependencySource;
import com.expedia.p125lx.infosite.LXDetailManager;
import com.expedia.p125lx.infosite.data.ActivityDistanceObjects;
import com.expedia.p125lx.infosite.data.DistanceIconObject;
import com.expedia.p125lx.infosite.data.LXInfositeParcelableParams;
import com.expedia.p125lx.infosite.redemption.data.LXRedemptionAddress;
import com.expedia.util.Optional;
import com.google.android.gms.maps.model.LatLng;
import cu3.C20691b;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.C41063f;
import kotlin.collections.C41064g;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p813zj.Coordinates;
import sk.AndroidActivityDetailsActivityInfoQuery;
import ut3.C76443a;
import vs3.C78305b;
import vt3.C78332b;
import xs3.C83961b;
import xs3.InterfaceC83962c;
import zs3.InterfaceC88517g;
import zs3.InterfaceC88519i;
import zs3.InterfaceC88525o;

/* compiled from: LXDetailManager.kt */
@Metadata(m122959d1 = {"\u0000\u0090\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001:\u0002GHB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J3\u0010\u000e\u001a\u00020\r2\u0014\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b\u0018\u00010\u00062\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\nH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0012\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u001d\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\n2\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u0013\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00180\u0017¢\u0006\u0004\b\u0019\u0010\u001aJ\u0013\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00180\u0017¢\u0006\u0004\b\u001b\u0010\u001aJ\r\u0010\u001c\u001a\u00020\u0018¢\u0006\u0004\b\u001c\u0010\u001dR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u001eR1\u0010#\u001a\u001c\u0012\u0018\u0012\u0016\u0012\u0004\u0012\u00020! \"*\n\u0012\u0004\u0012\u00020!\u0018\u00010 0 0\u001f8\u0006¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&R1\u0010'\u001a\u001c\u0012\u0018\u0012\u0016\u0012\u0004\u0012\u00020! \"*\n\u0012\u0004\u0012\u00020!\u0018\u00010 0 0\u001f8\u0006¢\u0006\f\n\u0004\b'\u0010$\u001a\u0004\b(\u0010&R%\u0010*\u001a\u0010\u0012\f\u0012\n \"*\u0004\u0018\u00010)0)0\u001f8\u0006¢\u0006\f\n\u0004\b*\u0010$\u001a\u0004\b+\u0010&R%\u0010,\u001a\u0010\u0012\f\u0012\n \"*\u0004\u0018\u00010\u00180\u00180\u001f8\u0006¢\u0006\f\n\u0004\b,\u0010$\u001a\u0004\b-\u0010&R%\u0010/\u001a\u0010\u0012\f\u0012\n \"*\u0004\u0018\u00010.0.0\u001f8\u0006¢\u0006\f\n\u0004\b/\u0010$\u001a\u0004\b0\u0010&R%\u00101\u001a\u0010\u0012\f\u0012\n \"*\u0004\u0018\u00010\u00180\u00180\u001f8\u0006¢\u0006\f\n\u0004\b1\u0010$\u001a\u0004\b2\u0010&R=\u00105\u001a(\u0012$\u0012\"\u0012\u0004\u0012\u000203\u0012\u0004\u0012\u000204 \"*\u0010\u0012\u0004\u0012\u000203\u0012\u0004\u0012\u000204\u0018\u00010\u00060\u00060\u001f8\u0006¢\u0006\f\n\u0004\b5\u0010$\u001a\u0004\b6\u0010&R1\u00107\u001a\u001c\u0012\u0018\u0012\u0016\u0012\u0004\u0012\u00020\u000b \"*\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n0\n0\u001f8\u0006¢\u0006\f\n\u0004\b7\u0010$\u001a\u0004\b8\u0010&R%\u00109\u001a\u0010\u0012\f\u0012\n \"*\u0004\u0018\u00010\r0\r0\u001f8\u0006¢\u0006\f\n\u0004\b9\u0010$\u001a\u0004\b:\u0010&R\u0014\u0010<\u001a\u00020;8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b<\u0010=R\u001d\u0010C\u001a\u0004\u0018\u00010>8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b?\u0010@\u001a\u0004\bA\u0010BR\u0014\u0010E\u001a\u00020D8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bE\u0010F¨\u0006I"}, m122960d2 = {"Lcom/expedia/lx/infosite/LXDetailManager;", "", "Lcom/expedia/lx/dependency/LXDependencySource;", "lxDependencySource", "<init>", "(Lcom/expedia/lx/dependency/LXDependencySource;)V", "Lkotlin/Pair;", "Lcom/expedia/bookings/data/lx/LocationType;", "Lcom/google/android/gms/maps/model/LatLng;", "sourceLocation", "", "Lsk/i$h0;", "redemptionLocations", "Lcom/expedia/lx/infosite/data/ActivityDistanceObjects;", "prepareActivityDistanceObjects", "(Lkotlin/Pair;Ljava/util/List;)Lcom/expedia/lx/infosite/data/ActivityDistanceObjects;", "Lcom/expedia/lx/infosite/LXDetailManager$Locations;", "locations", "addDistanceToNearestRedemptionLocation", "(Lcom/expedia/lx/infosite/LXDetailManager$Locations;)Lcom/expedia/lx/infosite/data/ActivityDistanceObjects;", "Lcom/expedia/lx/infosite/LXDetailManager$AddressWithDistance;", "getLocationsSortedByDistance", "(Lcom/expedia/lx/infosite/LXDetailManager$Locations;)Ljava/util/List;", "Lkotlin/Function0;", "", "continueToCheckout", "()Lkotlin/jvm/functions/Function0;", "hideCreateTripLoading", "cleanUp", "()V", "Lcom/expedia/lx/dependency/LXDependencySource;", "Lvt3/b;", "Lcom/expedia/util/Optional;", "Lcom/expedia/lx/common/SuggestionLocation;", "kotlin.jvm.PlatformType", "currentLocationSuggestionStream", "Lvt3/b;", "getCurrentLocationSuggestionStream", "()Lvt3/b;", "selectedLocationSuggestionStream", "getSelectedLocationSuggestionStream", "Lcom/expedia/lx/infosite/data/LXInfositeParcelableParams;", "searchParamsStream", "getSearchParamsStream", "showActivityInfo", "getShowActivityInfo", "", "createTripLoadingVisibilityStream", "getCreateTripLoadingVisibilityStream", "showWebCheckoutView", "getShowWebCheckoutView", "Lcom/expedia/bookings/data/ApiError;", "", "displayErrorAlertDialog", "getDisplayErrorAlertDialog", "redemptionLocationsStream", "getRedemptionLocationsStream", "redemptionLocationsWithDistance", "getRedemptionLocationsWithDistance", "Lxs3/b;", "compositeDisposable", "Lxs3/b;", "Lcom/expedia/lx/common/HotelItin;", "hotelItin$delegate", "Lkotlin/Lazy;", "getHotelItin", "()Lcom/expedia/lx/common/HotelItin;", "hotelItin", "Lcom/expedia/bookings/androidcommon/itin/ItinSource;", "jsonToItinUtil", "Lcom/expedia/bookings/androidcommon/itin/ItinSource;", "Locations", "AddressWithDistance", "lx_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes5.dex */
public final class LXDetailManager {
    public static final int $stable = 8;

    @NotNull
    private final C83961b compositeDisposable;

    @NotNull
    private final C78332b<Boolean> createTripLoadingVisibilityStream;

    @NotNull
    private final C78332b<Optional<SuggestionLocation>> currentLocationSuggestionStream;

    @NotNull
    private final C78332b<Pair<ApiError, String>> displayErrorAlertDialog;

    /* renamed from: hotelItin$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy hotelItin;

    @NotNull
    private final ItinSource jsonToItinUtil;

    @NotNull
    private final LXDependencySource lxDependencySource;

    @NotNull
    private final C78332b<List<AndroidActivityDetailsActivityInfoQuery.Redemption>> redemptionLocationsStream;

    @NotNull
    private final C78332b<ActivityDistanceObjects> redemptionLocationsWithDistance;

    @NotNull
    private final C78332b<LXInfositeParcelableParams> searchParamsStream;

    @NotNull
    private final C78332b<Optional<SuggestionLocation>> selectedLocationSuggestionStream;

    @NotNull
    private final C78332b<Unit> showActivityInfo;

    @NotNull
    private final C78332b<Unit> showWebCheckoutView;

    /* compiled from: LXDetailManager.kt */
    @Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0006\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0082\b\u0018\u00002\u00020\u0001B\u0019\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001f\u0010\u000e\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, m122960d2 = {"Lcom/expedia/lx/infosite/LXDetailManager$AddressWithDistance;", "", "formattedAddress", "", "distance", "", "<init>", "(Ljava/lang/String;D)V", "getFormattedAddress", "()Ljava/lang/String;", "getDistance", "()D", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "lx_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final /* data */ class AddressWithDistance {
        private final double distance;
        private final String formattedAddress;

        public AddressWithDistance(String str, double d14) {
            this.formattedAddress = str;
            this.distance = d14;
        }

        public static /* synthetic */ AddressWithDistance copy$default(AddressWithDistance addressWithDistance, String str, double d14, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                str = addressWithDistance.formattedAddress;
            }
            if ((i14 & 2) != 0) {
                d14 = addressWithDistance.distance;
            }
            return addressWithDistance.copy(str, d14);
        }

        /* renamed from: component1, reason: from getter */
        public final String getFormattedAddress() {
            return this.formattedAddress;
        }

        /* renamed from: component2, reason: from getter */
        public final double getDistance() {
            return this.distance;
        }

        @NotNull
        public final AddressWithDistance copy(String formattedAddress, double distance) {
            return new AddressWithDistance(formattedAddress, distance);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof AddressWithDistance)) {
                return false;
            }
            AddressWithDistance addressWithDistance = (AddressWithDistance) other;
            return Intrinsics.m123810e(this.formattedAddress, addressWithDistance.formattedAddress) && Double.compare(this.distance, addressWithDistance.distance) == 0;
        }

        public final double getDistance() {
            return this.distance;
        }

        public final String getFormattedAddress() {
            return this.formattedAddress;
        }

        public int hashCode() {
            String str = this.formattedAddress;
            return ((str == null ? 0 : str.hashCode()) * 31) + Double.hashCode(this.distance);
        }

        @NotNull
        public String toString() {
            return "AddressWithDistance(formattedAddress=" + this.formattedAddress + ", distance=" + this.distance + ")";
        }
    }

    /* compiled from: LXDetailManager.kt */
    @Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0082\b\u0018\u00002\u00020\u0001B)\u0012\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\t\u0010\nJ\u001c\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u0016\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006HÆ\u0003¢\u0006\u0004\b\r\u0010\u000eJ6\u0010\u000f\u001a\u00020\u00002\u0014\b\u0002\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00022\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006HÆ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0015\u001a\u00020\u0014HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u001a\u0010\u0019\u001a\u00020\u00182\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0019\u0010\u001aR#\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00028\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u001b\u001a\u0004\b\u001c\u0010\fR\u001d\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0006¢\u0006\f\n\u0004\b\b\u0010\u001d\u001a\u0004\b\u001e\u0010\u000e¨\u0006\u001f"}, m122960d2 = {"Lcom/expedia/lx/infosite/LXDetailManager$Locations;", "", "Lkotlin/Pair;", "Lcom/expedia/bookings/data/lx/LocationType;", "Lcom/google/android/gms/maps/model/LatLng;", "sourceLocation", "", "Lsk/i$h0;", "redemptionLocations", "<init>", "(Lkotlin/Pair;Ljava/util/List;)V", "component1", "()Lkotlin/Pair;", "component2", "()Ljava/util/List;", "copy", "(Lkotlin/Pair;Ljava/util/List;)Lcom/expedia/lx/infosite/LXDetailManager$Locations;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lkotlin/Pair;", "getSourceLocation", "Ljava/util/List;", "getRedemptionLocations", "lx_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final /* data */ class Locations {

        @NotNull
        private final List<AndroidActivityDetailsActivityInfoQuery.Redemption> redemptionLocations;

        @NotNull
        private final Pair<LocationType, LatLng> sourceLocation;

        /* JADX WARN: Multi-variable type inference failed */
        public Locations(@NotNull Pair<? extends LocationType, LatLng> sourceLocation, @NotNull List<AndroidActivityDetailsActivityInfoQuery.Redemption> redemptionLocations) {
            Intrinsics.checkNotNullParameter(sourceLocation, "sourceLocation");
            Intrinsics.checkNotNullParameter(redemptionLocations, "redemptionLocations");
            this.sourceLocation = sourceLocation;
            this.redemptionLocations = redemptionLocations;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Locations copy$default(Locations locations, Pair pair, List list, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                pair = locations.sourceLocation;
            }
            if ((i14 & 2) != 0) {
                list = locations.redemptionLocations;
            }
            return locations.copy(pair, list);
        }

        @NotNull
        public final Pair<LocationType, LatLng> component1() {
            return this.sourceLocation;
        }

        @NotNull
        public final List<AndroidActivityDetailsActivityInfoQuery.Redemption> component2() {
            return this.redemptionLocations;
        }

        @NotNull
        public final Locations copy(@NotNull Pair<? extends LocationType, LatLng> sourceLocation, @NotNull List<AndroidActivityDetailsActivityInfoQuery.Redemption> redemptionLocations) {
            Intrinsics.checkNotNullParameter(sourceLocation, "sourceLocation");
            Intrinsics.checkNotNullParameter(redemptionLocations, "redemptionLocations");
            return new Locations(sourceLocation, redemptionLocations);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Locations)) {
                return false;
            }
            Locations locations = (Locations) other;
            return Intrinsics.m123810e(this.sourceLocation, locations.sourceLocation) && Intrinsics.m123810e(this.redemptionLocations, locations.redemptionLocations);
        }

        @NotNull
        public final List<AndroidActivityDetailsActivityInfoQuery.Redemption> getRedemptionLocations() {
            return this.redemptionLocations;
        }

        @NotNull
        public final Pair<LocationType, LatLng> getSourceLocation() {
            return this.sourceLocation;
        }

        public int hashCode() {
            return (this.sourceLocation.hashCode() * 31) + this.redemptionLocations.hashCode();
        }

        @NotNull
        public String toString() {
            return "Locations(sourceLocation=" + this.sourceLocation + ", redemptionLocations=" + this.redemptionLocations + ")";
        }
    }

    public LXDetailManager(@NotNull LXDependencySource lxDependencySource) {
        Intrinsics.checkNotNullParameter(lxDependencySource, "lxDependencySource");
        this.lxDependencySource = lxDependencySource;
        C78332b<Optional<SuggestionLocation>> c78332bM246056c = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c, "create(...)");
        this.currentLocationSuggestionStream = c78332bM246056c;
        C78332b<Optional<SuggestionLocation>> c78332bM246056c2 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c2, "create(...)");
        this.selectedLocationSuggestionStream = c78332bM246056c2;
        C78332b<LXInfositeParcelableParams> c78332bM246056c3 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c3, "create(...)");
        this.searchParamsStream = c78332bM246056c3;
        C78332b<Unit> c78332bM246056c4 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c4, "create(...)");
        this.showActivityInfo = c78332bM246056c4;
        C78332b<Boolean> c78332bM246056c5 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c5, "create(...)");
        this.createTripLoadingVisibilityStream = c78332bM246056c5;
        C78332b<Unit> c78332bM246056c6 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c6, "create(...)");
        this.showWebCheckoutView = c78332bM246056c6;
        C78332b<Pair<ApiError, String>> c78332bM246056c7 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c7, "create(...)");
        this.displayErrorAlertDialog = c78332bM246056c7;
        C78332b<List<AndroidActivityDetailsActivityInfoQuery.Redemption>> c78332bM246056c8 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c8, "create(...)");
        this.redemptionLocationsStream = c78332bM246056c8;
        C78332b<ActivityDistanceObjects> c78332bM246056c9 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c9, "create(...)");
        this.redemptionLocationsWithDistance = c78332bM246056c9;
        C83961b c83961b = new C83961b();
        this.compositeDisposable = c83961b;
        this.hotelItin = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: com.expedia.lx.infosite.c
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return LXDetailManager.hotelItin_delegate$lambda$1(this.f53190d);
            }
        });
        this.jsonToItinUtil = lxDependencySource.getJsonUtilProvider();
        InterfaceC83962c interfaceC83962cSubscribe = c78332bM246056c8.withLatestFrom(c78332bM246056c3, c78332bM246056c, c78332bM246056c2, new InterfaceC88519i() { // from class: com.expedia.lx.infosite.LXDetailManager.1

            /* compiled from: LXDetailManager.kt */
            @Metadata(m122959d1 = {"\u0000%\n\u0000\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\u00020\u0001R+\u0010\u0005\u001a\u0016\u0012\u0004\u0012\u00020\u0003 \u0004*\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u0019\u0010\n\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\rR\u0019\u0010\u000e\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u000b\u001a\u0004\b\u000f\u0010\rR\u001f\u0010\u0011\u001a\n \u0004*\u0004\u0018\u00010\u00100\u00108\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m122960d2 = {"com/expedia/lx/infosite/LXDetailManager$1$1", "", "", "Lsk/i$h0;", "kotlin.jvm.PlatformType", "redemptionLocations", "Ljava/util/List;", "getRedemptionLocations", "()Ljava/util/List;", "Lcom/expedia/lx/common/SuggestionLocation;", "currentLocation", "Lcom/expedia/lx/common/SuggestionLocation;", "getCurrentLocation", "()Lcom/expedia/lx/common/SuggestionLocation;", "selectedLocation", "getSelectedLocation", "Lcom/expedia/lx/infosite/data/LXInfositeParcelableParams;", "searchParams", "Lcom/expedia/lx/infosite/data/LXInfositeParcelableParams;", "getSearchParams", "()Lcom/expedia/lx/infosite/data/LXInfositeParcelableParams;", "lx_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
            /* renamed from: com.expedia.lx.infosite.LXDetailManager$1$1, reason: invalid class name */
            public static final class AnonymousClass1 {
                private final SuggestionLocation currentLocation;
                private final List<AndroidActivityDetailsActivityInfoQuery.Redemption> redemptionLocations;
                private final LXInfositeParcelableParams searchParams;
                private final SuggestionLocation selectedLocation;

                public AnonymousClass1(List<AndroidActivityDetailsActivityInfoQuery.Redemption> list, Optional<SuggestionLocation> optional, Optional<SuggestionLocation> optional2, LXInfositeParcelableParams lXInfositeParcelableParams) {
                    this.redemptionLocations = list;
                    this.currentLocation = optional.getValue();
                    this.selectedLocation = optional2.getValue();
                    this.searchParams = lXInfositeParcelableParams;
                }

                public final SuggestionLocation getCurrentLocation() {
                    return this.currentLocation;
                }

                public final List<AndroidActivityDetailsActivityInfoQuery.Redemption> getRedemptionLocations() {
                    return this.redemptionLocations;
                }

                public final LXInfositeParcelableParams getSearchParams() {
                    return this.searchParams;
                }

                public final SuggestionLocation getSelectedLocation() {
                    return this.selectedLocation;
                }
            }

            @Override // zs3.InterfaceC88519i
            public final AnonymousClass1 apply(List<AndroidActivityDetailsActivityInfoQuery.Redemption> list, LXInfositeParcelableParams lXInfositeParcelableParams, Optional<SuggestionLocation> optional, Optional<SuggestionLocation> optional2) {
                return new AnonymousClass1(list, optional, optional2, lXInfositeParcelableParams);
            }
        }).observeOn(C76443a.m239500d()).map(new InterfaceC88525o() { // from class: com.expedia.lx.infosite.LXDetailManager.2
            @Override // zs3.InterfaceC88525o
            public final ActivityDistanceObjects apply(C160261.AnonymousClass1 it) {
                Intrinsics.checkNotNullParameter(it, "it");
                Pair<LocationType, LatLng> sourceLocation = LXUtils.INSTANCE.getSourceLocation(it.getCurrentLocation(), it.getSelectedLocation(), it.getSearchParams().getRegionId(), it.getSearchParams().getStartDate(), it.getSearchParams().getEndDate(), LXDetailManager.this.getHotelItin());
                LXDetailManager lXDetailManager = LXDetailManager.this;
                List<AndroidActivityDetailsActivityInfoQuery.Redemption> redemptionLocations = it.getRedemptionLocations();
                Intrinsics.checkNotNullExpressionValue(redemptionLocations, "<get-redemptionLocations>(...)");
                return lXDetailManager.prepareActivityDistanceObjects(sourceLocation, redemptionLocations);
            }
        }).observeOn(C78305b.m245982b()).subscribe(new InterfaceC88517g() { // from class: com.expedia.lx.infosite.LXDetailManager.3
            @Override // zs3.InterfaceC88517g
            public final void accept(ActivityDistanceObjects it) {
                Intrinsics.checkNotNullParameter(it, "it");
                LXDetailManager.this.getRedemptionLocationsWithDistance().onNext(it);
            }
        });
        Intrinsics.checkNotNullExpressionValue(interfaceC83962cSubscribe, "subscribe(...)");
        DisposableExtensionsKt.addTo(interfaceC83962cSubscribe, c83961b);
    }

    private final ActivityDistanceObjects addDistanceToNearestRedemptionLocation(Locations locations) {
        ArrayList arrayList = new ArrayList();
        int i14 = 0;
        DistanceIconObject distanceDisplayData = null;
        for (Object obj : getLocationsSortedByDistance(locations)) {
            int i15 = i14 + 1;
            if (i14 < 0) {
                C41063f.m123537x();
            }
            AddressWithDistance addressWithDistance = (AddressWithDistance) obj;
            String formattedAddress = addressWithDistance.getFormattedAddress();
            if (formattedAddress == null) {
                formattedAddress = "";
            }
            if (i14 == 0) {
                LXUtils lXUtils = LXUtils.INSTANCE;
                Pair<? extends LocationType, Double> pair = new Pair<>(locations.getSourceLocation().m122970e(), Double.valueOf(addressWithDistance.getDistance()));
                StringSource stringSource = this.lxDependencySource.getStringSource();
                HotelItin hotelItin = getHotelItin();
                distanceDisplayData = lXUtils.getDistanceDisplayData(pair, stringSource, hotelItin != null ? hotelItin.getName() : null, true);
                Pair pair2 = new Pair(locations.getSourceLocation().m122970e(), Double.valueOf(addressWithDistance.getDistance()));
                StringSource stringSource2 = this.lxDependencySource.getStringSource();
                HotelItin hotelItin2 = getHotelItin();
                arrayList.add(new LXRedemptionAddress(formattedAddress, LXUtils.getDistanceDisplayData$default(lXUtils, pair2, stringSource2, hotelItin2 != null ? hotelItin2.getName() : null, false, 8, null)));
            } else {
                arrayList.add(new LXRedemptionAddress(formattedAddress, null));
            }
            i14 = i15;
        }
        return new ActivityDistanceObjects(arrayList, distanceDisplayData);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit continueToCheckout$lambda$2(LXDetailManager lXDetailManager) {
        C78332b<Unit> c78332b = lXDetailManager.showWebCheckoutView;
        Unit unit = Unit.f159932a;
        c78332b.onNext(unit);
        return unit;
    }

    private final List<AddressWithDistance> getLocationsSortedByDistance(Locations locations) {
        ArrayList arrayList = new ArrayList();
        List<AndroidActivityDetailsActivityInfoQuery.Redemption> redemptionLocations = locations.getRedemptionLocations();
        ArrayList arrayList2 = new ArrayList(C41064g.m123540y(redemptionLocations, 10));
        for (AndroidActivityDetailsActivityInfoQuery.Redemption redemption : redemptionLocations) {
            Coordinates coordinates = redemption.getCoordinates().getCoordinates();
            LatLng latLngM122971f = locations.getSourceLocation().m122971f();
            arrayList2.add(Boolean.valueOf(arrayList.add(new AddressWithDistance(redemption.getFormattedAddress(), MapUtils.getDistance(latLngM122971f.latitude, latLngM122971f.longitude, coordinates.getLatitude(), coordinates.getLongitude())))));
        }
        return CollectionsKt.m123330f1(arrayList, new Comparator() { // from class: com.expedia.lx.infosite.LXDetailManager$getLocationsSortedByDistance$$inlined$sortedBy$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t14, T t15) {
                return C20691b.m60631d(Double.valueOf(((LXDetailManager.AddressWithDistance) t14).getDistance()), Double.valueOf(((LXDetailManager.AddressWithDistance) t15).getDistance()));
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit hideCreateTripLoading$lambda$3(LXDetailManager lXDetailManager) {
        lXDetailManager.createTripLoadingVisibilityStream.onNext(Boolean.FALSE);
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final HotelItin hotelItin_delegate$lambda$1(LXDetailManager lXDetailManager) {
        ItinFiltersSource itinFilters = lXDetailManager.lxDependencySource.getItinFilters();
        DateTimeSource dateTimeSource = lXDetailManager.lxDependencySource.getDateTimeSource();
        List<Itin> itinList = lXDetailManager.jsonToItinUtil.getItinList();
        ArrayList arrayList = new ArrayList();
        for (Object obj : itinList) {
            if (itinFilters.getUpcomingAndCurrent().invoke((Itin) obj, dateTimeSource).booleanValue()) {
                arrayList.add(obj);
            }
        }
        return LXUtils.INSTANCE.getHotelItin(arrayList);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final ActivityDistanceObjects prepareActivityDistanceObjects(Pair<? extends LocationType, LatLng> sourceLocation, List<AndroidActivityDetailsActivityInfoQuery.Redemption> redemptionLocations) {
        if (!redemptionLocations.isEmpty() && sourceLocation != null) {
            return addDistanceToNearestRedemptionLocation(new Locations(sourceLocation, redemptionLocations));
        }
        List<AndroidActivityDetailsActivityInfoQuery.Redemption> list = redemptionLocations;
        ArrayList arrayList = new ArrayList(C41064g.m123540y(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            String formattedAddress = ((AndroidActivityDetailsActivityInfoQuery.Redemption) it.next()).getFormattedAddress();
            if (formattedAddress == null) {
                formattedAddress = "";
            }
            arrayList.add(new LXRedemptionAddress(formattedAddress, null, 2, null));
        }
        return new ActivityDistanceObjects(arrayList, null, 2, null);
    }

    public final void cleanUp() {
        this.compositeDisposable.m264282e();
    }

    @NotNull
    public final Function0<Unit> continueToCheckout() {
        return new Function0() { // from class: com.expedia.lx.infosite.a
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return LXDetailManager.continueToCheckout$lambda$2(this.f53186d);
            }
        };
    }

    @NotNull
    public final C78332b<Boolean> getCreateTripLoadingVisibilityStream() {
        return this.createTripLoadingVisibilityStream;
    }

    @NotNull
    public final C78332b<Optional<SuggestionLocation>> getCurrentLocationSuggestionStream() {
        return this.currentLocationSuggestionStream;
    }

    @NotNull
    public final C78332b<Pair<ApiError, String>> getDisplayErrorAlertDialog() {
        return this.displayErrorAlertDialog;
    }

    public final HotelItin getHotelItin() {
        return (HotelItin) this.hotelItin.getValue();
    }

    @NotNull
    public final C78332b<List<AndroidActivityDetailsActivityInfoQuery.Redemption>> getRedemptionLocationsStream() {
        return this.redemptionLocationsStream;
    }

    @NotNull
    public final C78332b<ActivityDistanceObjects> getRedemptionLocationsWithDistance() {
        return this.redemptionLocationsWithDistance;
    }

    @NotNull
    public final C78332b<LXInfositeParcelableParams> getSearchParamsStream() {
        return this.searchParamsStream;
    }

    @NotNull
    public final C78332b<Optional<SuggestionLocation>> getSelectedLocationSuggestionStream() {
        return this.selectedLocationSuggestionStream;
    }

    @NotNull
    public final C78332b<Unit> getShowActivityInfo() {
        return this.showActivityInfo;
    }

    @NotNull
    public final C78332b<Unit> getShowWebCheckoutView() {
        return this.showWebCheckoutView;
    }

    @NotNull
    public final Function0<Unit> hideCreateTripLoading() {
        return new Function0() { // from class: com.expedia.lx.infosite.b
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return LXDetailManager.hideCreateTripLoading$lambda$3(this.f53189d);
            }
        };
    }
}
