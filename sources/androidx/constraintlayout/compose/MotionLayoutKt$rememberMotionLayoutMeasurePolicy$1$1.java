package androidx.constraintlayout.compose;

import androidx.compose.p019ui.layout.InterfaceC3318j0;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.layout.InterfaceC3324l0;
import androidx.compose.p019ui.layout.InterfaceC3327m0;
import androidx.compose.p019ui.layout.InterfaceC3338r;
import androidx.compose.p019ui.layout.InterfaceC3340s;
import java.util.List;
import kotlin.InterfaceC53449i1;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: MotionLayout.kt */
@Metadata(m122961k = 3, m122962mv = {1, 5, 1}, m122964xi = 48)
/* loaded from: classes.dex */
final class MotionLayoutKt$rememberMotionLayoutMeasurePolicy$1$1 implements InterfaceC3321k0 {

    /* renamed from: a */
    public final /* synthetic */ InterfaceC53449i1<Float> f20199a;

    @Override // androidx.compose.p019ui.layout.InterfaceC3321k0
    @NotNull
    /* renamed from: c */
    public final InterfaceC3324l0 mo6306c(@NotNull InterfaceC3327m0 MeasurePolicy, @NotNull List<? extends InterfaceC3318j0> measurables, long j14) {
        Intrinsics.checkNotNullParameter(MeasurePolicy, "$this$MeasurePolicy");
        Intrinsics.checkNotNullParameter(measurables, "measurables");
        MeasurePolicy.getLayoutDirection();
        this.f20199a.getValue().floatValue();
        throw null;
    }

    @Override // androidx.compose.p019ui.layout.InterfaceC3321k0
    /* renamed from: d */
    public int mo6307d(@NotNull InterfaceC3340s interfaceC3340s, @NotNull List<? extends InterfaceC3338r> list, int i14) {
        return InterfaceC3321k0.a.m14097c(this, interfaceC3340s, list, i14);
    }

    @Override // androidx.compose.p019ui.layout.InterfaceC3321k0
    /* renamed from: e */
    public int mo6308e(@NotNull InterfaceC3340s interfaceC3340s, @NotNull List<? extends InterfaceC3338r> list, int i14) {
        return InterfaceC3321k0.a.m14098d(this, interfaceC3340s, list, i14);
    }

    @Override // androidx.compose.p019ui.layout.InterfaceC3321k0
    /* renamed from: f */
    public int mo6309f(@NotNull InterfaceC3340s interfaceC3340s, @NotNull List<? extends InterfaceC3338r> list, int i14) {
        return InterfaceC3321k0.a.m14095a(this, interfaceC3340s, list, i14);
    }

    @Override // androidx.compose.p019ui.layout.InterfaceC3321k0
    /* renamed from: h */
    public int mo6310h(@NotNull InterfaceC3340s interfaceC3340s, @NotNull List<? extends InterfaceC3338r> list, int i14) {
        return InterfaceC3321k0.a.m14096b(this, interfaceC3340s, list, i14);
    }
}
