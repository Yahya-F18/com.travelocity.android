package com.expedia.bookings.launch.referral;

import android.content.SharedPreferences;
import com.expedia.analytics.legacy.branch.data.BranchLoggingHelper;
import com.expedia.bookings.data.tnl.TnLMVTValue;
import com.expedia.bookings.p076di.RAFProviderSource;
import com.expedia.bookings.tnl.TnLEvaluator;
import com.expedia.flights.results.oneKeyLoyalty.presentation.view.OneKeyLoyaltyFragment;
import com.expedia.util.BranchUtil;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import okhttp3.HttpUrl;
import org.jetbrains.annotations.NotNull;

/* compiled from: RAFProvider.kt */
@Metadata(m122959d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u0007\u0018\u0000 \u001d2\u00020\u0001:\u0001\u001dB)\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\u0012\u0010\u0012\u001a\u0004\u0018\u00010\u00132\u0006\u0010\u0014\u001a\u00020\u0013H\u0016J\b\u0010\u0015\u001a\u00020\rH\u0016J\b\u0010\u0016\u001a\u00020\rH\u0016J\u0010\u0010\u0017\u001a\u00020\r2\u0006\u0010\u0014\u001a\u00020\u0018H\u0016J\b\u0010\u0019\u001a\u00020\rH\u0016J\b\u0010\u001a\u001a\u00020\rH\u0016J\b\u0010\u001b\u001a\u00020\u001cH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u001b\u0010\f\u001a\u00020\r8VX\u0096\u0084\u0002¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001e"}, m122960d2 = {"Lcom/expedia/bookings/launch/referral/RAFProvider;", "Lcom/expedia/bookings/di/RAFProviderSource;", "tnlEvaluator", "Lcom/expedia/bookings/tnl/TnLEvaluator;", "sharedPreferences", "Landroid/content/SharedPreferences;", "branchUtil", "Lcom/expedia/util/BranchUtil;", "branchLoggingHelper", "Lcom/expedia/analytics/legacy/branch/data/BranchLoggingHelper;", "<init>", "(Lcom/expedia/bookings/tnl/TnLEvaluator;Landroid/content/SharedPreferences;Lcom/expedia/util/BranchUtil;Lcom/expedia/analytics/legacy/branch/data/BranchLoggingHelper;)V", "shouldLaunchRafShortJourney", "", "getShouldLaunchRafShortJourney", "()Z", "shouldLaunchRafShortJourney$delegate", "Lkotlin/Lazy;", "fetchRafCodeFromBranch", "", "deeplink", "isBucketedToV2Onboarding", "shouldRouteToShortJourneyV2", "isRafDeepLink", "Lokhttp3/HttpUrl;", "shouldRouteToShortJourney", "shouldRouteToShortJourneySignInClosed", "clearScenarioPref", "", "Companion", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class RAFProvider implements RAFProviderSource {

    @NotNull
    private static final String UNIVERSAL_LINK_REF_CODE_PARAM = "refcode";

    @NotNull
    private final BranchLoggingHelper branchLoggingHelper;

    @NotNull
    private final BranchUtil branchUtil;

    @NotNull
    private final SharedPreferences sharedPreferences;

    /* renamed from: shouldLaunchRafShortJourney$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy shouldLaunchRafShortJourney;

    @NotNull
    private final TnLEvaluator tnlEvaluator;
    public static final int $stable = 8;

    public RAFProvider(@NotNull TnLEvaluator tnlEvaluator, @NotNull SharedPreferences sharedPreferences, @NotNull BranchUtil branchUtil, @NotNull BranchLoggingHelper branchLoggingHelper) {
        Intrinsics.checkNotNullParameter(tnlEvaluator, "tnlEvaluator");
        Intrinsics.checkNotNullParameter(sharedPreferences, "sharedPreferences");
        Intrinsics.checkNotNullParameter(branchUtil, "branchUtil");
        Intrinsics.checkNotNullParameter(branchLoggingHelper, "branchLoggingHelper");
        this.tnlEvaluator = tnlEvaluator;
        this.sharedPreferences = sharedPreferences;
        this.branchUtil = branchUtil;
        this.branchLoggingHelper = branchLoggingHelper;
        this.shouldLaunchRafShortJourney = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: com.expedia.bookings.launch.referral.a
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Boolean.valueOf(RAFProvider.shouldLaunchRafShortJourney_delegate$lambda$0(this.f48726d));
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean shouldLaunchRafShortJourney_delegate$lambda$0(RAFProvider rAFProvider) {
        return TnLEvaluator.DefaultImpls.isVariant$default(rAFProvider.tnlEvaluator, TnLMVTValue.RAF_SHORT_JOURNEY, false, 2, null);
    }

    @Override // com.expedia.bookings.p076di.RAFProviderSource
    public void clearScenarioPref() {
        this.sharedPreferences.edit().remove(ShortJourneyConstants.SHORT_JOURNEY_UL_SCENARIO).apply();
    }

    @Override // com.expedia.bookings.p076di.RAFProviderSource
    public String fetchRafCodeFromBranch(@NotNull String deeplink) {
        Intrinsics.checkNotNullParameter(deeplink, "deeplink");
        if (TnLEvaluator.DefaultImpls.isVariant$default(this.tnlEvaluator, TnLMVTValue.BRANCH_JSON_LOGGING, false, 2, null)) {
            this.branchLoggingHelper.logBranchCanonicalUrl(deeplink);
        }
        if (!this.branchUtil.isValidCanonicalURL(deeplink)) {
            return null;
        }
        try {
            String strQueryParameter = HttpUrl.INSTANCE.get(deeplink).queryParameter("refcode");
            if (strQueryParameter == null) {
                return null;
            }
            this.sharedPreferences.edit().putString(ShortJourneyConstants.SHORT_JOURNEY_RAF_CODE, strQueryParameter).apply();
            return strQueryParameter;
        } catch (Exception unused) {
            return null;
        }
    }

    @Override // com.expedia.bookings.p076di.RAFProviderSource
    public boolean getShouldLaunchRafShortJourney() {
        return ((Boolean) this.shouldLaunchRafShortJourney.getValue()).booleanValue();
    }

    @Override // com.expedia.bookings.p076di.RAFProviderSource
    public boolean isBucketedToV2Onboarding() {
        return TnLEvaluator.DefaultImpls.isVariant$default(this.tnlEvaluator, TnLMVTValue.ONBOARDING_FRAMEWORK, false, 2, null) && TnLEvaluator.DefaultImpls.isVariant$default(this.tnlEvaluator, TnLMVTValue.ONBOARDING_FLOW_ONEKEY, false, 2, null);
    }

    @Override // com.expedia.bookings.p076di.RAFProviderSource
    public boolean isRafDeepLink(@NotNull HttpUrl deeplink) {
        Intrinsics.checkNotNullParameter(deeplink, "deeplink");
        String strQueryParameter = deeplink.queryParameter("refcode");
        return getShouldLaunchRafShortJourney() && !(strQueryParameter == null || strQueryParameter.length() == 0) && (fetchRafCodeFromBranch(deeplink.getUrl()) != null);
    }

    @Override // com.expedia.bookings.p076di.RAFProviderSource
    public boolean shouldRouteToShortJourney() {
        String string = this.sharedPreferences.getString(ShortJourneyConstants.SHORT_JOURNEY_RAF_CODE, null);
        return (!getShouldLaunchRafShortJourney() || string == null || StringsKt.m130339n0(string)) ? false : true;
    }

    @Override // com.expedia.bookings.p076di.RAFProviderSource
    public boolean shouldRouteToShortJourneySignInClosed() {
        String string = this.sharedPreferences.getString(ShortJourneyConstants.SHORT_JOURNEY_RAF_CODE, null);
        return getShouldLaunchRafShortJourney() && Intrinsics.m123810e(this.sharedPreferences.getString(ShortJourneyConstants.SHORT_JOURNEY_UL_SCENARIO, null), OneKeyLoyaltyFragment.SIGN_IN) && string != null && !StringsKt.m130339n0(string);
    }

    @Override // com.expedia.bookings.p076di.RAFProviderSource
    public boolean shouldRouteToShortJourneyV2() {
        String string = this.sharedPreferences.getString(ShortJourneyConstants.SHORT_JOURNEY_RAF_CODE, null);
        return (!getShouldLaunchRafShortJourney() || this.sharedPreferences.getString(ShortJourneyConstants.SHORT_JOURNEY_UL_SCENARIO, null) == null || string == null || StringsKt.m130339n0(string)) ? false : true;
    }
}
