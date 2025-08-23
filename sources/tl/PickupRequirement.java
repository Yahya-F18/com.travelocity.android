package tl;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;

/* compiled from: PickupRequirement.kt */
@Metadata(m122959d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0011\b\u0087\b\u0018\u00002\u00020\u0001:\u0003\u001a\u001e\"B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0016\u0010\rR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#¨\u0006$"}, m122960d2 = {"Ltl/p9;", "Lma/m0;", "", "title", "Ltl/p9$a;", "cardRequirement", "Ltl/p9$b;", "licenseRequirement", "Ltl/p9$c;", "pickUpRequirementAnalytics", "<init>", "(Ljava/lang/String;Ltl/p9$a;Ltl/p9$b;Ltl/p9$c;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ljava/lang/String;", "e", "Ltl/p9$a;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ltl/p9$a;", PhoneLaunchActivity.TAG, "Ltl/p9$b;", "b", "()Ltl/p9$b;", "g", "Ltl/p9$c;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Ltl/p9$c;", "cars_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: tl.p9, reason: from toString */
/* loaded from: classes14.dex */
public final /* data */ class PickupRequirement implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final String title;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final CardRequirement cardRequirement;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @NotNull
    public final LicenseRequirement licenseRequirement;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    @NotNull
    public final PickUpRequirementAnalytics pickUpRequirementAnalytics;

    /* compiled from: PickupRequirement.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Ltl/p9$a;", "", "", "__typename", "Ltl/p7;", "cardRequirement", "<init>", "(Ljava/lang/String;Ltl/p7;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Ltl/p7;", "()Ltl/p7;", "cars_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: tl.p9$a, reason: from toString */
    public static final /* data */ class CardRequirement {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final tl.CardRequirement cardRequirement;

        public CardRequirement(@NotNull String __typename, @NotNull tl.CardRequirement cardRequirement) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(cardRequirement, "cardRequirement");
            this.__typename = __typename;
            this.cardRequirement = cardRequirement;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final tl.CardRequirement getCardRequirement() {
            return this.cardRequirement;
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
            if (!(other instanceof CardRequirement)) {
                return false;
            }
            CardRequirement cardRequirement = (CardRequirement) other;
            return Intrinsics.m123810e(this.__typename, cardRequirement.__typename) && Intrinsics.m123810e(this.cardRequirement, cardRequirement.cardRequirement);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.cardRequirement.hashCode();
        }

        @NotNull
        public String toString() {
            return "CardRequirement(__typename=" + this.__typename + ", cardRequirement=" + this.cardRequirement + ")";
        }
    }

    /* compiled from: PickupRequirement.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Ltl/p9$b;", "", "", "__typename", "Ltl/p7;", "cardRequirement", "<init>", "(Ljava/lang/String;Ltl/p7;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Ltl/p7;", "()Ltl/p7;", "cars_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: tl.p9$b, reason: from toString */
    public static final /* data */ class LicenseRequirement {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final tl.CardRequirement cardRequirement;

        public LicenseRequirement(@NotNull String __typename, @NotNull tl.CardRequirement cardRequirement) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(cardRequirement, "cardRequirement");
            this.__typename = __typename;
            this.cardRequirement = cardRequirement;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final tl.CardRequirement getCardRequirement() {
            return this.cardRequirement;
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
            if (!(other instanceof LicenseRequirement)) {
                return false;
            }
            LicenseRequirement licenseRequirement = (LicenseRequirement) other;
            return Intrinsics.m123810e(this.__typename, licenseRequirement.__typename) && Intrinsics.m123810e(this.cardRequirement, licenseRequirement.cardRequirement);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.cardRequirement.hashCode();
        }

        @NotNull
        public String toString() {
            return "LicenseRequirement(__typename=" + this.__typename + ", cardRequirement=" + this.cardRequirement + ")";
        }
    }

    /* compiled from: PickupRequirement.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Ltl/p9$c;", "", "", "__typename", "Ltl/j;", "carAnalytics", "<init>", "(Ljava/lang/String;Ltl/j;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Ltl/j;", "()Ltl/j;", "cars_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: tl.p9$c, reason: from toString */
    public static final /* data */ class PickUpRequirementAnalytics {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final CarAnalytics carAnalytics;

        public PickUpRequirementAnalytics(@NotNull String __typename, @NotNull CarAnalytics carAnalytics) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(carAnalytics, "carAnalytics");
            this.__typename = __typename;
            this.carAnalytics = carAnalytics;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final CarAnalytics getCarAnalytics() {
            return this.carAnalytics;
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
            if (!(other instanceof PickUpRequirementAnalytics)) {
                return false;
            }
            PickUpRequirementAnalytics pickUpRequirementAnalytics = (PickUpRequirementAnalytics) other;
            return Intrinsics.m123810e(this.__typename, pickUpRequirementAnalytics.__typename) && Intrinsics.m123810e(this.carAnalytics, pickUpRequirementAnalytics.carAnalytics);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.carAnalytics.hashCode();
        }

        @NotNull
        public String toString() {
            return "PickUpRequirementAnalytics(__typename=" + this.__typename + ", carAnalytics=" + this.carAnalytics + ")";
        }
    }

    public PickupRequirement(@NotNull String title, @NotNull CardRequirement cardRequirement, @NotNull LicenseRequirement licenseRequirement, @NotNull PickUpRequirementAnalytics pickUpRequirementAnalytics) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(cardRequirement, "cardRequirement");
        Intrinsics.checkNotNullParameter(licenseRequirement, "licenseRequirement");
        Intrinsics.checkNotNullParameter(pickUpRequirementAnalytics, "pickUpRequirementAnalytics");
        this.title = title;
        this.cardRequirement = cardRequirement;
        this.licenseRequirement = licenseRequirement;
        this.pickUpRequirementAnalytics = pickUpRequirementAnalytics;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final CardRequirement getCardRequirement() {
        return this.cardRequirement;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final LicenseRequirement getLicenseRequirement() {
        return this.licenseRequirement;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final PickUpRequirementAnalytics getPickUpRequirementAnalytics() {
        return this.pickUpRequirementAnalytics;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PickupRequirement)) {
            return false;
        }
        PickupRequirement pickupRequirement = (PickupRequirement) other;
        return Intrinsics.m123810e(this.title, pickupRequirement.title) && Intrinsics.m123810e(this.cardRequirement, pickupRequirement.cardRequirement) && Intrinsics.m123810e(this.licenseRequirement, pickupRequirement.licenseRequirement) && Intrinsics.m123810e(this.pickUpRequirementAnalytics, pickupRequirement.pickUpRequirementAnalytics);
    }

    public int hashCode() {
        return (((((this.title.hashCode() * 31) + this.cardRequirement.hashCode()) * 31) + this.licenseRequirement.hashCode()) * 31) + this.pickUpRequirementAnalytics.hashCode();
    }

    @NotNull
    public String toString() {
        return "PickupRequirement(title=" + this.title + ", cardRequirement=" + this.cardRequirement + ", licenseRequirement=" + this.licenseRequirement + ", pickUpRequirementAnalytics=" + this.pickUpRequirementAnalytics + ")";
    }
}
