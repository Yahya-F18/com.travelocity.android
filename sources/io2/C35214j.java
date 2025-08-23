package io2;

import androidx.compose.foundation.layout.InterfaceC2039q;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p658v0.C76975c;

/* compiled from: RewardsToolbar.kt */
@Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: io2.j */
/* loaded from: classes2.dex */
public final class C35214j {

    /* renamed from: a */
    @NotNull
    public static final C35214j f134332a = new C35214j();

    /* renamed from: b */
    @NotNull
    public static Function3<InterfaceC2039q, InterfaceC3048a, Integer, Unit> f134333b = C76975c.m241306c(239538616, false, a.f134334d);

    /* compiled from: RewardsToolbar.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: io2.j$a */
    public static final class a implements Function3<InterfaceC2039q, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public static final a f134334d = new a();

        /* renamed from: a */
        public final void m105342a(InterfaceC2039q interfaceC2039q, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(interfaceC2039q, "<this>");
            if ((i14 & 17) == 16 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(239538616, i14, -1, "com.eg.shareduicomponents.rewardsactivity.v2.components.ComposableSingletons$RewardsToolbarKt.lambda-1.<anonymous> (RewardsToolbar.kt:52)");
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2039q interfaceC2039q, InterfaceC3048a interfaceC3048a, Integer num) {
            m105342a(interfaceC2039q, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    @NotNull
    /* renamed from: a */
    public final Function3<InterfaceC2039q, InterfaceC3048a, Integer, Unit> m105341a() {
        return f134333b;
    }
}
