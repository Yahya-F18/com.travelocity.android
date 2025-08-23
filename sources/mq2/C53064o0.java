package mq2;

import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import ap2.C5046a;
import bp2.DatePickerData;
import kotlin.C53512x1;
import kotlin.C85857x;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import lq2.InterfaceC45079l;
import lq2.PartialStayState;
import org.jetbrains.annotations.NotNull;

/* compiled from: PackagesSearchFormPartialStayDateSelector.kt */
@Metadata(m122959d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\u001a+\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002H\u0001¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m122960d2 = {"Llq2/s;", "state", "Lkotlin/Function1;", "Llq2/l;", "", "action", "d", "(Llq2/s;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "search-tools_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: mq2.o0 */
/* loaded from: classes2.dex */
public final class C53064o0 {
    /* renamed from: d */
    public static final void m166613d(@NotNull final PartialStayState state, @NotNull final Function1<? super InterfaceC45079l, Unit> action, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048a2;
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(action, "action");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1097425641);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(state) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(action) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1097425641, i15, -1, "com.eg.shareduicomponents.searchtools.forms.packages.ui.PackagesSearchFormPartialStayDateSelector (PackagesSearchFormPartialStayDateSelector.kt:13)");
            }
            DatePickerData datePickerData = new DatePickerData(C5046a.m23857a(state.getDatePickerField()), null, null, 6, null);
            interfaceC3048aMo12172C.mo12271u(-90753191);
            int i16 = i15 & 112;
            boolean z14 = i16 == 32;
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (z14 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: mq2.l0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C53064o0.m166614e(action);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            Function0 function0 = (Function0) objMo12199O;
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(-90749114);
            boolean z15 = i16 == 32;
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (z15 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O2 = new Function3() { // from class: mq2.m0
                    @Override // kotlin.jvm.functions.Function3
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        return C53064o0.m166615f(action, (String) obj, (String) obj2, (DatePickerData) obj3);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048a2 = interfaceC3048aMo12172C;
            C85857x.m269490F(null, datePickerData, null, function0, false, false, false, null, (Function3) objMo12199O2, null, false, false, null, interfaceC3048a2, 0, 6, 6901);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: mq2.n0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C53064o0.m166616g(state, action, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: e */
    public static final Unit m166614e(Function1 function1) {
        function1.invoke(InterfaceC45079l.s.f181096a);
        return Unit.f159932a;
    }

    /* renamed from: f */
    public static final Unit m166615f(Function1 function1, String str, String str2, DatePickerData datePickerData) {
        Intrinsics.checkNotNullParameter(datePickerData, "datePickerData");
        function1.invoke(new InterfaceC45079l.t(datePickerData.getPicker()));
        return Unit.f159932a;
    }

    /* renamed from: g */
    public static final Unit m166616g(PartialStayState partialStayState, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m166613d(partialStayState, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }
}
