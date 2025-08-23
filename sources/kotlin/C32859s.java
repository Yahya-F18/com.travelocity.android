package kotlin;

import androidx.compose.foundation.layout.InterfaceC2035o1;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p658v0.C76975c;

/* compiled from: ModifiedCenteredSheet.kt */
@Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: hr2.s */
/* loaded from: classes2.dex */
public final class C32859s {

    /* renamed from: a */
    @NotNull
    public static final C32859s f123819a = new C32859s();

    /* renamed from: b */
    @NotNull
    public static Function3<InterfaceC2035o1, InterfaceC3048a, Integer, Unit> f123820b = C76975c.m241306c(1538098744, false, a.f123821d);

    /* compiled from: ModifiedCenteredSheet.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: hr2.s$a */
    public static final class a implements Function3<InterfaceC2035o1, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public static final a f123821d = new a();

        /* renamed from: a */
        public final void m97513a(InterfaceC2035o1 interfaceC2035o1, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(interfaceC2035o1, "<this>");
            if ((i14 & 17) == 16 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1538098744, i14, -1, "com.eg.shareduicomponents.sortandfilter.quickaccess.ComposableSingletons$ModifiedCenteredSheetKt.lambda-1.<anonymous> (ModifiedCenteredSheet.kt:177)");
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2035o1 interfaceC2035o1, InterfaceC3048a interfaceC3048a, Integer num) {
            m97513a(interfaceC2035o1, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    @NotNull
    /* renamed from: a */
    public final Function3<InterfaceC2035o1, InterfaceC3048a, Integer, Unit> m97512a() {
        return f123820b;
    }
}
