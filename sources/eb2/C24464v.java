package eb2;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import s30.TripsActionOrActionContainerAction;
import za2.C86982b;

/* compiled from: TripsActionOrActionContainerFactory.kt */
@Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Leb2/v;", "", "<init>", "()V", "Ls30/k2;", "action", "Leb2/p;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ls30/k2;)Leb2/p;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: eb2.v */
/* loaded from: classes19.dex */
public final class C24464v {

    /* renamed from: a */
    @NotNull
    public static final C24464v f87091a = new C24464v();

    /* renamed from: a */
    public AbstractC24458p m72279a(TripsActionOrActionContainerAction action) {
        if (action == null) {
            return null;
        }
        AbstractC24458p abstractC24458pM72253a = C24459q.f87074a.m72253a(action.getTripsActionContainerAction(), C86982b.m272982c(C86982b.m272980a(action.getTripsActionFields().getAnalytics().getUisPrimeClientSideAnalytics())));
        return abstractC24458pM72253a == null ? C24460r.f87075a.m72254a(action.getTripsAction()) : abstractC24458pM72253a;
    }
}
