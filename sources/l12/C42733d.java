package l12;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import ke.ClientSideAnalytics;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p353jl.SweepstakesBannerQuery;
import p410ll.AppGrowthButton;
import p410ll.AppGrowthImageFragment;
import p410ll.AppGrowthSummary;

/* compiled from: SweepstakesBannerExtensions.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m122960d2 = {"Ljl/c$d;", "Ll12/c;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljl/c$d;)Ll12/c;", "engagement_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: l12.d */
/* loaded from: classes19.dex */
public final class C42733d {
    @NotNull
    /* renamed from: a */
    public static final SweepstakesBannerData m134654a(@NotNull SweepstakesBannerQuery.Data data) {
        ProgressBar progressBar;
        AppGrowthButton appGrowthButton;
        AppGrowthButton.Analytics bVarM139003c;
        AppGrowthButton appGrowthButton2;
        AppGrowthSummary appGrowthSummary;
        AppGrowthSummary appGrowthSummary2;
        AppGrowthImageFragment appGrowthImageFragment;
        AppGrowthImageFragment.Media aVarM139108b;
        AppGrowthImageFragment.OnImage bVarM139109a;
        Intrinsics.checkNotNullParameter(data, "<this>");
        SweepstakesBannerQuery.Logo logo = data.getSweepstakesBanner().getLogo();
        ClientSideAnalytics c40191lM139009a = null;
        String strM139112b = (logo == null || (appGrowthImageFragment = logo.getAppGrowthImageFragment()) == null || (aVarM139108b = appGrowthImageFragment.getMedia()) == null || (bVarM139109a = aVarM139108b.getOnImage()) == null) ? null : bVarM139109a.getUrl();
        String str = strM139112b == null ? "" : strM139112b;
        SweepstakesBannerQuery.Summary summary = data.getSweepstakesBanner().getSummary();
        String strM139363c = (summary == null || (appGrowthSummary2 = summary.getAppGrowthSummary()) == null) ? null : appGrowthSummary2.getHeading();
        String str2 = strM139363c == null ? "" : strM139363c;
        SweepstakesBannerQuery.Summary summary2 = data.getSweepstakesBanner().getSummary();
        String strM139362b = (summary2 == null || (appGrowthSummary = summary2.getAppGrowthSummary()) == null) ? null : appGrowthSummary.getDescription();
        String str3 = strM139362b == null ? "" : strM139362b;
        SweepstakesBannerQuery.ProgressBar progressBar2 = data.getSweepstakesBanner().getProgressBar();
        if (progressBar2 != null) {
            float fM139134b = progressBar2.getProgressBarFragment().getPercent() / 100;
            String strM139136d = progressBar2.getProgressBarFragment().getTitle();
            if (strM139136d == null) {
                strM139136d = "";
            }
            String strM139135c = progressBar2.getProgressBarFragment().getProgressDescription();
            if (strM139135c == null) {
                strM139135c = "";
            }
            progressBar = new ProgressBar(fM139134b, strM139136d, strM139135c, progressBar2.getProgressBarFragment().getAccessibilityLabel());
        } else {
            progressBar = null;
        }
        SweepstakesBannerQuery.PrimaryButton primaryButton = data.getSweepstakesBanner().getPrimaryButton();
        String strM139004d = (primaryButton == null || (appGrowthButton2 = primaryButton.getAppGrowthButton()) == null) ? null : appGrowthButton2.getPrimary();
        String str4 = strM139004d == null ? "" : strM139004d;
        ClientSideAnalytics clientSideAnalytics = data.getSweepstakesBanner().getClientSideAnalyticsImpression().getClientSideAnalytics();
        SweepstakesBannerQuery.PrimaryButton primaryButton2 = data.getSweepstakesBanner().getPrimaryButton();
        if (primaryButton2 != null && (appGrowthButton = primaryButton2.getAppGrowthButton()) != null && (bVarM139003c = appGrowthButton.getAnalytics()) != null) {
            c40191lM139009a = bVarM139003c.getClientSideAnalytics();
        }
        return new SweepstakesBannerData(str, str2, str3, progressBar, str4, new Analytics(clientSideAnalytics, c40191lM139009a, data.getSweepstakesBanner().getClientSideAnalytics().getClientSideAnalytics()));
    }
}
