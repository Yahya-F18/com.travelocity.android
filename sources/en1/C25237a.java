package en1;

import androidx.compose.foundation.layout.InterfaceC2035o1;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p658v0.C76975c;

/* compiled from: GiftCardModule.kt */
@Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: en1.a */
/* loaded from: classes18.dex */
public final class C25237a {

    /* renamed from: a */
    @NotNull
    public static final C25237a f90872a = new C25237a();

    /* renamed from: b */
    @NotNull
    public static Function3<InterfaceC2035o1, InterfaceC3048a, Integer, Unit> f90873b = C76975c.m241306c(1875452894, false, a.f90874d);

    /* compiled from: GiftCardModule.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: en1.a$a */
    public static final class a implements Function3<InterfaceC2035o1, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public static final a f90874d = new a();

        /* renamed from: a */
        public final void m74905a(InterfaceC2035o1 Toolbar, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(Toolbar, "$this$Toolbar");
            if ((i14 & 17) == 16 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1875452894, i14, -1, "com.eg.shareduicomponents.checkout.giftcard.presentation.ui.ComposableSingletons$GiftCardModuleKt.lambda-1.<anonymous> (GiftCardModule.kt:450)");
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2035o1 interfaceC2035o1, InterfaceC3048a interfaceC3048a, Integer num) {
            m74905a(interfaceC2035o1, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    @NotNull
    /* renamed from: a */
    public final Function3<InterfaceC2035o1, InterfaceC3048a, Integer, Unit> m74904a() {
        return f90873b;
    }
}
