package kotlin;

import androidx.compose.material.C2733e2;
import androidx.compose.material.C2738f2;
import androidx.compose.material.EnumC2743g2;
import androidx.compose.p019ui.Modifier;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import cd3.AbstractC7990d;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import du3.C23268a;
import ke.ClientSideAnalytics;
import ke.ClientSideImpressionEventAnalytics;
import kotlin.BottomSheetDialogData;
import kotlin.C20475j;
import kotlin.C53512x1;
import kotlin.C90423g0;
import kotlin.C90439w;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import m70.TripsUIOpenSheetActionFragment;
import md0.vr0;
import org.jetbrains.annotations.NotNull;
import p658v0.C76975c;
import p658v0.InterfaceC76973a;
import p659v1.C77028m;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import s72.C68042r;
import tz2.InterfaceC74590v;
import xv3.InterfaceC84103o0;
import za3.C87004d;

/* compiled from: TripsUIOpenBottomSheet.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a-\u0010\u0004\u001a\u00020\u00012\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\u0007¢\u0006\u0004\b\u0004\u0010\u0005\u001a5\u0010\f\u001a\u00020\u00012\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, m122960d2 = {"Lkotlin/Function0;", "", "bottomSheetContent", "closeSheet", PhoneLaunchActivity.TAG, "(Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;II)V", "Lm70/q0;", "tripsUIOpenSheetActionFragment", "Ltz2/v;", "tracking", "Lcq1/j;", "bottomSheetDialogHelper", "k", "(Lm70/q0;Ltz2/v;Lcq1/j;Lkotlin/jvm/functions/Function2;)V", "trips_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: ru2.w, reason: from Kotlin metadata and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C90439w {

    /* compiled from: TripsUIOpenBottomSheet.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ru2.w$a */
    public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Function2<InterfaceC3048a, Integer, Unit> f265274d;

        /* JADX WARN: Multi-variable type inference failed */
        public a(Function2<? super InterfaceC3048a, ? super Integer, Unit> function2) {
            this.f265274d = function2;
        }

        /* renamed from: a */
        public final void m207213a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-750422176, i14, -1, "com.eg.shareduicomponents.trips.itemdetails.common.TripsUIOpenBottomSheet.<anonymous> (TripsUIOpenBottomSheet.kt:42)");
            }
            this.f265274d.invoke(interfaceC3048a, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m207213a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: TripsUIOpenBottomSheet.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.trips.itemdetails.common.TripsUIOpenBottomSheetKt$TripsUIOpenBottomSheet$4$1", m123675f = "TripsUIOpenBottomSheet.kt", m123676l = {51}, m123677m = "invokeSuspend")
    /* renamed from: ru2.w$b */
    public static final class b extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f265275d;

        /* renamed from: e */
        public final /* synthetic */ C2738f2 f265276e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(C2738f2 c2738f2, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f265276e = c2738f2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new b(this.f265276e, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f265275d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                C2738f2 c2738f2 = this.f265276e;
                this.f265275d = 1;
                if (c2738f2.m10814n(this) == objM68194g) {
                    return objM68194g;
                }
            } else {
                if (i14 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((b) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: TripsUIOpenBottomSheet.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: ru2.w$c */
    public static final class c implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ C20475j f265277d;

        /* renamed from: e */
        public final /* synthetic */ Function2<InterfaceC3048a, Integer, Unit> f265278e;

        /* compiled from: TripsUIOpenBottomSheet.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: ru2.w$c$a */
        public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

            /* renamed from: d */
            public final /* synthetic */ Function2<InterfaceC3048a, Integer, Unit> f265279d;

            /* JADX WARN: Multi-variable type inference failed */
            public a(Function2<? super InterfaceC3048a, ? super Integer, Unit> function2) {
                this.f265279d = function2;
            }

            /* renamed from: a */
            public final void m207217a(InterfaceC3048a interfaceC3048a, int i14) {
                if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                    interfaceC3048a.mo12256p();
                    return;
                }
                if (C3049b.m12463J()) {
                    C3049b.m12472S(2103752535, i14, -1, "com.eg.shareduicomponents.trips.itemdetails.common.openTripsUIOpenSheet.<anonymous>.<anonymous>.<anonymous>.<anonymous> (TripsUIOpenBottomSheet.kt:83)");
                }
                this.f265279d.invoke(interfaceC3048a, 0);
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
                m207217a(interfaceC3048a, num.intValue());
                return Unit.f159932a;
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public c(C20475j c20475j, Function2<? super InterfaceC3048a, ? super Integer, Unit> function2) {
            this.f265277d = c20475j;
            this.f265278e = function2;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: h */
        public static final Unit m207215h(C20475j c20475j) {
            c20475j.m59708g();
            return Unit.f159932a;
        }

        /* renamed from: g */
        public final void m207216g(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-291797278, i14, -1, "com.eg.shareduicomponents.trips.itemdetails.common.openTripsUIOpenSheet.<anonymous>.<anonymous>.<anonymous> (TripsUIOpenBottomSheet.kt:81)");
            }
            InterfaceC76973a interfaceC76973aM241308e = C76975c.m241308e(2103752535, true, new a(this.f265278e), interfaceC3048a, 54);
            interfaceC3048a.mo12271u(1204043296);
            boolean zMo12203Q = interfaceC3048a.mo12203Q(this.f265277d);
            final C20475j c20475j = this.f265277d;
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: ru2.x
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C90439w.c.m207215h(c20475j);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            C90439w.m207206f(interfaceC76973aM241308e, (Function0) objMo12199O, interfaceC3048a, 6, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m207216g(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* renamed from: f */
    public static final void m207206f(Function2<? super InterfaceC3048a, ? super Integer, Unit> function2, @NotNull final Function0<Unit> closeSheet, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        Function2<? super InterfaceC3048a, ? super Integer, Unit> function22;
        int i16;
        final Function2<? super InterfaceC3048a, ? super Integer, Unit> function2M207163a;
        Intrinsics.checkNotNullParameter(closeSheet, "closeSheet");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-162794373);
        int i17 = i15 & 1;
        if (i17 != 0) {
            i16 = i14 | 6;
            function22 = function2;
        } else if ((i14 & 6) == 0) {
            function22 = function2;
            i16 = (interfaceC3048aMo12172C.mo12203Q(function22) ? 4 : 2) | i14;
        } else {
            function22 = function2;
            i16 = i14;
        }
        if ((i15 & 2) != 0) {
            i16 |= 48;
        } else if ((i14 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(closeSheet) ? 32 : 16;
        }
        int i18 = i16;
        if ((i18 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            function2M207163a = function22;
        } else {
            function2M207163a = i17 != 0 ? C66030a.f265210a.m207163a() : function22;
            if (C3049b.m12463J()) {
                C3049b.m12472S(-162794373, i18, -1, "com.eg.shareduicomponents.trips.itemdetails.common.TripsUIOpenBottomSheet (TripsUIOpenBottomSheet.kt:25)");
            }
            EnumC2743g2 enumC2743g2 = EnumC2743g2.Hidden;
            interfaceC3048aMo12172C.mo12271u(1042849393);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion.m12453a()) {
                objMo12199O = new Function1() { // from class: ru2.s
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return Boolean.valueOf(C90439w.m207207g((EnumC2743g2) obj));
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            C2738f2 c2738f2M10779j = C2733e2.m10779j(enumC2743g2, null, (Function1) objMo12199O, true, interfaceC3048aMo12172C, 3462, 2);
            interfaceC3048aMo12172C.mo12271u(1042854712);
            boolean z14 = (i18 & 112) == 32;
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (z14 || objMo12199O2 == companion.m12453a()) {
                objMo12199O2 = new Function0() { // from class: ru2.t
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C90439w.m207208h(closeSheet);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            interfaceC3048aMo12172C.mo12262r();
            AbstractC7990d.f fVar = new AbstractC7990d.f("", (Function0) objMo12199O2, null, null, null, null, true, C76975c.m241308e(-750422176, true, new a(function2M207163a), interfaceC3048aMo12172C, 54), 60, null);
            Modifier.Companion companion2 = Modifier.INSTANCE;
            interfaceC3048aMo12172C.mo12271u(1042861144);
            Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O3 == companion.m12453a()) {
                objMo12199O3 = new Function1() { // from class: ru2.u
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C90439w.m207209i((InterfaceC77038w) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O3);
            }
            interfaceC3048aMo12172C.mo12262r();
            C87004d.m273024e(fVar, C77028m.m241498f(companion2, false, (Function1) objMo12199O3, 1, null), c2738f2M10779j, false, false, false, null, interfaceC3048aMo12172C, 196608 | AbstractC7990d.f.f41048q | (C2738f2.f14586e << 6), 88);
            Boolean bool = Boolean.TRUE;
            interfaceC3048aMo12172C.mo12271u(1042863864);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(c2738f2M10779j);
            Object objMo12199O4 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O4 == companion.m12453a()) {
                objMo12199O4 = new b(c2738f2M10779j, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O4);
            }
            interfaceC3048aMo12172C.mo12262r();
            C90423g0.m167427g(bool, (Function2) objMo12199O4, interfaceC3048aMo12172C, 6);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: ru2.v
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C90439w.m207210j(function2M207163a, closeSheet, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: g */
    public static final boolean m207207g(EnumC2743g2 it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return false;
    }

    /* renamed from: h */
    public static final Unit m207208h(Function0 function0) {
        function0.invoke();
        return Unit.f159932a;
    }

    /* renamed from: i */
    public static final Unit m207209i(InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77035t.m241645k(semantics);
        return Unit.f159932a;
    }

    /* renamed from: j */
    public static final Unit m207210j(Function2 function2, Function0 function0, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m207206f(function2, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: k */
    public static final void m207211k(@NotNull TripsUIOpenSheetActionFragment tripsUIOpenSheetActionFragment, @NotNull InterfaceC74590v tracking, @NotNull final C20475j bottomSheetDialogHelper, @NotNull Function2<? super InterfaceC3048a, ? super Integer, Unit> bottomSheetContent) {
        ClientSideImpressionEventAnalytics clientSideImpressionEventAnalytics;
        String linkName;
        Intrinsics.checkNotNullParameter(tripsUIOpenSheetActionFragment, "tripsUIOpenSheetActionFragment");
        Intrinsics.checkNotNullParameter(tracking, "tracking");
        Intrinsics.checkNotNullParameter(bottomSheetDialogHelper, "bottomSheetDialogHelper");
        Intrinsics.checkNotNullParameter(bottomSheetContent, "bottomSheetContent");
        TripsUIOpenSheetActionFragment.ImpressionAnalytics impressionAnalytics = tripsUIOpenSheetActionFragment.getImpressionAnalytics();
        C68042r.m213549l(tracking, (impressionAnalytics == null || (clientSideImpressionEventAnalytics = impressionAnalytics.getClientSideImpressionEventAnalytics()) == null || (linkName = clientSideImpressionEventAnalytics.getLinkName()) == null) ? null : new ClientSideAnalytics(linkName, impressionAnalytics.getClientSideImpressionEventAnalytics().getReferrerId(), vr0.f205001h));
        if (tripsUIOpenSheetActionFragment.getPrimary() != null) {
            C20475j.m59705i(bottomSheetDialogHelper, new BottomSheetDialogData(new Function0() { // from class: ru2.r
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return C90439w.m207212l(bottomSheetDialogHelper);
                }
            }, C76975c.m241306c(-291797278, true, new c(bottomSheetDialogHelper, bottomSheetContent)), 0, 4, null), false, false, 6, null);
        }
    }

    /* renamed from: l */
    public static final Unit m207212l(C20475j c20475j) {
        c20475j.m59708g();
        return Unit.f159932a;
    }
}
