package o03;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;

/* compiled from: TravelerLoyaltyMembershipInfo.kt */
@Metadata(m122959d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u001f\b\u0086\b\u0018\u00002\u00020\u0001:\u0003 #&Bs\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\t\u001a\u00020\u0007\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\f\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0018\u001a\u00020\u0017HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u001a\u0010\u001c\u001a\u00020\u00072\b\u0010\u001b\u001a\u0004\u0018\u00010\u001aHÖ\u0003¢\u0006\u0004\b\u001c\u0010\u001dR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010\u0016R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b%\u0010\u001f\u001a\u0004\b&\u0010\u0016R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*R\u0017\u0010\t\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b+\u0010,\u001a\u0004\b\u001e\u0010-R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b.\u0010/\u001a\u0004\b!\u00100R\u0019\u0010\r\u001a\u0004\u0018\u00010\f8\u0006¢\u0006\f\n\u0004\b)\u00101\u001a\u0004\b%\u00102R\u0019\u0010\u000e\u001a\u0004\u0018\u00010\f8\u0006¢\u0006\f\n\u0004\b3\u00101\u001a\u0004\b'\u00102R\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b4\u0010\u001f\u001a\u0004\b+\u0010\u0016R\u0019\u0010\u0011\u001a\u0004\u0018\u00010\u00108\u0006¢\u0006\f\n\u0004\b5\u00106\u001a\u0004\b.\u00107R\u0019\u0010\u0012\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b8\u0010(\u001a\u0004\b3\u0010*¨\u00069"}, m122960d2 = {"Lo03/ia;", "Lma/m0;", "", "bookingCurrency", "Lo03/ia$a;", "currentLoyaltyTierCredits", "enrolledInRewardsDate", "", "isAllowedToShopWithPoints", "loyaltyMembershipActive", "Lo03/ia$b;", "loyaltyMonetaryValue", "", "loyaltyPointsAvailable", "loyaltyPointsPending", "membershipTierName", "Lo03/ia$c;", "tierProgressionCredit", "isUserOneKey", "<init>", "(Ljava/lang/String;Lo03/ia$a;Ljava/lang/String;Ljava/lang/Boolean;ZLo03/ia$b;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/String;Lo03/ia$c;Ljava/lang/Boolean;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "d", "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "e", "Lo03/ia$a;", "b", "()Lo03/ia$a;", PhoneLaunchActivity.TAG, PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "g", "Ljava/lang/Boolean;", "j", "()Ljava/lang/Boolean;", "h", "Z", "()Z", "i", "Lo03/ia$b;", "()Lo03/ia$b;", "Ljava/lang/Double;", "()Ljava/lang/Double;", "k", "l", "m", "Lo03/ia$c;", "()Lo03/ia$c;", "n", "networking_release"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: o03.ia, reason: from toString */
/* loaded from: classes3.dex */
public final /* data */ class TravelerLoyaltyMembershipInfo implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final String bookingCurrency;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final CurrentLoyaltyTierCredits currentLoyaltyTierCredits;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final String enrolledInRewardsDate;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final Boolean isAllowedToShopWithPoints;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    public final boolean loyaltyMembershipActive;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    public final LoyaltyMonetaryValue loyaltyMonetaryValue;

    /* renamed from: j, reason: from kotlin metadata and from toString */
    public final Double loyaltyPointsAvailable;

    /* renamed from: k, reason: from kotlin metadata and from toString */
    public final Double loyaltyPointsPending;

    /* renamed from: l, reason: from kotlin metadata and from toString */
    public final String membershipTierName;

    /* renamed from: m, reason: from kotlin metadata and from toString */
    public final TierProgressionCredit tierProgressionCredit;

    /* renamed from: n, reason: from kotlin metadata and from toString */
    public final Boolean isUserOneKey;

    /* compiled from: TravelerLoyaltyMembershipInfo.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lo03/ia$a;", "", "", "__typename", "Lo03/aa;", "tierMaintenanceAndProgressCriteria", "<init>", "(Ljava/lang/String;Lo03/aa;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lo03/aa;", "()Lo03/aa;", "networking_release"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: o03.ia$a, reason: from toString */
    public static final /* data */ class CurrentLoyaltyTierCredits {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final TierMaintenanceAndProgressCriteria tierMaintenanceAndProgressCriteria;

        public CurrentLoyaltyTierCredits(@NotNull String __typename, TierMaintenanceAndProgressCriteria tierMaintenanceAndProgressCriteria) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            this.__typename = __typename;
            this.tierMaintenanceAndProgressCriteria = tierMaintenanceAndProgressCriteria;
        }

        /* renamed from: a, reason: from getter */
        public final TierMaintenanceAndProgressCriteria getTierMaintenanceAndProgressCriteria() {
            return this.tierMaintenanceAndProgressCriteria;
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
            if (!(other instanceof CurrentLoyaltyTierCredits)) {
                return false;
            }
            CurrentLoyaltyTierCredits currentLoyaltyTierCredits = (CurrentLoyaltyTierCredits) other;
            return Intrinsics.m123810e(this.__typename, currentLoyaltyTierCredits.__typename) && Intrinsics.m123810e(this.tierMaintenanceAndProgressCriteria, currentLoyaltyTierCredits.tierMaintenanceAndProgressCriteria);
        }

        public int hashCode() {
            int iHashCode = this.__typename.hashCode() * 31;
            TierMaintenanceAndProgressCriteria tierMaintenanceAndProgressCriteria = this.tierMaintenanceAndProgressCriteria;
            return iHashCode + (tierMaintenanceAndProgressCriteria == null ? 0 : tierMaintenanceAndProgressCriteria.hashCode());
        }

        @NotNull
        public String toString() {
            return "CurrentLoyaltyTierCredits(__typename=" + this.__typename + ", tierMaintenanceAndProgressCriteria=" + this.tierMaintenanceAndProgressCriteria + ")";
        }
    }

    /* compiled from: TravelerLoyaltyMembershipInfo.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lo03/ia$b;", "", "", "__typename", "Lo03/ga;", "travelerLoyaltyAmount", "<init>", "(Ljava/lang/String;Lo03/ga;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lo03/ga;", "()Lo03/ga;", "networking_release"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: o03.ia$b, reason: from toString */
    public static final /* data */ class LoyaltyMonetaryValue {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final TravelerLoyaltyAmount travelerLoyaltyAmount;

        public LoyaltyMonetaryValue(@NotNull String __typename, @NotNull TravelerLoyaltyAmount travelerLoyaltyAmount) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(travelerLoyaltyAmount, "travelerLoyaltyAmount");
            this.__typename = __typename;
            this.travelerLoyaltyAmount = travelerLoyaltyAmount;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final TravelerLoyaltyAmount getTravelerLoyaltyAmount() {
            return this.travelerLoyaltyAmount;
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
            if (!(other instanceof LoyaltyMonetaryValue)) {
                return false;
            }
            LoyaltyMonetaryValue loyaltyMonetaryValue = (LoyaltyMonetaryValue) other;
            return Intrinsics.m123810e(this.__typename, loyaltyMonetaryValue.__typename) && Intrinsics.m123810e(this.travelerLoyaltyAmount, loyaltyMonetaryValue.travelerLoyaltyAmount);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.travelerLoyaltyAmount.hashCode();
        }

        @NotNull
        public String toString() {
            return "LoyaltyMonetaryValue(__typename=" + this.__typename + ", travelerLoyaltyAmount=" + this.travelerLoyaltyAmount + ")";
        }
    }

    /* compiled from: TravelerLoyaltyMembershipInfo.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lo03/ia$c;", "", "", "__typename", "Lo03/aa;", "tierMaintenanceAndProgressCriteria", "<init>", "(Ljava/lang/String;Lo03/aa;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lo03/aa;", "()Lo03/aa;", "networking_release"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: o03.ia$c, reason: from toString */
    public static final /* data */ class TierProgressionCredit {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final TierMaintenanceAndProgressCriteria tierMaintenanceAndProgressCriteria;

        public TierProgressionCredit(@NotNull String __typename, TierMaintenanceAndProgressCriteria tierMaintenanceAndProgressCriteria) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            this.__typename = __typename;
            this.tierMaintenanceAndProgressCriteria = tierMaintenanceAndProgressCriteria;
        }

        /* renamed from: a, reason: from getter */
        public final TierMaintenanceAndProgressCriteria getTierMaintenanceAndProgressCriteria() {
            return this.tierMaintenanceAndProgressCriteria;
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
            if (!(other instanceof TierProgressionCredit)) {
                return false;
            }
            TierProgressionCredit tierProgressionCredit = (TierProgressionCredit) other;
            return Intrinsics.m123810e(this.__typename, tierProgressionCredit.__typename) && Intrinsics.m123810e(this.tierMaintenanceAndProgressCriteria, tierProgressionCredit.tierMaintenanceAndProgressCriteria);
        }

        public int hashCode() {
            int iHashCode = this.__typename.hashCode() * 31;
            TierMaintenanceAndProgressCriteria tierMaintenanceAndProgressCriteria = this.tierMaintenanceAndProgressCriteria;
            return iHashCode + (tierMaintenanceAndProgressCriteria == null ? 0 : tierMaintenanceAndProgressCriteria.hashCode());
        }

        @NotNull
        public String toString() {
            return "TierProgressionCredit(__typename=" + this.__typename + ", tierMaintenanceAndProgressCriteria=" + this.tierMaintenanceAndProgressCriteria + ")";
        }
    }

    public TravelerLoyaltyMembershipInfo(String str, CurrentLoyaltyTierCredits currentLoyaltyTierCredits, String str2, Boolean bool, boolean z14, LoyaltyMonetaryValue loyaltyMonetaryValue, Double d14, Double d15, String str3, TierProgressionCredit tierProgressionCredit, Boolean bool2) {
        this.bookingCurrency = str;
        this.currentLoyaltyTierCredits = currentLoyaltyTierCredits;
        this.enrolledInRewardsDate = str2;
        this.isAllowedToShopWithPoints = bool;
        this.loyaltyMembershipActive = z14;
        this.loyaltyMonetaryValue = loyaltyMonetaryValue;
        this.loyaltyPointsAvailable = d14;
        this.loyaltyPointsPending = d15;
        this.membershipTierName = str3;
        this.tierProgressionCredit = tierProgressionCredit;
        this.isUserOneKey = bool2;
    }

    /* renamed from: a, reason: from getter */
    public final String getBookingCurrency() {
        return this.bookingCurrency;
    }

    /* renamed from: b, reason: from getter */
    public final CurrentLoyaltyTierCredits getCurrentLoyaltyTierCredits() {
        return this.currentLoyaltyTierCredits;
    }

    /* renamed from: c, reason: from getter */
    public final String getEnrolledInRewardsDate() {
        return this.enrolledInRewardsDate;
    }

    /* renamed from: d, reason: from getter */
    public final boolean getLoyaltyMembershipActive() {
        return this.loyaltyMembershipActive;
    }

    /* renamed from: e, reason: from getter */
    public final LoyaltyMonetaryValue getLoyaltyMonetaryValue() {
        return this.loyaltyMonetaryValue;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TravelerLoyaltyMembershipInfo)) {
            return false;
        }
        TravelerLoyaltyMembershipInfo travelerLoyaltyMembershipInfo = (TravelerLoyaltyMembershipInfo) other;
        return Intrinsics.m123810e(this.bookingCurrency, travelerLoyaltyMembershipInfo.bookingCurrency) && Intrinsics.m123810e(this.currentLoyaltyTierCredits, travelerLoyaltyMembershipInfo.currentLoyaltyTierCredits) && Intrinsics.m123810e(this.enrolledInRewardsDate, travelerLoyaltyMembershipInfo.enrolledInRewardsDate) && Intrinsics.m123810e(this.isAllowedToShopWithPoints, travelerLoyaltyMembershipInfo.isAllowedToShopWithPoints) && this.loyaltyMembershipActive == travelerLoyaltyMembershipInfo.loyaltyMembershipActive && Intrinsics.m123810e(this.loyaltyMonetaryValue, travelerLoyaltyMembershipInfo.loyaltyMonetaryValue) && Intrinsics.m123810e(this.loyaltyPointsAvailable, travelerLoyaltyMembershipInfo.loyaltyPointsAvailable) && Intrinsics.m123810e(this.loyaltyPointsPending, travelerLoyaltyMembershipInfo.loyaltyPointsPending) && Intrinsics.m123810e(this.membershipTierName, travelerLoyaltyMembershipInfo.membershipTierName) && Intrinsics.m123810e(this.tierProgressionCredit, travelerLoyaltyMembershipInfo.tierProgressionCredit) && Intrinsics.m123810e(this.isUserOneKey, travelerLoyaltyMembershipInfo.isUserOneKey);
    }

    /* renamed from: f, reason: from getter */
    public final Double getLoyaltyPointsAvailable() {
        return this.loyaltyPointsAvailable;
    }

    /* renamed from: g, reason: from getter */
    public final Double getLoyaltyPointsPending() {
        return this.loyaltyPointsPending;
    }

    /* renamed from: h, reason: from getter */
    public final String getMembershipTierName() {
        return this.membershipTierName;
    }

    public int hashCode() {
        String str = this.bookingCurrency;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        CurrentLoyaltyTierCredits currentLoyaltyTierCredits = this.currentLoyaltyTierCredits;
        int iHashCode2 = (iHashCode + (currentLoyaltyTierCredits == null ? 0 : currentLoyaltyTierCredits.hashCode())) * 31;
        String str2 = this.enrolledInRewardsDate;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Boolean bool = this.isAllowedToShopWithPoints;
        int iHashCode4 = (((iHashCode3 + (bool == null ? 0 : bool.hashCode())) * 31) + Boolean.hashCode(this.loyaltyMembershipActive)) * 31;
        LoyaltyMonetaryValue loyaltyMonetaryValue = this.loyaltyMonetaryValue;
        int iHashCode5 = (iHashCode4 + (loyaltyMonetaryValue == null ? 0 : loyaltyMonetaryValue.hashCode())) * 31;
        Double d14 = this.loyaltyPointsAvailable;
        int iHashCode6 = (iHashCode5 + (d14 == null ? 0 : d14.hashCode())) * 31;
        Double d15 = this.loyaltyPointsPending;
        int iHashCode7 = (iHashCode6 + (d15 == null ? 0 : d15.hashCode())) * 31;
        String str3 = this.membershipTierName;
        int iHashCode8 = (iHashCode7 + (str3 == null ? 0 : str3.hashCode())) * 31;
        TierProgressionCredit tierProgressionCredit = this.tierProgressionCredit;
        int iHashCode9 = (iHashCode8 + (tierProgressionCredit == null ? 0 : tierProgressionCredit.hashCode())) * 31;
        Boolean bool2 = this.isUserOneKey;
        return iHashCode9 + (bool2 != null ? bool2.hashCode() : 0);
    }

    /* renamed from: i, reason: from getter */
    public final TierProgressionCredit getTierProgressionCredit() {
        return this.tierProgressionCredit;
    }

    /* renamed from: j, reason: from getter */
    public final Boolean getIsAllowedToShopWithPoints() {
        return this.isAllowedToShopWithPoints;
    }

    /* renamed from: k, reason: from getter */
    public final Boolean getIsUserOneKey() {
        return this.isUserOneKey;
    }

    @NotNull
    public String toString() {
        return "TravelerLoyaltyMembershipInfo(bookingCurrency=" + this.bookingCurrency + ", currentLoyaltyTierCredits=" + this.currentLoyaltyTierCredits + ", enrolledInRewardsDate=" + this.enrolledInRewardsDate + ", isAllowedToShopWithPoints=" + this.isAllowedToShopWithPoints + ", loyaltyMembershipActive=" + this.loyaltyMembershipActive + ", loyaltyMonetaryValue=" + this.loyaltyMonetaryValue + ", loyaltyPointsAvailable=" + this.loyaltyPointsAvailable + ", loyaltyPointsPending=" + this.loyaltyPointsPending + ", membershipTierName=" + this.membershipTierName + ", tierProgressionCredit=" + this.tierProgressionCredit + ", isUserOneKey=" + this.isUserOneKey + ")";
    }
}
