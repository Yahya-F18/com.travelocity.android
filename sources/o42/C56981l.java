package o42;

import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.C2024l;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import androidx.view.AbstractC4086d1;
import androidx.view.InterfaceC4101i1;
import androidx.view.InterfaceC4121o;
import aw3.InterfaceC5625s0;
import c32.C7471f;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import db3.C21575f;
import du3.C23268a;
import e52.C24064h;
import k42.FlightInfoSiteDetailsStepInputParams;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.C90423g0;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import m42.AbstractC46175d;
import m42.C46173b;
import md0.FlightsDetailCriteriaInput;
import n42.C53681b;
import org.jetbrains.annotations.NotNull;
import oz2.InterfaceC59117a;
import p658v0.C76975c;
import p662v4.C77246a;
import p692w4.AbstractC78835a;
import p727x4.C81550a;
import p727x4.C81552c;
import rz2.C66903q;
import tz2.InterfaceC74575g;
import uz2.InterfaceC76873n;
import xv3.InterfaceC84103o0;

/* compiled from: PriceDropProtectionWrapper.kt */
@Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a9\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u000e\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00042\u0006\u0010\b\u001a\u00020\u0007H\u0007¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "Lmd0/x21;", "flightsDetailCriteria", "Law3/s0;", "Lk42/f;", "refreshFlow", "Le52/h;", "flightsActionHandler", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Landroidx/compose/ui/Modifier;Lmd0/x21;Law3/s0;Le52/h;Landroidx/compose/runtime/a;II)V", "flights_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: o42.l */
/* loaded from: classes19.dex */
public final class C56981l {

    /* compiled from: PriceDropProtectionWrapper.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.flights.flightInfoSite.flightdetails.pricedropprotection.presentation.PriceDropProtectionWrapperKt$PriceDropProtectionWrapper$1$1", m123675f = "PriceDropProtectionWrapper.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: o42.l$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f225741d;

        /* renamed from: e */
        public final /* synthetic */ FlightInfoSiteDetailsStepInputParams f225742e;

        /* renamed from: f */
        public final /* synthetic */ C56978i f225743f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(FlightInfoSiteDetailsStepInputParams flightInfoSiteDetailsStepInputParams, C56978i c56978i, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f225742e = flightInfoSiteDetailsStepInputParams;
            this.f225743f = c56978i;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f225742e, this.f225743f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f225741d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            FlightInfoSiteDetailsStepInputParams flightInfoSiteDetailsStepInputParams = this.f225742e;
            if (flightInfoSiteDetailsStepInputParams != null) {
                this.f225743f.m177639s3(flightInfoSiteDetailsStepInputParams);
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: PriceDropProtectionWrapper.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: o42.l$b */
    public static final class b implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC53426d3<AbstractC46175d> f225744d;

        /* renamed from: e */
        public final /* synthetic */ Modifier f225745e;

        /* renamed from: f */
        public final /* synthetic */ C24064h f225746f;

        /* JADX WARN: Multi-variable type inference failed */
        public b(InterfaceC53426d3<? extends AbstractC46175d> interfaceC53426d3, Modifier modifier, C24064h c24064h) {
            this.f225744d = interfaceC53426d3;
            this.f225745e = modifier;
            this.f225746f = c24064h;
        }

        /* renamed from: a */
        public final void m177646a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1319817370, i14, -1, "com.eg.shareduicomponents.flights.flightInfoSite.flightdetails.pricedropprotection.presentation.PriceDropProtectionWrapper.<anonymous> (PriceDropProtectionWrapper.kt:53)");
            }
            AbstractC46175d value = this.f225744d.getValue();
            if (value instanceof AbstractC46175d.Success) {
                Modifier modifierM7573h = C2043r1.m7573h(this.f225745e, 0.0f, 1, null);
                C24064h c24064h = this.f225746f;
                InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(InterfaceC3070c.INSTANCE.m12812o(), false);
                int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
                InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
                Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, modifierM7573h);
                InterfaceC3377c.Companion companion = InterfaceC3377c.INSTANCE;
                Function0<InterfaceC3377c> function0M14357a = companion.m14357a();
                if (interfaceC3048a.mo12178E() == null) {
                    C53447i.m167447c();
                }
                interfaceC3048a.mo12250n();
                if (interfaceC3048a.getInserting()) {
                    interfaceC3048a.mo12213V(function0M14357a);
                } else {
                    interfaceC3048a.mo12241j();
                }
                InterfaceC3048a interfaceC3048aM167455a = C53451i3.m167455a(interfaceC3048a);
                C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7207h, companion.m14361e());
                C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion.m14363g());
                Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion.m14358b();
                if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                    interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                    interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
                }
                C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion.m14362f());
                C2024l c2024l = C2024l.f10204a;
                C56977h.m177625k(((AbstractC46175d.Success) value).getPriceDropProtectionToggleCard(), c24064h, interfaceC3048a, 0);
                interfaceC3048a.mo12244l();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m177646a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* renamed from: c */
    public static final void m177643c(Modifier modifier, @NotNull final FlightsDetailCriteriaInput flightsDetailCriteria, @NotNull final InterfaceC5625s0<FlightInfoSiteDetailsStepInputParams> refreshFlow, @NotNull final C24064h flightsActionHandler, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        int i16;
        Intrinsics.checkNotNullParameter(flightsDetailCriteria, "flightsDetailCriteria");
        Intrinsics.checkNotNullParameter(refreshFlow, "refreshFlow");
        Intrinsics.checkNotNullParameter(flightsActionHandler, "flightsActionHandler");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1349130075);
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
            i16 |= interfaceC3048aMo12172C.mo12203Q(flightsDetailCriteria) ? 32 : 16;
        }
        if ((i15 & 4) != 0) {
            i16 |= 384;
        } else if ((i14 & 384) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(refreshFlow) ? 256 : 128;
        }
        if ((i15 & 8) != 0) {
            i16 |= 3072;
        } else if ((i14 & 3072) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(flightsActionHandler) ? 2048 : 1024;
        }
        if ((i16 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (i17 != 0) {
                modifier = Modifier.INSTANCE;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1349130075, i16, -1, "com.eg.shareduicomponents.flights.flightInfoSite.flightdetails.pricedropprotection.presentation.PriceDropProtectionWrapper (PriceDropProtectionWrapper.kt:26)");
            }
            final InterfaceC76873n interfaceC76873nMo184982c = ((InterfaceC59117a.a) interfaceC3048aMo12172C.mo12231e(C66903q.m209711J())).create().mo184982c();
            final InterfaceC74575g interfaceC74575gContextInputProvider = ((InterfaceC59117a.a) interfaceC3048aMo12172C.mo12231e(C66903q.m209711J())).create().contextInputProvider();
            FlightInfoSiteDetailsStepInputParams flightInfoSiteDetailsStepInputParams = (FlightInfoSiteDetailsStepInputParams) C77246a.m242495c(refreshFlow, null, null, null, interfaceC3048aMo12172C, (i16 >> 6) & 14, 7).getValue();
            interfaceC3048aMo12172C.mo12271u(287813033);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(flightsDetailCriteria) | interfaceC3048aMo12172C.mo12203Q(interfaceC76873nMo184982c) | interfaceC3048aMo12172C.mo12203Q(interfaceC74575gContextInputProvider);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: o42.j
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C56981l.m177644d(flightsDetailCriteria, interfaceC76873nMo184982c, interfaceC74575gContextInputProvider);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            C7471f c7471f = new C7471f(C56978i.class, (Function0) objMo12199O);
            interfaceC3048aMo12172C.mo12197N(1729797275);
            InterfaceC4101i1 interfaceC4101i1M258235a = C81550a.f337110a.m258235a(interfaceC3048aMo12172C, 6);
            if (interfaceC4101i1M258235a == null) {
                throw new IllegalStateException("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
            }
            AbstractC4086d1 abstractC4086d1M258242e = C81552c.m258242e(Reflection.m123839c(C56978i.class), interfaceC4101i1M258235a, null, c7471f, interfaceC4101i1M258235a instanceof InterfaceC4121o ? ((InterfaceC4121o) interfaceC4101i1M258235a).getDefaultViewModelCreationExtras() : AbstractC78835a.a.f323498b, interfaceC3048aMo12172C, 0, 0);
            interfaceC3048aMo12172C.mo12221Z();
            C56978i c56978i = (C56978i) abstractC4086d1M258242e;
            interfaceC3048aMo12172C.mo12271u(287828552);
            boolean zMo12203Q2 = interfaceC3048aMo12172C.mo12203Q(flightInfoSiteDetailsStepInputParams) | interfaceC3048aMo12172C.mo12203Q(c56978i);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q2 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O2 = new a(flightInfoSiteDetailsStepInputParams, c56978i, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            interfaceC3048aMo12172C.mo12262r();
            C90423g0.m167427g(flightInfoSiteDetailsStepInputParams, (Function2) objMo12199O2, interfaceC3048aMo12172C, 0);
            C21575f.m63402a(0, 0, C76975c.m241308e(-1319817370, true, new b(C77246a.m242494b(c56978i.m177638r3(), AbstractC46175d.b.f185422a, null, null, null, interfaceC3048aMo12172C, 48, 14), modifier, flightsActionHandler), interfaceC3048aMo12172C, 54), interfaceC3048aMo12172C, 384, 3);
            interfaceC3048aMo12172C = interfaceC3048aMo12172C;
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            final Modifier modifier2 = modifier;
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: o42.k
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C56981l.m177645e(modifier2, flightsDetailCriteria, refreshFlow, flightsActionHandler, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: d */
    public static final C56978i m177644d(FlightsDetailCriteriaInput flightsDetailCriteriaInput, InterfaceC76873n interfaceC76873n, InterfaceC74575g interfaceC74575g) {
        return new C56978i(flightsDetailCriteriaInput, new C53681b(new C46173b(interfaceC76873n, interfaceC74575g)));
    }

    /* renamed from: e */
    public static final Unit m177645e(Modifier modifier, FlightsDetailCriteriaInput flightsDetailCriteriaInput, InterfaceC5625s0 interfaceC5625s0, C24064h c24064h, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m177643c(modifier, flightsDetailCriteriaInput, interfaceC5625s0, c24064h, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }
}
