package re;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookings.utils.Constants;
import com.expedia.cars.search.suggestion.CarSuggestionAdapterViewModel;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import md0.jb2;
import md0.jc3;
import md0.kl3;
import org.jetbrains.annotations.NotNull;
import p755xw.FlightNaturalKey;
import p755xw.PropertyNaturalKey;

/* compiled from: MishopUIPlacardNotification.kt */
@Metadata(m122959d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0014\b\u0087\b\u0018\u00002\u00020\u0001:\n\"%&\u001a\u0019\u001c \u0017\u001e'B1\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u000eR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!R\u001d\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b8\u0006¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b\u0017\u0010$¨\u0006("}, m122960d2 = {"Lre/c30;", "Lma/m0;", "", "multiItemPriceToken", "Lmd0/jb2;", "placardType", "Lre/c30$g;", "priceDetailsOptions", "", "Lre/c30$j;", "shoppedProducts", "<init>", "(Ljava/lang/String;Lmd0/jb2;Lre/c30$g;Ljava/util/List;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "e", "Lmd0/jb2;", "b", "()Lmd0/jb2;", PhoneLaunchActivity.TAG, "Lre/c30$g;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lre/c30$g;", "g", "Ljava/util/List;", "()Ljava/util/List;", "j", "h", "i", "packages_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: re.c30, reason: from toString */
/* loaded from: classes13.dex */
public final /* data */ class MishopUIPlacardNotification implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final String multiItemPriceToken;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final jb2 placardType;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final PriceDetailsOptions priceDetailsOptions;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<ShoppedProduct> shoppedProducts;

    /* compiled from: MishopUIPlacardNotification.kt */
    @Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\bR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0011\u001a\u0004\b\u0012\u0010\b¨\u0006\u0013"}, m122960d2 = {"Lre/c30$a;", "", "", "offerToken", "productToken", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "packages_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: re.c30$a, reason: from toString */
    public static final /* data */ class Activity {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String offerToken;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final String productToken;

        public Activity(@NotNull String offerToken, @NotNull String productToken) {
            Intrinsics.checkNotNullParameter(offerToken, "offerToken");
            Intrinsics.checkNotNullParameter(productToken, "productToken");
            this.offerToken = offerToken;
            this.productToken = productToken;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final String getOfferToken() {
            return this.offerToken;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String getProductToken() {
            return this.productToken;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Activity)) {
                return false;
            }
            Activity activity = (Activity) other;
            return Intrinsics.m123810e(this.offerToken, activity.offerToken) && Intrinsics.m123810e(this.productToken, activity.productToken);
        }

        public int hashCode() {
            return (this.offerToken.hashCode() * 31) + this.productToken.hashCode();
        }

        @NotNull
        public String toString() {
            return "Activity(offerToken=" + this.offerToken + ", productToken=" + this.productToken + ")";
        }
    }

    /* compiled from: MishopUIPlacardNotification.kt */
    @Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\nR\u001f\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0014\u0010\u0016¨\u0006\u0017"}, m122960d2 = {"Lre/c30$b;", "", "", "offerToken", "", "Lmd0/kl3;", "specialEquipments", "<init>", "(Ljava/lang/String;Ljava/util/List;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Ljava/util/List;", "()Ljava/util/List;", "packages_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: re.c30$b, reason: from toString */
    public static final /* data */ class Car {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String offerToken;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final List<kl3> specialEquipments;

        /* JADX WARN: Multi-variable type inference failed */
        public Car(@NotNull String offerToken, List<? extends kl3> list) {
            Intrinsics.checkNotNullParameter(offerToken, "offerToken");
            this.offerToken = offerToken;
            this.specialEquipments = list;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final String getOfferToken() {
            return this.offerToken;
        }

        /* renamed from: b */
        public final List<kl3> m199640b() {
            return this.specialEquipments;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Car)) {
                return false;
            }
            Car car = (Car) other;
            return Intrinsics.m123810e(this.offerToken, car.offerToken) && Intrinsics.m123810e(this.specialEquipments, car.specialEquipments);
        }

        public int hashCode() {
            int iHashCode = this.offerToken.hashCode() * 31;
            List<kl3> list = this.specialEquipments;
            return iHashCode + (list == null ? 0 : list.hashCode());
        }

        @NotNull
        public String toString() {
            return "Car(offerToken=" + this.offerToken + ", specialEquipments=" + this.specialEquipments + ")";
        }
    }

    /* compiled from: MishopUIPlacardNotification.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lre/c30$c;", "", "", "__typename", "Lxw/l;", "flightNaturalKey", "<init>", "(Ljava/lang/String;Lxw/l;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lxw/l;", "()Lxw/l;", "packages_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: re.c30$c, reason: from toString */
    public static final /* data */ class Flight {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final FlightNaturalKey flightNaturalKey;

        public Flight(@NotNull String __typename, @NotNull FlightNaturalKey flightNaturalKey) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(flightNaturalKey, "flightNaturalKey");
            this.__typename = __typename;
            this.flightNaturalKey = flightNaturalKey;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final FlightNaturalKey getFlightNaturalKey() {
            return this.flightNaturalKey;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String get__typename() {
            return this.__typename;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Flight)) {
                return false;
            }
            Flight flight = (Flight) other;
            return Intrinsics.m123810e(this.__typename, flight.__typename) && Intrinsics.m123810e(this.flightNaturalKey, flight.flightNaturalKey);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.flightNaturalKey.hashCode();
        }

        @NotNull
        public String toString() {
            return "Flight(__typename=" + this.__typename + ", flightNaturalKey=" + this.flightNaturalKey + ")";
        }
    }

    /* compiled from: MishopUIPlacardNotification.kt */
    @Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\r\u0010\u000eR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u000f\u0010\u0007¨\u0006\u0011"}, m122960d2 = {"Lre/c30$d;", "", "", "offerToken", "<init>", "(Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "packages_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: re.c30$d, reason: from toString */
    public static final /* data */ class GroundTransfer {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String offerToken;

        public GroundTransfer(@NotNull String offerToken) {
            Intrinsics.checkNotNullParameter(offerToken, "offerToken");
            this.offerToken = offerToken;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final String getOfferToken() {
            return this.offerToken;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof GroundTransfer) && Intrinsics.m123810e(this.offerToken, ((GroundTransfer) other).offerToken);
        }

        public int hashCode() {
            return this.offerToken.hashCode();
        }

        @NotNull
        public String toString() {
            return "GroundTransfer(offerToken=" + this.offerToken + ")";
        }
    }

    /* compiled from: MishopUIPlacardNotification.kt */
    @Metadata(m122959d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0087\b\u0018\u00002\u00020\u0001Bg\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002\u0012\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0002\u0012\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0002\u0012\u000e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u0002\u0012\u000e\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u0002\u0012\u000e\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0015\u001a\u00020\u0014HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u001a\u0010\u0019\u001a\u00020\u00182\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0019\u0010\u001aR\u001f\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001b\u0010\u001dR\u001f\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001c\u001a\u0004\b\u001e\u0010\u001dR\u001f\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001f\u0010\u001c\u001a\u0004\b\u001f\u0010\u001dR\u001f\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b \u0010\u001c\u001a\u0004\b \u0010\u001dR\u001f\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b!\u0010\u001c\u001a\u0004\b!\u0010\u001dR\u001f\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\"\u0010\u001c\u001a\u0004\b\"\u0010\u001d¨\u0006#"}, m122960d2 = {"Lre/c30$e;", "", "", "Lre/c30$a;", "activities", "Lre/c30$b;", CarSuggestionAdapterViewModel.LINE_OF_BUSINESS, "Lre/c30$c;", "flights", "Lre/c30$d;", "groundTransfers", "Lre/c30$f;", Constants.SERVICE_PACKAGES, "Lre/c30$i;", "properties", "<init>", "(Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/util/List;", "()Ljava/util/List;", "b", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "d", "e", PhoneLaunchActivity.TAG, "packages_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: re.c30$e, reason: from toString */
    public static final /* data */ class OnMultiItemProducts {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final List<Activity> activities;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final List<Car> cars;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final List<Flight> flights;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public final List<GroundTransfer> groundTransfers;

        /* renamed from: e, reason: from kotlin metadata and from toString */
        public final List<Package> packages;

        /* renamed from: f, reason: from kotlin metadata and from toString */
        public final List<Property> properties;

        public OnMultiItemProducts(List<Activity> list, List<Car> list2, List<Flight> list3, List<GroundTransfer> list4, List<Package> list5, List<Property> list6) {
            this.activities = list;
            this.cars = list2;
            this.flights = list3;
            this.groundTransfers = list4;
            this.packages = list5;
            this.properties = list6;
        }

        /* renamed from: a */
        public final List<Activity> m199644a() {
            return this.activities;
        }

        /* renamed from: b */
        public final List<Car> m199645b() {
            return this.cars;
        }

        /* renamed from: c */
        public final List<Flight> m199646c() {
            return this.flights;
        }

        /* renamed from: d */
        public final List<GroundTransfer> m199647d() {
            return this.groundTransfers;
        }

        /* renamed from: e */
        public final List<Package> m199648e() {
            return this.packages;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof OnMultiItemProducts)) {
                return false;
            }
            OnMultiItemProducts onMultiItemProducts = (OnMultiItemProducts) other;
            return Intrinsics.m123810e(this.activities, onMultiItemProducts.activities) && Intrinsics.m123810e(this.cars, onMultiItemProducts.cars) && Intrinsics.m123810e(this.flights, onMultiItemProducts.flights) && Intrinsics.m123810e(this.groundTransfers, onMultiItemProducts.groundTransfers) && Intrinsics.m123810e(this.packages, onMultiItemProducts.packages) && Intrinsics.m123810e(this.properties, onMultiItemProducts.properties);
        }

        /* renamed from: f */
        public final List<Property> m199649f() {
            return this.properties;
        }

        public int hashCode() {
            List<Activity> list = this.activities;
            int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
            List<Car> list2 = this.cars;
            int iHashCode2 = (iHashCode + (list2 == null ? 0 : list2.hashCode())) * 31;
            List<Flight> list3 = this.flights;
            int iHashCode3 = (iHashCode2 + (list3 == null ? 0 : list3.hashCode())) * 31;
            List<GroundTransfer> list4 = this.groundTransfers;
            int iHashCode4 = (iHashCode3 + (list4 == null ? 0 : list4.hashCode())) * 31;
            List<Package> list5 = this.packages;
            int iHashCode5 = (iHashCode4 + (list5 == null ? 0 : list5.hashCode())) * 31;
            List<Property> list6 = this.properties;
            return iHashCode5 + (list6 != null ? list6.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "OnMultiItemProducts(activities=" + this.activities + ", cars=" + this.cars + ", flights=" + this.flights + ", groundTransfers=" + this.groundTransfers + ", packages=" + this.packages + ", properties=" + this.properties + ")";
        }
    }

    /* compiled from: MishopUIPlacardNotification.kt */
    @Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\r\u0010\u000eR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u000f\u0010\u0007¨\u0006\u0011"}, m122960d2 = {"Lre/c30$f;", "", "", "offerToken", "<init>", "(Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "packages_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: re.c30$f, reason: from toString */
    public static final /* data */ class Package {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String offerToken;

        public Package(@NotNull String offerToken) {
            Intrinsics.checkNotNullParameter(offerToken, "offerToken");
            this.offerToken = offerToken;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final String getOfferToken() {
            return this.offerToken;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Package) && Intrinsics.m123810e(this.offerToken, ((Package) other).offerToken);
        }

        public int hashCode() {
            return this.offerToken.hashCode();
        }

        @NotNull
        public String toString() {
            return "Package(offerToken=" + this.offerToken + ")";
        }
    }

    /* compiled from: MishopUIPlacardNotification.kt */
    @Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\f\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000e\u001a\u00020\u00022\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u0012R\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0013\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lre/c30$g;", "", "", "metaDeeplink", "native", "<init>", "(ZLjava/lang/Boolean;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Z", "()Z", "b", "Ljava/lang/Boolean;", "()Ljava/lang/Boolean;", "packages_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: re.c30$g, reason: from toString */
    public static final /* data */ class PriceDetailsOptions {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final boolean metaDeeplink;

        /* renamed from: b, reason: from kotlin metadata */
        public final Boolean native;

        public PriceDetailsOptions(boolean z14, Boolean bool) {
            this.metaDeeplink = z14;
            this.native = bool;
        }

        /* renamed from: a, reason: from getter */
        public final boolean getMetaDeeplink() {
            return this.metaDeeplink;
        }

        /* renamed from: b, reason: from getter */
        public final Boolean getNative() {
            return this.native;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof PriceDetailsOptions)) {
                return false;
            }
            PriceDetailsOptions priceDetailsOptions = (PriceDetailsOptions) other;
            return this.metaDeeplink == priceDetailsOptions.metaDeeplink && Intrinsics.m123810e(this.native, priceDetailsOptions.native);
        }

        public int hashCode() {
            int iHashCode = Boolean.hashCode(this.metaDeeplink) * 31;
            Boolean bool = this.native;
            return iHashCode + (bool == null ? 0 : bool.hashCode());
        }

        @NotNull
        public String toString() {
            return "PriceDetailsOptions(metaDeeplink=" + this.metaDeeplink + ", native=" + this.native + ")";
        }
    }

    /* compiled from: MishopUIPlacardNotification.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lre/c30$h;", "", "", "__typename", "Lre/c30$e;", "onMultiItemProducts", "<init>", "(Ljava/lang/String;Lre/c30$e;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lre/c30$e;", "()Lre/c30$e;", "packages_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: re.c30$h, reason: from toString */
    public static final /* data */ class Products {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final OnMultiItemProducts onMultiItemProducts;

        public Products(@NotNull String __typename, @NotNull OnMultiItemProducts onMultiItemProducts) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(onMultiItemProducts, "onMultiItemProducts");
            this.__typename = __typename;
            this.onMultiItemProducts = onMultiItemProducts;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final OnMultiItemProducts getOnMultiItemProducts() {
            return this.onMultiItemProducts;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String get__typename() {
            return this.__typename;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Products)) {
                return false;
            }
            Products products = (Products) other;
            return Intrinsics.m123810e(this.__typename, products.__typename) && Intrinsics.m123810e(this.onMultiItemProducts, products.onMultiItemProducts);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.onMultiItemProducts.hashCode();
        }

        @NotNull
        public String toString() {
            return "Products(__typename=" + this.__typename + ", onMultiItemProducts=" + this.onMultiItemProducts + ")";
        }
    }

    /* compiled from: MishopUIPlacardNotification.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lre/c30$i;", "", "", "__typename", "Lxw/y2;", "propertyNaturalKey", "<init>", "(Ljava/lang/String;Lxw/y2;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lxw/y2;", "()Lxw/y2;", "packages_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: re.c30$i, reason: from toString */
    public static final /* data */ class Property {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final PropertyNaturalKey propertyNaturalKey;

        public Property(@NotNull String __typename, @NotNull PropertyNaturalKey propertyNaturalKey) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(propertyNaturalKey, "propertyNaturalKey");
            this.__typename = __typename;
            this.propertyNaturalKey = propertyNaturalKey;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final PropertyNaturalKey getPropertyNaturalKey() {
            return this.propertyNaturalKey;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String get__typename() {
            return this.__typename;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Property)) {
                return false;
            }
            Property property = (Property) other;
            return Intrinsics.m123810e(this.__typename, property.__typename) && Intrinsics.m123810e(this.propertyNaturalKey, property.propertyNaturalKey);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.propertyNaturalKey.hashCode();
        }

        @NotNull
        public String toString() {
            return "Property(__typename=" + this.__typename + ", propertyNaturalKey=" + this.propertyNaturalKey + ")";
        }
    }

    /* compiled from: MishopUIPlacardNotification.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\u0014R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0015\u0010\u0017¨\u0006\u0018"}, m122960d2 = {"Lre/c30$j;", "", "Lre/c30$h;", "products", "Lmd0/jc3;", "shoppingPath", "<init>", "(Lre/c30$h;Lmd0/jc3;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lre/c30$h;", "()Lre/c30$h;", "b", "Lmd0/jc3;", "()Lmd0/jc3;", "packages_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: re.c30$j, reason: from toString */
    public static final /* data */ class ShoppedProduct {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final Products products;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final jc3 shoppingPath;

        public ShoppedProduct(@NotNull Products products, @NotNull jc3 shoppingPath) {
            Intrinsics.checkNotNullParameter(products, "products");
            Intrinsics.checkNotNullParameter(shoppingPath, "shoppingPath");
            this.products = products;
            this.shoppingPath = shoppingPath;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final Products getProducts() {
            return this.products;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final jc3 getShoppingPath() {
            return this.shoppingPath;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ShoppedProduct)) {
                return false;
            }
            ShoppedProduct shoppedProduct = (ShoppedProduct) other;
            return Intrinsics.m123810e(this.products, shoppedProduct.products) && this.shoppingPath == shoppedProduct.shoppingPath;
        }

        public int hashCode() {
            return (this.products.hashCode() * 31) + this.shoppingPath.hashCode();
        }

        @NotNull
        public String toString() {
            return "ShoppedProduct(products=" + this.products + ", shoppingPath=" + this.shoppingPath + ")";
        }
    }

    public MishopUIPlacardNotification(String str, @NotNull jb2 placardType, PriceDetailsOptions priceDetailsOptions, @NotNull List<ShoppedProduct> shoppedProducts) {
        Intrinsics.checkNotNullParameter(placardType, "placardType");
        Intrinsics.checkNotNullParameter(shoppedProducts, "shoppedProducts");
        this.multiItemPriceToken = str;
        this.placardType = placardType;
        this.priceDetailsOptions = priceDetailsOptions;
        this.shoppedProducts = shoppedProducts;
    }

    /* renamed from: a, reason: from getter */
    public final String getMultiItemPriceToken() {
        return this.multiItemPriceToken;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final jb2 getPlacardType() {
        return this.placardType;
    }

    /* renamed from: c, reason: from getter */
    public final PriceDetailsOptions getPriceDetailsOptions() {
        return this.priceDetailsOptions;
    }

    @NotNull
    /* renamed from: d */
    public final List<ShoppedProduct> m199636d() {
        return this.shoppedProducts;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MishopUIPlacardNotification)) {
            return false;
        }
        MishopUIPlacardNotification mishopUIPlacardNotification = (MishopUIPlacardNotification) other;
        return Intrinsics.m123810e(this.multiItemPriceToken, mishopUIPlacardNotification.multiItemPriceToken) && this.placardType == mishopUIPlacardNotification.placardType && Intrinsics.m123810e(this.priceDetailsOptions, mishopUIPlacardNotification.priceDetailsOptions) && Intrinsics.m123810e(this.shoppedProducts, mishopUIPlacardNotification.shoppedProducts);
    }

    public int hashCode() {
        String str = this.multiItemPriceToken;
        int iHashCode = (((str == null ? 0 : str.hashCode()) * 31) + this.placardType.hashCode()) * 31;
        PriceDetailsOptions priceDetailsOptions = this.priceDetailsOptions;
        return ((iHashCode + (priceDetailsOptions != null ? priceDetailsOptions.hashCode() : 0)) * 31) + this.shoppedProducts.hashCode();
    }

    @NotNull
    public String toString() {
        return "MishopUIPlacardNotification(multiItemPriceToken=" + this.multiItemPriceToken + ", placardType=" + this.placardType + ", priceDetailsOptions=" + this.priceDetailsOptions + ", shoppedProducts=" + this.shoppedProducts + ")";
    }
}
