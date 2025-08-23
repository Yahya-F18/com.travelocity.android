package com.expedia.bookings.launch.incentives;

import android.content.SharedPreferences;
import com.expedia.bookings.data.tnl.TnLMVTValue;
import com.expedia.bookings.p076di.IncentiveProviderSource;
import com.expedia.bookings.tnl.TnLEvaluator;
import com.expedia.bookings.utils.BranchConstants;
import com.expedia.bookings.utils.IncentivesWhiteListedIdsKt;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

/* compiled from: IncentivesProvider.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0012\u0010\r\u001a\u00020\t2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fH\u0016J\b\u0010\u0010\u001a\u00020\tH\u0016J\b\u0010\u0011\u001a\u00020\u0012H\u0016J\b\u0010\u0013\u001a\u00020\tH\u0016J\u0012\u0010\u0014\u001a\u00020\t2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fH\u0002J\n\u0010\u0015\u001a\u0004\u0018\u00010\u000fH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u001b\u0010\b\u001a\u00020\t8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\b\u0010\n¨\u0006\u0016"}, m122960d2 = {"Lcom/expedia/bookings/launch/incentives/IncentivesProvider;", "Lcom/expedia/bookings/di/IncentiveProviderSource;", "tnlEvaluator", "Lcom/expedia/bookings/tnl/TnLEvaluator;", "sharedPreferences", "Landroid/content/SharedPreferences;", "<init>", "(Lcom/expedia/bookings/tnl/TnLEvaluator;Landroid/content/SharedPreferences;)V", "isIncentivesV2", "", "()Z", "isIncentivesV2$delegate", "Lkotlin/Lazy;", "shouldLaunchIncentivesScreen", "customerPlacementId", "", "shouldRouteToIncentivesConfirmationScreen", "clearScenarioPref", "", "isIncentivesFlowLaunched", "shouldLaunchIncentives", "getCustomerPlacementIdFromPrefs", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class IncentivesProvider implements IncentiveProviderSource {
    public static final int $stable = 8;

    /* renamed from: isIncentivesV2$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy isIncentivesV2;

    @NotNull
    private final SharedPreferences sharedPreferences;

    @NotNull
    private final TnLEvaluator tnlEvaluator;

    public IncentivesProvider(@NotNull TnLEvaluator tnlEvaluator, @NotNull SharedPreferences sharedPreferences) {
        Intrinsics.checkNotNullParameter(tnlEvaluator, "tnlEvaluator");
        Intrinsics.checkNotNullParameter(sharedPreferences, "sharedPreferences");
        this.tnlEvaluator = tnlEvaluator;
        this.sharedPreferences = sharedPreferences;
        this.isIncentivesV2 = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: com.expedia.bookings.launch.incentives.b
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Boolean.valueOf(IncentivesProvider.isIncentivesV2_delegate$lambda$0(this.f48616d));
            }
        });
    }

    private final String getCustomerPlacementIdFromPrefs() {
        return this.sharedPreferences.getString(BranchConstants.DEEPLINK_CUSTOMER_PLACEMENT, "");
    }

    private final boolean isIncentivesV2() {
        return ((Boolean) this.isIncentivesV2.getValue()).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean isIncentivesV2_delegate$lambda$0(IncentivesProvider incentivesProvider) {
        return TnLEvaluator.DefaultImpls.isVariant$default(incentivesProvider.tnlEvaluator, TnLMVTValue.INCENTIVES_V2, false, 2, null);
    }

    private final boolean shouldLaunchIncentives(String customerPlacementId) {
        return isIncentivesV2() && customerPlacementId != null && !StringsKt.m130339n0(customerPlacementId) && IncentivesWhiteListedIdsKt.getIncentivesWhiteListedIds().contains(customerPlacementId);
    }

    @Override // com.expedia.bookings.p076di.IncentiveProviderSource
    public void clearScenarioPref() {
        this.sharedPreferences.edit().remove(BranchConstants.DEEPLINK_CUSTOMER_PLACEMENT).apply();
    }

    @Override // com.expedia.bookings.p076di.IncentiveProviderSource
    public boolean isIncentivesFlowLaunched() {
        return isIncentivesV2() && this.sharedPreferences.getBoolean(IncentivesConstants.IS_INCENTIVES_FLOW_LAUNCHED, false);
    }

    @Override // com.expedia.bookings.p076di.IncentiveProviderSource
    public boolean shouldLaunchIncentivesScreen(String customerPlacementId) {
        if (!shouldLaunchIncentives(customerPlacementId)) {
            return false;
        }
        this.sharedPreferences.edit().putBoolean(IncentivesConstants.IS_INCENTIVES_FLOW_LAUNCHED, true).apply();
        return true;
    }

    @Override // com.expedia.bookings.p076di.IncentiveProviderSource
    public boolean shouldRouteToIncentivesConfirmationScreen() {
        return isIncentivesV2() && CollectionsKt.m123339k0(IncentivesWhiteListedIdsKt.getIncentivesWhiteListedIds(), getCustomerPlacementIdFromPrefs());
    }
}
