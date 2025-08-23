package ki1;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import ge.EgdsFullScreenDialog;
import ge.EgdsHeading;
import ge.EgdsStandardBadge;
import ge.EgdsStylizedText;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import jh1.DetailLinkData;
import jh1.LXBadgeRating;
import ke.ClientSideAnalytics;
import kotlin.Metadata;
import kotlin.collections.C41064g;
import kotlin.jvm.internal.SourceDebugExtension;
import li1.LXActivityReview;
import li1.LXOverviewColumn;
import li1.LXOverviewContent;
import li1.LXOverviewDataModel;
import li1.LXOverviewLocation;
import li1.LXOverviewPriceModel;
import li1.LXOverviewSubHeading;
import li1.LXReviewSummary;
import li1.LXRowContent;
import li1.ReviewComments;
import org.jetbrains.annotations.NotNull;
import p707wk.ActivityLinkDialogTrigger;
import p707wk.ActivityLocationMapDialog;
import p707wk.ActivityReviewCommentsDialog;
import p707wk.ActivityReviewsSummary;
import r72.InterfaceC63813b;
import sk.ActivityOverviewQuery;
import uk.ActivityCardSectionContentFragment;
import uz2.AbstractC76863d;

/* compiled from: LXOverviewMapper.kt */
@Metadata(m122959d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\t\b\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u001b\u0010\u0007\u001a\u0004\u0018\u00010\u00032\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\n\u001a\u0004\u0018\u00010\u0003*\u00020\tH\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\f*\b\u0012\u0004\u0012\u00020\r0\fH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u001f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\f*\b\u0012\u0004\u0012\u00020\u00110\fH\u0002¢\u0006\u0004\b\u0013\u0010\u0010J\u0013\u0010\u0016\u001a\u00020\u0015*\u00020\u0014H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u0013\u0010\u001a\u001a\u00020\u0019*\u00020\u0018H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u0013\u0010\u001e\u001a\u00020\u001d*\u00020\u001cH\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u0013\u0010!\u001a\u00020 *\u00020\u001cH\u0002¢\u0006\u0004\b!\u0010\"J\u0015\u0010%\u001a\u0004\u0018\u00010$*\u00020#H\u0002¢\u0006\u0004\b%\u0010&¨\u0006'"}, m122960d2 = {"Lki1/a;", "Lr72/b;", "Lsk/e$e;", "Lli1/f;", "<init>", "()V", "remote", "j", "(Lsk/e$e;)Lli1/f;", "Lsk/e$j;", "i", "(Lsk/e$j;)Lli1/f;", "", "Luk/s$a;", "Lli1/b;", "b", "(Ljava/util/List;)Ljava/util/List;", "Luk/s$c;", "Lli1/m;", "d", "Lsk/e$k;", "Lli1/h;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lsk/e$k;)Lli1/h;", "Lsk/e$o;", "Lli1/j;", "e", "(Lsk/e$o;)Lli1/j;", "Lwk/h7;", "Lli1/l;", "g", "(Lwk/h7;)Lli1/l;", "Ljh1/d;", PhoneLaunchActivity.TAG, "(Lwk/h7;)Ljh1/d;", "Lwk/u6;", "Ljh1/b;", "h", "(Lwk/u6;)Ljh1/b;", "activities_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: ki1.a */
/* loaded from: classes18.dex */
public final class C40509a implements InterfaceC63813b<ActivityOverviewQuery.Data, LXOverviewDataModel> {
    /* renamed from: b */
    public final List<LXOverviewColumn> m121658b(List<ActivityCardSectionContentFragment.Column> list) {
        List<ActivityCardSectionContentFragment.Column> list2 = list;
        ArrayList arrayList = new ArrayList(C41064g.m123540y(list2, 10));
        Iterator<T> it = list2.iterator();
        while (it.hasNext()) {
            arrayList.add(new LXOverviewColumn(m121660d(((ActivityCardSectionContentFragment.Column) it.next()).m237626a())));
        }
        return arrayList;
    }

    /* renamed from: c */
    public final LXOverviewPriceModel m121659c(ActivityOverviewQuery.PriceDisplay kVar) {
        return new LXOverviewPriceModel(kVar.getPriceLockup(), kVar.getDisclaimer());
    }

    /* renamed from: d */
    public final List<LXRowContent> m121660d(List<ActivityCardSectionContentFragment.Row> list) {
        List<ActivityCardSectionContentFragment.Row> list2 = list;
        ArrayList arrayList = new ArrayList(C41064g.m123540y(list2, 10));
        for (ActivityCardSectionContentFragment.Row row : list2) {
            arrayList.add(new LXRowContent(row.getActivityCardHtmlContentFragment(), row.getActivityCardTextListContentFragment()));
        }
        return arrayList;
    }

    /* renamed from: e */
    public final LXOverviewSubHeading m121661e(ActivityOverviewQuery.SubHeading oVar) {
        return new LXOverviewSubHeading(oVar.getEgdsTextWrapper());
    }

    /* renamed from: f */
    public final LXBadgeRating m121662f(ActivityReviewsSummary activityReviewsSummary) {
        EgdsStandardBadge egdsStandardBadge;
        ActivityReviewCommentsDialog.Trigger trigger;
        ActivityLinkDialogTrigger activityLinkDialogTrigger;
        ActivityReviewCommentsDialog.Trigger trigger2;
        ActivityLinkDialogTrigger activityLinkDialogTrigger2;
        ActivityLinkDialogTrigger.Analytics analytics;
        ActivityReviewsSummary.ReviewCommentsDialog reviewCommentsDialog = activityReviewsSummary.getReviewCommentsDialog();
        String accessibility = null;
        ActivityReviewCommentsDialog activityReviewCommentsDialog = reviewCommentsDialog != null ? reviewCommentsDialog.getActivityReviewCommentsDialog() : null;
        ActivityReviewsSummary.ReviewSuperlative reviewSuperlative = activityReviewsSummary.getReviewSuperlative();
        EgdsStylizedText egdsStylizedText = reviewSuperlative != null ? reviewSuperlative.getEgdsStylizedText() : null;
        ActivityReviewsSummary.ReviewRatingBadge reviewRatingBadge = activityReviewsSummary.getReviewRatingBadge();
        EgdsStandardBadge egdsStandardBadge2 = reviewRatingBadge != null ? reviewRatingBadge.getEgdsStandardBadge() : null;
        ReviewComments reviewComments = new ReviewComments(activityReviewCommentsDialog != null ? activityReviewCommentsDialog.getActivityId() : null, activityReviewCommentsDialog != null ? activityReviewCommentsDialog.getDialog() : null, activityReviewCommentsDialog != null ? activityReviewCommentsDialog.getTrigger() : null, (activityReviewCommentsDialog == null || (trigger2 = activityReviewCommentsDialog.getTrigger()) == null || (activityLinkDialogTrigger2 = trigger2.getActivityLinkDialogTrigger()) == null || (analytics = activityLinkDialogTrigger2.getAnalytics()) == null) ? null : analytics.getClientSideAnalytics());
        String label = (activityReviewCommentsDialog == null || (trigger = activityReviewCommentsDialog.getTrigger()) == null || (activityLinkDialogTrigger = trigger.getActivityLinkDialogTrigger()) == null) ? null : activityLinkDialogTrigger.getLabel();
        DetailLinkData detailLinkDataM121664h = activityReviewCommentsDialog != null ? m121664h(activityReviewCommentsDialog) : null;
        ActivityReviewsSummary.ReviewRatingBadge reviewRatingBadge2 = activityReviewsSummary.getReviewRatingBadge();
        if (reviewRatingBadge2 != null && (egdsStandardBadge = reviewRatingBadge2.getEgdsStandardBadge()) != null) {
            accessibility = egdsStandardBadge.getAccessibility();
        }
        return new LXBadgeRating(egdsStandardBadge2, egdsStylizedText, label, reviewComments, detailLinkDataM121664h, accessibility);
    }

    /* renamed from: g */
    public final LXReviewSummary m121663g(ActivityReviewsSummary activityReviewsSummary) {
        return new LXReviewSummary(activityReviewsSummary.getAverageScore(), activityReviewsSummary.getDisclaimer(), activityReviewsSummary.getSectionRef());
    }

    /* renamed from: h */
    public final DetailLinkData m121664h(ActivityReviewCommentsDialog activityReviewCommentsDialog) {
        ActivityLinkDialogTrigger activityLinkDialogTrigger = activityReviewCommentsDialog.getTrigger().getActivityLinkDialogTrigger();
        if (activityLinkDialogTrigger == null) {
            return null;
        }
        String label = activityLinkDialogTrigger.getLabel();
        ActivityLinkDialogTrigger.LinkGraphic linkGraphic = activityLinkDialogTrigger.getLinkGraphic();
        return new DetailLinkData(activityLinkDialogTrigger.getAccessibility(), label, linkGraphic != null ? linkGraphic.getIcon() : null, null);
    }

    /* renamed from: i */
    public final LXOverviewDataModel m121665i(ActivityOverviewQuery.Overview jVar) {
        LXOverviewPriceModel c44038hM121659c;
        ArrayList arrayList;
        ActivityReviewsSummary activityReviewsSummaryM215427a;
        ActivityOverviewQuery.Map iVarM215412b;
        ActivityLocationMapDialog activityLocationMapDialogM215413a;
        ActivityLocationMapDialog.Trigger trigger;
        ActivityLocationMapDialog.OnActivityMapDialogTrigger onActivityMapDialogTrigger;
        ActivityLocationMapDialog.Analytics analytics;
        ActivityOverviewQuery.Map iVarM215412b2;
        ActivityLocationMapDialog activityLocationMapDialogM215413a2;
        ActivityLocationMapDialog.Dialog dialog;
        EgdsFullScreenDialog egdsFullScreenDialog;
        EgdsFullScreenDialog.CloseAnalytics closeAnalytics;
        ActivityReviewsSummary activityReviewsSummaryM215427a2;
        ActivityOverviewQuery.PriceDisplay kVarM215418d = jVar.getPriceDisplay();
        LXBadgeRating lXBadgeRatingM121662f = null;
        if (kVarM215418d == null || (c44038hM121659c = m121659c(kVarM215418d)) == null) {
            return null;
        }
        EgdsHeading egdsHeadingM215409a = jVar.getHeading().getEgdsHeading();
        List<ActivityOverviewQuery.SubHeading> listM215420f = jVar.m215420f();
        if (listM215420f != null) {
            List<ActivityOverviewQuery.SubHeading> list = listM215420f;
            ArrayList arrayList2 = new ArrayList(C41064g.m123540y(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                arrayList2.add(m121661e((ActivityOverviewQuery.SubHeading) it.next()));
            }
            arrayList = arrayList2;
        } else {
            arrayList = null;
        }
        ActivityOverviewQuery.ReviewSummary nVarM215419e = jVar.getReviewSummary();
        LXActivityReview lXActivityReview = new LXActivityReview((nVarM215419e == null || (activityReviewsSummaryM215427a2 = nVarM215419e.getActivityReviewsSummary()) == null) ? null : m121663g(activityReviewsSummaryM215427a2));
        ActivityOverviewQuery.Location hVarM215417c = jVar.getLocation();
        List<ActivityOverviewQuery.Content> listM215411a = hVarM215417c != null ? hVarM215417c.m215411a() : null;
        ActivityOverviewQuery.Location hVarM215417c2 = jVar.getLocation();
        ActivityOverviewQuery.Map iVarM215412b3 = hVarM215417c2 != null ? hVarM215417c2.getMap() : null;
        ActivityOverviewQuery.Location hVarM215417c3 = jVar.getLocation();
        ClientSideAnalytics clientSideAnalytics = (hVarM215417c3 == null || (iVarM215412b2 = hVarM215417c3.getMap()) == null || (activityLocationMapDialogM215413a2 = iVarM215412b2.getActivityLocationMapDialog()) == null || (dialog = activityLocationMapDialogM215413a2.getDialog()) == null || (egdsFullScreenDialog = dialog.getEgdsFullScreenDialog()) == null || (closeAnalytics = egdsFullScreenDialog.getCloseAnalytics()) == null) ? null : closeAnalytics.getClientSideAnalytics();
        ActivityOverviewQuery.Location hVarM215417c4 = jVar.getLocation();
        LXOverviewLocation c44037g = new LXOverviewLocation(listM215411a, iVarM215412b3, clientSideAnalytics, (hVarM215417c4 == null || (iVarM215412b = hVarM215417c4.getMap()) == null || (activityLocationMapDialogM215413a = iVarM215412b.getActivityLocationMapDialog()) == null || (trigger = activityLocationMapDialogM215413a.getTrigger()) == null || (onActivityMapDialogTrigger = trigger.getOnActivityMapDialogTrigger()) == null || (analytics = onActivityMapDialogTrigger.getAnalytics()) == null) ? null : analytics.getClientSideAnalytics());
        LXOverviewContent lXOverviewContent = new LXOverviewContent(m121658b(jVar.getContents().getActivityCardSectionContentFragment().m237624a()));
        ActivityOverviewQuery.ReviewSummary nVarM215419e2 = jVar.getReviewSummary();
        if (nVarM215419e2 != null && (activityReviewsSummaryM215427a = nVarM215419e2.getActivityReviewsSummary()) != null) {
            lXBadgeRatingM121662f = m121662f(activityReviewsSummaryM215427a);
        }
        return new LXOverviewDataModel(egdsHeadingM215409a, arrayList, c44038hM121659c, lXActivityReview, c44037g, lXOverviewContent, lXBadgeRatingM121662f);
    }

    @Override // r72.InterfaceC63813b
    /* renamed from: j, reason: merged with bridge method [inline-methods] */
    public LXOverviewDataModel mo28671a(ActivityOverviewQuery.Data remote) {
        ActivityOverviewQuery.Overview jVarM215400a;
        if (remote == null || (jVarM215400a = remote.getActivityInfo().getOverview()) == null) {
            return null;
        }
        return m121665i(jVarM215400a);
    }

    @NotNull
    /* renamed from: k */
    public AbstractC76863d<LXOverviewDataModel> m121667k(@NotNull AbstractC76863d<ActivityOverviewQuery.Data> abstractC76863d) {
        return InterfaceC63813b.a.m198562a(this, abstractC76863d);
    }
}
