package kotlin;

import androidx.compose.foundation.layout.InterfaceC2021k;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p658v0.C76975c;

/* compiled from: SchedulingCommonView.kt */
@Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: yw2.c */
/* loaded from: classes2.dex */
public final class C86255c {

    /* renamed from: a */
    @NotNull
    public static final C86255c f356027a = new C86255c();

    /* renamed from: b */
    @NotNull
    public static Function3<InterfaceC2021k, InterfaceC3048a, Integer, Unit> f356028b = C76975c.m241306c(2026977447, false, a.f356029d);

    /* compiled from: SchedulingCommonView.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: yw2.c$a */
    public static final class a implements Function3<InterfaceC2021k, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public static final a f356029d = new a();

        /* renamed from: a */
        public final void m270740a(InterfaceC2021k EGDSSkeleton, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(EGDSSkeleton, "$this$EGDSSkeleton");
            if ((i14 & 17) == 16 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(2026977447, i14, -1, "com.eg.shareduicomponents.trips.tripScheduling.ComposableSingletons$SchedulingCommonViewKt.lambda-1.<anonymous> (SchedulingCommonView.kt:42)");
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2021k interfaceC2021k, InterfaceC3048a interfaceC3048a, Integer num) {
            m270740a(interfaceC2021k, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    @NotNull
    /* renamed from: a */
    public final Function3<InterfaceC2021k, InterfaceC3048a, Integer, Unit> m270739a() {
        return f356028b;
    }
}
