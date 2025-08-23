package com.expedia.bookings.launch.widget;

import com.expedia.account.user.IUserStateManager;
import com.expedia.bookings.androidcommon.pos.PointOfSaleSource;
import com.expedia.bookings.data.abacus.AbacusUtils;
import com.expedia.bookings.featureconfig.BaseFeatureConfiguration;
import com.expedia.bookings.features.FeatureSource;
import com.expedia.bookings.features.Features;
import com.expedia.bookings.platformfeatures.abacus.ABTest;
import com.expedia.bookings.platformfeatures.abacus.ABTestEvaluator;
import com.expedia.bookings.platformfeatures.data.utils.LocaleProvider;
import com.expedia.bookings.platformfeatures.pos.PointOfSaleId;
import com.expedia.bookings.platformfeatures.user.LoyaltyMembershipTier;
import com.expedia.bookings.sharedui.SharedUIInitiator;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: LaunchListLogic.kt */
@Metadata(m122959d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\f\b\u0007\u0018\u00002\u00020\u0001BA\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\u000f¢\u0006\u0004\b\u0010\u0010\u0011J\u0006\u0010\u0012\u001a\u00020\u0013J\u0006\u0010\u0014\u001a\u00020\u0013J\u0006\u0010\u0015\u001a\u00020\u0013J\u0006\u0010\u0016\u001a\u00020\u0013J\u0006\u0010\u0017\u001a\u00020\u0013J\u0006\u0010\u0018\u001a\u00020\u0013J\u0006\u0010\u0019\u001a\u00020\u0013J\u0006\u0010\u001a\u001a\u00020\u0013J\u0006\u0010\u001b\u001a\u00020\u0013J\u0006\u0010\u001c\u001a\u00020\u0013J\u0006\u0010\u001d\u001a\u00020\u0013J\b\u0010\u001e\u001a\u00020\u0013H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001f"}, m122960d2 = {"Lcom/expedia/bookings/launch/widget/LaunchListLogic;", "", "userStateManager", "Lcom/expedia/account/user/IUserStateManager;", "pointOfSaleSource", "Lcom/expedia/bookings/androidcommon/pos/PointOfSaleSource;", "abTestEvaluator", "Lcom/expedia/bookings/platformfeatures/abacus/ABTestEvaluator;", "featureConfiguration", "Lcom/expedia/bookings/featureconfig/BaseFeatureConfiguration;", "localeProvider", "Lcom/expedia/bookings/platformfeatures/data/utils/LocaleProvider;", "featureSource", "Lcom/expedia/bookings/features/FeatureSource;", "sharedUIInitiator", "Lcom/expedia/bookings/sharedui/SharedUIInitiator;", "<init>", "(Lcom/expedia/account/user/IUserStateManager;Lcom/expedia/bookings/androidcommon/pos/PointOfSaleSource;Lcom/expedia/bookings/platformfeatures/abacus/ABTestEvaluator;Lcom/expedia/bookings/featureconfig/BaseFeatureConfiguration;Lcom/expedia/bookings/platformfeatures/data/utils/LocaleProvider;Lcom/expedia/bookings/features/FeatureSource;Lcom/expedia/bookings/sharedui/SharedUIInitiator;)V", "showJoinRewardsCard", "", "shouldShowLaunchRewardCard", "shouldShowCustomerFirstGuarantee", "shouldShowMerchandising", "shouldShowMegaHero", "shouldShowFriendReferralCard", "shouldShowFriendReferralCardUsingSurface", "showRAFCardFromTripsEndpoint", "shouldShowCouponsStorefront", "isSharedUI", "expediaRefreshEnabled", "isNotVietnam", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class LaunchListLogic {
    public static final int $stable = 8;

    @NotNull
    private final ABTestEvaluator abTestEvaluator;

    @NotNull
    private final BaseFeatureConfiguration featureConfiguration;

    @NotNull
    private final FeatureSource featureSource;

    @NotNull
    private final LocaleProvider localeProvider;

    @NotNull
    private final PointOfSaleSource pointOfSaleSource;

    @NotNull
    private final SharedUIInitiator sharedUIInitiator;

    @NotNull
    private final IUserStateManager userStateManager;

    public LaunchListLogic(@NotNull IUserStateManager userStateManager, @NotNull PointOfSaleSource pointOfSaleSource, @NotNull ABTestEvaluator abTestEvaluator, @NotNull BaseFeatureConfiguration featureConfiguration, @NotNull LocaleProvider localeProvider, @NotNull FeatureSource featureSource, @NotNull SharedUIInitiator sharedUIInitiator) {
        Intrinsics.checkNotNullParameter(userStateManager, "userStateManager");
        Intrinsics.checkNotNullParameter(pointOfSaleSource, "pointOfSaleSource");
        Intrinsics.checkNotNullParameter(abTestEvaluator, "abTestEvaluator");
        Intrinsics.checkNotNullParameter(featureConfiguration, "featureConfiguration");
        Intrinsics.checkNotNullParameter(localeProvider, "localeProvider");
        Intrinsics.checkNotNullParameter(featureSource, "featureSource");
        Intrinsics.checkNotNullParameter(sharedUIInitiator, "sharedUIInitiator");
        this.userStateManager = userStateManager;
        this.pointOfSaleSource = pointOfSaleSource;
        this.abTestEvaluator = abTestEvaluator;
        this.featureConfiguration = featureConfiguration;
        this.localeProvider = localeProvider;
        this.featureSource = featureSource;
        this.sharedUIInitiator = sharedUIInitiator;
    }

    private final boolean isNotVietnam() {
        return this.pointOfSaleSource.getPointOfSale().getPointOfSaleId() != PointOfSaleId.VIETNAM;
    }

    public final boolean expediaRefreshEnabled() {
        ABTestEvaluator aBTestEvaluator = this.abTestEvaluator;
        ABTest ExpediaRefresh = AbacusUtils.ExpediaRefresh;
        Intrinsics.checkNotNullExpressionValue(ExpediaRefresh, "ExpediaRefresh");
        return aBTestEvaluator.isVariant1(ExpediaRefresh);
    }

    public final boolean isSharedUI() {
        return this.sharedUIInitiator.getInitialized();
    }

    public final boolean shouldShowCouponsStorefront() {
        return this.userStateManager.isUserAuthenticated();
    }

    public final boolean shouldShowCustomerFirstGuarantee() {
        Boolean boolShouldShowCustomerFirstGuarantee = this.pointOfSaleSource.getPointOfSale().shouldShowCustomerFirstGuarantee();
        Intrinsics.checkNotNullExpressionValue(boolShouldShowCustomerFirstGuarantee, "shouldShowCustomerFirstGuarantee(...)");
        return boolShouldShowCustomerFirstGuarantee.booleanValue();
    }

    public final boolean shouldShowFriendReferralCard() {
        if (!this.userStateManager.isUserAuthenticated()) {
            return false;
        }
        ABTestEvaluator aBTestEvaluator = this.abTestEvaluator;
        ABTest HomeScreenFriendReferralCard = AbacusUtils.HomeScreenFriendReferralCard;
        Intrinsics.checkNotNullExpressionValue(HomeScreenFriendReferralCard, "HomeScreenFriendReferralCard");
        return aBTestEvaluator.isVariant1(HomeScreenFriendReferralCard);
    }

    public final boolean shouldShowFriendReferralCardUsingSurface() {
        return shouldShowFriendReferralCard() && this.featureSource.isFeatureEnabled(Features.INSTANCE.getAll().getEnableSurfaceForRAFHomeScreenTile());
    }

    public final boolean shouldShowLaunchRewardCard() {
        return this.featureConfiguration.shouldShowRewardsLaunchCard() && this.userStateManager.isUserAuthenticated() && this.userStateManager.getCurrentUserLoyaltyTier() != LoyaltyMembershipTier.NONE && !Intrinsics.m123810e(this.localeProvider.getLocale().getLanguage(), "es");
    }

    public final boolean shouldShowMegaHero() {
        return this.featureSource.isFeatureEnabled(Features.INSTANCE.getAll().getShowMegaHero());
    }

    public final boolean shouldShowMerchandising() {
        return isNotVietnam() && !this.featureConfiguration.shouldHandleForCarRentals();
    }

    public final boolean showJoinRewardsCard() {
        return this.featureConfiguration.shouldShowJoinRewardsCard() && this.userStateManager.isUserAuthenticated() && this.userStateManager.getCurrentUserLoyaltyTier() == LoyaltyMembershipTier.NONE && !Intrinsics.m123810e(this.localeProvider.getLocale().getLanguage(), "es");
    }

    public final boolean showRAFCardFromTripsEndpoint() {
        return false;
    }
}
