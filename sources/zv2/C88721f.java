package zv2;

import android.content.res.Resources;
import androidx.compose.p019ui.Modifier;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import d90.SharedUIAndroid_TripAssistGoalQuery;
import f90.TripAssistGoalFailureResponse;
import f90.TripAssistGoalSuccessResponse;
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
import uz2.AbstractC76863d;
import wt2.InterfaceC80868c;

/* compiled from: TripAssistGoalComponent.kt */
@Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\u001aM\u0010\f\u001a\u00020\n2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\u0012\u0010\u0007\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u00042\u0014\b\u0002\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\bH\u0007¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "Liz2/c;", "forceRefresh", "Ln0/d3;", "Luz2/d;", "Ld90/a$b;", "state", "Lkotlin/Function1;", "Lwt2/c;", "", "navAction", "e", "(Landroidx/compose/ui/Modifier;Liz2/c;Ln0/d3;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "trips_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: zv2.f */
/* loaded from: classes2.dex */
public final class C88721f {
    /* renamed from: e */
    public static final void m278705e(Modifier modifier, final InterfaceC35841c interfaceC35841c, @NotNull final InterfaceC53426d3<? extends AbstractC76863d<SharedUIAndroid_TripAssistGoalQuery.Data>> state, Function1<? super InterfaceC80868c, Unit> function1, InterfaceC3048a interfaceC3048a, final int i14, final int i15) throws Resources.NotFoundException {
        int i16;
        Function1<? super InterfaceC80868c, Unit> function12;
        Modifier modifier2;
        Function1<? super InterfaceC80868c, Unit> function13;
        final Function1<? super InterfaceC80868c, Unit> function14;
        final Modifier modifier3;
        Intrinsics.checkNotNullParameter(state, "state");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1078400832);
        int i17 = i15 & 1;
        if (i17 != 0) {
            i16 = i14 | 6;
        } else if ((i14 & 6) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12268t(modifier) ? 4 : 2) | i14;
        } else {
            i16 = i14;
        }
        int i18 = i15 & 2;
        if (i18 != 0) {
            i16 |= 48;
        } else if ((i14 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(interfaceC35841c) ? 32 : 16;
        }
        if ((i15 & 4) != 0) {
            i16 |= 384;
        } else if ((i14 & 384) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(state) ? 256 : 128;
        }
        int i19 = i15 & 8;
        if (i19 != 0) {
            i16 |= 3072;
        } else if ((i14 & 3072) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(function1) ? 2048 : 1024;
        }
        if ((i16 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            modifier3 = modifier;
            function14 = function1;
        } else {
            if (i17 != 0) {
                modifier = Modifier.INSTANCE;
            }
            if (i18 != 0) {
                interfaceC35841c = C74133a.f299580a;
            }
            if (i19 != 0) {
                interfaceC3048aMo12172C.mo12271u(-1957846402);
                Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function1() { // from class: zv2.b
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C88721f.m278706f((InterfaceC80868c) obj);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O);
                }
                interfaceC3048aMo12172C.mo12262r();
                function12 = (Function1) objMo12199O;
            } else {
                function12 = function1;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1078400832, i16, -1, "com.eg.shareduicomponents.trips.tripAssist.TripAssistGoalComponent (TripAssistGoalComponent.kt:25)");
            }
            AbstractC76863d<SharedUIAndroid_TripAssistGoalQuery.Data> value = state.getValue();
            if (value instanceof AbstractC76863d.Loading) {
                interfaceC3048aMo12172C.mo12271u(-563618661);
                C88730o.m278727b(modifier, interfaceC3048aMo12172C, i16 & 14, 0);
                interfaceC3048aMo12172C.mo12262r();
                modifier2 = modifier;
                function13 = function12;
            } else if (value instanceof AbstractC76863d.Success) {
                interfaceC3048aMo12172C.mo12271u(-563488895);
                SharedUIAndroid_TripAssistGoalQuery.TripAssistGoal tripAssistGoal = ((SharedUIAndroid_TripAssistGoalQuery.Data) ((AbstractC76863d.Success) value).mo240752a()).getTripAssistGoal();
                TripAssistGoalSuccessResponse tripAssistGoalSuccessResponse = tripAssistGoal.getTripAssistGoalSuccessResponse();
                interfaceC3048aMo12172C.mo12271u(-1957837136);
                if (tripAssistGoalSuccessResponse == null) {
                    modifier2 = modifier;
                } else {
                    modifier2 = modifier;
                    C88719d0.m278697d(modifier2, tripAssistGoalSuccessResponse, function12, interfaceC3048aMo12172C, (i16 & 14) | ((i16 >> 3) & 896), 0);
                }
                function13 = function12;
                interfaceC3048aMo12172C.mo12262r();
                TripAssistGoalFailureResponse tripAssistGoalFailureResponse = tripAssistGoal.getTripAssistGoalFailureResponse();
                interfaceC3048aMo12172C.mo12271u(-1957825692);
                if (tripAssistGoalFailureResponse != null) {
                    interfaceC3048aMo12172C.mo12271u(1544510828);
                    boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(interfaceC35841c);
                    Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
                    if (zMo12203Q || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                        objMo12199O2 = new Function0() { // from class: zv2.c
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return C88721f.m278707g(interfaceC35841c);
                            }
                        };
                        interfaceC3048aMo12172C.mo12187I(objMo12199O2);
                    }
                    interfaceC3048aMo12172C.mo12262r();
                    C88728m.m278724g(modifier2, tripAssistGoalFailureResponse, (Function0) objMo12199O2, interfaceC3048aMo12172C, i16 & 14, 0);
                }
                interfaceC3048aMo12172C.mo12262r();
                interfaceC3048aMo12172C.mo12262r();
            } else {
                modifier2 = modifier;
                function13 = function12;
                if (!(value instanceof AbstractC76863d.Error)) {
                    interfaceC3048aMo12172C.mo12271u(-1957844873);
                    interfaceC3048aMo12172C.mo12262r();
                    throw new NoWhenBranchMatchedException();
                }
                interfaceC3048aMo12172C.mo12271u(-562679454);
                interfaceC3048aMo12172C.mo12271u(-1957809842);
                boolean zMo12203Q2 = interfaceC3048aMo12172C.mo12203Q(interfaceC35841c);
                Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
                if (zMo12203Q2 || objMo12199O3 == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O3 = new Function0() { // from class: zv2.d
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C88721f.m278708h(interfaceC35841c);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O3);
                }
                interfaceC3048aMo12172C.mo12262r();
                C88728m.m278724g(modifier2, null, (Function0) objMo12199O3, interfaceC3048aMo12172C, i16 & 14, 2);
                interfaceC3048aMo12172C.mo12262r();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            function14 = function13;
            modifier3 = modifier2;
        }
        final InterfaceC35841c interfaceC35841c2 = interfaceC35841c;
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: zv2.e
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C88721f.m278709i(modifier3, interfaceC35841c2, state, function14, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: f */
    public static final Unit m278706f(InterfaceC80868c it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }

    /* renamed from: g */
    public static final Unit m278707g(InterfaceC35841c interfaceC35841c) {
        interfaceC35841c.invoke();
        return Unit.f159932a;
    }

    /* renamed from: h */
    public static final Unit m278708h(InterfaceC35841c interfaceC35841c) {
        interfaceC35841c.invoke();
        return Unit.f159932a;
    }

    /* renamed from: i */
    public static final Unit m278709i(Modifier modifier, InterfaceC35841c interfaceC35841c, InterfaceC53426d3 interfaceC53426d3, Function1 function1, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) throws Resources.NotFoundException {
        m278705e(modifier, interfaceC35841c, interfaceC53426d3, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }
}
