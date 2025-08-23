package d42;

import g42.InterfaceC28873a;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import p516pp.FlightsSeatCellDetailsLoadingQuery;
import ro.AndroidFlightsAncillarySummaryLoadingQuery;
import uz2.AbstractC76863d;

/* compiled from: SeatCellDetailsLoadingMapper.kt */
@Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0001B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u001b\u0010\u0007\u001a\u0004\u0018\u00010\u00032\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Ld42/a;", "Lg42/a;", "Lpp/b$b;", "Lro/b$e;", "<init>", "()V", "remote", "b", "(Lpp/b$b;)Lro/b$e;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: d42.a */
/* loaded from: classes19.dex */
public final class C21253a implements InterfaceC28873a<FlightsSeatCellDetailsLoadingQuery.Data, AndroidFlightsAncillarySummaryLoadingQuery.Data> {
    @Override // g42.InterfaceC28873a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public AndroidFlightsAncillarySummaryLoadingQuery.Data mo62401a(FlightsSeatCellDetailsLoadingQuery.Data remote) {
        if (remote != null) {
            return C21254b.m62405b(remote);
        }
        return null;
    }

    @NotNull
    /* renamed from: c */
    public AbstractC76863d<AndroidFlightsAncillarySummaryLoadingQuery.Data> m62403c(@NotNull AbstractC76863d<FlightsSeatCellDetailsLoadingQuery.Data> abstractC76863d) {
        return InterfaceC28873a.a.m85999a(this, abstractC76863d);
    }
}
