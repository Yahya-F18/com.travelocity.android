package w42;

import androidx.compose.foundation.ScrollState;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2024l;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.layout.InterfaceC3348w;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import aw3.InterfaceC5625s0;
import com.expediagroup.egds.components.core.composables.C18449p0;
import com.expediagroup.egds.tokens.C18518c;
import dd3.AbstractC21640c;
import dd3.AbstractC21641d;
import dd3.AbstractC21644g;
import du3.C23268a;
import k42.FlightInfoSiteDetailsStepInputParams;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.FlightsDetailCriteriaInput;
import md0.mc1;
import p662v4.C77246a;
import tz2.InterfaceC74575g;
import u42.C74767b;
import uz2.InterfaceC76873n;
import v42.C77260d;
import v42.FlightInfoSiteStep;
import v42.FlightInfoSiteStepIndicator;
import w42.AbstractC78854i;
import xv3.C84086k;
import xv3.InterfaceC84103o0;

/* compiled from: FlightInfoSiteStepper.kt */
@Metadata(m122959d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u001aE\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0010\b\u0002\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\bH\u0007¢\u0006\u0004\b\f\u0010\r\u001a+\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000e2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0003¢\u0006\u0004\b\u0010\u0010\u0011\u001a\u0019\u0010\u0012\u001a\u00020\u000b2\b\b\u0002\u0010\u0001\u001a\u00020\u0000H\u0001¢\u0006\u0004\b\u0012\u0010\u0013\u001a=\u0010\u0018\u001a\u00020\u000b2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0015\u001a\u00020\u00142\b\b\u0002\u0010\u0017\u001a\u00020\u00162\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0001¢\u0006\u0004\b\u0018\u0010\u0019¨\u0006\u001a"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "Lmd0/x21;", "flightsDetailCriteria", "Lmd0/mc1;", "updatedStep", "", "tripType", "Law3/s0;", "Lk42/f;", "refreshFlow", "", "g", "(Landroidx/compose/ui/Modifier;Lmd0/x21;Lmd0/mc1;Ljava/lang/String;Law3/s0;Landroidx/compose/runtime/a;II)V", "Lw42/j;", "viewModel", "m", "(Lw42/j;Landroidx/compose/ui/Modifier;Lmd0/mc1;Landroidx/compose/runtime/a;II)V", "o", "(Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;II)V", "Lv42/b;", "steps", "Landroidx/compose/ui/c;", "contentAlignment", "j", "(Landroidx/compose/ui/Modifier;Lv42/b;Landroidx/compose/ui/c;Lmd0/mc1;Ljava/lang/String;Landroidx/compose/runtime/a;II)V", "flights_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: w42.h */
/* loaded from: classes19.dex */
public final class C78853h {

    /* compiled from: FlightInfoSiteStepper.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.flights.flightInfoSite.stepper.presentation.FlightInfoSiteStepperKt$FlightInfoSiteStepperWrapper$1$1", m123675f = "FlightInfoSiteStepper.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: w42.h$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f323557d;

        /* renamed from: e */
        public final /* synthetic */ FlightInfoSiteDetailsStepInputParams f323558e;

        /* renamed from: f */
        public final /* synthetic */ C78855j f323559f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(FlightInfoSiteDetailsStepInputParams flightInfoSiteDetailsStepInputParams, C78855j c78855j, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f323558e = flightInfoSiteDetailsStepInputParams;
            this.f323559f = c78855j;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f323558e, this.f323559f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f323557d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            FlightInfoSiteDetailsStepInputParams flightInfoSiteDetailsStepInputParams = this.f323558e;
            if (flightInfoSiteDetailsStepInputParams != null) {
                this.f323559f.m247596v3(flightInfoSiteDetailsStepInputParams);
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: FlightInfoSiteStepper.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: w42.h$b */
    public static final class b implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ C78855j f323560d;

        /* renamed from: e */
        public final /* synthetic */ Modifier f323561e;

        /* renamed from: f */
        public final /* synthetic */ mc1 f323562f;

        public b(C78855j c78855j, Modifier modifier, mc1 mc1Var) {
            this.f323560d = c78855j;
            this.f323561e = modifier;
            this.f323562f = mc1Var;
        }

        /* renamed from: a */
        public final void m247587a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1821774624, i14, -1, "com.eg.shareduicomponents.flights.flightInfoSite.stepper.presentation.FlightInfoSiteStepperWrapper.<anonymous> (FlightInfoSiteStepper.kt:70)");
            }
            C78853h.m247582m(this.f323560d, this.f323561e, this.f323562f, interfaceC3048a, 0, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m247587a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: FlightInfoSiteStepper.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.flights.flightInfoSite.stepper.presentation.FlightInfoSiteStepperKt$FlightStepIndicatorCarousel$1$1$1$1$1$1", m123675f = "FlightInfoSiteStepper.kt", m123676l = {164}, m123677m = "invokeSuspend")
    /* renamed from: w42.h$c */
    public static final class c extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f323563d;

        /* renamed from: e */
        public final /* synthetic */ ScrollState f323564e;

        /* renamed from: f */
        public final /* synthetic */ int f323565f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(ScrollState scrollState, int i14, Continuation<? super c> continuation) {
            super(2, continuation);
            this.f323564e = scrollState;
            this.f323565f = i14;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new c(this.f323564e, this.f323565f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f323563d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                ScrollState scrollState = this.f323564e;
                int i15 = this.f323565f;
                this.f323563d = 1;
                if (scrollState.m6679k(i15, this) == objM68194g) {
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
            return ((c) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:107:0x020c  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00ea  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0149  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x014b  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x015b  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x017f  */
    /* renamed from: g */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m247576g(androidx.compose.p019ui.Modifier r18, @org.jetbrains.annotations.NotNull final md0.FlightsDetailCriteriaInput r19, final md0.mc1 r20, @org.jetbrains.annotations.NotNull final java.lang.String r21, aw3.InterfaceC5625s0<k42.FlightInfoSiteDetailsStepInputParams> r22, androidx.compose.runtime.InterfaceC3048a r23, final int r24, final int r25) {
        /*
            Method dump skipped, instructions count: 532
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: w42.C78853h.m247576g(androidx.compose.ui.Modifier, md0.x21, md0.mc1, java.lang.String, aw3.s0, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: h */
    public static final C78855j m247577h(InterfaceC76873n interfaceC76873n, InterfaceC74575g interfaceC74575g, FlightsDetailCriteriaInput flightsDetailCriteriaInput, String str) {
        C78855j c78855j = new C78855j(new C77260d(new C74767b(interfaceC76873n, interfaceC74575g)));
        c78855j.m247595u3(flightsDetailCriteriaInput, str);
        return c78855j;
    }

    /* renamed from: i */
    public static final Unit m247578i(Modifier modifier, FlightsDetailCriteriaInput flightsDetailCriteriaInput, mc1 mc1Var, String str, InterfaceC5625s0 interfaceC5625s0, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m247576g(modifier, flightsDetailCriteriaInput, mc1Var, str, interfaceC5625s0, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:118:0x02db  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x02e4  */
    /* JADX WARN: Removed duplicated region for block: B:126:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x008b  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00c5  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00dd  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x010a  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0113  */
    /* renamed from: j */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m247579j(androidx.compose.p019ui.Modifier r24, @org.jetbrains.annotations.NotNull final v42.FlightInfoSiteStepIndicator r25, androidx.compose.p019ui.InterfaceC3070c r26, final md0.mc1 r27, @org.jetbrains.annotations.NotNull final java.lang.String r28, androidx.compose.runtime.InterfaceC3048a r29, final int r30, final int r31) {
        /*
            Method dump skipped, instructions count: 753
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: w42.C78853h.m247579j(androidx.compose.ui.Modifier, v42.b, androidx.compose.ui.c, md0.mc1, java.lang.String, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: k */
    public static final Unit m247580k(FlightInfoSiteStep flightInfoSiteStep, ScrollState scrollState, InterfaceC84103o0 interfaceC84103o0, int i14, InterfaceC3348w it) {
        Intrinsics.checkNotNullParameter(it, "it");
        if (flightInfoSiteStep.getCurrentStep() && !scrollState.isScrollInProgress()) {
            C84086k.m264625d(interfaceC84103o0, null, null, new c(scrollState, i14, null), 3, null);
        }
        return Unit.f159932a;
    }

    /* renamed from: l */
    public static final Unit m247581l(Modifier modifier, FlightInfoSiteStepIndicator flightInfoSiteStepIndicator, InterfaceC3070c interfaceC3070c, mc1 mc1Var, String str, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m247579j(modifier, flightInfoSiteStepIndicator, interfaceC3070c, mc1Var, str, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: m */
    public static final void m247582m(final C78855j c78855j, Modifier modifier, final mc1 mc1Var, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        int i16;
        InterfaceC3048a interfaceC3048a2;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1854839999);
        if ((i15 & 1) != 0) {
            i16 = i14 | 6;
        } else if ((i14 & 6) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12203Q(c78855j) ? 4 : 2) | i14;
        } else {
            i16 = i14;
        }
        int i17 = i15 & 2;
        if (i17 != 0) {
            i16 |= 48;
        } else if ((i14 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(modifier) ? 32 : 16;
        }
        if ((i15 & 4) != 0) {
            i16 |= 384;
        } else if ((i14 & 384) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(mc1Var) ? 256 : 128;
        }
        if ((i16 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (i17 != 0) {
                modifier = Modifier.INSTANCE;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1854839999, i16, -1, "com.eg.shareduicomponents.flights.flightInfoSite.stepper.presentation.FlightsInfoSiteProgressIndicator (FlightInfoSiteStepper.kt:83)");
            }
            interfaceC3048a2 = interfaceC3048aMo12172C;
            AbstractC78854i abstractC78854i = (AbstractC78854i) C77246a.m242495c(c78855j.m247594t3(), null, null, null, interfaceC3048a2, 0, 7).getValue();
            if (abstractC78854i instanceof AbstractC78854i.b) {
                interfaceC3048a2.mo12271u(1382246901);
                m247584o(modifier, interfaceC3048a2, (i16 >> 3) & 14, 0);
                interfaceC3048a2.mo12262r();
            } else if (abstractC78854i instanceof AbstractC78854i.Success) {
                interfaceC3048a2.mo12271u(1382383022);
                C18518c c18518c = C18518c.f60317a;
                int i18 = C18518c.f60318b;
                m247579j(C1998d1.m7349l(modifier, c18518c.m48144E5(interfaceC3048a2, i18), c18518c.m48128C5(interfaceC3048a2, i18)), ((AbstractC78854i.Success) abstractC78854i).getSteps(), null, mc1Var, c78855j.getTripType(), interfaceC3048a2, (i16 << 3) & 7168, 4);
                interfaceC3048a2 = interfaceC3048a2;
                interfaceC3048a2.mo12262r();
            } else {
                if (!(abstractC78854i instanceof AbstractC78854i.a)) {
                    interfaceC3048a2.mo12271u(-648150160);
                    interfaceC3048a2.mo12262r();
                    throw new NoWhenBranchMatchedException();
                }
                interfaceC3048a2.mo12271u(1382820401);
                interfaceC3048a2.mo12262r();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        final Modifier modifier2 = modifier;
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: w42.d
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C78853h.m247583n(c78855j, modifier2, mc1Var, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: n */
    public static final Unit m247583n(C78855j c78855j, Modifier modifier, mc1 mc1Var, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m247582m(c78855j, modifier, mc1Var, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: o */
    public static final void m247584o(Modifier modifier, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        Modifier modifier2;
        int i16;
        final Modifier modifier3;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-873411627);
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
        if ((i16 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            modifier3 = modifier2;
        } else {
            modifier3 = i17 != 0 ? Modifier.INSTANCE : modifier2;
            if (C3049b.m12463J()) {
                C3049b.m12472S(-873411627, i16, -1, "com.eg.shareduicomponents.flights.flightInfoSite.stepper.presentation.FlightsInfoSiteStepperLoading (FlightInfoSiteStepper.kt:111)");
            }
            Modifier modifierM7561E = C2043r1.m7561E(modifier3, null, false, 3, null);
            InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(InterfaceC3070c.INSTANCE.m12812o(), false);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7561E);
            InterfaceC3377c.Companion companion = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion.m14357a();
            if (interfaceC3048aMo12172C.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048aMo12172C.mo12250n();
            if (interfaceC3048aMo12172C.getInserting()) {
                interfaceC3048aMo12172C.mo12213V(function0M14357a);
            } else {
                interfaceC3048aMo12172C.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a = C53451i3.m167455a(interfaceC3048aMo12172C);
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7207h, companion.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion.m14362f());
            C2024l c2024l = C2024l.f10204a;
            AbstractC21644g.b.Primary primary = new AbstractC21644g.b.Primary(AbstractC21641d.a.f74838a);
            C18518c c18518c = C18518c.f60317a;
            int i18 = C18518c.f60318b;
            C18449p0.m46232b(false, primary, C1998d1.m7349l(Modifier.INSTANCE, c18518c.m48144E5(interfaceC3048aMo12172C, i18), c18518c.m48128C5(interfaceC3048aMo12172C, i18)), 0, false, null, new AbstractC21640c.Rounded(c18518c.m48345e1(interfaceC3048aMo12172C, i18), null), null, C78846a.f323524a.m247568a(), interfaceC3048aMo12172C, (AbstractC21644g.b.Primary.f74855d << 3) | 100663302 | (AbstractC21640c.Rounded.f74835c << 18), 184);
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: w42.e
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C78853h.m247585p(modifier3, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: p */
    public static final Unit m247585p(Modifier modifier, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m247584o(modifier, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }
}
