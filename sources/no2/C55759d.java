package no2;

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
import mo2.DateSelectorState;
import mo2.InterfaceC52672e;
import org.jetbrains.annotations.NotNull;

/* compiled from: ActivityDateSelectorScreen.kt */
@Metadata(m122959d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\u001a+\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002H\u0001¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m122960d2 = {"Lmo2/m;", "datePickerState", "Lkotlin/Function1;", "Lmo2/e;", "", "internalAction", "d", "(Lmo2/m;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "search-tools_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: no2.d */
/* loaded from: classes2.dex */
public final class C55759d {
    /* renamed from: d */
    public static final void m173964d(@NotNull final DateSelectorState datePickerState, @NotNull final Function1<? super InterfaceC52672e, Unit> internalAction, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048a2;
        Intrinsics.checkNotNullParameter(datePickerState, "datePickerState");
        Intrinsics.checkNotNullParameter(internalAction, "internalAction");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1548706986);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(datePickerState) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(internalAction) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1548706986, i15, -1, "com.eg.shareduicomponents.searchtools.forms.activity.ui.ActivityDateSelectorScreen (ActivityDateSelectorScreen.kt:13)");
            }
            DatePickerData datePickerData = new DatePickerData(C5046a.m23857a(datePickerState.getDatePickerField()), null, null, 6, null);
            interfaceC3048aMo12172C.mo12271u(611500888);
            int i16 = i15 & 112;
            boolean z14 = i16 == 32;
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (z14 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: no2.a
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C55759d.m173965e(internalAction);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            Function0 function0 = (Function0) objMo12199O;
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(611504869);
            boolean z15 = i16 == 32;
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (z15 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O2 = new Function3() { // from class: no2.b
                    @Override // kotlin.jvm.functions.Function3
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        return C55759d.m173966f(internalAction, (String) obj, (String) obj2, (DatePickerData) obj3);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048a2 = interfaceC3048aMo12172C;
            C85857x.m269490F(null, datePickerData, null, function0, false, false, false, null, (Function3) objMo12199O2, null, false, true, null, interfaceC3048a2, 0, 54, 4853);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: no2.c
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C55759d.m173967g(datePickerState, internalAction, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: e */
    public static final Unit m173965e(Function1 function1) {
        function1.invoke(InterfaceC52672e.b.f210813a);
        return Unit.f159932a;
    }

    /* renamed from: f */
    public static final Unit m173966f(Function1 function1, String str, String str2, DatePickerData datePickerData) {
        Intrinsics.checkNotNullParameter(datePickerData, "datePickerData");
        function1.invoke(new InterfaceC52672e.c(datePickerData.getPicker()));
        return Unit.f159932a;
    }

    /* renamed from: g */
    public static final Unit m173967g(DateSelectorState dateSelectorState, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m173964d(dateSelectorState, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }
}
