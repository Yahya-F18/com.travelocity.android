package qi1;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import p707wk.ActivitiesReviewsSortFragment;
import p707wk.ActivityReviewSummary;
import r72.InterfaceC63813b;
import ri1.LXReviewsHeaderData;
import ri1.ReviewRating;
import ri1.ReviewSortTabs;
import sk.ActivityReviewSummaryQuery;
import uz2.AbstractC76863d;

/* compiled from: LXReviewsHeaderMapper.kt */
@Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\t\b\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u001b\u0010\u0007\u001a\u0004\u0018\u00010\u00032\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\t\u001a\u0004\u0018\u00010\u0003*\u00020\u0002H\u0002¢\u0006\u0004\b\t\u0010\b¨\u0006\n"}, m122960d2 = {"Lqi1/b;", "Lr72/b;", "Lsk/g$c;", "Lri1/a;", "<init>", "()V", "remote", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lsk/g$c;)Lri1/a;", "b", "activities_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: qi1.b */
/* loaded from: classes18.dex */
public final class C62438b implements InterfaceC63813b<ActivityReviewSummaryQuery.Data, LXReviewsHeaderData> {
    /* renamed from: b */
    public final LXReviewsHeaderData m194505b(ActivityReviewSummaryQuery.Data cVar) {
        ActivityReviewSummaryQuery.SortTabs eVarM215449b;
        ActivitiesReviewsSortFragment activitiesReviewsSortFragmentM215451a;
        ActivityReviewSummaryQuery.Summary fVarM215450c;
        ActivityReviewSummary activityReviewSummaryM215453a;
        ActivityReviewSummaryQuery.ReviewsComponent dVarM215445a = cVar.getActivityReviews().getReviewsComponent();
        ReviewSortTabs reviewSortTabsM194503b = null;
        String strM215448a = dVarM215445a != null ? dVarM215445a.getHeading() : null;
        ReviewRating reviewRatingM194502a = (dVarM215445a == null || (fVarM215450c = dVarM215445a.getSummary()) == null || (activityReviewSummaryM215453a = fVarM215450c.getActivityReviewSummary()) == null) ? null : C62437a.m194502a(activityReviewSummaryM215453a);
        if (dVarM215445a != null && (eVarM215449b = dVarM215445a.getSortTabs()) != null && (activitiesReviewsSortFragmentM215451a = eVarM215449b.getActivitiesReviewsSortFragment()) != null) {
            reviewSortTabsM194503b = C62437a.m194503b(activitiesReviewsSortFragmentM215451a);
        }
        return new LXReviewsHeaderData(strM215448a, reviewRatingM194502a, reviewSortTabsM194503b);
    }

    @Override // r72.InterfaceC63813b
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public LXReviewsHeaderData mo28671a(ActivityReviewSummaryQuery.Data remote) {
        if (remote != null) {
            return m194505b(remote);
        }
        return null;
    }

    @NotNull
    /* renamed from: d */
    public AbstractC76863d<LXReviewsHeaderData> m194507d(@NotNull AbstractC76863d<ActivityReviewSummaryQuery.Data> abstractC76863d) {
        return InterfaceC63813b.a.m198562a(this, abstractC76863d);
    }
}
