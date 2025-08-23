package di2;

import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expediagroup.egds.components.core.composables.C18465v0;
import com.expediagroup.egds.tokens.C18518c;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import md3.AbstractC52073a;
import org.jetbrains.annotations.NotNull;
import p658v0.C76975c;

/* compiled from: LodgingProductSummarySection.kt */
@Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: di2.a */
/* loaded from: classes19.dex */
public final class C21966a {

    /* renamed from: a */
    @NotNull
    public static final C21966a f75961a = new C21966a();

    /* renamed from: b */
    @NotNull
    public static Function2<InterfaceC3048a, Integer, Unit> f75962b = C76975c.m241306c(-854189834, false, a.f75963d);

    /* compiled from: LodgingProductSummarySection.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: di2.a$a */
    public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public static final a f75963d = new a();

        /* renamed from: a */
        public final void m64483a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-854189834, i14, -1, "com.eg.shareduicomponents.lodgingProductCard.summary.ComposableSingletons$LodgingProductSummarySectionKt.lambda-1.<anonymous> (LodgingProductSummarySection.kt:368)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            C18518c c18518c = C18518c.f60317a;
            int i15 = C18518c.f60318b;
            C18465v0.m46468a("Hello world", new AbstractC52073a.c(null, null, 0, null, 15, null), C3519q2.m15206a(C1998d1.m7352o(companion, c18518c.m48247R4(interfaceC3048a, i15), 0.0f, c18518c.m48247R4(interfaceC3048a, i15), c18518c.m48144E5(interfaceC3048a, i15), 2, null), "ProductSummaryPoliciesSectionPolicyDetails"), 0, 0, null, interfaceC3048a, (AbstractC52073a.c.f208127f << 3) | 6, 56);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m64483a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    @NotNull
    /* renamed from: a */
    public final Function2<InterfaceC3048a, Integer, Unit> m64482a() {
        return f75962b;
    }
}
