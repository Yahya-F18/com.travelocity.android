package com.expedia.p148vm;

import android.annotation.SuppressLint;
import com.expedia.android.design.C9671R;
import com.expedia.bookings.C9869R;
import com.expedia.bookings.androidcommon.extensions.StringExtensionsKt;
import com.expedia.bookings.androidcommon.pos.IPointOfSale;
import com.expedia.bookings.androidcommon.utils.Log;
import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import com.expedia.bookings.featureconfig.BaseFeatureConfiguration;
import com.expedia.bookings.platformfeatures.user.LoyaltyMembershipTier;
import com.expedia.bookings.platformfeatures.user.LoyaltyMonetaryValue;
import com.expedia.bookings.platformfeatures.user.LoyaltyTierCreditsInfo;
import com.expedia.bookings.platformfeatures.user.UserLoyaltyMembershipInfo;
import com.expedia.bookings.tracking.AccountLoyaltySectionNewTracking;
import com.expedia.bookings.utils.ApiDateUtils;
import com.expedia.bookings.utils.time.LocaleBasedDateFormatUtils;
import com.expedia.p125lx.common.MapConstants;
import java.math.BigDecimal;
import java.text.ParseException;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.TuplesKt;
import kotlin.collections.C41076s;
import kotlin.collections.C41077t;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.joda.time.LocalDate;

/* compiled from: AccountLoyaltySectionNewViewModel.kt */
@Metadata(m122959d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000 /2\u00020\u0001:\u0001/B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ\u0006\u0010\u000e\u001a\u00020\u000fJ\u0006\u0010\u0010\u001a\u00020\u000fJ\u0006\u0010\u0011\u001a\u00020\u000fJ\u0006\u0010\u0012\u001a\u00020\u000fJ\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014J\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014J\b\u0010\u0016\u001a\u0004\u0018\u00010\u0014J\u0018\u0010\u0017\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u0018\u001a\u00020\u000f2\u0006\u0010\u0019\u001a\u00020\u000fJ\r\u0010\u001a\u001a\u0004\u0018\u00010\u001b¢\u0006\u0002\u0010\u001cJ\b\u0010\u001d\u001a\u0004\u0018\u00010\u0014J\b\u0010\u001e\u001a\u0004\u0018\u00010\u001fJ\b\u0010 \u001a\u00020\u001bH\u0002J\b\u0010!\u001a\u00020\u001bH\u0002J\b\u0010\"\u001a\u00020\u001bH\u0002J\n\u0010#\u001a\u0004\u0018\u00010\u0014H\u0003J\b\u0010$\u001a\u00020\u001bH\u0002J\n\u0010%\u001a\u0004\u0018\u00010\u0014H\u0002J\b\u0010&\u001a\u0004\u0018\u00010\u0014J\b\u0010'\u001a\u0004\u0018\u00010\u0014J\u0006\u0010(\u001a\u00020\u0014J\u0006\u0010)\u001a\u00020\u0014J\u0006\u0010*\u001a\u00020+J\u0006\u0010,\u001a\u00020+J\u0006\u0010-\u001a\u00020+J\u0006\u0010.\u001a\u00020+R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u00060"}, m122960d2 = {"Lcom/expedia/vm/AccountLoyaltySectionNewViewModel;", "", "stringSource", "Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;", "userLoyaltyInfo", "Lcom/expedia/bookings/platformfeatures/user/UserLoyaltyMembershipInfo;", "baseFeatureConfig", "Lcom/expedia/bookings/featureconfig/BaseFeatureConfiguration;", "accountLoyaltySectionNewTracking", "Lcom/expedia/bookings/tracking/AccountLoyaltySectionNewTracking;", "pointOfSale", "Lcom/expedia/bookings/androidcommon/pos/IPointOfSale;", "<init>", "(Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;Lcom/expedia/bookings/platformfeatures/user/UserLoyaltyMembershipInfo;Lcom/expedia/bookings/featureconfig/BaseFeatureConfiguration;Lcom/expedia/bookings/tracking/AccountLoyaltySectionNewTracking;Lcom/expedia/bookings/androidcommon/pos/IPointOfSale;)V", "shouldShowMemberTier", "", "isPointsRewardsType", "doesUserHaveLoyaltyPoints", "doesUserHaveLoyaltyMoney", "getFormattedLoyaltyMoney", "", "getExpiringNextFormattedLoyaltyMoney", "getExpiringNextBalanceDateText", "getLoyaltyExtensionText", "tierUpgraded", "rewardsSeeded", "getLoyaltyBadgeStyle", "", "()Ljava/lang/Integer;", "getLoyaltyText", "getNightsStayedAndLoyaltyInfo", "Lcom/expedia/vm/NightsStayedAndLoyaltyInfo;", "getNightsStayedOnCurrentTier", "getNightsNeededForNextTier", "getTotalNightsRequiredForNextTier", "getNextTierName", "getLoyaltyProgress", "getNightsAwayText", "getLifetimeRewardsEarnings", "getRewardsEnrollmentDate", "getLoyaltyHistoryURL", "getLearnMoreURL", "trackExpansionPanelCollapse", "", "trackExpansionPanelExpand", "trackLoyaltyHistory", "trackLearnMoreAboutLoyalty", "Companion", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public final class AccountLoyaltySectionNewViewModel {

    @NotNull
    public static final String EMPTY_STRING = "";
    public static final int NOT_ABLE_TO_CALCULATE = -2;
    public static final int NOT_SET_BY_SERVER = -1;
    public static final double ZERO_BALANCE = 0.0d;

    @NotNull
    private final AccountLoyaltySectionNewTracking accountLoyaltySectionNewTracking;

    @NotNull
    private final BaseFeatureConfiguration baseFeatureConfig;

    @NotNull
    private final IPointOfSale pointOfSale;

    @NotNull
    private final StringSource stringSource;

    @NotNull
    private final UserLoyaltyMembershipInfo userLoyaltyInfo;
    public static final int $stable = 8;

    /* compiled from: AccountLoyaltySectionNewViewModel.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[LoyaltyMembershipTier.values().length];
            try {
                iArr[LoyaltyMembershipTier.BASE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[LoyaltyMembershipTier.MIDDLE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[LoyaltyMembershipTier.TOP.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[LoyaltyMembershipTier.NONE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public AccountLoyaltySectionNewViewModel(@NotNull StringSource stringSource, @NotNull UserLoyaltyMembershipInfo userLoyaltyInfo, @NotNull BaseFeatureConfiguration baseFeatureConfig, @NotNull AccountLoyaltySectionNewTracking accountLoyaltySectionNewTracking, @NotNull IPointOfSale pointOfSale) {
        Intrinsics.checkNotNullParameter(stringSource, "stringSource");
        Intrinsics.checkNotNullParameter(userLoyaltyInfo, "userLoyaltyInfo");
        Intrinsics.checkNotNullParameter(baseFeatureConfig, "baseFeatureConfig");
        Intrinsics.checkNotNullParameter(accountLoyaltySectionNewTracking, "accountLoyaltySectionNewTracking");
        Intrinsics.checkNotNullParameter(pointOfSale, "pointOfSale");
        this.stringSource = stringSource;
        this.userLoyaltyInfo = userLoyaltyInfo;
        this.baseFeatureConfig = baseFeatureConfig;
        this.accountLoyaltySectionNewTracking = accountLoyaltySectionNewTracking;
        this.pointOfSale = pointOfSale;
    }

    private final int getLoyaltyProgress() {
        int nightsStayedOnCurrentTier = getNightsStayedOnCurrentTier();
        int totalNightsRequiredForNextTier = getTotalNightsRequiredForNextTier();
        if (nightsStayedOnCurrentTier <= -1 || totalNightsRequiredForNextTier <= 0) {
            return -2;
        }
        return (int) ((getNightsStayedOnCurrentTier() / getTotalNightsRequiredForNextTier()) * 100.0f);
    }

    @SuppressLint({"DefaultLocale"})
    private final String getNextTierName() {
        String tierName;
        LoyaltyTierCreditsInfo loyaltyTierCreditsUpgradeInfo = this.userLoyaltyInfo.getLoyaltyTierCreditsUpgradeInfo();
        if (loyaltyTierCreditsUpgradeInfo == null || (tierName = loyaltyTierCreditsUpgradeInfo.getTierName()) == null) {
            return null;
        }
        Locale locale = Locale.getDefault();
        Intrinsics.checkNotNullExpressionValue(locale, "getDefault(...)");
        return StringExtensionsKt.capitalizeString(tierName, locale);
    }

    private final String getNightsAwayText() {
        if (getNextTierName() == null || getNightsNeededForNextTier() <= 0) {
            return null;
        }
        return this.stringSource.template(C9869R.plurals.nights_until_next_tier_TEMPLATE, getNightsNeededForNextTier()).put("number_of_nights_away", getNightsNeededForNextTier()).put("next_tier", String.valueOf(getNextTierName())).format().toString();
    }

    private final int getNightsNeededForNextTier() {
        Integer hotelNights;
        LoyaltyTierCreditsInfo loyaltyTierCreditsUpgradeInfo = this.userLoyaltyInfo.getLoyaltyTierCreditsUpgradeInfo();
        if (loyaltyTierCreditsUpgradeInfo == null || (hotelNights = loyaltyTierCreditsUpgradeInfo.getHotelNights()) == null) {
            return -1;
        }
        return hotelNights.intValue();
    }

    private final int getNightsStayedOnCurrentTier() {
        Integer hotelNights;
        LoyaltyTierCreditsInfo currentLoyaltyTierCreditsInfo = this.userLoyaltyInfo.getCurrentLoyaltyTierCreditsInfo();
        if (currentLoyaltyTierCreditsInfo == null || (hotelNights = currentLoyaltyTierCreditsInfo.getHotelNights()) == null) {
            return -1;
        }
        return hotelNights.intValue();
    }

    private final int getTotalNightsRequiredForNextTier() {
        int nightsStayedOnCurrentTier = getNightsStayedOnCurrentTier();
        int nightsNeededForNextTier = getNightsNeededForNextTier();
        int i14 = nightsStayedOnCurrentTier + nightsNeededForNextTier;
        if (nightsStayedOnCurrentTier <= -1 || nightsNeededForNextTier <= -1 || i14 <= 0) {
            return -2;
        }
        return i14;
    }

    public final boolean doesUserHaveLoyaltyMoney() {
        LoyaltyMonetaryValue loyaltyMonetaryValue = this.userLoyaltyInfo.getLoyaltyMonetaryValue();
        BigDecimal bigDecimal = loyaltyMonetaryValue != null ? loyaltyMonetaryValue.amount : null;
        return bigDecimal != null && bigDecimal.compareTo(BigDecimal.ZERO) > 0;
    }

    public final boolean doesUserHaveLoyaltyPoints() {
        return this.userLoyaltyInfo.getLoyaltyPointsAvailable() > MapConstants.DEFAULT_COORDINATE;
    }

    public final String getExpiringNextBalanceDateText() {
        try {
            LocalDate localDateYyyyMMddToLocalDate = ApiDateUtils.yyyyMMddToLocalDate(this.userLoyaltyInfo.getRewardsExpiringNextDate());
            Intrinsics.m123812g(localDateYyyyMMddToLocalDate);
            return this.stringSource.fetchWithPhrase(C9869R.string.expiring_on_TEMPLATE, C41076s.m123584f(TuplesKt.m122991a("expiration_date", LocaleBasedDateFormatUtils.localDateToMMMdyyyy(localDateYyyyMMddToLocalDate))));
        } catch (IllegalArgumentException e14) {
            Log.m40551d("Something was wrong in the loyalty response: " + e14.getMessage());
            return "";
        } catch (NullPointerException e15) {
            Log.m40551d("Something was null in the loyalty response: " + e15.getMessage());
            return "";
        } catch (ParseException e16) {
            Log.m40551d("Parsing failed: " + e16.getMessage());
            return "";
        }
    }

    public final String getExpiringNextFormattedLoyaltyMoney() {
        try {
            LoyaltyMonetaryValue rewardsAmountExpiringNext = this.userLoyaltyInfo.getRewardsAmountExpiringNext();
            if (rewardsAmountExpiringNext != null) {
                return rewardsAmountExpiringNext.getFormattedMoneyFromAmountAndCurrencyCode();
            }
        } catch (IllegalStateException unused) {
        }
        return null;
    }

    public final String getFormattedLoyaltyMoney() {
        try {
            LoyaltyMonetaryValue loyaltyMonetaryValue = this.userLoyaltyInfo.getLoyaltyMonetaryValue();
            if (loyaltyMonetaryValue != null) {
                return loyaltyMonetaryValue.getFormattedMoneyFromAmountAndCurrencyCode();
            }
        } catch (IllegalStateException unused) {
        }
        return null;
    }

    @NotNull
    public final String getLearnMoreURL() {
        String strRewardsDetailsInfoURL = this.pointOfSale.rewardsDetailsInfoURL();
        Intrinsics.checkNotNullExpressionValue(strRewardsDetailsInfoURL, "rewardsDetailsInfoURL(...)");
        return strRewardsDetailsInfoURL;
    }

    public final String getLifetimeRewardsEarnings() {
        try {
            LoyaltyMonetaryValue lifetimeRewardsEarned = this.userLoyaltyInfo.getLifetimeRewardsEarned();
            if (lifetimeRewardsEarned != null) {
                return lifetimeRewardsEarned.getFormattedMoneyFromAmountAndCurrencyCode();
            }
        } catch (IllegalStateException unused) {
        }
        return null;
    }

    public final Integer getLoyaltyBadgeStyle() {
        int i14 = WhenMappings.$EnumSwitchMapping$0[this.userLoyaltyInfo.getLoyaltyMembershipTier().ordinal()];
        if (i14 == 1) {
            return Integer.valueOf(C9671R.style.UDSBadge_Loyalty_LowTier);
        }
        if (i14 == 2) {
            return Integer.valueOf(C9671R.style.UDSBadge_Loyalty_MiddleTier);
        }
        if (i14 == 3) {
            return Integer.valueOf(C9671R.style.UDSBadge_Loyalty_HighTier);
        }
        if (i14 == 4) {
            return null;
        }
        throw new NoWhenBranchMatchedException();
    }

    public final String getLoyaltyExtensionText(boolean tierUpgraded, boolean rewardsSeeded) {
        String loyaltyText = getLoyaltyText();
        if (loyaltyText != null) {
            String strFetch = this.stringSource.fetch(C9869R.string.brand_reward_currency);
            if (tierUpgraded && !rewardsSeeded) {
                return this.stringSource.fetchWithPhrase(C9869R.string.loyalty_extension_status_only_TEMPLATE, C41076s.m123584f(TuplesKt.m122991a("tier", loyaltyText)));
            }
            if (tierUpgraded && rewardsSeeded) {
                return this.stringSource.fetchWithPhrase(C9869R.string.loyalty_extension_status_and_points_TEMPLATE, C41077t.m123594n(TuplesKt.m122991a("tier", loyaltyText), TuplesKt.m122991a("loyalty_units", strFetch)));
            }
            if (!tierUpgraded && rewardsSeeded) {
                return this.stringSource.fetchWithPhrase(C9869R.string.loyalty_extension_points_only_TEMPLATE, C41076s.m123584f(TuplesKt.m122991a("loyalty_units", strFetch)));
            }
        }
        return null;
    }

    @NotNull
    public final String getLoyaltyHistoryURL() {
        String strRewardsHistoryURL = this.pointOfSale.rewardsHistoryURL();
        Intrinsics.checkNotNullExpressionValue(strRewardsHistoryURL, "rewardsHistoryURL(...)");
        return strRewardsHistoryURL;
    }

    public final String getLoyaltyText() {
        int i14 = WhenMappings.$EnumSwitchMapping$0[this.userLoyaltyInfo.getLoyaltyMembershipTier().ordinal()];
        if (i14 == 1) {
            return this.stringSource.fetch(C9869R.string.reward_base_tier_name_short);
        }
        if (i14 == 2) {
            return this.stringSource.fetch(C9869R.string.reward_middle_tier_name_short);
        }
        if (i14 == 3) {
            return this.stringSource.fetch(C9869R.string.reward_top_tier_name_short);
        }
        if (i14 == 4) {
            return null;
        }
        throw new NoWhenBranchMatchedException();
    }

    public final NightsStayedAndLoyaltyInfo getNightsStayedAndLoyaltyInfo() {
        int nightsStayedOnCurrentTier = getNightsStayedOnCurrentTier();
        int nightsNeededForNextTier = getNightsNeededForNextTier();
        int totalNightsRequiredForNextTier = getTotalNightsRequiredForNextTier();
        String nextTierName = getNextTierName();
        int loyaltyProgress = getLoyaltyProgress();
        String nightsAwayText = getNightsAwayText();
        if (nightsStayedOnCurrentTier == -1 || nightsNeededForNextTier == -1 || totalNightsRequiredForNextTier == -2 || nextTierName == null || StringsKt.m130339n0(nextTierName) || loyaltyProgress == -2 || nightsAwayText == null) {
            return null;
        }
        return new NightsStayedAndLoyaltyInfo(nightsStayedOnCurrentTier, nightsNeededForNextTier, totalNightsRequiredForNextTier, nextTierName, loyaltyProgress, nightsAwayText);
    }

    public final String getRewardsEnrollmentDate() {
        return this.userLoyaltyInfo.getRewardsEnrollmentDate();
    }

    public final boolean isPointsRewardsType() {
        return this.baseFeatureConfig.isRewardProgramPointsType();
    }

    public final boolean shouldShowMemberTier() {
        return this.baseFeatureConfig.shouldShowMemberTier();
    }

    public final void trackExpansionPanelCollapse() {
        this.accountLoyaltySectionNewTracking.trackAccountScreenHideDetails();
    }

    public final void trackExpansionPanelExpand() {
        this.accountLoyaltySectionNewTracking.trackAccountScreenShowDetails();
    }

    public final void trackLearnMoreAboutLoyalty() {
        this.accountLoyaltySectionNewTracking.trackAccountLearnMore();
    }

    public final void trackLoyaltyHistory() {
        this.accountLoyaltySectionNewTracking.trackAccountLoyaltyHistory();
    }
}
