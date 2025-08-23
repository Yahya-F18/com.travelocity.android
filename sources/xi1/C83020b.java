package xi1;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.collections.C41064g;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p707wk.ActivityItineraryCardFragment;
import p707wk.ActivityStaticDetailsCardFragment;
import p707wk.ActivityStaticDetailsSectionFragment;
import r72.InterfaceC63813b;
import sk.StaticDetailsQuery;
import uk.ActivityCardHtmlContentFragment;
import uk.ActivityCardTextContentFragment;
import uk.ActivityCardTextListContentFragment;
import uz2.AbstractC76863d;
import yi1.ActivityCardHtml;
import yi1.ActivityCardText;
import yi1.ActivityItenaryCard;
import yi1.ActivityStaticDetailCard;
import yi1.CardTextContent;
import yi1.LXStaticDetailsDataModel;
import yi1.LXStaticSection;
import yi1.StaticDetailsContent;

/* compiled from: LXStaticDetailsDataMapper.kt */
@Metadata(m122959d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\t\b\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u001b\u0010\u0007\u001a\u0004\u0018\u00010\u00032\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\t*\b\u0012\u0004\u0012\u00020\n0\tH\u0002¢\u0006\u0004\b\f\u0010\rJ\u0013\u0010\u000e\u001a\u00020\u0003*\u00020\u0002H\u0002¢\u0006\u0004\b\u000e\u0010\bJ\u0013\u0010\u0011\u001a\u00020\u0010*\u00020\u000fH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u001f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\t*\b\u0012\u0004\u0012\u00020\u00130\tH\u0002¢\u0006\u0004\b\u0015\u0010\r¨\u0006\u0016"}, m122960d2 = {"Lxi1/b;", "Lr72/b;", "Lsk/l$c;", "Lyi1/m;", "<init>", "()V", "remote", PhoneLaunchActivity.TAG, "(Lsk/l$c;)Lyi1/m;", "", "Lwk/i8$a;", "Lyi1/j;", "e", "(Ljava/util/List;)Ljava/util/List;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lwk/e8;", "Lyi1/e;", "d", "(Lwk/e8;)Lyi1/e;", "Lwk/e8$a;", "Lyi1/q;", "b", "activities_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: xi1.b */
/* loaded from: classes18.dex */
public final class C83020b implements InterfaceC63813b<StaticDetailsQuery.Data, LXStaticSection> {
    /* renamed from: b */
    public final List<StaticDetailsContent> m262097b(List<ActivityStaticDetailsCardFragment.Content> list) {
        List<ActivityStaticDetailsCardFragment.Content> list2 = list;
        ArrayList arrayList = new ArrayList(C41064g.m123540y(list2, 10));
        for (ActivityStaticDetailsCardFragment.Content content : list2) {
            ActivityCardTextContentFragment activityCardTextContentFragment = content.getActivityCardTextContentFragment();
            CardTextContent cardTextContentM262094a = null;
            ActivityCardText activityCardTextM262096c = activityCardTextContentFragment != null ? C83019a.m262096c(activityCardTextContentFragment) : null;
            ActivityCardHtmlContentFragment activityCardHtmlContentFragment = content.getActivityCardHtmlContentFragment();
            ActivityCardHtml activityCardHtmlM262095b = activityCardHtmlContentFragment != null ? C83019a.m262095b(activityCardHtmlContentFragment) : null;
            ActivityCardTextListContentFragment activityCardTextListContentFragment = content.getActivityCardTextListContentFragment();
            if (activityCardTextListContentFragment != null) {
                cardTextContentM262094a = C83019a.m262094a(activityCardTextListContentFragment);
            }
            arrayList.add(new StaticDetailsContent(cardTextContentM262094a, activityCardTextM262096c, activityCardHtmlM262095b));
        }
        return arrayList;
    }

    /* renamed from: c */
    public final LXStaticSection m262098c(StaticDetailsQuery.Data data) {
        List<LXStaticDetailsDataModel> listM123527n;
        ActivityStaticDetailsSectionFragment activityStaticDetailsSectionFragment;
        List<ActivityStaticDetailsSectionFragment.Section> listM251378a;
        StaticDetailsQuery.StaticDetails staticDetails = data.getActivityInfo().getStaticDetails();
        if (staticDetails == null || (activityStaticDetailsSectionFragment = staticDetails.getActivityStaticDetailsSectionFragment()) == null || (listM251378a = activityStaticDetailsSectionFragment.m251378a()) == null || (listM123527n = m262100e(listM251378a)) == null) {
            listM123527n = C41063f.m123527n();
        }
        return new LXStaticSection(listM123527n);
    }

    /* renamed from: d */
    public final ActivityStaticDetailCard m262099d(ActivityStaticDetailsCardFragment activityStaticDetailsCardFragment) {
        return new ActivityStaticDetailCard(m262097b(activityStaticDetailsCardFragment.m251185a()), activityStaticDetailsCardFragment.getHeading().getEgdsHeading());
    }

    /* renamed from: e */
    public final List<LXStaticDetailsDataModel> m262100e(List<ActivityStaticDetailsSectionFragment.Section> list) {
        List<ActivityStaticDetailsSectionFragment.Section> list2 = list;
        ArrayList arrayList = new ArrayList(C41064g.m123540y(list2, 10));
        for (ActivityStaticDetailsSectionFragment.Section section : list2) {
            ActivityStaticDetailsCardFragment activityStaticDetailsCardFragment = section.getActivityStaticDetailsCardFragment();
            ActivityItenaryCard activityItenaryCardM262104b = null;
            ActivityStaticDetailCard activityStaticDetailCardM262099d = activityStaticDetailsCardFragment != null ? m262099d(activityStaticDetailsCardFragment) : null;
            ActivityItineraryCardFragment activityItineraryCardFragment = section.getActivityItineraryCardFragment();
            if (activityItineraryCardFragment != null) {
                activityItenaryCardM262104b = C83021c.m262104b(activityItineraryCardFragment);
            }
            arrayList.add(new LXStaticDetailsDataModel(activityStaticDetailCardM262099d, activityItenaryCardM262104b));
        }
        return arrayList;
    }

    @Override // r72.InterfaceC63813b
    /* renamed from: f, reason: merged with bridge method [inline-methods] */
    public LXStaticSection mo28671a(StaticDetailsQuery.Data remote) {
        if (remote != null) {
            return m262098c(remote);
        }
        return null;
    }

    @NotNull
    /* renamed from: g */
    public AbstractC76863d<LXStaticSection> m262102g(@NotNull AbstractC76863d<StaticDetailsQuery.Data> abstractC76863d) {
        return InterfaceC63813b.a.m198562a(this, abstractC76863d);
    }
}
