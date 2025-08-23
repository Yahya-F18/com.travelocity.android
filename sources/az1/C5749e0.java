package az1;

import androidx.compose.p019ui.Modifier;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import androidx.view.AbstractC4086d1;
import androidx.view.InterfaceC4101i1;
import androidx.view.InterfaceC4121o;
import bz1.TCEInputEstimatePayload;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import cz1.C21009c;
import kotlin.C53512x1;
import kotlin.C53513x2;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KClass;
import org.jetbrains.annotations.NotNull;
import p692w4.AbstractC78835a;
import p692w4.C78837c;
import p709wm.DestinationTripCostEstimatorQuery;
import p727x4.C81550a;
import p727x4.C81552c;
import uz2.AbstractC76863d;

/* compiled from: TripCostEstimatorContainer.kt */
@Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\u001aA\u0010\n\u001a\u00020\b2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0012\u0010\u0005\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u00022\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006H\u0007¢\u0006\u0004\b\n\u0010\u000b¨\u0006\r²\u0006\u0010\u0010\f\u001a\u0004\u0018\u00010\u00048\n@\nX\u008a\u008e\u0002"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "Ln0/d3;", "Luz2/d;", "Lwm/j$d;", "state", "Lkotlin/Function1;", "Lbz1/z;", "", "onGetEstimate", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Landroidx/compose/ui/Modifier;Ln0/d3;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "tceState", "destination_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: az1.e0 */
/* loaded from: classes18.dex */
public final class C5749e0 {
    /* renamed from: c */
    public static final void m26123c(Modifier modifier, @NotNull final InterfaceC53426d3<? extends AbstractC76863d<DestinationTripCostEstimatorQuery.Data>> state, @NotNull final Function1<? super TCEInputEstimatePayload, Unit> onGetEstimate, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        Modifier modifier2;
        int i16;
        Modifier modifier3;
        final Modifier modifier4;
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(onGetEstimate, "onGetEstimate");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1212061699);
        int i17 = i15 & 1;
        if (i17 != 0) {
            i16 = i14 | 6;
            modifier2 = modifier;
        } else if ((i14 & 6) == 0) {
            modifier2 = modifier;
            i16 = (interfaceC3048aMo12172C.mo12268t(modifier2) ? 4 : 2) | i14;
        } else {
            modifier2 = modifier;
            i16 = i14;
        }
        if ((i15 & 2) != 0) {
            i16 |= 48;
        } else if ((i14 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(state) ? 32 : 16;
        }
        if ((i15 & 4) != 0) {
            i16 |= 384;
        } else if ((i14 & 384) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(onGetEstimate) ? 256 : 128;
        }
        int i18 = i16;
        if ((i18 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            modifier4 = modifier2;
        } else {
            Modifier modifier5 = i17 != 0 ? Modifier.INSTANCE : modifier2;
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1212061699, i18, -1, "com.eg.shareduicomponents.destination.tripcost.TripCostEstimatorContainer (TripCostEstimatorContainer.kt:22)");
            }
            AbstractC76863d<DestinationTripCostEstimatorQuery.Data> value = state.getValue();
            interfaceC3048aMo12172C.mo12271u(-1704601393);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion.m12453a()) {
                objMo12199O = new Function1() { // from class: az1.c0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C5749e0.m26124d((AbstractC78835a) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            Function1 function1 = (Function1) objMo12199O;
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12197N(419377738);
            InterfaceC4101i1 interfaceC4101i1M258235a = C81550a.f337110a.m258235a(interfaceC3048aMo12172C, 6);
            if (interfaceC4101i1M258235a == null) {
                throw new IllegalStateException("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
            }
            KClass kClassM123839c = Reflection.m123839c(C5743b1.class);
            C78837c c78837c = new C78837c();
            c78837c.m247559a(Reflection.m123839c(C5743b1.class), function1);
            AbstractC4086d1 abstractC4086d1M258242e = C81552c.m258242e(kClassM123839c, interfaceC4101i1M258235a, null, c78837c.m247560b(), interfaceC4101i1M258235a instanceof InterfaceC4121o ? ((InterfaceC4121o) interfaceC4101i1M258235a).getDefaultViewModelCreationExtras() : AbstractC78835a.a.f323498b, interfaceC3048aMo12172C, 0, 0);
            interfaceC3048aMo12172C = interfaceC3048aMo12172C;
            interfaceC3048aMo12172C.mo12221Z();
            C5743b1 c5743b1 = (C5743b1) abstractC4086d1M258242e;
            interfaceC3048aMo12172C.mo12271u(-1704599655);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O2 == companion.m12453a()) {
                objMo12199O2 = C53513x2.m167685f(null, null, 2, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            InterfaceC53449i1 interfaceC53449i1 = (InterfaceC53449i1) objMo12199O2;
            interfaceC3048aMo12172C.mo12262r();
            if (!(value instanceof AbstractC76863d.Error) && !(value instanceof AbstractC76863d.Loading)) {
                if (!(value instanceof AbstractC76863d.Success)) {
                    throw new NoWhenBranchMatchedException();
                }
                m26126f(interfaceC53449i1, (DestinationTripCostEstimatorQuery.Data) ((AbstractC76863d.Success) value).mo240752a());
            }
            DestinationTripCostEstimatorQuery.Data dataM26125e = m26125e(interfaceC53449i1);
            if (dataM26125e == null) {
                modifier3 = modifier5;
            } else {
                modifier3 = modifier5;
                C5763l0.m26139k(modifier3, C21009c.m61570d(dataM26125e), value instanceof AbstractC76863d.Loading, c5743b1, onGetEstimate, interfaceC3048aMo12172C, (i18 & 14) | (57344 & (i18 << 6)), 0);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            modifier4 = modifier3;
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: az1.d0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C5749e0.m26127g(modifier4, state, onGetEstimate, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: d */
    public static final C5743b1 m26124d(AbstractC78835a viewModel) {
        Intrinsics.checkNotNullParameter(viewModel, "$this$viewModel");
        return new C5743b1();
    }

    /* renamed from: e */
    public static final DestinationTripCostEstimatorQuery.Data m26125e(InterfaceC53449i1<DestinationTripCostEstimatorQuery.Data> interfaceC53449i1) {
        return interfaceC53449i1.getValue();
    }

    /* renamed from: f */
    public static final void m26126f(InterfaceC53449i1<DestinationTripCostEstimatorQuery.Data> interfaceC53449i1, DestinationTripCostEstimatorQuery.Data data) {
        interfaceC53449i1.setValue(data);
    }

    /* renamed from: g */
    public static final Unit m26127g(Modifier modifier, InterfaceC53426d3 interfaceC53426d3, Function1 function1, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m26123c(modifier, interfaceC53426d3, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }
}
