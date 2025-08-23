package x32;

import g42.InterfaceC28873a;
import kotlin.Metadata;
import kp.FlightsBagAncillaryDetailsLoadedQuery;
import org.jetbrains.annotations.NotNull;
import uz2.AbstractC76863d;
import w32.AbstractC78809a;

/* compiled from: BagDetailsResultMapper.kt */
@Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u001b\u0010\u0007\u001a\u0004\u0018\u00010\u00032\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Lx32/c;", "Lg42/a;", "Lkp/a$c;", "Lw32/a;", "<init>", "()V", "remote", "b", "(Lkp/a$c;)Lw32/a;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: x32.c */
/* loaded from: classes19.dex */
public final class C81545c implements InterfaceC28873a<FlightsBagAncillaryDetailsLoadedQuery.Data, AbstractC78809a> {
    @Override // g42.InterfaceC28873a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public AbstractC78809a mo62401a(FlightsBagAncillaryDetailsLoadedQuery.Data remote) {
        if (remote != null) {
            return C81546d.m258227f(remote);
        }
        return null;
    }

    @NotNull
    /* renamed from: c */
    public AbstractC76863d<AbstractC78809a> m258221c(@NotNull AbstractC76863d<FlightsBagAncillaryDetailsLoadedQuery.Data> abstractC76863d) {
        return InterfaceC28873a.a.m85999a(this, abstractC76863d);
    }
}
