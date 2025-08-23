package dq2;

import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expediagroup.egds.tokens.C18518c;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p396l2.C42759h;
import p658v0.C76975c;
import pq1.C60875j;

/* compiled from: ProductSelector.kt */
@Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: dq2.a */
/* loaded from: classes2.dex */
public final class C22967a {

    /* renamed from: a */
    @NotNull
    public static final C22967a f79545a = new C22967a();

    /* renamed from: b */
    @NotNull
    public static Function2<InterfaceC3048a, Integer, Unit> f79546b = C76975c.m241306c(1267924814, false, a.f79547d);

    /* compiled from: ProductSelector.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: dq2.a$a */
    public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public static final a f79547d = new a();

        /* renamed from: a */
        public final void m67296a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1267924814, i14, -1, "com.eg.shareduicomponents.searchtools.forms.lob.productselector.ComposableSingletons$ProductSelectorKt.lambda-1.<anonymous> (ProductSelector.kt:127)");
            }
            C18518c c18518c = C18518c.f60317a;
            int i15 = C18518c.f60318b;
            C60875j.m190233i(null, null, 0.0f, C42759h.m134762p(c18518c.m48508y4(interfaceC3048a, i15) + c18518c.m48215N4(interfaceC3048a, i15)), 0.0f, null, true, null, interfaceC3048a, 1572864, 183);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m67296a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    @NotNull
    /* renamed from: a */
    public final Function2<InterfaceC3048a, Integer, Unit> m67295a() {
        return f79546b;
    }
}
