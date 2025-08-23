package com.expedia.bookings.itin.common.pricing.rewards;

import com.expedia.bookings.data.DrawableResource;
import com.expedia.bookings.itin.tripstore.data.Itin;
import java.util.List;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import org.jetbrains.annotations.NotNull;
import vt3.C78331a;
import vt3.C78332b;

/* compiled from: ItinPricingRewardsViewModel.kt */
@Deprecated
@Metadata(m122959d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\bg\u0018\u00002\u00020\u0001R\u001a\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005R\u001a\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00070\u00028&X¦\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\u0005R\u001a\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00028&X¦\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\u0005R\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\f0\u00028&X¦\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\u0005R\u001a\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u000f0\u00028&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0005R\u001a\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\f0\u00028&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0005R\u001a\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\f0\u00028&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0005R\u001a\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\f0\u00028&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0005R\u001a\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\f0\u00028&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0005R\u001a\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\f0\u00028&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u0005R \u0010\u001e\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u001c0\u00028&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u001d\u0010\u0005R \u0010 \u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u001c0\u00028&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u001f\u0010\u0005R&\u0010$\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\"\u0012\u0004\u0012\u00020\f0!0\u00028&X¦\u0004¢\u0006\u0006\u001a\u0004\b#\u0010\u0005R\u001a\u0010(\u001a\b\u0012\u0004\u0012\u00020\u00030%8&X¦\u0004¢\u0006\u0006\u001a\u0004\b&\u0010'R\u001a\u0010*\u001a\b\u0012\u0004\u0012\u00020\u00030%8&X¦\u0004¢\u0006\u0006\u001a\u0004\b)\u0010'R\u001a\u0010,\u001a\b\u0012\u0004\u0012\u00020\u00030%8&X¦\u0004¢\u0006\u0006\u001a\u0004\b+\u0010'¨\u0006-"}, m122960d2 = {"Lcom/expedia/bookings/itin/common/pricing/rewards/ItinPricingRewardsViewModel;", "", "Lvt3/b;", "", "getShowWidgetSubject", "()Lvt3/b;", "showWidgetSubject", "", "getRewardsButtonClickSubject", "rewardsButtonClickSubject", "getPendingPointsButtonClickSubject", "pendingPointsButtonClickSubject", "", "getLogoSubject", "logoSubject", "Lcom/expedia/bookings/data/DrawableResource;", "getScalableLogoSubject", "scalableLogoSubject", "getTotalPointsTextSubject", "totalPointsTextSubject", "getEarnedPointsSubject", "earnedPointsSubject", "getEarnedPointsTextSubject", "earnedPointsTextSubject", "getBasePointsSubject", "basePointsSubject", "getBasePointsTextSubject", "basePointsTextSubject", "", "getBonusPointsSubject", "bonusPointsSubject", "getBonusPointsTextSubject", "bonusPointsTextSubject", "Lkotlin/Pair;", "Lcom/expedia/bookings/itin/tripstore/data/Itin;", "getRewardsSummaryLaunchParamsSubject", "rewardsSummaryLaunchParamsSubject", "Lvt3/a;", "getPendingPointsVisibilitySubject", "()Lvt3/a;", "pendingPointsVisibilitySubject", "getBasePointsVisibilitySubject", "basePointsVisibilitySubject", "getBasePointsTextVisibilitySubject", "basePointsTextVisibilitySubject", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public interface ItinPricingRewardsViewModel {
    @NotNull
    C78332b<String> getBasePointsSubject();

    @NotNull
    C78332b<String> getBasePointsTextSubject();

    @NotNull
    C78331a<Boolean> getBasePointsTextVisibilitySubject();

    @NotNull
    C78331a<Boolean> getBasePointsVisibilitySubject();

    @NotNull
    C78332b<List<String>> getBonusPointsSubject();

    @NotNull
    C78332b<List<String>> getBonusPointsTextSubject();

    @NotNull
    C78332b<String> getEarnedPointsSubject();

    @NotNull
    C78332b<String> getEarnedPointsTextSubject();

    @NotNull
    C78332b<String> getLogoSubject();

    @NotNull
    C78332b<Unit> getPendingPointsButtonClickSubject();

    @NotNull
    C78331a<Boolean> getPendingPointsVisibilitySubject();

    @NotNull
    C78332b<Unit> getRewardsButtonClickSubject();

    @NotNull
    C78332b<Pair<Itin, String>> getRewardsSummaryLaunchParamsSubject();

    @NotNull
    C78332b<DrawableResource> getScalableLogoSubject();

    @NotNull
    C78332b<Boolean> getShowWidgetSubject();

    @NotNull
    C78332b<String> getTotalPointsTextSubject();
}
