package eh2;

import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import md0.lp0;
import org.jetbrains.annotations.NotNull;
import p658v0.C76975c;
import sy.LodgingPriceInsight;
import sy.PriceInsightDisclaimer;

/* compiled from: RangeIndicatorContentProvider.kt */
@Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: eh2.b */
/* loaded from: classes19.dex */
public final class C24761b {

    /* renamed from: a */
    @NotNull
    public static final C24761b f88717a = new C24761b();

    /* renamed from: b */
    @NotNull
    public static Function4<LodgingPriceInsight.Content, lp0, InterfaceC3048a, Integer, Unit> f88718b = C76975c.m241306c(659384353, false, a.f88719d);

    /* compiled from: RangeIndicatorContentProvider.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: eh2.b$a */
    public static final class a implements Function4<LodgingPriceInsight.Content, lp0, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public static final a f88719d = new a();

        /* renamed from: a */
        public final void m73467a(LodgingPriceInsight.Content contentData, lp0 unused$var$, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(contentData, "contentData");
            Intrinsics.checkNotNullParameter(unused$var$, "$unused$var$");
            if (C3049b.m12463J()) {
                C3049b.m12472S(659384353, i14, -1, "com.eg.shareduicomponents.lodging.propertydetails.rangeindicator.ComposableSingletons$RangeIndicatorContentProviderKt.lambda-1.<anonymous> (RangeIndicatorContentProvider.kt:38)");
            }
            PriceInsightDisclaimer priceInsightDisclaimer = contentData.getContent().getPriceInsightDisclaimer();
            if (priceInsightDisclaimer != null) {
                C24771g.m73480b(priceInsightDisclaimer, interfaceC3048a, 0);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function4
        public /* bridge */ /* synthetic */ Unit invoke(LodgingPriceInsight.Content content, lp0 lp0Var, InterfaceC3048a interfaceC3048a, Integer num) {
            m73467a(content, lp0Var, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    @NotNull
    /* renamed from: a */
    public final Function4<LodgingPriceInsight.Content, lp0, InterfaceC3048a, Integer, Unit> m73466a() {
        return f88718b;
    }
}
