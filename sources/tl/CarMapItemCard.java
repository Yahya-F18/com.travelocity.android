package tl;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expedia.productdetails.navigation.ProductDetailsNavigationKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import com.google.android.libraries.places.api.model.PlaceTypes;
import ke.Image;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;

/* compiled from: CarMapItemCard.kt */
@Metadata(m122959d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0014\b\u0087\b\u0018\u00002\u00020\u0001:\n\u0018\u001c\u0016\"$ \u001a\u001e%&B-\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0016\u0010\rR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#¨\u0006'"}, m122960d2 = {"Ltl/u1;", "Lma/m0;", "", "__typename", "Ltl/u1$e;", "onCarMapPickupLocationCard", "Ltl/u1$f;", "onCarMapSearchLocationCard", "Ltl/u1$d;", "onCarMapDropOffLocationCard", "<init>", "(Ljava/lang/String;Ltl/u1$e;Ltl/u1$f;Ltl/u1$d;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ljava/lang/String;", "e", "Ltl/u1$e;", "b", "()Ltl/u1$e;", PhoneLaunchActivity.TAG, "Ltl/u1$f;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Ltl/u1$f;", "g", "Ltl/u1$d;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ltl/u1$d;", "j", "h", "i", "cars_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: tl.u1, reason: from toString */
/* loaded from: classes14.dex */
public final /* data */ class CarMapItemCard implements InterfaceC46486m0 {

    /* renamed from: h */
    public static final int f295267h = 8;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final String __typename;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final OnCarMapPickupLocationCard onCarMapPickupLocationCard;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final OnCarMapSearchLocationCard onCarMapSearchLocationCard;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final OnCarMapDropOffLocationCard onCarMapDropOffLocationCard;

    /* compiled from: CarMapItemCard.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Ltl/u1$a;", "", "", "__typename", "Ltl/a;", "carAction", "<init>", "(Ljava/lang/String;Ltl/a;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Ltl/a;", "()Ltl/a;", "cars_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: tl.u1$a, reason: from toString */
    public static final /* data */ class Action {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final CarAction carAction;

        public Action(@NotNull String __typename, @NotNull CarAction carAction) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(carAction, "carAction");
            this.__typename = __typename;
            this.carAction = carAction;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final CarAction getCarAction() {
            return this.carAction;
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
            if (!(other instanceof Action)) {
                return false;
            }
            Action action = (Action) other;
            return Intrinsics.m123810e(this.__typename, action.__typename) && Intrinsics.m123810e(this.carAction, action.carAction);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.carAction.hashCode();
        }

        @NotNull
        public String toString() {
            return "Action(__typename=" + this.__typename + ", carAction=" + this.carAction + ")";
        }
    }

    /* compiled from: CarMapItemCard.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Ltl/u1$b;", "", "", "__typename", "Ltl/r4;", "carPriceDetail", "<init>", "(Ljava/lang/String;Ltl/r4;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Ltl/r4;", "()Ltl/r4;", "cars_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: tl.u1$b, reason: from toString */
    public static final /* data */ class CarPriceDetail {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final tl.CarPriceDetail carPriceDetail;

        public CarPriceDetail(@NotNull String __typename, @NotNull tl.CarPriceDetail carPriceDetail) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(carPriceDetail, "carPriceDetail");
            this.__typename = __typename;
            this.carPriceDetail = carPriceDetail;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final tl.CarPriceDetail getCarPriceDetail() {
            return this.carPriceDetail;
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
            if (!(other instanceof CarPriceDetail)) {
                return false;
            }
            CarPriceDetail carPriceDetail = (CarPriceDetail) other;
            return Intrinsics.m123810e(this.__typename, carPriceDetail.__typename) && Intrinsics.m123810e(this.carPriceDetail, carPriceDetail.carPriceDetail);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.carPriceDetail.hashCode();
        }

        @NotNull
        public String toString() {
            return "CarPriceDetail(__typename=" + this.__typename + ", carPriceDetail=" + this.carPriceDetail + ")";
        }
    }

    /* compiled from: CarMapItemCard.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Ltl/u1$c;", "", "", "__typename", "Ltl/x;", "carDetailContext", "<init>", "(Ljava/lang/String;Ltl/x;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Ltl/x;", "()Ltl/x;", "cars_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: tl.u1$c, reason: from toString */
    public static final /* data */ class DetailsContext {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final CarDetailContext carDetailContext;

        public DetailsContext(@NotNull String __typename, @NotNull CarDetailContext carDetailContext) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(carDetailContext, "carDetailContext");
            this.__typename = __typename;
            this.carDetailContext = carDetailContext;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final CarDetailContext getCarDetailContext() {
            return this.carDetailContext;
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
            if (!(other instanceof DetailsContext)) {
                return false;
            }
            DetailsContext detailsContext = (DetailsContext) other;
            return Intrinsics.m123810e(this.__typename, detailsContext.__typename) && Intrinsics.m123810e(this.carDetailContext, detailsContext.carDetailContext);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.carDetailContext.hashCode();
        }

        @NotNull
        public String toString() {
            return "DetailsContext(__typename=" + this.__typename + ", carDetailContext=" + this.carDetailContext + ")";
        }
    }

    /* compiled from: CarMapItemCard.kt */
    @Metadata(m122959d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0014\b\u0087\b\u0018\u00002\u00020\u0001BG\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0002\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\u000b\u001a\u00020\u0002\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000e\u001a\u00020\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u001a\u0010\u0018\u001a\u00020\u00172\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0018\u0010\u0019R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001a\u0010\u0012R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001c\u0010\u001eR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b\u001f\u0010!R\u0017\u0010\b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\"\u0010\u001b\u001a\u0004\b\"\u0010\u0012R\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b#\u0010%R\u0017\u0010\u000b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b&\u0010\u001b\u001a\u0004\b&\u0010\u0012R\u0017\u0010\r\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b'\u0010)R\u0017\u0010\u000e\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b*\u0010\u001b\u001a\u0004\b*\u0010\u0012¨\u0006+"}, m122960d2 = {"Ltl/u1$d;", "", "", PlaceTypes.ADDRESS, "Ltl/u1$b;", "carPriceDetail", "Ltl/u1$c;", "detailsContext", "distance", "Ltl/u1$h;", "selectButton", "superlative", "Ltl/u1$i;", "vendorImage", "vendorLocationId", "<init>", "(Ljava/lang/String;Ltl/u1$b;Ltl/u1$c;Ljava/lang/String;Ltl/u1$h;Ljava/lang/String;Ltl/u1$i;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Ltl/u1$b;", "()Ltl/u1$b;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Ltl/u1$c;", "()Ltl/u1$c;", "d", "e", "Ltl/u1$h;", "()Ltl/u1$h;", PhoneLaunchActivity.TAG, "g", "Ltl/u1$i;", "()Ltl/u1$i;", "h", "cars_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: tl.u1$d, reason: from toString */
    public static final /* data */ class OnCarMapDropOffLocationCard {

        /* renamed from: i */
        public static final int f295278i = 8;

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String address;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final CarPriceDetail carPriceDetail;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final DetailsContext detailsContext;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        @NotNull
        public final String distance;

        /* renamed from: e, reason: from kotlin metadata and from toString */
        @NotNull
        public final SelectButton selectButton;

        /* renamed from: f, reason: from kotlin metadata and from toString */
        @NotNull
        public final String superlative;

        /* renamed from: g, reason: from kotlin metadata and from toString */
        @NotNull
        public final VendorImage1 vendorImage;

        /* renamed from: h, reason: from kotlin metadata and from toString */
        @NotNull
        public final String vendorLocationId;

        public OnCarMapDropOffLocationCard(@NotNull String address, @NotNull CarPriceDetail carPriceDetail, @NotNull DetailsContext detailsContext, @NotNull String distance, @NotNull SelectButton selectButton, @NotNull String superlative, @NotNull VendorImage1 vendorImage, @NotNull String vendorLocationId) {
            Intrinsics.checkNotNullParameter(address, "address");
            Intrinsics.checkNotNullParameter(carPriceDetail, "carPriceDetail");
            Intrinsics.checkNotNullParameter(detailsContext, "detailsContext");
            Intrinsics.checkNotNullParameter(distance, "distance");
            Intrinsics.checkNotNullParameter(selectButton, "selectButton");
            Intrinsics.checkNotNullParameter(superlative, "superlative");
            Intrinsics.checkNotNullParameter(vendorImage, "vendorImage");
            Intrinsics.checkNotNullParameter(vendorLocationId, "vendorLocationId");
            this.address = address;
            this.carPriceDetail = carPriceDetail;
            this.detailsContext = detailsContext;
            this.distance = distance;
            this.selectButton = selectButton;
            this.superlative = superlative;
            this.vendorImage = vendorImage;
            this.vendorLocationId = vendorLocationId;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final String getAddress() {
            return this.address;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final CarPriceDetail getCarPriceDetail() {
            return this.carPriceDetail;
        }

        @NotNull
        /* renamed from: c, reason: from getter */
        public final DetailsContext getDetailsContext() {
            return this.detailsContext;
        }

        @NotNull
        /* renamed from: d, reason: from getter */
        public final String getDistance() {
            return this.distance;
        }

        @NotNull
        /* renamed from: e, reason: from getter */
        public final SelectButton getSelectButton() {
            return this.selectButton;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof OnCarMapDropOffLocationCard)) {
                return false;
            }
            OnCarMapDropOffLocationCard onCarMapDropOffLocationCard = (OnCarMapDropOffLocationCard) other;
            return Intrinsics.m123810e(this.address, onCarMapDropOffLocationCard.address) && Intrinsics.m123810e(this.carPriceDetail, onCarMapDropOffLocationCard.carPriceDetail) && Intrinsics.m123810e(this.detailsContext, onCarMapDropOffLocationCard.detailsContext) && Intrinsics.m123810e(this.distance, onCarMapDropOffLocationCard.distance) && Intrinsics.m123810e(this.selectButton, onCarMapDropOffLocationCard.selectButton) && Intrinsics.m123810e(this.superlative, onCarMapDropOffLocationCard.superlative) && Intrinsics.m123810e(this.vendorImage, onCarMapDropOffLocationCard.vendorImage) && Intrinsics.m123810e(this.vendorLocationId, onCarMapDropOffLocationCard.vendorLocationId);
        }

        @NotNull
        /* renamed from: f, reason: from getter */
        public final String getSuperlative() {
            return this.superlative;
        }

        @NotNull
        /* renamed from: g, reason: from getter */
        public final VendorImage1 getVendorImage() {
            return this.vendorImage;
        }

        @NotNull
        /* renamed from: h, reason: from getter */
        public final String getVendorLocationId() {
            return this.vendorLocationId;
        }

        public int hashCode() {
            return (((((((((((((this.address.hashCode() * 31) + this.carPriceDetail.hashCode()) * 31) + this.detailsContext.hashCode()) * 31) + this.distance.hashCode()) * 31) + this.selectButton.hashCode()) * 31) + this.superlative.hashCode()) * 31) + this.vendorImage.hashCode()) * 31) + this.vendorLocationId.hashCode();
        }

        @NotNull
        public String toString() {
            return "OnCarMapDropOffLocationCard(address=" + this.address + ", carPriceDetail=" + this.carPriceDetail + ", detailsContext=" + this.detailsContext + ", distance=" + this.distance + ", selectButton=" + this.selectButton + ", superlative=" + this.superlative + ", vendorImage=" + this.vendorImage + ", vendorLocationId=" + this.vendorLocationId + ")";
        }
    }

    /* compiled from: CarMapItemCard.kt */
    @Metadata(m122959d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0013\b\u0087\b\u0018\u00002\u00020\u0001BO\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0002\u0012\u0006\u0010\t\u001a\u00020\u0002\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\f\u001a\u00020\u0002\u0012\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u001a\u0010\u0018\u001a\u00020\u00172\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0018\u0010\u0019R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u0012R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001a\u0010\u001fR\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b \u0010\u001b\u001a\u0004\b\u001d\u0010\u0012R\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b!\u0010\u001b\u001a\u0004\b \u0010\u0012R\u0017\u0010\b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\"\u0010\u001b\u001a\u0004\b\"\u0010\u0012R\u0017\u0010\t\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b#\u0010\u001b\u001a\u0004\b#\u0010\u0012R\u0017\u0010\u000b\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b$\u0010&R\u0017\u0010\f\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b'\u0010\u001b\u001a\u0004\b'\u0010\u0012R\u0017\u0010\u000e\u001a\u00020\r8\u0006¢\u0006\f\n\u0004\b\u001c\u0010(\u001a\u0004\b!\u0010)¨\u0006*"}, m122960d2 = {"Ltl/u1$e;", "", "", "__typename", "Ltl/u1$a;", "action", PlaceTypes.ADDRESS, "distance", "seeCarsButtonText", "superlative", "Ltl/u1$j;", "vendorImage", "vendorLocationId", "Ltl/u1$g;", "priceSummary", "<init>", "(Ljava/lang/String;Ltl/u1$a;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ltl/u1$j;Ljava/lang/String;Ltl/u1$g;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "i", "b", "Ltl/u1$a;", "()Ltl/u1$a;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "d", "e", PhoneLaunchActivity.TAG, "g", "Ltl/u1$j;", "()Ltl/u1$j;", "h", "Ltl/u1$g;", "()Ltl/u1$g;", "cars_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: tl.u1$e, reason: from toString */
    public static final /* data */ class OnCarMapPickupLocationCard {

        /* renamed from: j */
        public static final int f295287j = 8;

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final Action action;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final String address;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        @NotNull
        public final String distance;

        /* renamed from: e, reason: from kotlin metadata and from toString */
        @NotNull
        public final String seeCarsButtonText;

        /* renamed from: f, reason: from kotlin metadata and from toString */
        @NotNull
        public final String superlative;

        /* renamed from: g, reason: from kotlin metadata and from toString */
        @NotNull
        public final VendorImage vendorImage;

        /* renamed from: h, reason: from kotlin metadata and from toString */
        @NotNull
        public final String vendorLocationId;

        /* renamed from: i, reason: from kotlin metadata and from toString */
        @NotNull
        public final PriceSummary priceSummary;

        public OnCarMapPickupLocationCard(@NotNull String __typename, @NotNull Action action, @NotNull String address, @NotNull String distance, @NotNull String seeCarsButtonText, @NotNull String superlative, @NotNull VendorImage vendorImage, @NotNull String vendorLocationId, @NotNull PriceSummary priceSummary) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(action, "action");
            Intrinsics.checkNotNullParameter(address, "address");
            Intrinsics.checkNotNullParameter(distance, "distance");
            Intrinsics.checkNotNullParameter(seeCarsButtonText, "seeCarsButtonText");
            Intrinsics.checkNotNullParameter(superlative, "superlative");
            Intrinsics.checkNotNullParameter(vendorImage, "vendorImage");
            Intrinsics.checkNotNullParameter(vendorLocationId, "vendorLocationId");
            Intrinsics.checkNotNullParameter(priceSummary, "priceSummary");
            this.__typename = __typename;
            this.action = action;
            this.address = address;
            this.distance = distance;
            this.seeCarsButtonText = seeCarsButtonText;
            this.superlative = superlative;
            this.vendorImage = vendorImage;
            this.vendorLocationId = vendorLocationId;
            this.priceSummary = priceSummary;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final Action getAction() {
            return this.action;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String getAddress() {
            return this.address;
        }

        @NotNull
        /* renamed from: c, reason: from getter */
        public final String getDistance() {
            return this.distance;
        }

        @NotNull
        /* renamed from: d, reason: from getter */
        public final PriceSummary getPriceSummary() {
            return this.priceSummary;
        }

        @NotNull
        /* renamed from: e, reason: from getter */
        public final String getSeeCarsButtonText() {
            return this.seeCarsButtonText;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof OnCarMapPickupLocationCard)) {
                return false;
            }
            OnCarMapPickupLocationCard onCarMapPickupLocationCard = (OnCarMapPickupLocationCard) other;
            return Intrinsics.m123810e(this.__typename, onCarMapPickupLocationCard.__typename) && Intrinsics.m123810e(this.action, onCarMapPickupLocationCard.action) && Intrinsics.m123810e(this.address, onCarMapPickupLocationCard.address) && Intrinsics.m123810e(this.distance, onCarMapPickupLocationCard.distance) && Intrinsics.m123810e(this.seeCarsButtonText, onCarMapPickupLocationCard.seeCarsButtonText) && Intrinsics.m123810e(this.superlative, onCarMapPickupLocationCard.superlative) && Intrinsics.m123810e(this.vendorImage, onCarMapPickupLocationCard.vendorImage) && Intrinsics.m123810e(this.vendorLocationId, onCarMapPickupLocationCard.vendorLocationId) && Intrinsics.m123810e(this.priceSummary, onCarMapPickupLocationCard.priceSummary);
        }

        @NotNull
        /* renamed from: f, reason: from getter */
        public final String getSuperlative() {
            return this.superlative;
        }

        @NotNull
        /* renamed from: g, reason: from getter */
        public final VendorImage getVendorImage() {
            return this.vendorImage;
        }

        @NotNull
        /* renamed from: h, reason: from getter */
        public final String getVendorLocationId() {
            return this.vendorLocationId;
        }

        public int hashCode() {
            return (((((((((((((((this.__typename.hashCode() * 31) + this.action.hashCode()) * 31) + this.address.hashCode()) * 31) + this.distance.hashCode()) * 31) + this.seeCarsButtonText.hashCode()) * 31) + this.superlative.hashCode()) * 31) + this.vendorImage.hashCode()) * 31) + this.vendorLocationId.hashCode()) * 31) + this.priceSummary.hashCode();
        }

        @NotNull
        /* renamed from: i, reason: from getter */
        public final String get__typename() {
            return this.__typename;
        }

        @NotNull
        public String toString() {
            return "OnCarMapPickupLocationCard(__typename=" + this.__typename + ", action=" + this.action + ", address=" + this.address + ", distance=" + this.distance + ", seeCarsButtonText=" + this.seeCarsButtonText + ", superlative=" + this.superlative + ", vendorImage=" + this.vendorImage + ", vendorLocationId=" + this.vendorLocationId + ", priceSummary=" + this.priceSummary + ")";
        }
    }

    /* compiled from: CarMapItemCard.kt */
    @Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0012\u001a\u0004\b\u0011\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0012\u001a\u0004\b\u0014\u0010\t¨\u0006\u0015"}, m122960d2 = {"Ltl/u1$f;", "", "", "__typename", TextNodeElement.JSON_PROPERTY_TEXT, "title", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "b", "cars_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: tl.u1$f, reason: from toString */
    public static final /* data */ class OnCarMapSearchLocationCard {

        /* renamed from: d */
        public static final int f295297d = 0;

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final String text;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final String title;

        public OnCarMapSearchLocationCard(@NotNull String __typename, @NotNull String text, @NotNull String title) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(text, "text");
            Intrinsics.checkNotNullParameter(title, "title");
            this.__typename = __typename;
            this.text = text;
            this.title = title;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final String getText() {
            return this.text;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String getTitle() {
            return this.title;
        }

        @NotNull
        /* renamed from: c, reason: from getter */
        public final String get__typename() {
            return this.__typename;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof OnCarMapSearchLocationCard)) {
                return false;
            }
            OnCarMapSearchLocationCard onCarMapSearchLocationCard = (OnCarMapSearchLocationCard) other;
            return Intrinsics.m123810e(this.__typename, onCarMapSearchLocationCard.__typename) && Intrinsics.m123810e(this.text, onCarMapSearchLocationCard.text) && Intrinsics.m123810e(this.title, onCarMapSearchLocationCard.title);
        }

        public int hashCode() {
            return (((this.__typename.hashCode() * 31) + this.text.hashCode()) * 31) + this.title.hashCode();
        }

        @NotNull
        public String toString() {
            return "OnCarMapSearchLocationCard(__typename=" + this.__typename + ", text=" + this.text + ", title=" + this.title + ")";
        }
    }

    /* compiled from: CarMapItemCard.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Ltl/u1$g;", "", "", "__typename", "Ltl/c9;", "offerPriceSummary", "<init>", "(Ljava/lang/String;Ltl/c9;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Ltl/c9;", "()Ltl/c9;", "cars_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: tl.u1$g, reason: from toString */
    public static final /* data */ class PriceSummary {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final OfferPriceSummary offerPriceSummary;

        public PriceSummary(@NotNull String __typename, @NotNull OfferPriceSummary offerPriceSummary) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(offerPriceSummary, "offerPriceSummary");
            this.__typename = __typename;
            this.offerPriceSummary = offerPriceSummary;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final OfferPriceSummary getOfferPriceSummary() {
            return this.offerPriceSummary;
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
            if (!(other instanceof PriceSummary)) {
                return false;
            }
            PriceSummary priceSummary = (PriceSummary) other;
            return Intrinsics.m123810e(this.__typename, priceSummary.__typename) && Intrinsics.m123810e(this.offerPriceSummary, priceSummary.offerPriceSummary);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.offerPriceSummary.hashCode();
        }

        @NotNull
        public String toString() {
            return "PriceSummary(__typename=" + this.__typename + ", offerPriceSummary=" + this.offerPriceSummary + ")";
        }
    }

    /* compiled from: CarMapItemCard.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Ltl/u1$h;", "", "", "__typename", "Ltl/d;", "carActionableItem", "<init>", "(Ljava/lang/String;Ltl/d;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Ltl/d;", "()Ltl/d;", "cars_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: tl.u1$h, reason: from toString */
    public static final /* data */ class SelectButton {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final CarActionableItem carActionableItem;

        public SelectButton(@NotNull String __typename, @NotNull CarActionableItem carActionableItem) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(carActionableItem, "carActionableItem");
            this.__typename = __typename;
            this.carActionableItem = carActionableItem;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final CarActionableItem getCarActionableItem() {
            return this.carActionableItem;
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
            if (!(other instanceof SelectButton)) {
                return false;
            }
            SelectButton selectButton = (SelectButton) other;
            return Intrinsics.m123810e(this.__typename, selectButton.__typename) && Intrinsics.m123810e(this.carActionableItem, selectButton.carActionableItem);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.carActionableItem.hashCode();
        }

        @NotNull
        public String toString() {
            return "SelectButton(__typename=" + this.__typename + ", carActionableItem=" + this.carActionableItem + ")";
        }
    }

    /* compiled from: CarMapItemCard.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Ltl/u1$i;", "", "", "__typename", "Lke/c2;", ProductDetailsNavigationKt.PRODUCT_DETAILS_IMAGE_ARG, "<init>", "(Ljava/lang/String;Lke/c2;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lke/c2;", "()Lke/c2;", "cars_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: tl.u1$i, reason: from toString */
    public static final /* data */ class VendorImage1 {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final Image image;

        public VendorImage1(@NotNull String __typename, @NotNull Image image) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(image, "image");
            this.__typename = __typename;
            this.image = image;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final Image getImage() {
            return this.image;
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
            if (!(other instanceof VendorImage1)) {
                return false;
            }
            VendorImage1 vendorImage1 = (VendorImage1) other;
            return Intrinsics.m123810e(this.__typename, vendorImage1.__typename) && Intrinsics.m123810e(this.image, vendorImage1.image);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.image.hashCode();
        }

        @NotNull
        public String toString() {
            return "VendorImage1(__typename=" + this.__typename + ", image=" + this.image + ")";
        }
    }

    /* compiled from: CarMapItemCard.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Ltl/u1$j;", "", "", "__typename", "Lke/c2;", ProductDetailsNavigationKt.PRODUCT_DETAILS_IMAGE_ARG, "<init>", "(Ljava/lang/String;Lke/c2;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lke/c2;", "()Lke/c2;", "cars_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: tl.u1$j, reason: from toString */
    public static final /* data */ class VendorImage {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final Image image;

        public VendorImage(@NotNull String __typename, @NotNull Image image) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(image, "image");
            this.__typename = __typename;
            this.image = image;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final Image getImage() {
            return this.image;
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
            if (!(other instanceof VendorImage)) {
                return false;
            }
            VendorImage vendorImage = (VendorImage) other;
            return Intrinsics.m123810e(this.__typename, vendorImage.__typename) && Intrinsics.m123810e(this.image, vendorImage.image);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.image.hashCode();
        }

        @NotNull
        public String toString() {
            return "VendorImage(__typename=" + this.__typename + ", image=" + this.image + ")";
        }
    }

    public CarMapItemCard(@NotNull String __typename, OnCarMapPickupLocationCard onCarMapPickupLocationCard, OnCarMapSearchLocationCard onCarMapSearchLocationCard, OnCarMapDropOffLocationCard onCarMapDropOffLocationCard) {
        Intrinsics.checkNotNullParameter(__typename, "__typename");
        this.__typename = __typename;
        this.onCarMapPickupLocationCard = onCarMapPickupLocationCard;
        this.onCarMapSearchLocationCard = onCarMapSearchLocationCard;
        this.onCarMapDropOffLocationCard = onCarMapDropOffLocationCard;
    }

    /* renamed from: a, reason: from getter */
    public final OnCarMapDropOffLocationCard getOnCarMapDropOffLocationCard() {
        return this.onCarMapDropOffLocationCard;
    }

    /* renamed from: b, reason: from getter */
    public final OnCarMapPickupLocationCard getOnCarMapPickupLocationCard() {
        return this.onCarMapPickupLocationCard;
    }

    /* renamed from: c, reason: from getter */
    public final OnCarMapSearchLocationCard getOnCarMapSearchLocationCard() {
        return this.onCarMapSearchLocationCard;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final String get__typename() {
        return this.__typename;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CarMapItemCard)) {
            return false;
        }
        CarMapItemCard carMapItemCard = (CarMapItemCard) other;
        return Intrinsics.m123810e(this.__typename, carMapItemCard.__typename) && Intrinsics.m123810e(this.onCarMapPickupLocationCard, carMapItemCard.onCarMapPickupLocationCard) && Intrinsics.m123810e(this.onCarMapSearchLocationCard, carMapItemCard.onCarMapSearchLocationCard) && Intrinsics.m123810e(this.onCarMapDropOffLocationCard, carMapItemCard.onCarMapDropOffLocationCard);
    }

    public int hashCode() {
        int iHashCode = this.__typename.hashCode() * 31;
        OnCarMapPickupLocationCard onCarMapPickupLocationCard = this.onCarMapPickupLocationCard;
        int iHashCode2 = (iHashCode + (onCarMapPickupLocationCard == null ? 0 : onCarMapPickupLocationCard.hashCode())) * 31;
        OnCarMapSearchLocationCard onCarMapSearchLocationCard = this.onCarMapSearchLocationCard;
        int iHashCode3 = (iHashCode2 + (onCarMapSearchLocationCard == null ? 0 : onCarMapSearchLocationCard.hashCode())) * 31;
        OnCarMapDropOffLocationCard onCarMapDropOffLocationCard = this.onCarMapDropOffLocationCard;
        return iHashCode3 + (onCarMapDropOffLocationCard != null ? onCarMapDropOffLocationCard.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "CarMapItemCard(__typename=" + this.__typename + ", onCarMapPickupLocationCard=" + this.onCarMapPickupLocationCard + ", onCarMapSearchLocationCard=" + this.onCarMapSearchLocationCard + ", onCarMapDropOffLocationCard=" + this.onCarMapDropOffLocationCard + ")";
    }
}
