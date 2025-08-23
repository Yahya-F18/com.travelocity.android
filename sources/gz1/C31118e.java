package gz1;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.jvm.internal.Intrinsics;
import n10.EgdsSearchFormLocationField;
import n10.OpenTypeaheadActionFragment;
import org.jetbrains.annotations.NotNull;
import p183dn.DestinationRecommendationAnalytics;
import p545qn.TypeaheadSearchFormFragment;
import q10.SearchFormClientSideAnalyticsFragment;

/* compiled from: WishlistUtil.kt */
@Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0015\u0010\u0005\u001a\u0004\u0018\u00010\u0004*\u00020\u0001H\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u0015\u0010\b\u001a\u0004\u0018\u00010\u0007*\u00020\u0000H\u0000¢\u0006\u0004\b\b\u0010\t\u001a\u0015\u0010\n\u001a\u0004\u0018\u00010\u0007*\u00020\u0000H\u0000¢\u0006\u0004\b\n\u0010\t\u001a\u0015\u0010\u000b\u001a\u0004\u0018\u00010\u0007*\u00020\u0000H\u0000¢\u0006\u0004\b\u000b\u0010\t\u001a\u0013\u0010\r\u001a\u00020\u0007*\u00020\fH\u0000¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m122960d2 = {"Lqn/a$a;", "Ln10/a;", "d", "(Lqn/a$a;)Ln10/a;", "Ln10/n$b;", "e", "(Ln10/a;)Ln10/n$b;", "Ldn/k2;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqn/a$a;)Ldn/k2;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "b", "Lq10/u1;", PhoneLaunchActivity.TAG, "(Lq10/u1;)Ldn/k2;", "destination_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: gz1.e */
/* loaded from: classes18.dex */
public final class C31118e {
    /* renamed from: a */
    public static final DestinationRecommendationAnalytics m92788a(@NotNull TypeaheadSearchFormFragment.Element element) {
        EgdsSearchFormLocationField.Action action;
        OpenTypeaheadActionFragment openTypeaheadActionFragment;
        OpenTypeaheadActionFragment.Analytics analytics;
        SearchFormClientSideAnalyticsFragment searchFormClientSideAnalyticsFragment;
        Intrinsics.checkNotNullParameter(element, "<this>");
        EgdsSearchFormLocationField egdsSearchFormLocationField = element.getEgdsSearchFormLocationField();
        if (egdsSearchFormLocationField == null || (action = egdsSearchFormLocationField.getAction()) == null || (openTypeaheadActionFragment = action.getOpenTypeaheadActionFragment()) == null || (analytics = openTypeaheadActionFragment.getAnalytics()) == null || (searchFormClientSideAnalyticsFragment = analytics.getSearchFormClientSideAnalyticsFragment()) == null) {
            return null;
        }
        return m92793f(searchFormClientSideAnalyticsFragment);
    }

    /* renamed from: b */
    public static final DestinationRecommendationAnalytics m92789b(@NotNull TypeaheadSearchFormFragment.Element element) {
        EgdsSearchFormLocationField.ChangeAnalytics changeAnalytics;
        SearchFormClientSideAnalyticsFragment searchFormClientSideAnalyticsFragment;
        Intrinsics.checkNotNullParameter(element, "<this>");
        EgdsSearchFormLocationField egdsSearchFormLocationField = element.getEgdsSearchFormLocationField();
        if (egdsSearchFormLocationField == null || (changeAnalytics = egdsSearchFormLocationField.getChangeAnalytics()) == null || (searchFormClientSideAnalyticsFragment = changeAnalytics.getSearchFormClientSideAnalyticsFragment()) == null) {
            return null;
        }
        return m92793f(searchFormClientSideAnalyticsFragment);
    }

    /* renamed from: c */
    public static final DestinationRecommendationAnalytics m92790c(@NotNull TypeaheadSearchFormFragment.Element element) {
        EgdsSearchFormLocationField.CloseAnalytics closeAnalytics;
        SearchFormClientSideAnalyticsFragment searchFormClientSideAnalyticsFragment;
        Intrinsics.checkNotNullParameter(element, "<this>");
        EgdsSearchFormLocationField egdsSearchFormLocationField = element.getEgdsSearchFormLocationField();
        if (egdsSearchFormLocationField == null || (closeAnalytics = egdsSearchFormLocationField.getCloseAnalytics()) == null || (searchFormClientSideAnalyticsFragment = closeAnalytics.getSearchFormClientSideAnalyticsFragment()) == null) {
            return null;
        }
        return m92793f(searchFormClientSideAnalyticsFragment);
    }

    /* renamed from: d */
    public static final EgdsSearchFormLocationField m92791d(@NotNull TypeaheadSearchFormFragment.Element element) {
        Intrinsics.checkNotNullParameter(element, "<this>");
        return element.getEgdsSearchFormLocationField();
    }

    /* renamed from: e */
    public static final OpenTypeaheadActionFragment.Info m92792e(@NotNull EgdsSearchFormLocationField egdsSearchFormLocationField) {
        OpenTypeaheadActionFragment openTypeaheadActionFragment;
        Intrinsics.checkNotNullParameter(egdsSearchFormLocationField, "<this>");
        EgdsSearchFormLocationField.Action action = egdsSearchFormLocationField.getAction();
        if (action == null || (openTypeaheadActionFragment = action.getOpenTypeaheadActionFragment()) == null) {
            return null;
        }
        return openTypeaheadActionFragment.getInfo();
    }

    @NotNull
    /* renamed from: f */
    public static final DestinationRecommendationAnalytics m92793f(@NotNull SearchFormClientSideAnalyticsFragment searchFormClientSideAnalyticsFragment) {
        Intrinsics.checkNotNullParameter(searchFormClientSideAnalyticsFragment, "<this>");
        return new DestinationRecommendationAnalytics(searchFormClientSideAnalyticsFragment.getLinkName(), searchFormClientSideAnalyticsFragment.getReferrerId(), searchFormClientSideAnalyticsFragment.getEventType(), C41063f.m123527n());
    }
}
