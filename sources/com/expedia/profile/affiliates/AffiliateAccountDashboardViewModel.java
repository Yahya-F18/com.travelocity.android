package com.expedia.profile.affiliates;

import android.content.Context;
import androidx.view.AbstractC4086d1;
import com.expedia.bookings.data.tnl.TnLMVTValue;
import com.expedia.bookings.tnl.TnLEvaluator;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: AffiliateAccountDashboardViewModel.kt */
@Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u000e\b\u0007\u0018\u00002\u00020\u0001B!\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\r\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fJ\u0015\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u0010\u0010\u0011R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u001c¨\u0006\u001d"}, m122960d2 = {"Lcom/expedia/profile/affiliates/AffiliateAccountDashboardViewModel;", "Landroidx/lifecycle/d1;", "Lcom/expedia/profile/affiliates/AffiliateAccountDashBoardRepository;", "affiliateAccountDashBoardRepository", "Lcom/expedia/profile/affiliates/DashboardQualtricsSurveyImpl;", "dashboardQualtricsSurveyImpl", "Lcom/expedia/bookings/tnl/TnLEvaluator;", "tnLEvaluator", "<init>", "(Lcom/expedia/profile/affiliates/AffiliateAccountDashBoardRepository;Lcom/expedia/profile/affiliates/DashboardQualtricsSurveyImpl;Lcom/expedia/bookings/tnl/TnLEvaluator;)V", "", "shouldShowQualtricsSurvey", "()Z", "Landroid/content/Context;", "context", "", "saveDashBoardQualtricsSurvey", "(Landroid/content/Context;)V", "Lcom/expedia/profile/affiliates/AffiliateAccountDashBoardRepository;", "getAffiliateAccountDashBoardRepository", "()Lcom/expedia/profile/affiliates/AffiliateAccountDashBoardRepository;", "setAffiliateAccountDashBoardRepository", "(Lcom/expedia/profile/affiliates/AffiliateAccountDashBoardRepository;)V", "Lcom/expedia/profile/affiliates/DashboardQualtricsSurveyImpl;", "getDashboardQualtricsSurveyImpl", "()Lcom/expedia/profile/affiliates/DashboardQualtricsSurveyImpl;", "setDashboardQualtricsSurveyImpl", "(Lcom/expedia/profile/affiliates/DashboardQualtricsSurveyImpl;)V", "Lcom/expedia/bookings/tnl/TnLEvaluator;", "profile_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public final class AffiliateAccountDashboardViewModel extends AbstractC4086d1 {
    public static final int $stable = 8;

    @NotNull
    private AffiliateAccountDashBoardRepository affiliateAccountDashBoardRepository;

    @NotNull
    private DashboardQualtricsSurveyImpl dashboardQualtricsSurveyImpl;

    @NotNull
    private final TnLEvaluator tnLEvaluator;

    public AffiliateAccountDashboardViewModel(@NotNull AffiliateAccountDashBoardRepository affiliateAccountDashBoardRepository, @NotNull DashboardQualtricsSurveyImpl dashboardQualtricsSurveyImpl, @NotNull TnLEvaluator tnLEvaluator) {
        Intrinsics.checkNotNullParameter(affiliateAccountDashBoardRepository, "affiliateAccountDashBoardRepository");
        Intrinsics.checkNotNullParameter(dashboardQualtricsSurveyImpl, "dashboardQualtricsSurveyImpl");
        Intrinsics.checkNotNullParameter(tnLEvaluator, "tnLEvaluator");
        this.affiliateAccountDashBoardRepository = affiliateAccountDashBoardRepository;
        this.dashboardQualtricsSurveyImpl = dashboardQualtricsSurveyImpl;
        this.tnLEvaluator = tnLEvaluator;
    }

    @NotNull
    public final AffiliateAccountDashBoardRepository getAffiliateAccountDashBoardRepository() {
        return this.affiliateAccountDashBoardRepository;
    }

    @NotNull
    public final DashboardQualtricsSurveyImpl getDashboardQualtricsSurveyImpl() {
        return this.dashboardQualtricsSurveyImpl;
    }

    public final void saveDashBoardQualtricsSurvey(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.affiliateAccountDashBoardRepository.setDashBoardQualtricsSurveyValue$profile_release(true);
        this.dashboardQualtricsSurveyImpl.showSurvey(context, "SV_8BNcLWJGf9JVr9Q", "SI_1NugO6a8hFkh6TQ");
    }

    public final void setAffiliateAccountDashBoardRepository(@NotNull AffiliateAccountDashBoardRepository affiliateAccountDashBoardRepository) {
        Intrinsics.checkNotNullParameter(affiliateAccountDashBoardRepository, "<set-?>");
        this.affiliateAccountDashBoardRepository = affiliateAccountDashBoardRepository;
    }

    public final void setDashboardQualtricsSurveyImpl(@NotNull DashboardQualtricsSurveyImpl dashboardQualtricsSurveyImpl) {
        Intrinsics.checkNotNullParameter(dashboardQualtricsSurveyImpl, "<set-?>");
        this.dashboardQualtricsSurveyImpl = dashboardQualtricsSurveyImpl;
    }

    public final boolean shouldShowQualtricsSurvey() {
        return TnLEvaluator.DefaultImpls.isVariant$default(this.tnLEvaluator, TnLMVTValue.AFFILIATE_DUET_SURVEY_FOR_AFFILIATE_DASHBOARD, false, 2, null) && !this.affiliateAccountDashBoardRepository.getDashBoardQualtricsSurveyValue$profile_release();
    }
}
