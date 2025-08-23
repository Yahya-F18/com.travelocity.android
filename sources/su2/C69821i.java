package su2;

import androidx.compose.p019ui.Modifier;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import iz2.InterfaceC35841c;
import kotlin.C53512x1;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import tt2.C74133a;
import u70.SharedUIAndroid_TripCustomerSupportQuery;
import uz2.AbstractC76863d;
import w70.TripCustomerSupportFailureResponse;
import w70.TripCustomerSupportSuccessResponse;
import wt2.InterfaceC80868c;

/* compiled from: TripsCustomerSupportComponent.kt */
@Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u001aI\u0010\f\u001a\u00020\b2\u0012\u0010\u0003\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00010\u00002\u0006\u0010\u0005\u001a\u00020\u00042\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u00062\b\b\u0002\u0010\u000b\u001a\u00020\nH\u0007¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, m122960d2 = {"Ln0/d3;", "Luz2/d;", "Lu70/a$b;", "state", "Landroidx/compose/ui/Modifier;", "modifier", "Lkotlin/Function1;", "Lwt2/c;", "", "navAction", "Liz2/c;", "forceRefresh", "d", "(Ln0/d3;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function1;Liz2/c;Landroidx/compose/runtime/a;II)V", "trips_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: su2.i */
/* loaded from: classes2.dex */
public final class C69821i {
    /* renamed from: d */
    public static final void m217938d(@NotNull final InterfaceC53426d3<? extends AbstractC76863d<SharedUIAndroid_TripCustomerSupportQuery.Data>> state, @NotNull final Modifier modifier, @NotNull final Function1<? super InterfaceC80868c, Unit> navAction, final InterfaceC35841c interfaceC35841c, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        int i16;
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(modifier, "modifier");
        Intrinsics.checkNotNullParameter(navAction, "navAction");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(592595908);
        if ((i15 & 1) != 0) {
            i16 = i14 | 6;
        } else if ((i14 & 6) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12268t(state) ? 4 : 2) | i14;
        } else {
            i16 = i14;
        }
        if ((i15 & 2) != 0) {
            i16 |= 48;
        } else if ((i14 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(modifier) ? 32 : 16;
        }
        if ((i15 & 4) != 0) {
            i16 |= 384;
        } else if ((i14 & 384) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(navAction) ? 256 : 128;
        }
        int i17 = i15 & 8;
        if (i17 != 0) {
            i16 |= 3072;
        } else if ((i14 & 3072) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(interfaceC35841c) ? 2048 : 1024;
        }
        if ((i16 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (i17 != 0) {
                interfaceC35841c = C74133a.f299580a;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(592595908, i16, -1, "com.eg.shareduicomponents.trips.itemdetails.customersupport.TripsCustomerSupportComponent (TripsCustomerSupportComponent.kt:27)");
            }
            AbstractC76863d<SharedUIAndroid_TripCustomerSupportQuery.Data> value = state.getValue();
            if (value instanceof AbstractC76863d.Loading) {
                interfaceC3048aMo12172C.mo12271u(355738708);
                C69817e.m217932c(modifier, interfaceC3048aMo12172C, (i16 >> 3) & 14);
                interfaceC3048aMo12172C.mo12262r();
            } else if (value instanceof AbstractC76863d.Success) {
                interfaceC3048aMo12172C.mo12271u(355869125);
                SharedUIAndroid_TripCustomerSupportQuery.TripCustomerSupport tripCustomerSupport = ((SharedUIAndroid_TripCustomerSupportQuery.Data) ((AbstractC76863d.Success) value).mo240752a()).getTripCustomerSupport();
                TripCustomerSupportSuccessResponse tripCustomerSupportSuccessResponse = tripCustomerSupport.getTripCustomerSupportSuccessResponse();
                interfaceC3048aMo12172C.mo12271u(-127064703);
                if (tripCustomerSupportSuccessResponse != null) {
                    C69835w.m217973v(modifier, tripCustomerSupportSuccessResponse, navAction, interfaceC3048aMo12172C, (i16 & 896) | ((i16 >> 3) & 14));
                }
                interfaceC3048aMo12172C.mo12262r();
                TripCustomerSupportFailureResponse tripCustomerSupportFailureResponse = tripCustomerSupport.getTripCustomerSupportFailureResponse();
                interfaceC3048aMo12172C.mo12271u(-127054749);
                if (tripCustomerSupportFailureResponse != null) {
                    interfaceC3048aMo12172C.mo12271u(247825518);
                    boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(interfaceC35841c);
                    Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                    if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                        objMo12199O = new Function0() { // from class: su2.f
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return C69821i.m217939e(interfaceC35841c);
                            }
                        };
                        interfaceC3048aMo12172C.mo12187I(objMo12199O);
                    }
                    interfaceC3048aMo12172C.mo12262r();
                    C69814b.m217928b(tripCustomerSupportFailureResponse, (Function0) objMo12199O, interfaceC3048aMo12172C, 0, 0);
                }
                interfaceC3048aMo12172C.mo12262r();
                interfaceC3048aMo12172C.mo12262r();
            } else {
                if (!(value instanceof AbstractC76863d.Error)) {
                    interfaceC3048aMo12172C.mo12271u(-127073035);
                    interfaceC3048aMo12172C.mo12262r();
                    throw new NoWhenBranchMatchedException();
                }
                interfaceC3048aMo12172C.mo12271u(356547746);
                interfaceC3048aMo12172C.mo12271u(-127043088);
                boolean zMo12203Q2 = interfaceC3048aMo12172C.mo12203Q(interfaceC35841c);
                Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
                if (zMo12203Q2 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O2 = new Function0() { // from class: su2.g
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C69821i.m217940f(interfaceC35841c);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O2);
                }
                interfaceC3048aMo12172C.mo12262r();
                C69814b.m217928b(null, (Function0) objMo12199O2, interfaceC3048aMo12172C, 0, 1);
                interfaceC3048aMo12172C.mo12262r();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        final InterfaceC35841c interfaceC35841c2 = interfaceC35841c;
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: su2.h
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C69821i.m217941g(state, modifier, navAction, interfaceC35841c2, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: e */
    public static final Unit m217939e(InterfaceC35841c interfaceC35841c) {
        interfaceC35841c.invoke();
        return Unit.f159932a;
    }

    /* renamed from: f */
    public static final Unit m217940f(InterfaceC35841c interfaceC35841c) {
        interfaceC35841c.invoke();
        return Unit.f159932a;
    }

    /* renamed from: g */
    public static final Unit m217941g(InterfaceC53426d3 interfaceC53426d3, Modifier modifier, Function1 function1, InterfaceC35841c interfaceC35841c, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m217938d(interfaceC53426d3, modifier, function1, interfaceC35841c, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }
}
