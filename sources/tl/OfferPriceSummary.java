package tl;

import com.expedia.analytics.appsflyer.AppsFlyerConstants;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookings.utils.Constants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.IconElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;

/* compiled from: OfferPriceSummary.kt */
@Metadata(m122959d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b$\b\u0087\b\u0018\u00002\u00020\u0001:\t9!.%(40#,Bu\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e\u0012\u000e\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u0010\u0012\u000e\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u0010\u0012\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0018\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001b\u001a\u00020\u001aHÖ\u0001¢\u0006\u0004\b\u001b\u0010\u001cJ\u001a\u0010\u001f\u001a\u00020\b2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001dHÖ\u0003¢\u0006\u0004\b\u001f\u0010 R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b!\u0010'R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+R\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b,\u0010-\u001a\u0004\b.\u0010/R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b0\u00101\u001a\u0004\b%\u00102R\u0019\u0010\r\u001a\u0004\u0018\u00010\f8\u0006¢\u0006\f\n\u0004\b.\u00103\u001a\u0004\b4\u0010\u0019R\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0006¢\u0006\f\n\u0004\b*\u00105\u001a\u0004\b(\u00106R\u001f\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u00108\u0006¢\u0006\f\n\u0004\b7\u00108\u001a\u0004\b9\u0010:R(\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u00108\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b;\u00108\u0012\u0004\b<\u0010=\u001a\u0004\b,\u0010:R\u0019\u0010\u0015\u001a\u0004\u0018\u00010\u00148\u0006¢\u0006\f\n\u0004\b>\u0010?\u001a\u0004\b0\u0010@¨\u0006A"}, m122960d2 = {"Ltl/c9;", "Lma/m0;", "Ltl/c9$b;", "discountBadge", "Ltl/c9$d;", "lead", "Ltl/c9$i;", "total", "", "strikeThroughFirst", "Ltl/c9$e;", "loyaltyPointsOption", "", Constants.HOTEL_FILTER_ACCESSIBILITY, "Ltl/c9$f;", "paymentInfo", "", "Ltl/c9$a;", "carPriceAdditionalInfo", "priceAdditionalInfo", "Ltl/c9$h;", "reference", "<init>", "(Ltl/c9$b;Ltl/c9$d;Ltl/c9$i;Ljava/lang/Boolean;Ltl/c9$e;Ljava/lang/String;Ltl/c9$f;Ljava/util/List;Ljava/util/List;Ltl/c9$h;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "d", "Ltl/c9$b;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Ltl/c9$b;", "e", "Ltl/c9$d;", "()Ltl/c9$d;", PhoneLaunchActivity.TAG, "Ltl/c9$i;", "j", "()Ltl/c9$i;", "g", "Ljava/lang/Boolean;", "i", "()Ljava/lang/Boolean;", "h", "Ltl/c9$e;", "()Ltl/c9$e;", "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ltl/c9$f;", "()Ltl/c9$f;", "k", "Ljava/util/List;", "b", "()Ljava/util/List;", "l", "getPriceAdditionalInfo$annotations", "()V", "m", "Ltl/c9$h;", "()Ltl/c9$h;", "cars_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: tl.c9, reason: from toString */
/* loaded from: classes14.dex */
public final /* data */ class OfferPriceSummary implements InterfaceC46486m0 {

    /* renamed from: n */
    public static final int f294413n = 8;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final DiscountBadge discountBadge;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final Lead lead;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @NotNull
    public final Total total;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final Boolean strikeThroughFirst;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    public final LoyaltyPointsOption loyaltyPointsOption;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    public final String accessibility;

    /* renamed from: j, reason: from kotlin metadata and from toString */
    public final PaymentInfo paymentInfo;

    /* renamed from: k, reason: from kotlin metadata and from toString */
    public final List<CarPriceAdditionalInfo> carPriceAdditionalInfo;

    /* renamed from: l, reason: from kotlin metadata and from toString */
    public final List<String> priceAdditionalInfo;

    /* renamed from: m, reason: from kotlin metadata and from toString */
    public final Reference reference;

    /* compiled from: OfferPriceSummary.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Ltl/c9$a;", "", "", "__typename", "Ltl/m4;", "carPriceAdditionalInfo", "<init>", "(Ljava/lang/String;Ltl/m4;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Ltl/m4;", "()Ltl/m4;", "cars_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: tl.c9$a, reason: from toString */
    public static final /* data */ class CarPriceAdditionalInfo {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final tl.CarPriceAdditionalInfo carPriceAdditionalInfo;

        public CarPriceAdditionalInfo(@NotNull String __typename, @NotNull tl.CarPriceAdditionalInfo carPriceAdditionalInfo) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(carPriceAdditionalInfo, "carPriceAdditionalInfo");
            this.__typename = __typename;
            this.carPriceAdditionalInfo = carPriceAdditionalInfo;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final tl.CarPriceAdditionalInfo getCarPriceAdditionalInfo() {
            return this.carPriceAdditionalInfo;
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
            if (!(other instanceof CarPriceAdditionalInfo)) {
                return false;
            }
            CarPriceAdditionalInfo carPriceAdditionalInfo = (CarPriceAdditionalInfo) other;
            return Intrinsics.m123810e(this.__typename, carPriceAdditionalInfo.__typename) && Intrinsics.m123810e(this.carPriceAdditionalInfo, carPriceAdditionalInfo.carPriceAdditionalInfo);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.carPriceAdditionalInfo.hashCode();
        }

        @NotNull
        public String toString() {
            return "CarPriceAdditionalInfo(__typename=" + this.__typename + ", carPriceAdditionalInfo=" + this.carPriceAdditionalInfo + ")";
        }
    }

    /* compiled from: OfferPriceSummary.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Ltl/c9$b;", "", "", "__typename", "Ltl/x2;", "carOfferBadge", "<init>", "(Ljava/lang/String;Ltl/x2;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Ltl/x2;", "()Ltl/x2;", "cars_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: tl.c9$b, reason: from toString */
    public static final /* data */ class DiscountBadge {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final CarOfferBadge carOfferBadge;

        public DiscountBadge(@NotNull String __typename, @NotNull CarOfferBadge carOfferBadge) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(carOfferBadge, "carOfferBadge");
            this.__typename = __typename;
            this.carOfferBadge = carOfferBadge;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final CarOfferBadge getCarOfferBadge() {
            return this.carOfferBadge;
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
            if (!(other instanceof DiscountBadge)) {
                return false;
            }
            DiscountBadge discountBadge = (DiscountBadge) other;
            return Intrinsics.m123810e(this.__typename, discountBadge.__typename) && Intrinsics.m123810e(this.carOfferBadge, discountBadge.carOfferBadge);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.carOfferBadge.hashCode();
        }

        @NotNull
        public String toString() {
            return "DiscountBadge(__typename=" + this.__typename + ", carOfferBadge=" + this.carOfferBadge + ")";
        }
    }

    /* compiled from: OfferPriceSummary.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Ltl/c9$c;", "", "", "__typename", "Lcom/bex/graphqlmodels/egds/fragment/Icon;", IconElement.JSON_PROPERTY_ICON, "<init>", "(Ljava/lang/String;Lcom/bex/graphqlmodels/egds/fragment/Icon;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lcom/bex/graphqlmodels/egds/fragment/Icon;", "()Lcom/bex/graphqlmodels/egds/fragment/Icon;", "cars_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: tl.c9$c, reason: from toString */
    public static final /* data */ class Icon {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final com.bex.graphqlmodels.egds.fragment.Icon icon;

        public Icon(@NotNull String __typename, @NotNull com.bex.graphqlmodels.egds.fragment.Icon icon) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(icon, "icon");
            this.__typename = __typename;
            this.icon = icon;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final com.bex.graphqlmodels.egds.fragment.Icon getIcon() {
            return this.icon;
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
            if (!(other instanceof Icon)) {
                return false;
            }
            Icon icon = (Icon) other;
            return Intrinsics.m123810e(this.__typename, icon.__typename) && Intrinsics.m123810e(this.icon, icon.icon);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.icon.hashCode();
        }

        @NotNull
        public String toString() {
            return "Icon(__typename=" + this.__typename + ", icon=" + this.icon + ")";
        }
    }

    /* compiled from: OfferPriceSummary.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Ltl/c9$d;", "", "", "__typename", "Ltl/t4;", "carPriceInfo", "<init>", "(Ljava/lang/String;Ltl/t4;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Ltl/t4;", "()Ltl/t4;", "cars_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: tl.c9$d, reason: from toString */
    public static final /* data */ class Lead {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final CarPriceInfo carPriceInfo;

        public Lead(@NotNull String __typename, @NotNull CarPriceInfo carPriceInfo) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(carPriceInfo, "carPriceInfo");
            this.__typename = __typename;
            this.carPriceInfo = carPriceInfo;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final CarPriceInfo getCarPriceInfo() {
            return this.carPriceInfo;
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
            if (!(other instanceof Lead)) {
                return false;
            }
            Lead lead = (Lead) other;
            return Intrinsics.m123810e(this.__typename, lead.__typename) && Intrinsics.m123810e(this.carPriceInfo, lead.carPriceInfo);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.carPriceInfo.hashCode();
        }

        @NotNull
        public String toString() {
            return "Lead(__typename=" + this.__typename + ", carPriceInfo=" + this.carPriceInfo + ")";
        }
    }

    /* compiled from: OfferPriceSummary.kt */
    @Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\f\b\u0087\b\u0018\u00002\u00020\u0001B!\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u000f\u001a\u00020\u00052\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\nR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0012\u001a\u0004\b\u0013\u0010\nR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0014\u0010\u0016¨\u0006\u0017"}, m122960d2 = {"Ltl/c9$e;", "", "", "formattedPoints", "leadingCaption", "", "pointsFirst", "<init>", "(Ljava/lang/String;Ljava/lang/String;Z)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Z", "()Z", "cars_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: tl.c9$e, reason: from toString */
    public static final /* data */ class LoyaltyPointsOption {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final String formattedPoints;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final String leadingCaption;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final boolean pointsFirst;

        public LoyaltyPointsOption(String str, @NotNull String leadingCaption, boolean z14) {
            Intrinsics.checkNotNullParameter(leadingCaption, "leadingCaption");
            this.formattedPoints = str;
            this.leadingCaption = leadingCaption;
            this.pointsFirst = z14;
        }

        /* renamed from: a, reason: from getter */
        public final String getFormattedPoints() {
            return this.formattedPoints;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String getLeadingCaption() {
            return this.leadingCaption;
        }

        /* renamed from: c, reason: from getter */
        public final boolean getPointsFirst() {
            return this.pointsFirst;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof LoyaltyPointsOption)) {
                return false;
            }
            LoyaltyPointsOption loyaltyPointsOption = (LoyaltyPointsOption) other;
            return Intrinsics.m123810e(this.formattedPoints, loyaltyPointsOption.formattedPoints) && Intrinsics.m123810e(this.leadingCaption, loyaltyPointsOption.leadingCaption) && this.pointsFirst == loyaltyPointsOption.pointsFirst;
        }

        public int hashCode() {
            String str = this.formattedPoints;
            return ((((str == null ? 0 : str.hashCode()) * 31) + this.leadingCaption.hashCode()) * 31) + Boolean.hashCode(this.pointsFirst);
        }

        @NotNull
        public String toString() {
            return "LoyaltyPointsOption(formattedPoints=" + this.formattedPoints + ", leadingCaption=" + this.leadingCaption + ", pointsFirst=" + this.pointsFirst + ")";
        }
    }

    /* compiled from: OfferPriceSummary.kt */
    @Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0087\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0017\u001a\u0004\b\u0018\u0010\u000bR\u001f\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u0013\u0010\u001a¨\u0006\u001b"}, m122960d2 = {"Ltl/c9$f;", "", "Ltl/c9$c;", IconElement.JSON_PROPERTY_ICON, "", TextNodeElement.JSON_PROPERTY_TEXT, "", "additionalPaymentInfo", "<init>", "(Ltl/c9$c;Ljava/lang/String;Ljava/util/List;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ltl/c9$c;", "b", "()Ltl/c9$c;", "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Ljava/util/List;", "()Ljava/util/List;", "cars_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: tl.c9$f, reason: from toString */
    public static final /* data */ class PaymentInfo {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final Icon icon;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final String text;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final List<String> additionalPaymentInfo;

        public PaymentInfo(@NotNull Icon icon, @NotNull String text, List<String> list) {
            Intrinsics.checkNotNullParameter(icon, "icon");
            Intrinsics.checkNotNullParameter(text, "text");
            this.icon = icon;
            this.text = text;
            this.additionalPaymentInfo = list;
        }

        /* renamed from: a */
        public final List<String> m229727a() {
            return this.additionalPaymentInfo;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final Icon getIcon() {
            return this.icon;
        }

        @NotNull
        /* renamed from: c, reason: from getter */
        public final String getText() {
            return this.text;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof PaymentInfo)) {
                return false;
            }
            PaymentInfo paymentInfo = (PaymentInfo) other;
            return Intrinsics.m123810e(this.icon, paymentInfo.icon) && Intrinsics.m123810e(this.text, paymentInfo.text) && Intrinsics.m123810e(this.additionalPaymentInfo, paymentInfo.additionalPaymentInfo);
        }

        public int hashCode() {
            int iHashCode = ((this.icon.hashCode() * 31) + this.text.hashCode()) * 31;
            List<String> list = this.additionalPaymentInfo;
            return iHashCode + (list == null ? 0 : list.hashCode());
        }

        @NotNull
        public String toString() {
            return "PaymentInfo(icon=" + this.icon + ", text=" + this.text + ", additionalPaymentInfo=" + this.additionalPaymentInfo + ")";
        }
    }

    /* compiled from: OfferPriceSummary.kt */
    @Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\r\u0010\u000eR \u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u000f\u0010\u0010\u0012\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u000f\u0010\u0007¨\u0006\u0013"}, m122960d2 = {"Ltl/c9$g;", "", "", "formatted", "<init>", "(Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "getFormatted$annotations", "()V", "cars_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: tl.c9$g, reason: from toString */
    public static final /* data */ class Price {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String formatted;

        public Price(@NotNull String formatted) {
            Intrinsics.checkNotNullParameter(formatted, "formatted");
            this.formatted = formatted;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final String getFormatted() {
            return this.formatted;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Price) && Intrinsics.m123810e(this.formatted, ((Price) other).formatted);
        }

        public int hashCode() {
            return this.formatted.hashCode();
        }

        @NotNull
        public String toString() {
            return "Price(formatted=" + this.formatted + ")";
        }
    }

    /* compiled from: OfferPriceSummary.kt */
    @Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u0012¨\u0006\u0013"}, m122960d2 = {"Ltl/c9$h;", "", "Ltl/c9$g;", AppsFlyerConstants.PRICE, "<init>", "(Ltl/c9$g;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ltl/c9$g;", "()Ltl/c9$g;", "cars_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: tl.c9$h, reason: from toString */
    public static final /* data */ class Reference {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final Price price;

        public Reference(@NotNull Price price) {
            Intrinsics.checkNotNullParameter(price, "price");
            this.price = price;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final Price getPrice() {
            return this.price;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Reference) && Intrinsics.m123810e(this.price, ((Reference) other).price);
        }

        public int hashCode() {
            return this.price.hashCode();
        }

        @NotNull
        public String toString() {
            return "Reference(price=" + this.price + ")";
        }
    }

    /* compiled from: OfferPriceSummary.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Ltl/c9$i;", "", "", "__typename", "Ltl/t4;", "carPriceInfo", "<init>", "(Ljava/lang/String;Ltl/t4;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Ltl/t4;", "()Ltl/t4;", "cars_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: tl.c9$i, reason: from toString */
    public static final /* data */ class Total {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final CarPriceInfo carPriceInfo;

        public Total(@NotNull String __typename, @NotNull CarPriceInfo carPriceInfo) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(carPriceInfo, "carPriceInfo");
            this.__typename = __typename;
            this.carPriceInfo = carPriceInfo;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final CarPriceInfo getCarPriceInfo() {
            return this.carPriceInfo;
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
            if (!(other instanceof Total)) {
                return false;
            }
            Total total = (Total) other;
            return Intrinsics.m123810e(this.__typename, total.__typename) && Intrinsics.m123810e(this.carPriceInfo, total.carPriceInfo);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.carPriceInfo.hashCode();
        }

        @NotNull
        public String toString() {
            return "Total(__typename=" + this.__typename + ", carPriceInfo=" + this.carPriceInfo + ")";
        }
    }

    public OfferPriceSummary(DiscountBadge discountBadge, Lead lead, @NotNull Total total, Boolean bool, LoyaltyPointsOption loyaltyPointsOption, String str, PaymentInfo paymentInfo, List<CarPriceAdditionalInfo> list, List<String> list2, Reference reference) {
        Intrinsics.checkNotNullParameter(total, "total");
        this.discountBadge = discountBadge;
        this.lead = lead;
        this.total = total;
        this.strikeThroughFirst = bool;
        this.loyaltyPointsOption = loyaltyPointsOption;
        this.accessibility = str;
        this.paymentInfo = paymentInfo;
        this.carPriceAdditionalInfo = list;
        this.priceAdditionalInfo = list2;
        this.reference = reference;
    }

    /* renamed from: a, reason: from getter */
    public final String getAccessibility() {
        return this.accessibility;
    }

    /* renamed from: b */
    public final List<CarPriceAdditionalInfo> m229707b() {
        return this.carPriceAdditionalInfo;
    }

    /* renamed from: c, reason: from getter */
    public final DiscountBadge getDiscountBadge() {
        return this.discountBadge;
    }

    /* renamed from: d, reason: from getter */
    public final Lead getLead() {
        return this.lead;
    }

    /* renamed from: e, reason: from getter */
    public final LoyaltyPointsOption getLoyaltyPointsOption() {
        return this.loyaltyPointsOption;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OfferPriceSummary)) {
            return false;
        }
        OfferPriceSummary offerPriceSummary = (OfferPriceSummary) other;
        return Intrinsics.m123810e(this.discountBadge, offerPriceSummary.discountBadge) && Intrinsics.m123810e(this.lead, offerPriceSummary.lead) && Intrinsics.m123810e(this.total, offerPriceSummary.total) && Intrinsics.m123810e(this.strikeThroughFirst, offerPriceSummary.strikeThroughFirst) && Intrinsics.m123810e(this.loyaltyPointsOption, offerPriceSummary.loyaltyPointsOption) && Intrinsics.m123810e(this.accessibility, offerPriceSummary.accessibility) && Intrinsics.m123810e(this.paymentInfo, offerPriceSummary.paymentInfo) && Intrinsics.m123810e(this.carPriceAdditionalInfo, offerPriceSummary.carPriceAdditionalInfo) && Intrinsics.m123810e(this.priceAdditionalInfo, offerPriceSummary.priceAdditionalInfo) && Intrinsics.m123810e(this.reference, offerPriceSummary.reference);
    }

    /* renamed from: f, reason: from getter */
    public final PaymentInfo getPaymentInfo() {
        return this.paymentInfo;
    }

    /* renamed from: g */
    public final List<String> m229712g() {
        return this.priceAdditionalInfo;
    }

    /* renamed from: h, reason: from getter */
    public final Reference getReference() {
        return this.reference;
    }

    public int hashCode() {
        DiscountBadge discountBadge = this.discountBadge;
        int iHashCode = (discountBadge == null ? 0 : discountBadge.hashCode()) * 31;
        Lead lead = this.lead;
        int iHashCode2 = (((iHashCode + (lead == null ? 0 : lead.hashCode())) * 31) + this.total.hashCode()) * 31;
        Boolean bool = this.strikeThroughFirst;
        int iHashCode3 = (iHashCode2 + (bool == null ? 0 : bool.hashCode())) * 31;
        LoyaltyPointsOption loyaltyPointsOption = this.loyaltyPointsOption;
        int iHashCode4 = (iHashCode3 + (loyaltyPointsOption == null ? 0 : loyaltyPointsOption.hashCode())) * 31;
        String str = this.accessibility;
        int iHashCode5 = (iHashCode4 + (str == null ? 0 : str.hashCode())) * 31;
        PaymentInfo paymentInfo = this.paymentInfo;
        int iHashCode6 = (iHashCode5 + (paymentInfo == null ? 0 : paymentInfo.hashCode())) * 31;
        List<CarPriceAdditionalInfo> list = this.carPriceAdditionalInfo;
        int iHashCode7 = (iHashCode6 + (list == null ? 0 : list.hashCode())) * 31;
        List<String> list2 = this.priceAdditionalInfo;
        int iHashCode8 = (iHashCode7 + (list2 == null ? 0 : list2.hashCode())) * 31;
        Reference reference = this.reference;
        return iHashCode8 + (reference != null ? reference.hashCode() : 0);
    }

    /* renamed from: i, reason: from getter */
    public final Boolean getStrikeThroughFirst() {
        return this.strikeThroughFirst;
    }

    @NotNull
    /* renamed from: j, reason: from getter */
    public final Total getTotal() {
        return this.total;
    }

    @NotNull
    public String toString() {
        return "OfferPriceSummary(discountBadge=" + this.discountBadge + ", lead=" + this.lead + ", total=" + this.total + ", strikeThroughFirst=" + this.strikeThroughFirst + ", loyaltyPointsOption=" + this.loyaltyPointsOption + ", accessibility=" + this.accessibility + ", paymentInfo=" + this.paymentInfo + ", carPriceAdditionalInfo=" + this.carPriceAdditionalInfo + ", priceAdditionalInfo=" + this.priceAdditionalInfo + ", reference=" + this.reference + ")";
    }
}
