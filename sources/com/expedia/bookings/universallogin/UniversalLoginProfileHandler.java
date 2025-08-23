package com.expedia.bookings.universallogin;

import com.expedia.account.user.IUserStateManager;
import com.expedia.bookings.data.LoyaltyMembershipTierUtils;
import com.expedia.bookings.data.user.User;
import com.expedia.bookings.data.user.UserLoyaltyMembershipInfoImpl;
import com.expedia.bookings.platformfeatures.user.LoyaltyMonetaryValue;
import com.expedia.bookings.platformfeatures.user.LoyaltyTierCreditsInfo;
import com.expedia.bookings.platformfeatures.user.Traveler;
import com.expedia.bookings.platformfeatures.user.UserLoyaltyMembershipInfo;
import com.expedia.p125lx.common.MapConstants;
import com.google.android.gms.common.Scopes;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import t03.ULLoyaltyMembershipInfo;
import t03.ULLoyaltyMonetaryValue;
import t03.ULLoyaltyTierCreditsInfo;
import t03.ULProfile;

/* compiled from: UniversalLoginProfileHandler.kt */
@Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u001f\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\u0010\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0014¨\u0006\u0015"}, m122960d2 = {"Lcom/expedia/bookings/universallogin/UniversalLoginProfileHandler;", "", "Lcom/expedia/account/user/IUserStateManager;", "userStateManager", "<init>", "(Lcom/expedia/account/user/IUserStateManager;)V", "Lt03/p;", Scopes.PROFILE, "Lcom/expedia/bookings/data/user/User;", "createUserFromULProfile", "(Lt03/p;)Lcom/expedia/bookings/data/user/User;", "Lt03/l;", "ulMembershipInfo", "Lcom/expedia/bookings/platformfeatures/user/UserLoyaltyMembershipInfo;", "createMemberInfoFromUL", "(Lt03/l;)Lcom/expedia/bookings/platformfeatures/user/UserLoyaltyMembershipInfo;", "membershipInfo", "", "createAndSetUser", "(Lt03/p;Lt03/l;)V", "Lcom/expedia/account/user/IUserStateManager;", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class UniversalLoginProfileHandler {
    public static final int $stable = 8;

    @NotNull
    private final IUserStateManager userStateManager;

    public UniversalLoginProfileHandler(@NotNull IUserStateManager userStateManager) {
        Intrinsics.checkNotNullParameter(userStateManager, "userStateManager");
        this.userStateManager = userStateManager;
    }

    private final UserLoyaltyMembershipInfo createMemberInfoFromUL(ULLoyaltyMembershipInfo ulMembershipInfo) {
        String amount;
        String currencyCode;
        Integer hotelNights;
        String formattedPrice;
        Integer hotelNights2;
        UserLoyaltyMembershipInfoImpl userLoyaltyMembershipInfoImpl = new UserLoyaltyMembershipInfoImpl();
        userLoyaltyMembershipInfoImpl.setBookingCurrency(ulMembershipInfo.getBookingCurrency());
        ULLoyaltyTierCreditsInfo currentTierCredits = ulMembershipInfo.getCurrentTierCredits();
        int iIntValue = 0;
        int iIntValue2 = (currentTierCredits == null || (hotelNights2 = currentTierCredits.getHotelNights()) == null) ? 0 : hotelNights2.intValue();
        ULLoyaltyTierCreditsInfo currentTierCredits2 = ulMembershipInfo.getCurrentTierCredits();
        userLoyaltyMembershipInfoImpl.setCurrentLoyaltyTierCreditsInfo(new LoyaltyTierCreditsInfo(iIntValue2, currentTierCredits2 != null ? currentTierCredits2.getTierName() : null));
        userLoyaltyMembershipInfoImpl.setRewardsEnrollmentDate(ulMembershipInfo.getEnrolledInRewardsDate());
        Boolean isAllowedToShopWithPoints = ulMembershipInfo.getIsAllowedToShopWithPoints();
        userLoyaltyMembershipInfoImpl.setAllowedToShopWithPoints(isAllowedToShopWithPoints != null ? isAllowedToShopWithPoints.booleanValue() : false);
        userLoyaltyMembershipInfoImpl.setLoyaltyMembershipActive(ulMembershipInfo.getIsLoyaltyMembershipActive());
        ULLoyaltyMonetaryValue monetaryValue = ulMembershipInfo.getMonetaryValue();
        String str = "";
        if (monetaryValue == null || (amount = monetaryValue.getAmount()) == null) {
            amount = "";
        }
        ULLoyaltyMonetaryValue monetaryValue2 = ulMembershipInfo.getMonetaryValue();
        if (monetaryValue2 == null || (currencyCode = monetaryValue2.getCurrencyCode()) == null) {
            currencyCode = "";
        }
        ULLoyaltyMonetaryValue monetaryValue3 = ulMembershipInfo.getMonetaryValue();
        if (monetaryValue3 != null && (formattedPrice = monetaryValue3.getFormattedPrice()) != null) {
            str = formattedPrice;
        }
        userLoyaltyMembershipInfoImpl.setLoyaltyMonetaryValue(new LoyaltyMonetaryValue(amount, currencyCode, str));
        Double pointsAvailable = ulMembershipInfo.getPointsAvailable();
        double dDoubleValue = MapConstants.DEFAULT_COORDINATE;
        userLoyaltyMembershipInfoImpl.setLoyaltyPointsAvailable(pointsAvailable != null ? pointsAvailable.doubleValue() : 0.0d);
        Double pointsPending = ulMembershipInfo.getPointsPending();
        if (pointsPending != null) {
            dDoubleValue = pointsPending.doubleValue();
        }
        userLoyaltyMembershipInfoImpl.setLoyaltyPointsPending(dDoubleValue);
        userLoyaltyMembershipInfoImpl.setLoyaltyMembershipTier(LoyaltyMembershipTierUtils.fromApiValue(ulMembershipInfo.getMembershipTier()));
        userLoyaltyMembershipInfoImpl.setLoyaltyTierName(ulMembershipInfo.getMembershipTier());
        ULLoyaltyTierCreditsInfo reqUpgradeCredits = ulMembershipInfo.getReqUpgradeCredits();
        if (reqUpgradeCredits != null && (hotelNights = reqUpgradeCredits.getHotelNights()) != null) {
            iIntValue = hotelNights.intValue();
        }
        ULLoyaltyTierCreditsInfo reqUpgradeCredits2 = ulMembershipInfo.getReqUpgradeCredits();
        userLoyaltyMembershipInfoImpl.setLoyaltyTierCreditsUpgradeInfo(new LoyaltyTierCreditsInfo(iIntValue, reqUpgradeCredits2 != null ? reqUpgradeCredits2.getTierName() : null));
        return userLoyaltyMembershipInfoImpl;
    }

    private final User createUserFromULProfile(ULProfile profile) {
        User user = new User();
        Traveler traveler = new Traveler();
        traveler.setTuid(Long.valueOf(profile.getTuid()));
        traveler.setExpediaUserId(Long.valueOf(profile.getExpUserId()));
        traveler.setFirstName(profile.getFirstName());
        traveler.setMiddleName(profile.getMiddleName());
        traveler.setLastName(profile.getLastName());
        traveler.setEmail(profile.getEmailAddress());
        user.setPrimaryTraveler(traveler);
        return user;
    }

    public final void createAndSetUser(@NotNull ULProfile profile, ULLoyaltyMembershipInfo membershipInfo) {
        Intrinsics.checkNotNullParameter(profile, "profile");
        User userCreateUserFromULProfile = createUserFromULProfile(profile);
        if (membershipInfo != null) {
            UserLoyaltyMembershipInfo userLoyaltyMembershipInfoCreateMemberInfoFromUL = createMemberInfoFromUL(membershipInfo);
            Boolean isUserOneKey = membershipInfo.getIsUserOneKey();
            if (isUserOneKey != null) {
                userCreateUserFromULProfile.setOneKeyUserInfo(isUserOneKey.booleanValue());
            }
            userCreateUserFromULProfile.setLoyaltyMembershipInformation(userLoyaltyMembershipInfoCreateMemberInfoFromUL);
        }
        this.userStateManager.getUserSource().setUser(userCreateUserFromULProfile);
        this.userStateManager.addUserToAccountManager(userCreateUserFromULProfile);
    }
}
