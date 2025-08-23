package x52;

import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2049t1;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expediagroup.egds.components.core.composables.C18472z;
import com.expediagroup.egds.components.core.composables.EGDSButtonKt;
import com.expediagroup.egds.tokens.C18518c;
import d52.C21272c;
import du3.C23268a;
import e62.AbstractC24247a;
import ge.EgdsHeading;
import ge.EgdsParagraph;
import java.util.Iterator;
import java.util.List;
import kotlin.C53512x1;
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
import md0.io0;
import md0.oz0;
import md0.um0;
import n32.C53658a;
import org.jetbrains.annotations.NotNull;
import p307i2.C33519j;
import p415lq.ErrorMessaging;
import p415lq.FlightsAction;
import p415lq.FlightsErrorMessagingPresentationFields;
import p415lq.FlightsExperienceActionButton;
import p415lq.FlightsNoFlightsFoundActionButtonFragment;
import p415lq.FlightsNoFlightsFoundMessaging;
import p415lq.FlightsNoFlightsFoundWithAirportMessaging;
import p659v1.C77028m;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import qq1.C62931l;
import qq1.C62940u;
import qr1.C62963h;
import s72.C68042r;
import tz2.InterfaceC74590v;
import xb3.AbstractC82436f;
import xb3.AbstractC82441k;
import xb3.EnumC82438h;
import xv3.InterfaceC84103o0;

/* compiled from: NoListingMessaging.kt */
@Metadata(m122959d1 = {"\u00006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a?\u0010\n\u001a\u00020\b2\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006H\u0007¢\u0006\u0004\b\n\u0010\u000b\u001a3\u0010\u000e\u001a\u00020\b2\u0006\u0010\u0001\u001a\u00020\u00002\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u00062\u0006\u0010\r\u001a\u00020\fH\u0001¢\u0006\u0004\b\u000e\u0010\u000f\u001a;\u0010\u0010\u001a\u00020\b2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u00062\u0006\u0010\r\u001a\u00020\fH\u0001¢\u0006\u0004\b\u0010\u0010\u0011\u001a\u0017\u0010\u0012\u001a\u00020\b2\u0006\u0010\u0001\u001a\u00020\u0000H\u0001¢\u0006\u0004\b\u0012\u0010\u0013\u001a\u0013\u0010\u0016\u001a\u00020\u0015*\u00020\u0014H\u0000¢\u0006\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, m122960d2 = {"Llq/f1;", "data", "Landroidx/compose/ui/Modifier;", "modifier", "", "volChangeNff", "Lkotlin/Function1;", "Le62/a$c;", "", "onClick", "s", "(Llq/f1;Landroidx/compose/ui/Modifier;ZLkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "Ltz2/v;", "tracking", "j", "(Llq/f1;Lkotlin/jvm/functions/Function1;Ltz2/v;Landroidx/compose/runtime/a;I)V", "m", "(Llq/f1;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function1;Ltz2/v;Landroidx/compose/runtime/a;I)V", "p", "(Llq/f1;Landroidx/compose/runtime/a;I)V", "Llq/p1;", "Lx52/j;", "w", "(Llq/p1;)Lx52/j;", "flights_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: x52.t */
/* loaded from: classes19.dex */
public final class C81642t {

    /* compiled from: NoListingMessaging.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.flights.listing.NoListingMessagingKt$NoListingMessaging$1$1$1$1", m123675f = "NoListingMessaging.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: x52.t$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f337497d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC74590v f337498e;

        /* renamed from: f */
        public final /* synthetic */ FlightsAction f337499f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(InterfaceC74590v interfaceC74590v, FlightsAction flightsAction, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f337498e = interfaceC74590v;
            this.f337499f = flightsAction;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f337498e, this.f337499f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f337497d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            InterfaceC74590v interfaceC74590v = this.f337498e;
            FlightsAction.DisplayAnalytics displayAnalytics = this.f337499f.getDisplayAnalytics();
            C21272c.m62466e(interfaceC74590v, displayAnalytics != null ? displayAnalytics.getFlightsAnalytics() : null);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: NoListingMessaging.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.flights.listing.NoListingMessagingKt$NoListingMessaging$1$2$1$1", m123675f = "NoListingMessaging.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: x52.t$b */
    public static final class b extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f337500d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC74590v f337501e;

        /* renamed from: f */
        public final /* synthetic */ FlightsAction f337502f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(InterfaceC74590v interfaceC74590v, FlightsAction flightsAction, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f337501e = interfaceC74590v;
            this.f337502f = flightsAction;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new b(this.f337501e, this.f337502f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f337500d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            InterfaceC74590v interfaceC74590v = this.f337501e;
            FlightsAction.DisplayAnalytics displayAnalytics = this.f337502f.getDisplayAnalytics();
            C21272c.m62466e(interfaceC74590v, displayAnalytics != null ? displayAnalytics.getFlightsAnalytics() : null);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((b) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: NoListingMessaging.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: x52.t$c */
    public /* synthetic */ class c {

        /* renamed from: a */
        public static final /* synthetic */ int[] f337503a;

        static {
            int[] iArr = new int[oz0.values().length];
            try {
                iArr[oz0.f197376h.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[oz0.f197378j.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[oz0.f197380l.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f337503a = iArr;
        }
    }

    /* renamed from: j */
    public static final void m258512j(@NotNull final ErrorMessaging data, @NotNull final Function1<? super AbstractC24247a.c, Unit> onClick, @NotNull final InterfaceC74590v tracking, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(onClick, "onClick");
        Intrinsics.checkNotNullParameter(tracking, "tracking");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(500269375);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(data) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        int i16 = 32;
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onClick) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(tracking) ? 256 : 128;
        }
        if ((i15 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(500269375, i15, -1, "com.eg.shareduicomponents.flights.listing.FlightsNoFlightsFoundMessaging (NoListingMessaging.kt:98)");
            }
            FlightsNoFlightsFoundMessaging flightsNoFlightsFoundMessaging = data.getFlightsNoFlightsFoundMessaging();
            EnumC82438h enumC82438h = null;
            List<FlightsNoFlightsFoundMessaging.Action> listM141622a = flightsNoFlightsFoundMessaging != null ? flightsNoFlightsFoundMessaging.m141622a() : null;
            if (listM141622a != null) {
                Iterator it = listM141622a.iterator();
                while (it.hasNext()) {
                    final FlightsNoFlightsFoundMessaging.Action action = (FlightsNoFlightsFoundMessaging.Action) it.next();
                    AbstractC82441k abstractC82441kM168275d = C53658a.m168275d(action.getFlightsExperienceActionButton().getStyle(), enumC82438h, 1, enumC82438h);
                    AbstractC82436f.d dVar = AbstractC82436f.d.f340245d;
                    String primary = action.getFlightsExperienceActionButton().getPrimary();
                    Modifier.Companion companion = Modifier.INSTANCE;
                    Modifier modifierM15206a = C3519q2.m15206a(C2043r1.m7573h(companion, 0.0f, 1, enumC82438h), "FlightsNoFlightsFoundMessagingButtonAction");
                    interfaceC3048aMo12172C.mo12271u(1560017565);
                    boolean zMo12203Q = ((i15 & 112) == i16) | interfaceC3048aMo12172C.mo12203Q(action) | interfaceC3048aMo12172C.mo12203Q(tracking);
                    Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                    if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                        objMo12199O = new Function0() { // from class: x52.n
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return C81642t.m258513k(action, onClick, tracking);
                            }
                        };
                        interfaceC3048aMo12172C.mo12187I(objMo12199O);
                    }
                    interfaceC3048aMo12172C.mo12262r();
                    EGDSButtonKt.m45618g(abstractC82441kM168275d, (Function0) objMo12199O, modifierM15206a, dVar, primary, null, false, false, false, null, interfaceC3048aMo12172C, 3456, 992);
                    C2049t1.m7612a(C2043r1.m7574i(companion, C18518c.f60317a.m48112A5(interfaceC3048aMo12172C, C18518c.f60318b)), interfaceC3048aMo12172C, 0);
                    it = it;
                    enumC82438h = null;
                    i15 = i15;
                    i16 = i16;
                }
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: x52.o
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C81642t.m258514l(data, onClick, tracking, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: k */
    public static final Unit m258513k(FlightsNoFlightsFoundMessaging.Action action, Function1 function1, InterfaceC74590v interfaceC74590v) {
        Iterator<T> it = action.getFlightsExperienceActionButton().getClientAction().m141833b().iterator();
        while (it.hasNext()) {
            C68042r.m213549l(interfaceC74590v, ((FlightsExperienceActionButton.AnalyticsList) it.next()).getClientSideAnalytics());
        }
        function1.invoke(new AbstractC24247a.c.FlightsExperienceAction(action.getFlightsExperienceActionButton()));
        return Unit.f159932a;
    }

    /* renamed from: l */
    public static final Unit m258514l(ErrorMessaging errorMessaging, Function1 function1, InterfaceC74590v interfaceC74590v, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m258512j(errorMessaging, function1, interfaceC74590v, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: m */
    public static final void m258515m(@NotNull final ErrorMessaging data, @NotNull final Modifier modifier, @NotNull final Function1<? super AbstractC24247a.c, Unit> onClick, @NotNull final InterfaceC74590v tracking, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(modifier, "modifier");
        Intrinsics.checkNotNullParameter(onClick, "onClick");
        Intrinsics.checkNotNullParameter(tracking, "tracking");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-375035839);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(data) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(modifier) ? 32 : 16;
        }
        int i16 = 256;
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onClick) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(tracking) ? 2048 : 1024;
        }
        if ((i15 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-375035839, i15, -1, "com.eg.shareduicomponents.flights.listing.FlightsNoFlightsFoundWithAirportMessaging (NoListingMessaging.kt:127)");
            }
            FlightsNoFlightsFoundWithAirportMessaging flightsNoFlightsFoundWithAirportMessaging = data.getFlightsNoFlightsFoundWithAirportMessaging();
            EnumC82438h enumC82438h = null;
            List<FlightsNoFlightsFoundWithAirportMessaging.Action> listM142083a = flightsNoFlightsFoundWithAirportMessaging != null ? flightsNoFlightsFoundWithAirportMessaging.m142083a() : null;
            if (listM142083a != null) {
                Iterator it = listM142083a.iterator();
                while (it.hasNext()) {
                    final FlightsNoFlightsFoundWithAirportMessaging.Action action = (FlightsNoFlightsFoundWithAirportMessaging.Action) it.next();
                    AbstractC82441k abstractC82441kM168275d = C53658a.m168275d(action.getFlightsNoFlightsFoundActionButtonFragment().getStyle(), enumC82438h, 1, enumC82438h);
                    AbstractC82436f.d dVar = AbstractC82436f.d.f340245d;
                    String primary = action.getFlightsNoFlightsFoundActionButtonFragment().getPrimary();
                    Modifier modifierM15206a = C3519q2.m15206a(C2043r1.m7573h(modifier, 0.0f, 1, enumC82438h), "NoListingMessagingButtonAirportMessaging");
                    interfaceC3048aMo12172C.mo12271u(-1355297755);
                    boolean zMo12203Q = ((i15 & 896) == i16) | interfaceC3048aMo12172C.mo12203Q(action) | interfaceC3048aMo12172C.mo12203Q(tracking);
                    Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                    if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                        objMo12199O = new Function0() { // from class: x52.p
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return C81642t.m258516n(action, onClick, tracking);
                            }
                        };
                        interfaceC3048aMo12172C.mo12187I(objMo12199O);
                    }
                    interfaceC3048aMo12172C.mo12262r();
                    InterfaceC3048a interfaceC3048a2 = interfaceC3048aMo12172C;
                    EGDSButtonKt.m45618g(abstractC82441kM168275d, (Function0) objMo12199O, modifierM15206a, dVar, primary, null, false, false, false, null, interfaceC3048a2, 3072, 992);
                    interfaceC3048aMo12172C = interfaceC3048a2;
                    C2049t1.m7612a(C2043r1.m7574i(Modifier.INSTANCE, C18518c.f60317a.m48112A5(interfaceC3048aMo12172C, C18518c.f60318b)), interfaceC3048aMo12172C, 0);
                    it = it;
                    i16 = i16;
                    enumC82438h = null;
                    i15 = i15;
                }
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: x52.q
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C81642t.m258517o(data, modifier, onClick, tracking, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: n */
    public static final Unit m258516n(FlightsNoFlightsFoundWithAirportMessaging.Action action, Function1 function1, InterfaceC74590v interfaceC74590v) {
        Iterator<T> it = action.getFlightsNoFlightsFoundActionButtonFragment().getClientAction().m141273a().iterator();
        while (it.hasNext()) {
            C68042r.m213549l(interfaceC74590v, ((FlightsNoFlightsFoundActionButtonFragment.AnalyticsList) it.next()).getClientSideAnalytics());
        }
        function1.invoke(new AbstractC24247a.c.AirportMessaging(action.getFlightsNoFlightsFoundActionButtonFragment()));
        return Unit.f159932a;
    }

    /* renamed from: o */
    public static final Unit m258517o(ErrorMessaging errorMessaging, Modifier modifier, Function1 function1, InterfaceC74590v interfaceC74590v, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m258515m(errorMessaging, modifier, function1, interfaceC74590v, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: p */
    public static final void m258518p(@NotNull final ErrorMessaging data, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(data, "data");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-377067065);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(data) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-377067065, i15, -1, "com.eg.shareduicomponents.flights.listing.GenericMessaging (NoListingMessaging.kt:154)");
            }
            FlightsErrorMessagingPresentationFields flightsErrorMessagingPresentationFields = data.getFlightsErrorMessagingPresentationFields();
            Integer numM195972m = C62963h.m195972m(flightsErrorMessagingPresentationFields.getIcon().getId(), "icon__", interfaceC3048aMo12172C, 48, 0);
            int iIntValue = numM195972m != null ? numM195972m.intValue() : 0;
            Modifier.Companion companion = Modifier.INSTANCE;
            Modifier modifierM15206a = C3519q2.m15206a(companion, "NoListingMessagingIcon");
            interfaceC3048aMo12172C.mo12271u(-470590569);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: x52.r
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C81642t.m258519q((InterfaceC77038w) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            C18472z.m46563a(iIntValue, C77028m.m241495c(modifierM15206a, (Function1) objMo12199O), true, null, null, interfaceC3048aMo12172C, 384, 24);
            C18518c c18518c = C18518c.f60317a;
            int i16 = C18518c.f60318b;
            C2049t1.m7612a(C2043r1.m7574i(companion, c18518c.m48144E5(interfaceC3048aMo12172C, i16)), interfaceC3048aMo12172C, 0);
            EgdsHeading egdsHeading = new EgdsHeading(flightsErrorMessagingPresentationFields.getTitle(), um0.f202304k);
            C33519j.Companion companion2 = C33519j.INSTANCE;
            C62931l.m195906b(C3519q2.m15206a(companion, "NoListingMessagingTitle"), egdsHeading, null, null, companion2.m99525a(), interfaceC3048aMo12172C, 6, 12);
            C2049t1.m7612a(C2043r1.m7574i(companion, c18518c.m48112A5(interfaceC3048aMo12172C, i16)), interfaceC3048aMo12172C, 0);
            C62940u.m195924b(C3519q2.m15206a(companion, "NoListingMessagingMessage"), null, false, null, null, companion2.m99525a(), new EgdsParagraph(flightsErrorMessagingPresentationFields.getMessage(), io0.f193081g), interfaceC3048aMo12172C, 6, 30);
            interfaceC3048aMo12172C = interfaceC3048aMo12172C;
            C2049t1.m7612a(C2043r1.m7574i(companion, c18518c.m48144E5(interfaceC3048aMo12172C, i16)), interfaceC3048aMo12172C, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: x52.s
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C81642t.m258520r(data, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: q */
    public static final Unit m258519q(InterfaceC77038w clearAndSetSemantics) {
        Intrinsics.checkNotNullParameter(clearAndSetSemantics, "$this$clearAndSetSemantics");
        C77035t.m241675z(clearAndSetSemantics);
        return Unit.f159932a;
    }

    /* renamed from: r */
    public static final Unit m258520r(ErrorMessaging errorMessaging, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m258518p(errorMessaging, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:144:0x0308  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x0314  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x0324  */
    /* JADX WARN: Removed duplicated region for block: B:152:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00b5  */
    /* renamed from: s */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m258521s(@org.jetbrains.annotations.NotNull final p415lq.ErrorMessaging r22, androidx.compose.p019ui.Modifier r23, boolean r24, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super e62.AbstractC24247a.c, kotlin.Unit> r25, androidx.compose.runtime.InterfaceC3048a r26, final int r27, final int r28) {
        /*
            Method dump skipped, instructions count: 812
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: x52.C81642t.m258521s(lq.f1, androidx.compose.ui.Modifier, boolean, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: t */
    public static final Unit m258522t(Function1 function1, FlightsAction flightsAction) {
        function1.invoke(new AbstractC24247a.c.FlightsAction(flightsAction));
        return Unit.f159932a;
    }

    /* renamed from: u */
    public static final Unit m258523u(Function1 function1, FlightsAction flightsAction) {
        function1.invoke(new AbstractC24247a.c.FlightsAction(flightsAction));
        return Unit.f159932a;
    }

    /* renamed from: v */
    public static final Unit m258524v(ErrorMessaging errorMessaging, Modifier modifier, boolean z14, Function1 function1, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m258521s(errorMessaging, modifier, z14, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    @NotNull
    /* renamed from: w */
    public static final NoListingButtonData m258525w(@NotNull FlightsAction flightsAction) {
        Intrinsics.checkNotNullParameter(flightsAction, "<this>");
        String displayAction = flightsAction.getDisplayAction();
        int i14 = c.f337503a[flightsAction.getDisplayType().ordinal()];
        return new NoListingButtonData(displayAction, i14 != 1 ? i14 != 2 ? i14 != 3 ? new AbstractC82441k.Primary(EnumC82438h.f340253g) : new AbstractC82441k.Tertiary(EnumC82438h.f340253g, null, 2, null) : new AbstractC82441k.Secondary(EnumC82438h.f340253g) : new AbstractC82441k.Primary(EnumC82438h.f340253g));
    }
}
