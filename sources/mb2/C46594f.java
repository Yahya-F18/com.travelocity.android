package mb2;

import android.annotation.SuppressLint;
import android.content.res.Resources;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import db2.C21565v;
import hb2.C31769r0;
import kb2.C39107r0;
import kb2.TripsComposableDrawerVM;
import kotlin.C53512x1;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import o30.CreationQuery;
import org.jetbrains.annotations.NotNull;
import s30.TripsComposableDrawer;
import uz2.AbstractC76863d;

/* compiled from: TripCreation.kt */
@Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\u001a1\u0010\u0007\u001a\u00020\u00052\u0012\u0010\u0003\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00010\u00002\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Ln0/d3;", "Luz2/d;", "Lo30/b$c;", "state", "Lkotlin/Function0;", "", "onCloseDrawer", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Ln0/d3;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;I)V", "trips_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: mb2.f */
/* loaded from: classes19.dex */
public final class C46594f {
    @SuppressLint({"UnrememberedMutableState"})
    /* renamed from: c */
    public static final void m146817c(@NotNull final InterfaceC53426d3<? extends AbstractC76863d<CreationQuery.Data>> state, @NotNull Function0<Unit> onCloseDrawer, InterfaceC3048a interfaceC3048a, final int i14) throws Resources.NotFoundException {
        int i15;
        final Function0<Unit> function0;
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(onCloseDrawer, "onCloseDrawer");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1492300209);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(state) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onCloseDrawer) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            function0 = onCloseDrawer;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1492300209, i15, -1, "com.eg.shareduicomponents.legacy.trips.queries.creation.TripCreation (TripCreation.kt:23)");
            }
            AbstractC76863d<CreationQuery.Data> value = state.getValue();
            interfaceC3048aMo12172C.mo12271u(-910635350);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: mb2.d
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C46594f.m146818d((CreationQuery.Data) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            function0 = onCloseDrawer;
            C31769r0.m94331r(C3519q2.m15206a(Modifier.INSTANCE, "tripCreation"), C21565v.m63342b(value, (Function1) objMo12199O), function0, interfaceC3048aMo12172C, (AbstractC76863d.f311893d << 3) | 6 | ((i15 << 3) & 896), 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: mb2.e
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C46594f.m146819e(state, function0, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: d */
    public static final TripsComposableDrawerVM m146818d(CreationQuery.Data it) {
        Intrinsics.checkNotNullParameter(it, "it");
        TripsComposableDrawer tripsComposableDrawer = it.getTrip().getCreation().getTripsComposableDrawer();
        if (tripsComposableDrawer != null) {
            return C39107r0.m116817a(tripsComposableDrawer);
        }
        return null;
    }

    /* renamed from: e */
    public static final Unit m146819e(InterfaceC53426d3 interfaceC53426d3, Function0 function0, int i14, InterfaceC3048a interfaceC3048a, int i15) throws Resources.NotFoundException {
        m146817c(interfaceC53426d3, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }
}
