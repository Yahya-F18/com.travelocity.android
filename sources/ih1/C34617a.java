package ih1;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import ge.EgdsHeading;
import jh1.LXCarouselDataModel;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import p707wk.ActivityRecommendationsComponent;
import r72.InterfaceC63813b;
import sk.ActivityRecommendationCarousalQuery;
import uz2.AbstractC76863d;

/* compiled from: LXPDPCarouselDataMapper.kt */
@Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\t\b\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u001b\u0010\u0007\u001a\u0004\u0018\u00010\u00032\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0013\u0010\t\u001a\u00020\u0003*\u00020\u0002H\u0002¢\u0006\u0004\b\t\u0010\b¨\u0006\n"}, m122960d2 = {"Lih1/a;", "Lr72/b;", "Lsk/f$c;", "Ljh1/g;", "<init>", "()V", "remote", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lsk/f$c;)Ljh1/g;", "b", "activities_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ih1.a */
/* loaded from: classes18.dex */
public final class C34617a implements InterfaceC63813b<ActivityRecommendationCarousalQuery.Data, LXCarouselDataModel> {
    /* renamed from: b */
    public final LXCarouselDataModel m103132b(ActivityRecommendationCarousalQuery.Data cVar) {
        ActivityRecommendationsComponent activityRecommendationsComponentM215439a;
        ActivityRecommendationsComponent.Heading heading;
        ActivityRecommendationCarousalQuery.Recommendations dVarM215436a = cVar.getActivityInfo().getRecommendations();
        EgdsHeading egdsHeading = (dVarM215436a == null || (activityRecommendationsComponentM215439a = dVarM215436a.getActivityRecommendationsComponent()) == null || (heading = activityRecommendationsComponentM215439a.getHeading()) == null) ? null : heading.getEgdsHeading();
        ActivityRecommendationCarousalQuery.Recommendations dVarM215436a2 = cVar.getActivityInfo().getRecommendations();
        return new LXCarouselDataModel(egdsHeading, dVarM215436a2 != null ? C34618b.m103139e(dVarM215436a2) : null, null, 4, null);
    }

    @Override // r72.InterfaceC63813b
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public LXCarouselDataModel mo28671a(ActivityRecommendationCarousalQuery.Data remote) {
        if (remote != null) {
            return m103132b(remote);
        }
        return null;
    }

    @NotNull
    /* renamed from: d */
    public AbstractC76863d<LXCarouselDataModel> m103134d(@NotNull AbstractC76863d<ActivityRecommendationCarousalQuery.Data> abstractC76863d) {
        return InterfaceC63813b.a.m198562a(this, abstractC76863d);
    }
}
