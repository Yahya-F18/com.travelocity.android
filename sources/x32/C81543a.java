package x32;

import cr.FlightsAncillaryBagUpdateMutation;
import g42.InterfaceC28873a;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import uz2.AbstractC76863d;
import w32.AbstractC78813e;

/* compiled from: BagDetailsMutationMapper.kt */
@Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0019\u0010\u0007\u001a\u00020\u00032\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Lx32/a;", "Lg42/a;", "Lcr/c$b;", "Lw32/e;", "<init>", "()V", "remote", "b", "(Lcr/c$b;)Lw32/e;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: x32.a */
/* loaded from: classes19.dex */
public final class C81543a implements InterfaceC28873a<FlightsAncillaryBagUpdateMutation.Data, AbstractC78813e> {
    @Override // g42.InterfaceC28873a
    @NotNull
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public AbstractC78813e mo62401a(FlightsAncillaryBagUpdateMutation.Data remote) {
        AbstractC78813e abstractC78813eM258219a;
        if (remote == null || (abstractC78813eM258219a = C81544b.m258219a(remote)) == null) {
            throw new IllegalStateException("Ancillary ID is null");
        }
        return abstractC78813eM258219a;
    }

    @NotNull
    /* renamed from: c */
    public AbstractC76863d<AbstractC78813e> m258218c(@NotNull AbstractC76863d<FlightsAncillaryBagUpdateMutation.Data> abstractC76863d) {
        return InterfaceC28873a.a.m85999a(this, abstractC76863d);
    }
}
