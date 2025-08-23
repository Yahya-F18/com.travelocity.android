package cr1;

import com.expedia.android.maps.api.EGLatLng;
import com.expedia.destination.navigation.ScreenKt;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import er1.PlaceOfInterest;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: VisibleMapCard.kt */
@Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0003\u0002\u0003\u0004\u0082\u0001\u0003\u0005\u0006\u0007¨\u0006\b"}, m122960d2 = {"Lcr1/d;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "b", "Lcr1/d$a;", "Lcr1/d$b;", "Lcr1/d$c;", "common_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: cr1.d */
/* loaded from: classes18.dex */
public interface InterfaceC20538d {

    /* compiled from: VisibleMapCard.kt */
    @Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0005\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nHÖ\u0003¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m122960d2 = {"Lcr1/d$a;", "Lcr1/d;", "<init>", "()V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "common_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: cr1.d$a */
    public static final /* data */ class a implements InterfaceC20538d {

        /* renamed from: a */
        @NotNull
        public static final a f70601a = new a();

        public boolean equals(Object other) {
            return this == other || (other instanceof a);
        }

        public int hashCode() {
            return -1728893983;
        }

        @NotNull
        public String toString() {
            return "ExternalMapCard";
        }
    }

    /* compiled from: VisibleMapCard.kt */
    @Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\rHÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0012\u0010\u0016¨\u0006\u0017"}, m122960d2 = {"Lcr1/d$b;", "Lcr1/d;", "", ScreenKt.TRAVEL_GUIDE_ARGUMENT_NAME, "Lcom/expedia/android/maps/api/EGLatLng;", "location", "<init>", "(Ljava/lang/String;Lcom/expedia/android/maps/api/EGLatLng;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lcom/expedia/android/maps/api/EGLatLng;", "()Lcom/expedia/android/maps/api/EGLatLng;", "common_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: cr1.d$b, reason: from toString */
    public static final /* data */ class PlaceMapCard implements InterfaceC20538d {

        /* renamed from: c */
        public static final int f70602c = EGLatLng.$stable;

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String placeId;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final EGLatLng location;

        public PlaceMapCard(@NotNull String placeId, @NotNull EGLatLng location) {
            Intrinsics.checkNotNullParameter(placeId, "placeId");
            Intrinsics.checkNotNullParameter(location, "location");
            this.placeId = placeId;
            this.location = location;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final EGLatLng getLocation() {
            return this.location;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String getPlaceId() {
            return this.placeId;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof PlaceMapCard)) {
                return false;
            }
            PlaceMapCard placeMapCard = (PlaceMapCard) other;
            return Intrinsics.m123810e(this.placeId, placeMapCard.placeId) && Intrinsics.m123810e(this.location, placeMapCard.location);
        }

        public int hashCode() {
            return (this.placeId.hashCode() * 31) + this.location.hashCode();
        }

        @NotNull
        public String toString() {
            return "PlaceMapCard(placeId=" + this.placeId + ", location=" + this.location + ")";
        }
    }

    /* compiled from: VisibleMapCard.kt */
    @Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\r\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00042\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001b\u001a\u0004\b\u0014\u0010\u001c¨\u0006\u001d"}, m122960d2 = {"Lcr1/d$c;", "Lcr1/d;", "Ler1/d;", "placeOfInterest", "", "isLoading", "Lcom/expedia/android/maps/api/EGLatLng;", "location", "<init>", "(Ler1/d;ZLcom/expedia/android/maps/api/EGLatLng;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ler1/d;", "b", "()Ler1/d;", "Z", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Z", "Lcom/expedia/android/maps/api/EGLatLng;", "()Lcom/expedia/android/maps/api/EGLatLng;", "common_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: cr1.d$c, reason: from toString */
    public static final /* data */ class PlaceOfInterestMapCard implements InterfaceC20538d {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final PlaceOfInterest placeOfInterest;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final boolean isLoading;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final EGLatLng location;

        public PlaceOfInterestMapCard(PlaceOfInterest placeOfInterest, boolean z14, @NotNull EGLatLng location) {
            Intrinsics.checkNotNullParameter(location, "location");
            this.placeOfInterest = placeOfInterest;
            this.isLoading = z14;
            this.location = location;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final EGLatLng getLocation() {
            return this.location;
        }

        /* renamed from: b, reason: from getter */
        public final PlaceOfInterest getPlaceOfInterest() {
            return this.placeOfInterest;
        }

        /* renamed from: c, reason: from getter */
        public final boolean getIsLoading() {
            return this.isLoading;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof PlaceOfInterestMapCard)) {
                return false;
            }
            PlaceOfInterestMapCard placeOfInterestMapCard = (PlaceOfInterestMapCard) other;
            return Intrinsics.m123810e(this.placeOfInterest, placeOfInterestMapCard.placeOfInterest) && this.isLoading == placeOfInterestMapCard.isLoading && Intrinsics.m123810e(this.location, placeOfInterestMapCard.location);
        }

        public int hashCode() {
            PlaceOfInterest placeOfInterest = this.placeOfInterest;
            return ((((placeOfInterest == null ? 0 : placeOfInterest.hashCode()) * 31) + Boolean.hashCode(this.isLoading)) * 31) + this.location.hashCode();
        }

        @NotNull
        public String toString() {
            return "PlaceOfInterestMapCard(placeOfInterest=" + this.placeOfInterest + ", isLoading=" + this.isLoading + ", location=" + this.location + ")";
        }

        public /* synthetic */ PlaceOfInterestMapCard(PlaceOfInterest placeOfInterest, boolean z14, EGLatLng eGLatLng, int i14, DefaultConstructorMarker defaultConstructorMarker) {
            this((i14 & 1) != 0 ? null : placeOfInterest, (i14 & 2) != 0 ? true : z14, eGLatLng);
        }
    }
}
