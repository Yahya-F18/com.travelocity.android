package xy2;

import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p658v0.C76975c;

/* compiled from: StepIndicator.kt */
@Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: xy2.a */
/* loaded from: classes2.dex */
public final class C84407a {

    /* renamed from: a */
    @NotNull
    public static final C84407a f347824a = new C84407a();

    /* renamed from: b */
    @NotNull
    public static Function5<Integer, Integer, Step, InterfaceC3048a, Integer, Unit> f347825b = C76975c.m241306c(845462938, false, a.f347826d);

    /* compiled from: StepIndicator.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: xy2.a$a */
    public static final class a implements Function5<Integer, Integer, Step, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public static final a f347826d = new a();

        /* renamed from: a */
        public final void m265599a(int i14, int i15, Step step, InterfaceC3048a interfaceC3048a, int i16) {
            int i17;
            Intrinsics.checkNotNullParameter(step, "step");
            if ((i16 & 6) == 0) {
                i17 = (interfaceC3048a.mo12283y(i14) ? 4 : 2) | i16;
            } else {
                i17 = i16;
            }
            if ((i16 & 48) == 0) {
                i17 |= interfaceC3048a.mo12283y(i15) ? 32 : 16;
            }
            if ((i16 & 384) == 0) {
                i17 |= interfaceC3048a.mo12268t(step) ? 256 : 128;
            }
            if ((i17 & 1171) == 1170 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(845462938, i17, -1, "com.eg.shareduicomponents.virtualAgent.chatbot.ui.indicator.ComposableSingletons$StepIndicatorKt.lambda-1.<anonymous> (StepIndicator.kt:36)");
            }
            C84413g.m265610i(i14, i15, step, interfaceC3048a, i17 & 1022);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function5
        public /* bridge */ /* synthetic */ Unit invoke(Integer num, Integer num2, Step step, InterfaceC3048a interfaceC3048a, Integer num3) {
            m265599a(num.intValue(), num2.intValue(), step, interfaceC3048a, num3.intValue());
            return Unit.f159932a;
        }
    }

    @NotNull
    /* renamed from: a */
    public final Function5<Integer, Integer, Step, InterfaceC3048a, Integer, Unit> m265598a() {
        return f347825b;
    }
}
