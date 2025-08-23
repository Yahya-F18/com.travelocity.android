package qi1;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import ge.EgdsStylizedText;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41064g;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p707wk.ActivitiesReviewsSortFragment;
import p707wk.ActivityNavigationTabFragment;
import p707wk.ActivityReview;
import p707wk.ActivityReviewSummary;
import ri1.ReviewItem;
import ri1.ReviewRating;
import ri1.ReviewSortTabItem;
import ri1.ReviewSortTabs;
import sk.ActivityReviewsCommentQuery;

/* compiled from: LXReviewsExtension.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0011\u0010\u0006\u001a\u00020\u0005*\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007\u001a#\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\b*\f\u0012\u0006\u0012\u0004\u0018\u00010\t\u0018\u00010\b¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, m122960d2 = {"Lwk/c7;", "Lri1/f;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lwk/c7;)Lri1/f;", "Lwk/a;", "Lri1/h;", "b", "(Lwk/a;)Lri1/h;", "", "Lsk/h$b;", "Lri1/e;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Ljava/util/List;)Ljava/util/List;", "activities_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: qi1.a */
/* loaded from: classes18.dex */
public final class C62437a {
    @NotNull
    /* renamed from: a */
    public static final ReviewRating m194502a(@NotNull ActivityReviewSummary activityReviewSummary) {
        Intrinsics.checkNotNullParameter(activityReviewSummary, "<this>");
        EgdsStylizedText egdsStylizedText = activityReviewSummary.getAverageScore().getEgdsStylizedText();
        ActivityReviewSummary.ReviewSuperlative reviewSuperlative = activityReviewSummary.getReviewSuperlative();
        EgdsStylizedText egdsStylizedText2 = reviewSuperlative != null ? reviewSuperlative.getEgdsStylizedText() : null;
        String reviewCountMessage = activityReviewSummary.getReviewCountMessage();
        ActivityReviewSummary.Disclaimer disclaimer = activityReviewSummary.getDisclaimer();
        return new ReviewRating(egdsStylizedText, egdsStylizedText2, reviewCountMessage, disclaimer != null ? disclaimer.getActivityDisclaimerDialogObject() : null);
    }

    @NotNull
    /* renamed from: b */
    public static final ReviewSortTabs m194503b(@NotNull ActivitiesReviewsSortFragment activitiesReviewsSortFragment) {
        Intrinsics.checkNotNullParameter(activitiesReviewsSortFragment, "<this>");
        String heading = activitiesReviewsSortFragment.getHeading();
        List<ActivitiesReviewsSortFragment.Tab> listM250905b = activitiesReviewsSortFragment.m250905b();
        ArrayList arrayList = new ArrayList(C41064g.m123540y(listM250905b, 10));
        Iterator<T> it = listM250905b.iterator();
        while (it.hasNext()) {
            ActivityNavigationTabFragment activityNavigationTabFragment = ((ActivitiesReviewsSortFragment.Tab) it.next()).getActivityNavigationTabFragment();
            String label = activityNavigationTabFragment.getLabel();
            Boolean selected = activityNavigationTabFragment.getSelected();
            ActivityNavigationTabFragment.ClickAction clickAction = activityNavigationTabFragment.getClickAction();
            arrayList.add(new ReviewSortTabItem(label, selected, clickAction != null ? clickAction.getActivitySelectionClickActionFragment() : null));
        }
        return new ReviewSortTabs(heading, arrayList);
    }

    /* renamed from: c */
    public static final List<ReviewItem> m194504c(List<ActivityReviewsCommentQuery.Comment> list) {
        ActivityReview.OverallScoreMessage overallScoreMessage;
        if (list == null) {
            return null;
        }
        List<ActivityReviewsCommentQuery.Comment> list2 = list;
        ArrayList arrayList = new ArrayList(C41064g.m123540y(list2, 10));
        for (ActivityReviewsCommentQuery.Comment comment : list2) {
            ActivityReview activityReview = comment != null ? comment.getActivityReview() : null;
            String text = activityReview != null ? activityReview.getText() : null;
            arrayList.add(new ReviewItem(activityReview != null ? activityReview.getAuthor() : null, text, activityReview != null ? activityReview.getReviewedOn() : null, activityReview != null ? activityReview.getFormattedActivityDate() : null, activityReview != null ? activityReview.getFormattedSubmissionDate() : null, (activityReview == null || (overallScoreMessage = activityReview.getOverallScoreMessage()) == null) ? null : overallScoreMessage.getEgdsHeading(), activityReview != null ? activityReview.getUserLocation() : null));
        }
        return arrayList;
    }
}
