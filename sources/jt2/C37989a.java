package jt2;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import ke.ClientSideAnalytics;
import ke.ClientSideImpressionEventAnalytics;
import ke.UiPrimaryButton;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import s30.TripsCoachmark;

/* compiled from: Extensions.kt */
@Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\u0000¢\u0006\u0004\b\u0004\u0010\u0003\u001a\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0005*\u00020\u0000H\u0000¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m122960d2 = {"Ls30/w4;", "Lke/l;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ls30/w4;)Lke/l;", "b", "Lke/n;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Ls30/w4;)Lke/n;", "trips_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: jt2.a */
/* loaded from: classes2.dex */
public final class C37989a {
    /* renamed from: a */
    public static final ClientSideAnalytics m113989a(@NotNull TripsCoachmark tripsCoachmark) {
        UiPrimaryButton uiPrimaryButton;
        UiPrimaryButton.Analytics1 analytics;
        Intrinsics.checkNotNullParameter(tripsCoachmark, "<this>");
        TripsCoachmark.Button button = tripsCoachmark.getButton();
        if (button == null || (uiPrimaryButton = button.getUiPrimaryButton()) == null || (analytics = uiPrimaryButton.getAnalytics()) == null) {
            return null;
        }
        return analytics.getClientSideAnalytics();
    }

    /* renamed from: b */
    public static final ClientSideAnalytics m113990b(@NotNull TripsCoachmark tripsCoachmark) {
        Intrinsics.checkNotNullParameter(tripsCoachmark, "<this>");
        TripsCoachmark.DismissEventAnalytics dismissEventAnalytics = tripsCoachmark.getDismissEventAnalytics();
        if (dismissEventAnalytics != null) {
            return dismissEventAnalytics.getClientSideAnalytics();
        }
        return null;
    }

    /* renamed from: c */
    public static final ClientSideImpressionEventAnalytics m113991c(@NotNull TripsCoachmark tripsCoachmark) {
        Intrinsics.checkNotNullParameter(tripsCoachmark, "<this>");
        TripsCoachmark.ImpressionAnalytics impressionAnalytics = tripsCoachmark.getImpressionAnalytics();
        if (impressionAnalytics != null) {
            return impressionAnalytics.getClientSideImpressionEventAnalytics();
        }
        return null;
    }
}
