package q12;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.egds.tokens.C18515R;
import ke.ClientSideAnalytics;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p353jl.TriviaSubmitMutation;
import p410ll.AppGrowthButton;
import p410ll.AppGrowthImageFragment;

/* compiled from: TriviaSubmitExtensions.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0005*\u00020\u0004H\u0000¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m122960d2 = {"Ljl/j$d;", "Lq12/b;", "b", "(Ljl/j$d;)Lq12/b;", "Ljl/j$i;", "Lq12/a;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljl/j$i;)Lq12/a;", "engagement_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: q12.m */
/* loaded from: classes19.dex */
public final class C61844m {
    /* renamed from: a */
    public static final Analytics m192971a(@NotNull TriviaSubmitMutation.TriviaSubmit triviaSubmit) {
        AppGrowthButton appGrowthButton;
        ClientSideAnalytics clientSideAnalytics;
        Intrinsics.checkNotNullParameter(triviaSubmit, "<this>");
        TriviaSubmitMutation.PrimaryButton primaryButton = triviaSubmit.getPrimaryButton();
        if (primaryButton == null || (appGrowthButton = primaryButton.getAppGrowthButton()) == null) {
            return null;
        }
        ClientSideAnalytics clientSideAnalytics2 = triviaSubmit.getClientSideAnalytics().getClientSideAnalytics();
        AppGrowthButton.Analytics analytics = appGrowthButton.getAnalytics();
        if (analytics == null || (clientSideAnalytics = analytics.getClientSideAnalytics()) == null) {
            return null;
        }
        return new Analytics(clientSideAnalytics2, clientSideAnalytics);
    }

    /* renamed from: b */
    public static final SweepstakesGameplayCompletionData m192972b(@NotNull TriviaSubmitMutation.Data data) {
        String url;
        String heading;
        String subheading;
        String description;
        AppGrowthButton appGrowthButton;
        String primary;
        Analytics analyticsM192971a;
        Intrinsics.checkNotNullParameter(data, "<this>");
        AppGrowthImageFragment.OnImage onImage = data.getTriviaSubmit().getLogo().getAppGrowthImageFragment().getMedia().getOnImage();
        if (onImage == null || (url = onImage.getUrl()) == null || (heading = data.getTriviaSubmit().getHeading()) == null || (subheading = data.getTriviaSubmit().getSubheading()) == null || (description = data.getTriviaSubmit().getDescription()) == null) {
            return null;
        }
        int i14 = C18515R.drawable.icon__share;
        TriviaSubmitMutation.PrimaryButton primaryButton = data.getTriviaSubmit().getPrimaryButton();
        if (primaryButton == null || (appGrowthButton = primaryButton.getAppGrowthButton()) == null || (primary = appGrowthButton.getPrimary()) == null || (analyticsM192971a = m192971a(data.getTriviaSubmit())) == null) {
            return null;
        }
        return new SweepstakesGameplayCompletionData(url, heading, subheading, description, i14, primary, analyticsM192971a);
    }
}
