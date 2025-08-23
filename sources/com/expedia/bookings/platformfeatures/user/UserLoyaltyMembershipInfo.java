package com.expedia.bookings.platformfeatures.user;

import com.expedia.bookings.platformfeatures.json.JSONable;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: UserLoyaltyMembershipInfo.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u0006\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0014\bf\u0018\u00002\u00020\u0001R\u0018\u0010\u0002\u001a\u00020\u0003X¦\u000e¢\u0006\f\u001a\u0004\b\u0004\u0010\u0005\"\u0004\b\u0006\u0010\u0007R\u0018\u0010\b\u001a\u00020\tX¦\u000e¢\u0006\f\u001a\u0004\b\b\u0010\n\"\u0004\b\u000b\u0010\fR\u0018\u0010\r\u001a\u00020\tX¦\u000e¢\u0006\f\u001a\u0004\b\r\u0010\n\"\u0004\b\u000e\u0010\fR\u0018\u0010\u000f\u001a\u00020\u0010X¦\u000e¢\u0006\f\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0015\u001a\u0004\u0018\u00010\u0016X¦\u000e¢\u0006\f\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\u001a\u0010\u001b\u001a\u0004\u0018\u00010\u0016X¦\u000e¢\u0006\f\u001a\u0004\b\u001c\u0010\u0018\"\u0004\b\u001d\u0010\u001aR\u001a\u0010\u001e\u001a\u0004\u0018\u00010\u001fX¦\u000e¢\u0006\f\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R\u001a\u0010$\u001a\u0004\u0018\u00010\u001fX¦\u000e¢\u0006\f\u001a\u0004\b%\u0010!\"\u0004\b&\u0010#R\u001a\u0010'\u001a\u0004\u0018\u00010(X¦\u000e¢\u0006\f\u001a\u0004\b)\u0010*\"\u0004\b+\u0010,R\u001a\u0010-\u001a\u0004\u0018\u00010\u0016X¦\u000e¢\u0006\f\u001a\u0004\b.\u0010\u0018\"\u0004\b/\u0010\u001aR\u0018\u00100\u001a\u00020\u0010X¦\u000e¢\u0006\f\u001a\u0004\b1\u0010\u0012\"\u0004\b2\u0010\u0014R\u001a\u00103\u001a\u0004\u0018\u00010(X¦\u000e¢\u0006\f\u001a\u0004\b4\u0010*\"\u0004\b5\u0010,R\u001a\u00106\u001a\u0004\u0018\u00010(X¦\u000e¢\u0006\f\u001a\u0004\b7\u0010*\"\u0004\b8\u0010,R\u001a\u00109\u001a\u0004\u0018\u00010\u0016X¦\u000e¢\u0006\f\u001a\u0004\b:\u0010\u0018\"\u0004\b;\u0010\u001a¨\u0006<"}, m122960d2 = {"Lcom/expedia/bookings/platformfeatures/user/UserLoyaltyMembershipInfo;", "Lcom/expedia/bookings/platformfeatures/json/JSONable;", "loyaltyMembershipTier", "Lcom/expedia/bookings/platformfeatures/user/LoyaltyMembershipTier;", "getLoyaltyMembershipTier", "()Lcom/expedia/bookings/platformfeatures/user/LoyaltyMembershipTier;", "setLoyaltyMembershipTier", "(Lcom/expedia/bookings/platformfeatures/user/LoyaltyMembershipTier;)V", "isLoyaltyMembershipActive", "", "()Z", "setLoyaltyMembershipActive", "(Z)V", "isAllowedToShopWithPoints", "setAllowedToShopWithPoints", "loyaltyPointsAvailable", "", "getLoyaltyPointsAvailable", "()D", "setLoyaltyPointsAvailable", "(D)V", "rewardsExpiringNextDate", "", "getRewardsExpiringNextDate", "()Ljava/lang/String;", "setRewardsExpiringNextDate", "(Ljava/lang/String;)V", "rewardsEnrollmentDate", "getRewardsEnrollmentDate", "setRewardsEnrollmentDate", "currentLoyaltyTierCreditsInfo", "Lcom/expedia/bookings/platformfeatures/user/LoyaltyTierCreditsInfo;", "getCurrentLoyaltyTierCreditsInfo", "()Lcom/expedia/bookings/platformfeatures/user/LoyaltyTierCreditsInfo;", "setCurrentLoyaltyTierCreditsInfo", "(Lcom/expedia/bookings/platformfeatures/user/LoyaltyTierCreditsInfo;)V", "loyaltyTierCreditsUpgradeInfo", "getLoyaltyTierCreditsUpgradeInfo", "setLoyaltyTierCreditsUpgradeInfo", "lifetimeRewardsEarned", "Lcom/expedia/bookings/platformfeatures/user/LoyaltyMonetaryValue;", "getLifetimeRewardsEarned", "()Lcom/expedia/bookings/platformfeatures/user/LoyaltyMonetaryValue;", "setLifetimeRewardsEarned", "(Lcom/expedia/bookings/platformfeatures/user/LoyaltyMonetaryValue;)V", "bookingCurrency", "getBookingCurrency", "setBookingCurrency", "loyaltyPointsPending", "getLoyaltyPointsPending", "setLoyaltyPointsPending", "rewardsAmountExpiringNext", "getRewardsAmountExpiringNext", "setRewardsAmountExpiringNext", "loyaltyMonetaryValue", "getLoyaltyMonetaryValue", "setLoyaltyMonetaryValue", "loyaltyTierName", "getLoyaltyTierName", "setLoyaltyTierName", "PlatformFeatures_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public interface UserLoyaltyMembershipInfo extends JSONable {
    String getBookingCurrency();

    LoyaltyTierCreditsInfo getCurrentLoyaltyTierCreditsInfo();

    LoyaltyMonetaryValue getLifetimeRewardsEarned();

    @NotNull
    LoyaltyMembershipTier getLoyaltyMembershipTier();

    LoyaltyMonetaryValue getLoyaltyMonetaryValue();

    double getLoyaltyPointsAvailable();

    double getLoyaltyPointsPending();

    LoyaltyTierCreditsInfo getLoyaltyTierCreditsUpgradeInfo();

    String getLoyaltyTierName();

    LoyaltyMonetaryValue getRewardsAmountExpiringNext();

    String getRewardsEnrollmentDate();

    String getRewardsExpiringNextDate();

    /* renamed from: isAllowedToShopWithPoints */
    boolean getIsAllowedToShopWithPoints();

    /* renamed from: isLoyaltyMembershipActive */
    boolean getIsLoyaltyMembershipActive();

    void setAllowedToShopWithPoints(boolean z14);

    void setBookingCurrency(String str);

    void setCurrentLoyaltyTierCreditsInfo(LoyaltyTierCreditsInfo loyaltyTierCreditsInfo);

    void setLifetimeRewardsEarned(LoyaltyMonetaryValue loyaltyMonetaryValue);

    void setLoyaltyMembershipActive(boolean z14);

    void setLoyaltyMembershipTier(@NotNull LoyaltyMembershipTier loyaltyMembershipTier);

    void setLoyaltyMonetaryValue(LoyaltyMonetaryValue loyaltyMonetaryValue);

    void setLoyaltyPointsAvailable(double d14);

    void setLoyaltyPointsPending(double d14);

    void setLoyaltyTierCreditsUpgradeInfo(LoyaltyTierCreditsInfo loyaltyTierCreditsInfo);

    void setLoyaltyTierName(String str);

    void setRewardsAmountExpiringNext(LoyaltyMonetaryValue loyaltyMonetaryValue);

    void setRewardsEnrollmentDate(String str);

    void setRewardsExpiringNextDate(String str);
}
