package kotlin;

import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p658v0.C76975c;

/* compiled from: QueryComponents_ViewStats.kt */
@Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: vk1.f */
/* loaded from: classes18.dex */
public final class C77913f {

    /* renamed from: a */
    @NotNull
    public static final C77913f f319135a = new C77913f();

    /* renamed from: b */
    @NotNull
    public static Function3<Throwable, InterfaceC3048a, Integer, Unit> f319136b = C76975c.m241306c(1912589172, false, a.f319138d);

    /* renamed from: c */
    @NotNull
    public static Function3<Throwable, InterfaceC3048a, Integer, Unit> f319137c = C76975c.m241306c(868207225, false, b.f319139d);

    /* compiled from: QueryComponents_ViewStats.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: vk1.f$a */
    public static final class a implements Function3<Throwable, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public static final a f319138d = new a();

        /* renamed from: a */
        public final void m244910a(Throwable it, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(it, "it");
            if (C3049b.m12463J()) {
                C3049b.m12472S(1912589172, i14, -1, "com.eg.shareduicomponents.affiliate.viewstats.ComposableSingletons$QueryComponents_ViewStatsKt.lambda-1.<anonymous> (QueryComponents_ViewStats.kt:44)");
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(Throwable th4, InterfaceC3048a interfaceC3048a, Integer num) {
            m244910a(th4, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: QueryComponents_ViewStats.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: vk1.f$b */
    public static final class b implements Function3<Throwable, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public static final b f319139d = new b();

        /* renamed from: a */
        public final void m244911a(Throwable it, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(it, "it");
            if (C3049b.m12463J()) {
                C3049b.m12472S(868207225, i14, -1, "com.eg.shareduicomponents.affiliate.viewstats.ComposableSingletons$QueryComponents_ViewStatsKt.lambda-2.<anonymous> (QueryComponents_ViewStats.kt:120)");
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(Throwable th4, InterfaceC3048a interfaceC3048a, Integer num) {
            m244911a(th4, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    @NotNull
    /* renamed from: a */
    public final Function3<Throwable, InterfaceC3048a, Integer, Unit> m244909a() {
        return f319136b;
    }
}
