package wb2;

import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import kotlin.C53493s2;
import kotlin.C53512x1;
import kotlin.Deprecated;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p662v4.C77246a;
import uz2.AbstractC76863d;
import vb2.C77552e1;
import vb2.LodgingPriceAlertsState;

/* compiled from: LodgingPriceAlertsBottomSheetLegacy.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u001a\u0017\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\n²\u0006\u0014\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u00058\nX\u008a\u0084\u0002²\u0006\f\u0010\t\u001a\u00020\b8\nX\u008a\u0084\u0002"}, m122960d2 = {"Lwb2/l;", "lodgingPriceAlertsViewModel", "", "e", "(Lwb2/l;Landroidx/compose/runtime/a;I)V", "Luz2/d;", "Lvb2/k1;", "state", "", "isSheetVisible", "lodging_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: wb2.e */
/* loaded from: classes19.dex */
public final class C79125e {
    @Deprecated
    /* renamed from: e */
    public static final void m249414e(@NotNull final InterfaceC79132l lodgingPriceAlertsViewModel, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(lodgingPriceAlertsViewModel, "lodgingPriceAlertsViewModel");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-71310206);
        if ((i14 & 6) == 0) {
            i15 = ((i14 & 8) == 0 ? interfaceC3048aMo12172C.mo12268t(lodgingPriceAlertsViewModel) : interfaceC3048aMo12172C.mo12203Q(lodgingPriceAlertsViewModel) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-71310206, i15, -1, "com.eg.shareduicomponents.lodging.common.priceAlerts.legacy.LodgingPriceAlertsBottomSheetLegacy (LodgingPriceAlertsBottomSheetLegacy.kt:22)");
            }
            final InterfaceC53426d3 interfaceC53426d3M242495c = C77246a.m242495c(lodgingPriceAlertsViewModel.mo249442v2(), null, null, null, interfaceC3048aMo12172C, 0, 7);
            interfaceC3048aMo12172C.mo12271u(-2113108478);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion.m12453a()) {
                objMo12199O = C53493s2.m167617d(new Function0() { // from class: wb2.a
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return Boolean.valueOf(C79125e.m249416g(interfaceC53426d3M242495c));
                    }
                });
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            boolean zM249417h = m249417h((InterfaceC53426d3) objMo12199O);
            interfaceC3048aMo12172C.mo12271u(-2113102411);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O2 == companion.m12453a()) {
                objMo12199O2 = new Function0() { // from class: wb2.b
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C79125e.m249418i();
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            Function0 function0 = (Function0) objMo12199O2;
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(-2113101515);
            Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O3 == companion.m12453a()) {
                objMo12199O3 = new Function0() { // from class: wb2.c
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C79125e.m249419j();
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O3);
            }
            interfaceC3048aMo12172C.mo12262r();
            C77552e1.m243319N(zM249417h, function0, (Function0) objMo12199O3, null, interfaceC3048aMo12172C, 432, 8);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: wb2.d
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C79125e.m249420k(lodgingPriceAlertsViewModel, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: f */
    public static final AbstractC76863d<LodgingPriceAlertsState> m249415f(InterfaceC53426d3<? extends AbstractC76863d<LodgingPriceAlertsState>> interfaceC53426d3) {
        return interfaceC53426d3.getValue();
    }

    /* renamed from: g */
    public static final boolean m249416g(InterfaceC53426d3 interfaceC53426d3) {
        LodgingPriceAlertsState lodgingPriceAlertsStateMo240752a = m249415f(interfaceC53426d3).mo240752a();
        return lodgingPriceAlertsStateMo240752a != null && lodgingPriceAlertsStateMo240752a.getShowBottomSheet();
    }

    /* renamed from: h */
    public static final boolean m249417h(InterfaceC53426d3<Boolean> interfaceC53426d3) {
        return interfaceC53426d3.getValue().booleanValue();
    }

    /* renamed from: i */
    public static final Unit m249418i() {
        return Unit.f159932a;
    }

    /* renamed from: j */
    public static final Unit m249419j() {
        return Unit.f159932a;
    }

    /* renamed from: k */
    public static final Unit m249420k(InterfaceC79132l interfaceC79132l, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m249414e(interfaceC79132l, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }
}
