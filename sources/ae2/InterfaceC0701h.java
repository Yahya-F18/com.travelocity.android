package ae2;

import cd2.AbstractC7918j1;
import com.expedia.android.maps.api.Bounds;
import com.expedia.android.maps.api.EGLatLng;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import com.salesforce.marketingcloud.notifications.NotificationMessage;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.AbstractC46506w0;
import md0.ShoppingSearchCriteriaInput;
import org.jetbrains.annotations.NotNull;

/* compiled from: PropertyListingMap.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u000b\u0002\u0003\u0004\u0005\u0006\u0007\b\t\n\u000b\f\u0082\u0001\u000b\r\u000e\u000f\u0010\u0011\u0012\u0013\u0014\u0015\u0016\u0017¨\u0006\u0018"}, m122960d2 = {"Lae2/h;", "", PhoneLaunchActivity.TAG, PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "b", "e", "d", "h", "i", "k", "j", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "g", "Lae2/h$a;", "Lae2/h$b;", "Lae2/h$c;", "Lae2/h$d;", "Lae2/h$e;", "Lae2/h$f;", "Lae2/h$g;", "Lae2/h$h;", "Lae2/h$i;", "Lae2/h$j;", "Lae2/h$k;", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ae2.h */
/* loaded from: classes19.dex */
public interface InterfaceC0701h {

    /* compiled from: PropertyListingMap.kt */
    @Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0005\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nHÖ\u0003¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m122960d2 = {"Lae2/h$a;", "Lae2/h;", "<init>", "()V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ae2.h$a */
    public static final /* data */ class a implements InterfaceC0701h {

        /* renamed from: a */
        @NotNull
        public static final a f3355a = new a();

        public boolean equals(Object other) {
            return this == other || (other instanceof a);
        }

        public int hashCode() {
            return -1844182173;
        }

        @NotNull
        public String toString() {
            return "AllFiltersAvailable";
        }
    }

    /* compiled from: PropertyListingMap.kt */
    @Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0012\u0010\b\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0012\u0010\n\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\u0017\u001a\u0004\b\u0018\u0010\tR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\n\u0010\u0019\u001a\u0004\b\u001a\u0010\u000b¨\u0006\u001b"}, m122960d2 = {"Lae2/h$b;", "Lae2/h;", "Lcom/expedia/android/maps/api/EGLatLng;", "mapCenter", "Lcom/expedia/android/maps/api/Bounds;", "mapBounds", "<init>", "(Lcom/expedia/android/maps/api/EGLatLng;Lcom/expedia/android/maps/api/Bounds;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lcom/expedia/android/maps/api/EGLatLng;", "b", "()Lcom/expedia/android/maps/api/Bounds;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/expedia/android/maps/api/EGLatLng;", "getMapCenter", "Lcom/expedia/android/maps/api/Bounds;", "getMapBounds", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ae2.h$b, reason: from toString */
    public static final /* data */ class AllFiltersClicked implements InterfaceC0701h {

        /* renamed from: c */
        public static final int f3356c = Bounds.$stable | EGLatLng.$stable;

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final EGLatLng mapCenter;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final Bounds mapBounds;

        public AllFiltersClicked(EGLatLng eGLatLng, Bounds bounds) {
            this.mapCenter = eGLatLng;
            this.mapBounds = bounds;
        }

        /* renamed from: a, reason: from getter */
        public final EGLatLng getMapCenter() {
            return this.mapCenter;
        }

        /* renamed from: b, reason: from getter */
        public final Bounds getMapBounds() {
            return this.mapBounds;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof AllFiltersClicked)) {
                return false;
            }
            AllFiltersClicked allFiltersClicked = (AllFiltersClicked) other;
            return Intrinsics.m123810e(this.mapCenter, allFiltersClicked.mapCenter) && Intrinsics.m123810e(this.mapBounds, allFiltersClicked.mapBounds);
        }

        public int hashCode() {
            EGLatLng eGLatLng = this.mapCenter;
            int iHashCode = (eGLatLng == null ? 0 : eGLatLng.hashCode()) * 31;
            Bounds bounds = this.mapBounds;
            return iHashCode + (bounds != null ? bounds.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "AllFiltersClicked(mapCenter=" + this.mapCenter + ", mapBounds=" + this.mapBounds + ")";
        }
    }

    /* compiled from: PropertyListingMap.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013¨\u0006\u0014"}, m122960d2 = {"Lae2/h$c;", "Lae2/h;", "Lcd2/j1;", "cardInteraction", "<init>", "(Lcd2/j1;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lcd2/j1;", "()Lcd2/j1;", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ae2.h$c, reason: from toString */
    public static final /* data */ class CardInteraction implements InterfaceC0701h {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final AbstractC7918j1 cardInteraction;

        public CardInteraction(@NotNull AbstractC7918j1 cardInteraction) {
            Intrinsics.checkNotNullParameter(cardInteraction, "cardInteraction");
            this.cardInteraction = cardInteraction;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final AbstractC7918j1 getCardInteraction() {
            return this.cardInteraction;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof CardInteraction) && Intrinsics.m123810e(this.cardInteraction, ((CardInteraction) other).cardInteraction);
        }

        public int hashCode() {
            return this.cardInteraction.hashCode();
        }

        @NotNull
        public String toString() {
            return "CardInteraction(cardInteraction=" + this.cardInteraction + ")";
        }
    }

    /* compiled from: PropertyListingMap.kt */
    @Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0005\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nHÖ\u0003¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m122960d2 = {"Lae2/h$d;", "Lae2/h;", "<init>", "()V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ae2.h$d */
    public static final /* data */ class d implements InterfaceC0701h {

        /* renamed from: a */
        @NotNull
        public static final d f3360a = new d();

        public boolean equals(Object other) {
            return this == other || (other instanceof d);
        }

        public int hashCode() {
            return -1750424135;
        }

        @NotNull
        public String toString() {
            return "ClusterClicked";
        }
    }

    /* compiled from: PropertyListingMap.kt */
    @Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0005\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nHÖ\u0003¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m122960d2 = {"Lae2/h$e;", "Lae2/h;", "<init>", "()V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ae2.h$e */
    public static final /* data */ class e implements InterfaceC0701h {

        /* renamed from: a */
        @NotNull
        public static final e f3361a = new e();

        public boolean equals(Object other) {
            return this == other || (other instanceof e);
        }

        public int hashCode() {
            return 204373241;
        }

        @NotNull
        public String toString() {
            return "DismissCardClicked";
        }
    }

    /* compiled from: PropertyListingMap.kt */
    @Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0005\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nHÖ\u0003¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m122960d2 = {"Lae2/h$f;", "Lae2/h;", "<init>", "()V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ae2.h$f */
    public static final /* data */ class f implements InterfaceC0701h {

        /* renamed from: a */
        @NotNull
        public static final f f3362a = new f();

        public boolean equals(Object other) {
            return this == other || (other instanceof f);
        }

        public int hashCode() {
            return 1554116867;
        }

        @NotNull
        public String toString() {
            return "MapPinClick";
        }
    }

    /* compiled from: PropertyListingMap.kt */
    @Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eHÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0017\u001a\u0004\b\u0013\u0010\u0018¨\u0006\u0019"}, m122960d2 = {"Lae2/h$g;", "Lae2/h;", "Lcom/expedia/android/maps/api/EGLatLng;", "center", "Lcom/expedia/android/maps/api/Bounds;", "bounds", "<init>", "(Lcom/expedia/android/maps/api/EGLatLng;Lcom/expedia/android/maps/api/Bounds;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lcom/expedia/android/maps/api/EGLatLng;", "b", "()Lcom/expedia/android/maps/api/EGLatLng;", "Lcom/expedia/android/maps/api/Bounds;", "()Lcom/expedia/android/maps/api/Bounds;", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ae2.h$g, reason: from toString */
    public static final /* data */ class MapViewportUpdated implements InterfaceC0701h {

        /* renamed from: c */
        public static final int f3363c = Bounds.$stable | EGLatLng.$stable;

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final EGLatLng center;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final Bounds bounds;

        public MapViewportUpdated(@NotNull EGLatLng center, @NotNull Bounds bounds) {
            Intrinsics.checkNotNullParameter(center, "center");
            Intrinsics.checkNotNullParameter(bounds, "bounds");
            this.center = center;
            this.bounds = bounds;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final Bounds getBounds() {
            return this.bounds;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final EGLatLng getCenter() {
            return this.center;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof MapViewportUpdated)) {
                return false;
            }
            MapViewportUpdated mapViewportUpdated = (MapViewportUpdated) other;
            return Intrinsics.m123810e(this.center, mapViewportUpdated.center) && Intrinsics.m123810e(this.bounds, mapViewportUpdated.bounds);
        }

        public int hashCode() {
            return (this.center.hashCode() * 31) + this.bounds.hashCode();
        }

        @NotNull
        public String toString() {
            return "MapViewportUpdated(center=" + this.center + ", bounds=" + this.bounds + ")";
        }
    }

    /* compiled from: PropertyListingMap.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u000bHÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\n¨\u0006\u0012"}, m122960d2 = {"Lae2/h$h;", "Lae2/h;", "", OTUXParamsKeys.OT_UX_HEIGHT, "<init>", "(I)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "I", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ae2.h$h, reason: from toString */
    public static final /* data */ class MarkerClicked implements InterfaceC0701h {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final int height;

        public MarkerClicked(int i14) {
            this.height = i14;
        }

        /* renamed from: a, reason: from getter */
        public final int getHeight() {
            return this.height;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof MarkerClicked) && this.height == ((MarkerClicked) other).height;
        }

        public int hashCode() {
            return Integer.hashCode(this.height);
        }

        @NotNull
        public String toString() {
            return "MarkerClicked(height=" + this.height + ")";
        }
    }

    /* compiled from: PropertyListingMap.kt */
    @Metadata(m122959d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\b\u0087\b\u0018\u00002\u00020\u0001B)\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001a\u0010\u001cR\u0019\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u001d\u001a\u0004\b\u0016\u0010\u001e¨\u0006\u001f"}, m122960d2 = {"Lae2/h$i;", "Lae2/h;", "Lma/w0;", "Lmd0/ge3;", "searchCriteria", "Lcom/expedia/android/maps/api/EGLatLng;", "mapCenter", "Lcom/expedia/android/maps/api/Bounds;", "mapBounds", "<init>", "(Lma/w0;Lcom/expedia/android/maps/api/EGLatLng;Lcom/expedia/android/maps/api/Bounds;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lma/w0;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lma/w0;", "b", "Lcom/expedia/android/maps/api/EGLatLng;", "()Lcom/expedia/android/maps/api/EGLatLng;", "Lcom/expedia/android/maps/api/Bounds;", "()Lcom/expedia/android/maps/api/Bounds;", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ae2.h$i, reason: from toString */
    public static final /* data */ class QuickFilterApplied implements InterfaceC0701h {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final AbstractC46506w0<ShoppingSearchCriteriaInput> searchCriteria;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final EGLatLng mapCenter;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final Bounds mapBounds;

        public QuickFilterApplied(@NotNull AbstractC46506w0<ShoppingSearchCriteriaInput> searchCriteria, EGLatLng eGLatLng, Bounds bounds) {
            Intrinsics.checkNotNullParameter(searchCriteria, "searchCriteria");
            this.searchCriteria = searchCriteria;
            this.mapCenter = eGLatLng;
            this.mapBounds = bounds;
        }

        /* renamed from: a, reason: from getter */
        public final Bounds getMapBounds() {
            return this.mapBounds;
        }

        /* renamed from: b, reason: from getter */
        public final EGLatLng getMapCenter() {
            return this.mapCenter;
        }

        @NotNull
        /* renamed from: c */
        public final AbstractC46506w0<ShoppingSearchCriteriaInput> m2187c() {
            return this.searchCriteria;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof QuickFilterApplied)) {
                return false;
            }
            QuickFilterApplied quickFilterApplied = (QuickFilterApplied) other;
            return Intrinsics.m123810e(this.searchCriteria, quickFilterApplied.searchCriteria) && Intrinsics.m123810e(this.mapCenter, quickFilterApplied.mapCenter) && Intrinsics.m123810e(this.mapBounds, quickFilterApplied.mapBounds);
        }

        public int hashCode() {
            int iHashCode = this.searchCriteria.hashCode() * 31;
            EGLatLng eGLatLng = this.mapCenter;
            int iHashCode2 = (iHashCode + (eGLatLng == null ? 0 : eGLatLng.hashCode())) * 31;
            Bounds bounds = this.mapBounds;
            return iHashCode2 + (bounds != null ? bounds.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "QuickFilterApplied(searchCriteria=" + this.searchCriteria + ", mapCenter=" + this.mapCenter + ", mapBounds=" + this.mapBounds + ")";
        }
    }

    /* compiled from: PropertyListingMap.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\bR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0012\u001a\u0004\b\u0011\u0010\b¨\u0006\u0014"}, m122960d2 = {"Lae2/h$j;", "Lae2/h;", "", "title", NotificationMessage.NOTIF_KEY_SUB_TITLE, "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ae2.h$j, reason: from toString */
    public static final /* data */ class SearchLocationTitle implements InterfaceC0701h {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final String title;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final String subtitle;

        public SearchLocationTitle(String str, String str2) {
            this.title = str;
            this.subtitle = str2;
        }

        /* renamed from: a, reason: from getter */
        public final String getSubtitle() {
            return this.subtitle;
        }

        /* renamed from: b, reason: from getter */
        public final String getTitle() {
            return this.title;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof SearchLocationTitle)) {
                return false;
            }
            SearchLocationTitle searchLocationTitle = (SearchLocationTitle) other;
            return Intrinsics.m123810e(this.title, searchLocationTitle.title) && Intrinsics.m123810e(this.subtitle, searchLocationTitle.subtitle);
        }

        public int hashCode() {
            String str = this.title;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.subtitle;
            return iHashCode + (str2 != null ? str2.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "SearchLocationTitle(title=" + this.title + ", subtitle=" + this.subtitle + ")";
        }
    }

    /* compiled from: PropertyListingMap.kt */
    @Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eHÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0017\u001a\u0004\b\u0013\u0010\u0018¨\u0006\u0019"}, m122960d2 = {"Lae2/h$k;", "Lae2/h;", "Lcom/expedia/android/maps/api/EGLatLng;", "center", "Lcom/expedia/android/maps/api/Bounds;", "bounds", "<init>", "(Lcom/expedia/android/maps/api/EGLatLng;Lcom/expedia/android/maps/api/Bounds;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lcom/expedia/android/maps/api/EGLatLng;", "b", "()Lcom/expedia/android/maps/api/EGLatLng;", "Lcom/expedia/android/maps/api/Bounds;", "()Lcom/expedia/android/maps/api/Bounds;", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ae2.h$k, reason: from toString */
    public static final /* data */ class SearchThisAreaClicked implements InterfaceC0701h {

        /* renamed from: c */
        public static final int f3372c = Bounds.$stable | EGLatLng.$stable;

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final EGLatLng center;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final Bounds bounds;

        public SearchThisAreaClicked(@NotNull EGLatLng center, @NotNull Bounds bounds) {
            Intrinsics.checkNotNullParameter(center, "center");
            Intrinsics.checkNotNullParameter(bounds, "bounds");
            this.center = center;
            this.bounds = bounds;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final Bounds getBounds() {
            return this.bounds;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final EGLatLng getCenter() {
            return this.center;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof SearchThisAreaClicked)) {
                return false;
            }
            SearchThisAreaClicked searchThisAreaClicked = (SearchThisAreaClicked) other;
            return Intrinsics.m123810e(this.center, searchThisAreaClicked.center) && Intrinsics.m123810e(this.bounds, searchThisAreaClicked.bounds);
        }

        public int hashCode() {
            return (this.center.hashCode() * 31) + this.bounds.hashCode();
        }

        @NotNull
        public String toString() {
            return "SearchThisAreaClicked(center=" + this.center + ", bounds=" + this.bounds + ")";
        }
    }
}
