package mq2;

import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import kotlin.C53512x1;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kp2.C41469a0;
import kp2.C41527t1;
import lq2.InterfaceC45079l;
import lq2.TravelerSelectorState;
import org.jetbrains.annotations.NotNull;
import q10.EGDSBasicTravelerSelectorFragment;
import q10.EGDSRoomsTravelerSelectorFragment;
import yp2.C85879h;

/* compiled from: PackagesSearchFormTravelersSelector.kt */
@Metadata(m122959d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\u001a+\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002H\u0001¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m122960d2 = {"Llq2/t;", "state", "Lkotlin/Function1;", "Llq2/l;", "", "action", "h", "(Llq2/t;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "search-tools_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: mq2.w0 */
/* loaded from: classes2.dex */
public final class C53080w0 {
    /* renamed from: h */
    public static final void m166624h(@NotNull final TravelerSelectorState state, @NotNull final Function1<? super InterfaceC45079l, Unit> action, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        boolean z14;
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(action, "action");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(898323179);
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
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(898323179, i15, -1, "com.eg.shareduicomponents.searchtools.forms.packages.ui.PackagesSearchFormTravelersSelector (PackagesSearchFormTravelersSelector.kt:14)");
            }
            EGDSRoomsTravelerSelectorFragment eGDSRoomsTravelerSelectorFragmentM269640L = C85879h.m269640L(state.getTravelerSelectorField());
            EGDSBasicTravelerSelectorFragment eGDSBasicTravelerSelectorFragmentM269661j = C85879h.m269661j(state.getTravelerSelectorField());
            if (eGDSRoomsTravelerSelectorFragmentM269640L != null) {
                interfaceC3048aMo12172C.mo12271u(1463278917);
                interfaceC3048aMo12172C.mo12271u(1463281603);
                int i16 = i15 & 112;
                boolean z15 = i16 == 32;
                Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                if (z15 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function2() { // from class: mq2.p0
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return C53080w0.m166625i(action, (EGDSRoomsTravelerSelectorFragment) obj, ((Boolean) obj2).booleanValue());
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O);
                }
                Function2 function2 = (Function2) objMo12199O;
                interfaceC3048aMo12172C.mo12262r();
                interfaceC3048aMo12172C.mo12271u(1463287826);
                boolean z16 = i16 == 32;
                Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
                if (z16 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O2 = new Function2() { // from class: mq2.q0
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return C53080w0.m166628l(action, (EGDSRoomsTravelerSelectorFragment) obj, ((Boolean) obj2).booleanValue());
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O2);
                }
                Function2 function22 = (Function2) objMo12199O2;
                interfaceC3048aMo12172C.mo12262r();
                interfaceC3048aMo12172C.mo12271u(1463295616);
                z14 = i16 == 32;
                Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
                if (z14 || objMo12199O3 == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O3 = new Function0() { // from class: mq2.r0
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C53080w0.m166629m(action);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O3);
                }
                interfaceC3048aMo12172C.mo12262r();
                C41527t1.m130847I(eGDSRoomsTravelerSelectorFragmentM269640L, null, function2, function22, (Function0) objMo12199O3, interfaceC3048aMo12172C, 0, 2);
                interfaceC3048aMo12172C.mo12262r();
            } else if (eGDSBasicTravelerSelectorFragmentM269661j != null) {
                interfaceC3048aMo12172C.mo12271u(1463300817);
                interfaceC3048aMo12172C.mo12271u(1463312928);
                int i17 = i15 & 112;
                boolean z17 = i17 == 32;
                Object objMo12199O4 = interfaceC3048aMo12172C.mo12199O();
                if (z17 || objMo12199O4 == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O4 = new Function0() { // from class: mq2.s0
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C53080w0.m166630n(action);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O4);
                }
                Function0 function0 = (Function0) objMo12199O4;
                interfaceC3048aMo12172C.mo12262r();
                interfaceC3048aMo12172C.mo12271u(1463303879);
                boolean z18 = i17 == 32;
                Object objMo12199O5 = interfaceC3048aMo12172C.mo12199O();
                if (z18 || objMo12199O5 == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O5 = new Function1() { // from class: mq2.t0
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C53080w0.m166631o(action, (EGDSBasicTravelerSelectorFragment) obj);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O5);
                }
                Function1 function1 = (Function1) objMo12199O5;
                interfaceC3048aMo12172C.mo12262r();
                interfaceC3048aMo12172C.mo12271u(1463308145);
                z14 = i17 == 32;
                Object objMo12199O6 = interfaceC3048aMo12172C.mo12199O();
                if (z14 || objMo12199O6 == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O6 = new Function1() { // from class: mq2.u0
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C53080w0.m166626j(action, (EGDSBasicTravelerSelectorFragment) obj);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O6);
                }
                interfaceC3048aMo12172C.mo12262r();
                C41469a0.m130718D(eGDSBasicTravelerSelectorFragmentM269661j, null, null, false, false, function0, function1, (Function1) objMo12199O6, interfaceC3048aMo12172C, 0, 30);
                interfaceC3048aMo12172C = interfaceC3048aMo12172C;
                interfaceC3048aMo12172C.mo12262r();
            } else {
                interfaceC3048aMo12172C.mo12271u(-1881830397);
                interfaceC3048aMo12172C.mo12262r();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: mq2.v0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C53080w0.m166627k(state, action, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: i */
    public static final Unit m166625i(Function1 function1, EGDSRoomsTravelerSelectorFragment data, boolean z14) {
        Intrinsics.checkNotNullParameter(data, "data");
        function1.invoke(new InterfaceC45079l.k(data, z14));
        return Unit.f159932a;
    }

    /* renamed from: j */
    public static final Unit m166626j(Function1 function1, EGDSBasicTravelerSelectorFragment eGDSBasicTravelerSelectorFragment) {
        function1.invoke(new InterfaceC45079l.a(eGDSBasicTravelerSelectorFragment));
        return Unit.f159932a;
    }

    /* renamed from: k */
    public static final Unit m166627k(TravelerSelectorState travelerSelectorState, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m166624h(travelerSelectorState, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: l */
    public static final Unit m166628l(Function1 function1, EGDSRoomsTravelerSelectorFragment data, boolean z14) {
        Intrinsics.checkNotNullParameter(data, "data");
        function1.invoke(new InterfaceC45079l.d(data, z14));
        return Unit.f159932a;
    }

    /* renamed from: m */
    public static final Unit m166629m(Function1 function1) {
        function1.invoke(InterfaceC45079l.x.f181101a);
        return Unit.f159932a;
    }

    /* renamed from: n */
    public static final Unit m166630n(Function1 function1) {
        function1.invoke(InterfaceC45079l.x.f181101a);
        return Unit.f159932a;
    }

    /* renamed from: o */
    public static final Unit m166631o(Function1 function1, EGDSBasicTravelerSelectorFragment it) {
        Intrinsics.checkNotNullParameter(it, "it");
        function1.invoke(new InterfaceC45079l.b(it));
        return Unit.f159932a;
    }
}
