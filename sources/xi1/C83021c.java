package xi1;

import com.bex.graphqlmodels.egds.fragment.Icon;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import ge.EgdsHeading;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41064g;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p707wk.ActivityItineraryCardFragment;
import p707wk.ActivityItineraryCardHopOnHopOffContentFragment;
import p707wk.ActivityItineraryCardMultiDayContentFragment;
import p707wk.ActivityItineraryCardStandardContentFragment;
import p707wk.ActivityItineraryStopLocationContentFragment;
import yi1.ActivityItenaryCard;
import yi1.ActivityItenaryCardContent;
import yi1.HopOffContent;
import yi1.MenuLocation;
import yi1.MultiDayContent;
import yi1.StandardContent;
import yi1.StopLocation;

/* compiled from: LXStaticDetailsDataMapper.kt */
@Metadata(m122959d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u001d\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0004*\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\b\u001a\u0015\u0010\u000b\u001a\u0004\u0018\u00010\n*\u0004\u0018\u00010\t¢\u0006\u0004\b\u000b\u0010\f\u001a\u0015\u0010\u000f\u001a\u0004\u0018\u00010\u000e*\u0004\u0018\u00010\r¢\u0006\u0004\b\u000f\u0010\u0010\u001a\u0015\u0010\u0013\u001a\u0004\u0018\u00010\u0012*\u0004\u0018\u00010\u0011¢\u0006\u0004\b\u0013\u0010\u0014\u001a\u001d\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00160\u0004*\b\u0012\u0004\u0012\u00020\u00150\u0004¢\u0006\u0004\b\u0017\u0010\b\u001a\u001d\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00160\u0004*\b\u0012\u0004\u0012\u00020\u00180\u0004¢\u0006\u0004\b\u0019\u0010\b\u001a\u001d\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00160\u0004*\b\u0012\u0004\u0012\u00020\u001a0\u0004¢\u0006\u0004\b\u001b\u0010\b\u001a\u001f\u0010\u001e\u001a\n\u0012\u0004\u0012\u00020\u001d\u0018\u00010\u0004*\b\u0012\u0004\u0012\u00020\u001c0\u0004¢\u0006\u0004\b\u001e\u0010\b¨\u0006\u001f"}, m122960d2 = {"Lwk/m2;", "Lyi1/c;", "b", "(Lwk/m2;)Lyi1/c;", "", "Lwk/m2$b;", "Lyi1/d;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/util/List;)Ljava/util/List;", "Lwk/c3;", "Lyi1/p;", "h", "(Lwk/c3;)Lyi1/p;", "Lwk/x2;", "Lyi1/o;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lwk/x2;)Lyi1/o;", "Lwk/q2;", "Lyi1/h;", "d", "(Lwk/q2;)Lyi1/h;", "Lwk/q2$e;", "Lyi1/r;", "e", "Lwk/c3$c;", "i", "Lwk/x2$c;", "g", "Lwk/c3$b;", "Lyi1/n;", PhoneLaunchActivity.TAG, "activities_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: xi1.c */
/* loaded from: classes18.dex */
public final class C83021c {
    @NotNull
    /* renamed from: a */
    public static final List<ActivityItenaryCardContent> m262103a(@NotNull List<ActivityItineraryCardFragment.ItineraryCardContent> list) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        List<ActivityItineraryCardFragment.ItineraryCardContent> list2 = list;
        ArrayList arrayList = new ArrayList(C41064g.m123540y(list2, 10));
        for (ActivityItineraryCardFragment.ItineraryCardContent itineraryCardContent : list2) {
            arrayList.add(new ActivityItenaryCardContent(m262106d(itineraryCardContent.getActivityItineraryCardHopOnHopOffContentFragment()), m262110h(itineraryCardContent.getActivityItineraryCardStandardContentFragment()), m262105c(itineraryCardContent.getActivityItineraryCardMultiDayContentFragment())));
        }
        return arrayList;
    }

    @NotNull
    /* renamed from: b */
    public static final ActivityItenaryCard m262104b(@NotNull ActivityItineraryCardFragment activityItineraryCardFragment) {
        Intrinsics.checkNotNullParameter(activityItineraryCardFragment, "<this>");
        return new ActivityItenaryCard(m262103a(activityItineraryCardFragment.m251521b()), activityItineraryCardFragment.getHeading().getEgdsHeading());
    }

    /* renamed from: c */
    public static final MultiDayContent m262105c(ActivityItineraryCardMultiDayContentFragment activityItineraryCardMultiDayContentFragment) {
        if (activityItineraryCardMultiDayContentFragment == null) {
            return null;
        }
        return new MultiDayContent(m262109g(activityItineraryCardMultiDayContentFragment.m252124c()), activityItineraryCardMultiDayContentFragment.getExpando(), activityItineraryCardMultiDayContentFragment.getFeatures());
    }

    /* renamed from: d */
    public static final HopOffContent m262106d(ActivityItineraryCardHopOnHopOffContentFragment activityItineraryCardHopOnHopOffContentFragment) {
        if (activityItineraryCardHopOnHopOffContentFragment == null) {
            return null;
        }
        List<StopLocation> listM262107e = m262107e(activityItineraryCardHopOnHopOffContentFragment.m251774e());
        ActivityItineraryCardHopOnHopOffContentFragment.Schedule schedule = activityItineraryCardHopOnHopOffContentFragment.getSchedule();
        return new HopOffContent(activityItineraryCardHopOnHopOffContentFragment.getExpando(), activityItineraryCardHopOnHopOffContentFragment.getFeatures(), schedule, listM262107e, activityItineraryCardHopOnHopOffContentFragment.getPointsOfInterest());
    }

    @NotNull
    /* renamed from: e */
    public static final List<StopLocation> m262107e(@NotNull List<ActivityItineraryCardHopOnHopOffContentFragment.Stop> list) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        List<ActivityItineraryCardHopOnHopOffContentFragment.Stop> list2 = list;
        ArrayList arrayList = new ArrayList(C41064g.m123540y(list2, 10));
        for (ActivityItineraryCardHopOnHopOffContentFragment.Stop stop : list2) {
            ActivityItineraryStopLocationContentFragment.Icon icon = stop.getActivityItineraryStopLocationContentFragment().getIcon();
            EgdsHeading egdsHeading = null;
            Icon icon2 = icon != null ? icon.getIcon() : null;
            ActivityItineraryStopLocationContentFragment.Heading heading = stop.getActivityItineraryStopLocationContentFragment().getHeading();
            if (heading != null) {
                egdsHeading = heading.getEgdsHeading();
            }
            arrayList.add(new StopLocation(icon2, egdsHeading, stop.getActivityItineraryStopLocationContentFragment().getList(), stop.getActivityItineraryStopLocationContentFragment().getTextV2()));
        }
        return arrayList;
    }

    /* renamed from: f */
    public static final List<MenuLocation> m262108f(@NotNull List<ActivityItineraryCardStandardContentFragment.Menu> list) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        List<ActivityItineraryCardStandardContentFragment.Menu> list2 = list;
        ArrayList arrayList = new ArrayList(C41064g.m123540y(list2, 10));
        Iterator<T> it = list2.iterator();
        while (it.hasNext()) {
            arrayList.add(new MenuLocation(((ActivityItineraryCardStandardContentFragment.Menu) it.next()).getActivityCardTextListContentFragment()));
        }
        return arrayList;
    }

    @NotNull
    /* renamed from: g */
    public static final List<StopLocation> m262109g(@NotNull List<ActivityItineraryCardMultiDayContentFragment.Stop> list) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        List<ActivityItineraryCardMultiDayContentFragment.Stop> list2 = list;
        ArrayList arrayList = new ArrayList(C41064g.m123540y(list2, 10));
        for (ActivityItineraryCardMultiDayContentFragment.Stop stop : list2) {
            ActivityItineraryStopLocationContentFragment.Icon icon = stop.getActivityItineraryStopLocationContentFragment().getIcon();
            EgdsHeading egdsHeading = null;
            Icon icon2 = icon != null ? icon.getIcon() : null;
            ActivityItineraryStopLocationContentFragment.Heading heading = stop.getActivityItineraryStopLocationContentFragment().getHeading();
            if (heading != null) {
                egdsHeading = heading.getEgdsHeading();
            }
            arrayList.add(new StopLocation(icon2, egdsHeading, stop.getActivityItineraryStopLocationContentFragment().getList(), stop.getActivityItineraryStopLocationContentFragment().getTextV2()));
        }
        return arrayList;
    }

    /* renamed from: h */
    public static final StandardContent m262110h(ActivityItineraryCardStandardContentFragment activityItineraryCardStandardContentFragment) {
        if (activityItineraryCardStandardContentFragment == null) {
            return null;
        }
        List<StopLocation> listM262111i = m262111i(activityItineraryCardStandardContentFragment.m251005c());
        List<ActivityItineraryCardStandardContentFragment.Menu> listM251004b = activityItineraryCardStandardContentFragment.m251004b();
        return new StandardContent(listM262111i, listM251004b != null ? m262108f(listM251004b) : null, activityItineraryCardStandardContentFragment.getExpando());
    }

    @NotNull
    /* renamed from: i */
    public static final List<StopLocation> m262111i(@NotNull List<ActivityItineraryCardStandardContentFragment.Stop> list) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        List<ActivityItineraryCardStandardContentFragment.Stop> list2 = list;
        ArrayList arrayList = new ArrayList(C41064g.m123540y(list2, 10));
        for (ActivityItineraryCardStandardContentFragment.Stop stop : list2) {
            ActivityItineraryStopLocationContentFragment.Icon icon = stop.getActivityItineraryStopLocationContentFragment().getIcon();
            EgdsHeading egdsHeading = null;
            Icon icon2 = icon != null ? icon.getIcon() : null;
            ActivityItineraryStopLocationContentFragment.Heading heading = stop.getActivityItineraryStopLocationContentFragment().getHeading();
            if (heading != null) {
                egdsHeading = heading.getEgdsHeading();
            }
            arrayList.add(new StopLocation(icon2, egdsHeading, stop.getActivityItineraryStopLocationContentFragment().getList(), stop.getActivityItineraryStopLocationContentFragment().getTextV2()));
        }
        return arrayList;
    }
}
