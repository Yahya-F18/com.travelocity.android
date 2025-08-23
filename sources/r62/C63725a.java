package r62;

import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import org.jetbrains.annotations.NotNull;
import p658v0.C76975c;

/* compiled from: FlightsCloseFullWidthBottomSheet.kt */
@Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: r62.a */
/* loaded from: classes19.dex */
public final class C63725a {

    /* renamed from: a */
    @NotNull
    public static final C63725a f254240a = new C63725a();

    /* renamed from: b */
    @NotNull
    public static Function2<InterfaceC3048a, Integer, Unit> f254241b = C76975c.m241306c(-400344697, false, a.f254242d);

    /* compiled from: FlightsCloseFullWidthBottomSheet.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: r62.a$a */
    public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public static final a f254242d = new a();

        /* renamed from: a */
        public final void m198329a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-400344697, i14, -1, "com.eg.shareduicomponents.flights.sheets.search.ComposableSingletons$FlightsCloseFullWidthBottomSheetKt.lambda-1.<anonymous> (FlightsCloseFullWidthBottomSheet.kt:40)");
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m198329a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    @NotNull
    /* renamed from: a */
    public final Function2<InterfaceC3048a, Integer, Unit> m198328a() {
        return f254241b;
    }
}
