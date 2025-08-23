package f72;

import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.InterfaceC2035o1;
import androidx.compose.p019ui.Modifier;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expediagroup.egds.tokens.C18518c;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p658v0.C76975c;
import pq1.C60875j;

/* compiled from: GTProductCarousel.kt */
@Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: f72.a */
/* loaded from: classes19.dex */
public final class C26485a {

    /* renamed from: a */
    @NotNull
    public static final C26485a f96673a = new C26485a();

    /* renamed from: b */
    @NotNull
    public static Function2<InterfaceC3048a, Integer, Unit> f96674b = C76975c.m241306c(588370061, false, a.f96677d);

    /* renamed from: c */
    @NotNull
    public static Function2<InterfaceC3048a, Integer, Unit> f96675c = C76975c.m241306c(-645631109, false, b.f96678d);

    /* renamed from: d */
    @NotNull
    public static Function3<InterfaceC2035o1, InterfaceC3048a, Integer, Unit> f96676d = C76975c.m241306c(272661590, false, c.f96679d);

    /* compiled from: GTProductCarousel.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: f72.a$a */
    public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public static final a f96677d = new a();

        /* renamed from: a */
        public final void m78731a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(588370061, i14, -1, "com.eg.shareduicomponents.gt.ComposableSingletons$GTProductCarouselKt.lambda-1.<anonymous> (GTProductCarousel.kt:131)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            C18518c c18518c = C18518c.f60317a;
            int i15 = C18518c.f60318b;
            C60875j.m190236l(C2043r1.m7574i(C2043r1.m7557A(companion, c18518c.m48175I4(interfaceC3048a, i15)), c18518c.m48420n4(interfaceC3048a, i15)), null, null, null, 0.0f, c18518c.m48476u4(interfaceC3048a, i15), false, null, interfaceC3048a, 0, 222);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m78731a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: GTProductCarousel.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: f72.a$b */
    public static final class b implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public static final b f96678d = new b();

        /* renamed from: a */
        public final void m78732a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-645631109, i14, -1, "com.eg.shareduicomponents.gt.ComposableSingletons$GTProductCarouselKt.lambda-2.<anonymous> (GTProductCarousel.kt:234)");
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m78732a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: GTProductCarousel.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: f72.a$c */
    public static final class c implements Function3<InterfaceC2035o1, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public static final c f96679d = new c();

        /* renamed from: a */
        public final void m78733a(InterfaceC2035o1 EGDSCard, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(EGDSCard, "$this$EGDSCard");
            if ((i14 & 17) == 16 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(272661590, i14, -1, "com.eg.shareduicomponents.gt.ComposableSingletons$GTProductCarouselKt.lambda-3.<anonymous> (GTProductCarousel.kt:296)");
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2035o1 interfaceC2035o1, InterfaceC3048a interfaceC3048a, Integer num) {
            m78733a(interfaceC2035o1, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    @NotNull
    /* renamed from: a */
    public final Function2<InterfaceC3048a, Integer, Unit> m78728a() {
        return f96674b;
    }

    @NotNull
    /* renamed from: b */
    public final Function2<InterfaceC3048a, Integer, Unit> m78729b() {
        return f96675c;
    }

    @NotNull
    /* renamed from: c */
    public final Function3<InterfaceC2035o1, InterfaceC3048a, Integer, Unit> m78730c() {
        return f96676d;
    }
}
