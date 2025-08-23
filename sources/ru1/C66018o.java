package ru1;

import ad3.EGDSRadioButtonAttributes;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expediagroup.egds.components.core.composables.C18443m0;
import java.util.List;
import ju1.InterfaceC38155l;
import kotlin.C53512x1;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

/* compiled from: FormModuleRadioGroupField.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\u001aA\u0010\t\u001a\u00020\u00072\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u001e\b\u0002\u0010\b\u001a\u0018\u0012\b\u0012\u00060\u0005j\u0002`\u0006\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00070\u0004H\u0001¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "Lju1/l;", "state", "Lkotlin/Function2;", "", "Lcom/eg/shareduicomponents/creditcard/models/typealiases/applicationform/EgdsElementId;", "", "onFieldValueChange", "d", "(Landroidx/compose/ui/Modifier;Lju1/l;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/a;II)V", "credit-card_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: ru1.o */
/* loaded from: classes18.dex */
public final class C66018o {
    /* renamed from: d */
    public static final void m207149d(Modifier modifier, @NotNull final InterfaceC38155l state, final Function2<? super String, ? super String, Unit> function2, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        int i16;
        Intrinsics.checkNotNullParameter(state, "state");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1752818042);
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
            i16 |= (i14 & 64) == 0 ? interfaceC3048aMo12172C.mo12268t(state) : interfaceC3048aMo12172C.mo12203Q(state) ? 32 : 16;
        }
        int i18 = i15 & 4;
        if (i18 != 0) {
            i16 |= 384;
        } else if ((i14 & 384) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(function2) ? 256 : 128;
        }
        if ((i16 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (i17 != 0) {
                modifier = Modifier.INSTANCE;
            }
            if (i18 != 0) {
                interfaceC3048aMo12172C.mo12271u(286527725);
                Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function2() { // from class: ru1.l
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return C66018o.m207150e((String) obj, (String) obj2);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O);
                }
                function2 = (Function2) objMo12199O;
                interfaceC3048aMo12172C.mo12262r();
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1752818042, i16, -1, "com.eg.shareduicomponents.creditcard.presentation.composables.applicationform.fields.FormModuleRadioGroupField (FormModuleRadioGroupField.kt:15)");
            }
            Modifier modifierM15206a = C3519q2.m15206a(modifier, "formRadioGroup");
            int i19 = i16;
            List<EGDSRadioButtonAttributes> listMo114320l = state.mo114320l();
            String value = state.getErrorMessage().getValue();
            if (StringsKt.m130339n0(value)) {
                value = null;
            }
            String str = value;
            int iIntValue = state.getResult().m91636a().getValue().intValue();
            interfaceC3048aMo12172C.mo12271u(-317781244);
            boolean zMo12203Q = ((i19 & 112) == 32 || ((i19 & 64) != 0 && interfaceC3048aMo12172C.mo12203Q(state))) | ((i19 & 896) == 256) | interfaceC3048aMo12172C.mo12203Q(state);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O2 = new Function1() { // from class: ru1.m
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C66018o.m207151f(state, function2, state, ((Integer) obj).intValue());
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            interfaceC3048aMo12172C.mo12262r();
            C18443m0.m46089c(listMo114320l, iIntValue, (Function1) objMo12199O2, modifierM15206a, str, interfaceC3048aMo12172C, 0, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        final Modifier modifier2 = modifier;
        final Function2<? super String, ? super String, Unit> function22 = function2;
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: ru1.n
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C66018o.m207152g(modifier2, state, function22, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: e */
    public static final Unit m207150e(String str, String str2) {
        Intrinsics.checkNotNullParameter(str, "<unused var>");
        Intrinsics.checkNotNullParameter(str2, "<unused var>");
        return Unit.f159932a;
    }

    /* renamed from: f */
    public static final Unit m207151f(InterfaceC38155l interfaceC38155l, Function2 function2, InterfaceC38155l interfaceC38155l2, int i14) {
        interfaceC38155l.mo114284f(Integer.valueOf(i14));
        function2.invoke(interfaceC38155l2.getId(), interfaceC38155l.mo114321q());
        return Unit.f159932a;
    }

    /* renamed from: g */
    public static final Unit m207152g(Modifier modifier, InterfaceC38155l interfaceC38155l, Function2 function2, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m207149d(modifier, interfaceC38155l, function2, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }
}
