package wq1;

import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p396l2.C42759h;
import p658v0.C76975c;

/* compiled from: AdaptiveHeightScrollable.kt */
@Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: wq1.k */
/* loaded from: classes18.dex */
public final class C80247k {

    /* renamed from: a */
    @NotNull
    public static final C80247k f331795a = new C80247k();

    /* renamed from: b */
    @NotNull
    public static Function3<List<C42759h>, InterfaceC3048a, Integer, Unit> f331796b = C76975c.m241306c(-431176602, false, a.f331797d);

    /* compiled from: AdaptiveHeightScrollable.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wq1.k$a */
    public static final class a implements Function3<List<? extends C42759h>, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public static final a f331797d = new a();

        /* renamed from: a */
        public final void m253606a(List<C42759h> it, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(it, "it");
            if (C3049b.m12463J()) {
                C3049b.m12472S(-431176602, i14, -1, "com.eg.shareduicomponents.common.composable.scrollable.ComposableSingletons$AdaptiveHeightScrollableKt.lambda-1.<anonymous> (AdaptiveHeightScrollable.kt:70)");
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(List<? extends C42759h> list, InterfaceC3048a interfaceC3048a, Integer num) {
            m253606a(list, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    @NotNull
    /* renamed from: a */
    public final Function3<List<C42759h>, InterfaceC3048a, Integer, Unit> m253605a() {
        return f331796b;
    }
}
