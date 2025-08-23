package ct1;

import at1.AbstractC5388a;
import c51.OnekeyCreditCardPresented;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.p063eg.clickstream.Event;
import d51.Experience;
import d51.OnekeyCreditCardSelected;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import zs1.InterfaceC88499a;

/* compiled from: CreditCardPlacementClickstreamEventFactory.kt */
@Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0001\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Lct1/c;", "Lat1/a;", "<init>", "()V", "Lzs1/a;", "analyticsEvent", "Lcom/eg/clickstream/Event;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lzs1/a;)Lcom/eg/clickstream/Event;", "credit-card_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ct1.c */
/* loaded from: classes18.dex */
public final class C20630c extends AbstractC5388a {
    @Override // at1.AbstractC5388a
    /* renamed from: a */
    public Event mo25082a(@NotNull InterfaceC88499a analyticsEvent) {
        Intrinsics.checkNotNullParameter(analyticsEvent, "analyticsEvent");
        if (analyticsEvent instanceof OneKeyCreditCardSelected) {
            return new OnekeyCreditCardSelected(new d51.Event(null, null, null, null, null, 31, null), new Experience(((OneKeyCreditCardSelected) analyticsEvent).getPageName()));
        }
        if (analyticsEvent instanceof OneKeyCreditCardPresented) {
            return new OnekeyCreditCardPresented(new c51.Event(null, null, null, null, null, 31, null), new c51.Experience(((OneKeyCreditCardPresented) analyticsEvent).getPageName()));
        }
        return null;
    }
}
