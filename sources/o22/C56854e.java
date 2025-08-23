package o22;

import androidx.compose.p019ui.Modifier;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.C53512x1;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import uz2.AbstractC76863d;

/* compiled from: AncillaryDetailsFooterSelection.kt */
@Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\u001aC\u0010\n\u001a\u00020\b2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00022\b\u0010\u0006\u001a\u0004\u0018\u00010\u00052\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H\u0001¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "Luz2/d;", "Lo22/a;", "ancillaryDetailsFooterData", "", "selectedLeg", "Lkotlin/Function0;", "", "buttonClick", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Landroidx/compose/ui/Modifier;Luz2/d;Ljava/lang/Integer;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;II)V", "flights_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: o22.e */
/* loaded from: classes19.dex */
public final class C56854e {
    /* renamed from: c */
    public static final void m177289c(Modifier modifier, final AbstractC76863d<? extends AbstractC56850a> abstractC76863d, final Integer num, Function0<Unit> function0, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        int i16;
        final Modifier modifier2;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(74981509);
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
            i16 |= (i14 & 64) == 0 ? interfaceC3048aMo12172C.mo12268t(abstractC76863d) : interfaceC3048aMo12172C.mo12203Q(abstractC76863d) ? 32 : 16;
        }
        if ((i15 & 4) != 0) {
            i16 |= 384;
        } else if ((i14 & 384) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(num) ? 256 : 128;
        }
        int i18 = i15 & 8;
        if (i18 != 0) {
            i16 |= 3072;
        } else if ((i14 & 3072) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(function0) ? 2048 : 1024;
        }
        if ((i16 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            modifier2 = modifier;
        } else {
            if (i17 != 0) {
                modifier = Modifier.INSTANCE;
            }
            Modifier modifier3 = modifier;
            if (i18 != 0) {
                interfaceC3048aMo12172C.mo12271u(16170964);
                Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function0() { // from class: o22.c
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C56854e.m177290d();
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O);
                }
                function0 = (Function0) objMo12199O;
                interfaceC3048aMo12172C.mo12262r();
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(74981509, i16, -1, "com.eg.shareduicomponents.flights.ancillary.common.journeyfooter.AncillaryDetailsFooterSelection (AncillaryDetailsFooterSelection.kt:12)");
            }
            if (abstractC76863d != null) {
                if (abstractC76863d instanceof AbstractC76863d.Loading) {
                    interfaceC3048aMo12172C.mo12271u(-897997049);
                    C56865p.m177320b((AbstractC56850a) ((AbstractC76863d.Loading) abstractC76863d).mo240752a(), modifier3, num, interfaceC3048aMo12172C, ((i16 << 3) & 112) | (i16 & 896), 0);
                    interfaceC3048aMo12172C.mo12262r();
                } else {
                    if (!(abstractC76863d instanceof AbstractC76863d.Error) && !(abstractC76863d instanceof AbstractC76863d.Success)) {
                        interfaceC3048aMo12172C.mo12271u(1910693968);
                        interfaceC3048aMo12172C.mo12262r();
                        throw new NoWhenBranchMatchedException();
                    }
                    interfaceC3048aMo12172C.mo12271u(-897706548);
                    C56863n.m177300i(abstractC76863d.mo240752a(), modifier3, num, function0, interfaceC3048aMo12172C, ((i16 << 3) & 112) | (i16 & 896) | (i16 & 7168));
                    interfaceC3048aMo12172C = interfaceC3048aMo12172C;
                    interfaceC3048aMo12172C.mo12262r();
                }
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            modifier2 = modifier3;
        }
        final Function0<Unit> function02 = function0;
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: o22.d
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C56854e.m177291e(modifier2, abstractC76863d, num, function02, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: d */
    public static final Unit m177290d() {
        return Unit.f159932a;
    }

    /* renamed from: e */
    public static final Unit m177291e(Modifier modifier, AbstractC76863d abstractC76863d, Integer num, Function0 function0, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m177289c(modifier, abstractC76863d, num, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }
}
