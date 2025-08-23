package sh1;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import ge.EgdsExpandoListItemFragment;
import ge.EgdsHeading;
import ge.EgdsPlainText;
import ge.EgdsTextWrapper;
import java.util.ArrayList;
import java.util.List;
import ke.ClientSideAnalytics;
import kotlin.Metadata;
import kotlin.collections.C41064g;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.SourceDebugExtension;
import p707wk.ActivityFAQ;
import p707wk.ActivityFaqs;
import sk.ActivityFaqQuery;
import th1.LXFaqDataModel;
import th1.LXFaqItem;

/* compiled from: LXFaqMapper.kt */
@Metadata(m122959d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0013\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u0002¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u001f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0004*\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Lsk/b$c;", "Lth1/a;", "b", "(Lsk/b$c;)Lth1/a;", "", "Lwk/o1$c;", "Lth1/b;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Ljava/util/List;)Ljava/util/List;", "activities_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: sh1.b */
/* loaded from: classes18.dex */
public final class C68729b {
    /* renamed from: b */
    public static final LXFaqDataModel m214820b(ActivityFaqQuery.Data cVar) {
        List<ActivityFaqs.Faq> listM251597c;
        List<ActivityFaqs.Analytic> listM251596b;
        ActivityFaqs.Analytic analytic;
        ActivityFaqs.Accessibility accessibility;
        ActivityFaqs.Heading heading;
        ActivityFaqQuery.FrequentlyAskedQuestions dVarM215349a = cVar.getActivityInfo().getFrequentlyAskedQuestions();
        List<LXFaqItem> listM214821c = null;
        ActivityFaqs activityFaqsM215352a = dVarM215349a != null ? dVarM215349a.getActivityFaqs() : null;
        EgdsHeading egdsHeading = (activityFaqsM215352a == null || (heading = activityFaqsM215352a.getHeading()) == null) ? null : heading.getEgdsHeading();
        String label = (activityFaqsM215352a == null || (accessibility = activityFaqsM215352a.getAccessibility()) == null) ? null : accessibility.getLabel();
        ClientSideAnalytics clientSideAnalytics = (activityFaqsM215352a == null || (listM251596b = activityFaqsM215352a.m251596b()) == null || (analytic = (ActivityFaqs.Analytic) CollectionsKt.firstOrNull(listM251596b)) == null) ? null : analytic.getClientSideAnalytics();
        if (activityFaqsM215352a != null && (listM251597c = activityFaqsM215352a.m251597c()) != null) {
            listM214821c = m214821c(listM251597c);
        }
        return new LXFaqDataModel(egdsHeading, clientSideAnalytics, listM214821c, label);
    }

    /* renamed from: c */
    public static final List<LXFaqItem> m214821c(List<ActivityFaqs.Faq> list) {
        EgdsTextWrapper egdsTextWrapper;
        List<ActivityFaqs.Faq> list2 = list;
        ArrayList arrayList = new ArrayList(C41064g.m123540y(list2, 10));
        for (ActivityFaqs.Faq faq : list2) {
            ActivityFAQ.Answer answer = faq.getActivityFAQ().getAnswer();
            EgdsExpandoListItemFragment egdsExpandoListItemFragment = null;
            EgdsPlainText egdsPlainText = (answer == null || (egdsTextWrapper = answer.getEgdsTextWrapper()) == null) ? null : egdsTextWrapper.getEgdsPlainText();
            ActivityFAQ.Question question = faq.getActivityFAQ().getQuestion();
            if (question != null) {
                egdsExpandoListItemFragment = question.getEgdsExpandoListItemFragment();
            }
            arrayList.add(new LXFaqItem(egdsPlainText, egdsExpandoListItemFragment));
        }
        return arrayList;
    }
}
