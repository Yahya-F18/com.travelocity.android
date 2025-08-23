package ih1;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import ge.EgdsHeading;
import java.util.List;
import jh1.LXCarouselCardData;
import jh1.LXCarouselDataModel;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import org.jetbrains.annotations.NotNull;
import r72.InterfaceC63813b;
import sk.ActivityCrossSellQuery;
import uz2.AbstractC76863d;

/* compiled from: LXUDPCarouselDataMapper.kt */
@Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\t\b\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u001b\u0010\u0007\u001a\u0004\u0018\u00010\u00032\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\t\u001a\u0004\u0018\u00010\u0003*\u00020\u0002H\u0002¢\u0006\u0004\b\t\u0010\b¨\u0006\n"}, m122960d2 = {"Lih1/c;", "Lr72/b;", "Lsk/a$e;", "Ljh1/g;", "<init>", "()V", "remote", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lsk/a$e;)Ljh1/g;", "b", "activities_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ih1.c */
/* loaded from: classes18.dex */
public final class C34619c implements InterfaceC63813b<ActivityCrossSellQuery.Data, LXCarouselDataModel> {
    /* renamed from: b */
    public final LXCarouselDataModel m103144b(ActivityCrossSellQuery.Data eVar) {
        ActivityCrossSellQuery.Heading gVarM215344c = eVar.getActivityCrossSellSearch().getGroup().getHeading();
        EgdsHeading egdsHeadingM215345a = gVarM215344c != null ? gVarM215344c.getEgdsHeading() : null;
        List<LXCarouselCardData> listM103150d = C34620d.m103150d(eVar.getActivityCrossSellSearch().getGroup());
        ActivityCrossSellQuery.AnalyticsList cVar = (ActivityCrossSellQuery.AnalyticsList) CollectionsKt.firstOrNull(eVar.getActivityCrossSellSearch().getGroup().m215343b());
        return new LXCarouselDataModel(egdsHeadingM215345a, listM103150d, cVar != null ? cVar.getClientSideAnalytics() : null);
    }

    @Override // r72.InterfaceC63813b
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public LXCarouselDataModel mo28671a(ActivityCrossSellQuery.Data remote) {
        if (remote != null) {
            return m103144b(remote);
        }
        return null;
    }

    @NotNull
    /* renamed from: d */
    public AbstractC76863d<LXCarouselDataModel> m103146d(@NotNull AbstractC76863d<ActivityCrossSellQuery.Data> abstractC76863d) {
        return InterfaceC63813b.a.m198562a(this, abstractC76863d);
    }
}
