package xu1;

import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import db3.C21575f;
import fd3.EnumC27031b;
import kotlin.C53512x1;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p658v0.C76975c;
import su1.C69763j0;
import su1.C69811z0;
import va3.C77519b;

/* compiled from: ComparisonHeaderBackground.kt */
@Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\u001a'\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0001\u001a\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0001¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "Lkotlin/Function0;", "", "content", "b", "(Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/a;II)V", "credit-card_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: xu1.b */
/* loaded from: classes18.dex */
public final class C83989b {

    /* compiled from: ComparisonHeaderBackground.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: xu1.b$a */
    public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Modifier f346520d;

        /* renamed from: e */
        public final /* synthetic */ Function2<InterfaceC3048a, Integer, Unit> f346521e;

        /* JADX WARN: Multi-variable type inference failed */
        public a(Modifier modifier, Function2<? super InterfaceC3048a, ? super Integer, Unit> function2) {
            this.f346520d = modifier;
            this.f346521e = function2;
        }

        /* renamed from: a */
        public final void m264315a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1494376671, i14, -1, "com.eg.shareduicomponents.creditcard.presentation.composables.pillarpage.header.ComparisonHeaderBackground.<anonymous> (ComparisonHeaderBackground.kt:21)");
            }
            C77519b.m243252a(C69763j0.m217833a(interfaceC3048a, 0), EnumC27031b.f99097d, C2043r1.m7571f(C3519q2.m15206a(this.f346520d, "EGDSLayout"), 0.0f, 1, null), null, null, null, this.f346521e, interfaceC3048a, 48, 56);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m264315a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* renamed from: b */
    public static final void m264313b(final Modifier modifier, @NotNull final Function2<? super InterfaceC3048a, ? super Integer, Unit> content, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        int i16;
        Intrinsics.checkNotNullParameter(content, "content");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1491742037);
        int i17 = i15 & 1;
        if (i17 != 0) {
            i16 = i14 | 6;
        } else if ((i14 & 6) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12268t(modifier) ? 4 : 2) | i14;
        } else {
            i16 = i14;
        }
        if ((i15 & 2) != 0) {
            i16 |= 48;
        } else if ((i14 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(content) ? 32 : 16;
        }
        if ((i16 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (i17 != 0) {
                modifier = Modifier.INSTANCE;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1491742037, i16, -1, "com.eg.shareduicomponents.creditcard.presentation.composables.pillarpage.header.ComparisonHeaderBackground (ComparisonHeaderBackground.kt:19)");
            }
            C21575f.m63405d(C69811z0.m217926a(interfaceC3048aMo12172C, 0), C76975c.m241308e(-1494376671, true, new a(modifier, content), interfaceC3048aMo12172C, 54), interfaceC3048aMo12172C, 48, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: xu1.a
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C83989b.m264314c(modifier, content, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: c */
    public static final Unit m264314c(Modifier modifier, Function2 function2, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m264313b(modifier, function2, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }
}
