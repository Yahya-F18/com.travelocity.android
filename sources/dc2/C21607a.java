package dc2;

import androidx.compose.foundation.layout.InterfaceC2035o1;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p658v0.C76975c;

/* compiled from: LodgingToolbar.kt */
@Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: dc2.a */
/* loaded from: classes19.dex */
public final class C21607a {

    /* renamed from: a */
    @NotNull
    public static final C21607a f74729a = new C21607a();

    /* renamed from: b */
    @NotNull
    public static Function3<InterfaceC2035o1, InterfaceC3048a, Integer, Unit> f74730b = C76975c.m241306c(-1814278852, false, a.f74732d);

    /* renamed from: c */
    @NotNull
    public static Function3<InterfaceC2035o1, InterfaceC3048a, Integer, Unit> f74731c = C76975c.m241306c(371253727, false, b.f74733d);

    /* compiled from: LodgingToolbar.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: dc2.a$a */
    public static final class a implements Function3<InterfaceC2035o1, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public static final a f74732d = new a();

        /* renamed from: a */
        public final void m63495a(InterfaceC2035o1 interfaceC2035o1, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(interfaceC2035o1, "<this>");
            if ((i14 & 17) == 16 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1814278852, i14, -1, "com.eg.shareduicomponents.lodging.common.toolbar.ComposableSingletons$LodgingToolbarKt.lambda-1.<anonymous> (LodgingToolbar.kt:23)");
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2035o1 interfaceC2035o1, InterfaceC3048a interfaceC3048a, Integer num) {
            m63495a(interfaceC2035o1, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: LodgingToolbar.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: dc2.a$b */
    public static final class b implements Function3<InterfaceC2035o1, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public static final b f74733d = new b();

        /* renamed from: a */
        public final void m63496a(InterfaceC2035o1 interfaceC2035o1, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(interfaceC2035o1, "<this>");
            if ((i14 & 17) == 16 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(371253727, i14, -1, "com.eg.shareduicomponents.lodging.common.toolbar.ComposableSingletons$LodgingToolbarKt.lambda-2.<anonymous> (LodgingToolbar.kt:47)");
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2035o1 interfaceC2035o1, InterfaceC3048a interfaceC3048a, Integer num) {
            m63496a(interfaceC2035o1, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    @NotNull
    /* renamed from: a */
    public final Function3<InterfaceC2035o1, InterfaceC3048a, Integer, Unit> m63493a() {
        return f74730b;
    }

    @NotNull
    /* renamed from: b */
    public final Function3<InterfaceC2035o1, InterfaceC3048a, Integer, Unit> m63494b() {
        return f74731c;
    }
}
