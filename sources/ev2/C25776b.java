package ev2;

import a03.C0083j;
import android.content.Context;
import androidx.compose.p019ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import du3.C23268a;
import e80.SharedUIAndroid_UpdateTripItemTripMutation;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import ke.Date;
import kotlin.C53493s2;
import kotlin.C53498u;
import kotlin.C90423g0;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53492s1;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import ma.AbstractC46506w0;
import md0.ContextInput;
import md0.DateInput;
import md0.DateRangeInput;
import md0.TripsUITripContextInput;
import md0.wj4;
import org.jetbrains.annotations.NotNull;
import rz2.C66892f0;
import rz2.C66903q;
import t50.TripsUIToast;
import tv2.AbstractC74249l0;
import tv2.AbstractC74267u0;
import tv2.C74226a;
import tv2.C74247k0;
import tv2.C74251m0;
import tv2.C74265t0;
import tv2.C74268v;
import tv2.C74273y;
import tz2.InterfaceC74575g;
import u90.TripsUISaveTripItemsPrimer;
import vj0.InterfaceC77834c;
import vj0.InterfaceC77835d;
import vu2.InterfaceC78415a;
import w90.SharedUIAndroid_SaveTripItemsMutation;
import xv3.InterfaceC84046b2;
import xv3.InterfaceC84103o0;
import y90.TripsUISaveTripItemsResponse;
import ya0.TripsUIUpdateTripItemTripPrimer;

/* compiled from: SaveUnsaveTripItemMutation.kt */
@Metadata(m122959d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u001a/\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00042\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\u0007\u0010\b\u001a\u0019\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\u0001\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\n\u0010\u000b\u001a\u0013\u0010\u000e\u001a\u00020\r*\u00020\fH\u0002¢\u0006\u0004\b\u000e\u0010\u000f\u001a\u0015\u0010\u0012\u001a\u0004\u0018\u00010\u0011*\u00020\u0010H\u0002¢\u0006\u0004\b\u0012\u0010\u0013\u001a\u0015\u0010\u0015\u001a\u0004\u0018\u00010\u0011*\u00020\u0014H\u0002¢\u0006\u0004\b\u0015\u0010\u0016\u001a\u0015\u0010\u0018\u001a\u0004\u0018\u00010\u0017*\u00020\u0010H\u0002¢\u0006\u0004\b\u0018\u0010\u0019\u001a\u0013\u0010\u001a\u001a\u00020\u0017*\u00020\u0014H\u0002¢\u0006\u0004\b\u001a\u0010\u001b\u001a\u0013\u0010\u001e\u001a\u00020\u001d*\u00020\u001cH\u0002¢\u0006\u0004\b\u001e\u0010\u001f\" \u0010&\u001a\u0004\u0018\u00010!*\u00020 8BX\u0082\u0004¢\u0006\f\u0012\u0004\b$\u0010%\u001a\u0004\b\"\u0010#¨\u0006'"}, m122960d2 = {"Lvj0/d;", "egSignalProvider", "La03/j;", "mutationsViewModel", "Lkotlin/Function1;", "Ltv2/u0;", "Lvu2/a;", "j", "(Lvj0/d;La03/j;Landroidx/compose/runtime/a;II)Lkotlin/jvm/functions/Function1;", "", "i", "(Lvj0/d;Landroidx/compose/runtime/a;II)Z", "Lke/z;", "Lmd0/fc0;", "l", "(Lke/z;)Lmd0/fc0;", "Lw90/b$b;", "Ltv2/v;", "o", "(Lw90/b$b;)Ltv2/v;", "Le80/q$b;", "n", "(Le80/q$b;)Ltv2/v;", "Ltv2/k0;", "q", "(Lw90/b$b;)Ltv2/k0;", "p", "(Le80/q$b;)Ltv2/k0;", "Lya0/p$a;", "Lmd0/jn4;", "m", "(Lya0/p$a;)Lmd0/jn4;", "Lu90/l6;", "Lmd0/lc0;", "h", "(Lu90/l6;)Lmd0/lc0;", "getDateRange$annotations", "(Lu90/l6;)V", "dateRange", "trips_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: ev2.b */
/* loaded from: classes2.dex */
public final class C25776b {

    /* compiled from: SaveUnsaveTripItemMutation.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ev2.b$a */
    public /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f93192a;

        static {
            int[] iArr = new int[wj4.values().length];
            try {
                iArr[wj4.f205465h.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            f93192a = iArr;
        }
    }

    /* compiled from: TripsEGSignalProcessing.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: ev2.b$b */
    public static final class b implements Function1<C74273y, Boolean> {

        /* renamed from: d */
        public final /* synthetic */ Collection f93193d;

        public b(Collection collection) {
            this.f93193d = collection;
        }

        @Override // kotlin.jvm.functions.Function1
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(C74273y receivedSignal) {
            Intrinsics.checkNotNullParameter(receivedSignal, "receivedSignal");
            Collection collection = this.f93193d;
            boolean z14 = false;
            if (!(collection instanceof Collection) || !collection.isEmpty()) {
                Iterator it = collection.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    InterfaceC77834c interfaceC77834c = (InterfaceC77834c) it.next();
                    if (Intrinsics.m123810e(receivedSignal.getTopic(), interfaceC77834c.getTopic()) && Intrinsics.m123810e(receivedSignal.getPayload(), interfaceC77834c.getPayload())) {
                        z14 = true;
                        break;
                    }
                }
            }
            return Boolean.valueOf(z14);
        }
    }

    /* compiled from: TripsEGSignalProcessing.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: ev2.b$c */
    public static final class c implements Function1<C74273y, Boolean> {

        /* renamed from: d */
        public final /* synthetic */ Collection f93194d;

        public c(Collection collection) {
            this.f93194d = collection;
        }

        @Override // kotlin.jvm.functions.Function1
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(C74273y receivedSignal) {
            Intrinsics.checkNotNullParameter(receivedSignal, "receivedSignal");
            Collection collection = this.f93194d;
            boolean z14 = false;
            if (!(collection instanceof Collection) || !collection.isEmpty()) {
                Iterator it = collection.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    InterfaceC77834c interfaceC77834c = (InterfaceC77834c) it.next();
                    if (Intrinsics.m123810e(receivedSignal.getTopic(), interfaceC77834c.getTopic()) && Intrinsics.m123810e(receivedSignal.getPayload(), interfaceC77834c.getPayload())) {
                        z14 = true;
                        break;
                    }
                }
            }
            return Boolean.valueOf(z14);
        }
    }

    /* compiled from: TripsEGSignalProcessing.kt */
    @Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Ln0/s1;", "", "", "<anonymous>", "(Ln0/s1;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.trips.signals.TripsEGSignalProcessingKt$isProcessing$currentlyInProgress$2$1", m123675f = "TripsEGSignalProcessing.kt", m123676l = {83}, m123677m = "invokeSuspend")
    /* renamed from: ev2.b$d */
    public static final class d extends SuspendLambda implements Function2<InterfaceC53492s1<Integer>, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f93195d;

        /* renamed from: e */
        public /* synthetic */ Object f93196e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC77835d f93197f;

        /* renamed from: g */
        public final /* synthetic */ InterfaceC84103o0 f93198g;

        /* renamed from: h */
        public final /* synthetic */ InterfaceC53426d3 f93199h;

        /* renamed from: i */
        public final /* synthetic */ InterfaceC53426d3 f93200i;

        /* compiled from: TripsEGSignalProcessing.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: ev2.b$d$a */
        public static final class a implements Function1<C74273y, Unit> {

            /* renamed from: d */
            public final /* synthetic */ InterfaceC53492s1<Integer> f93201d;

            /* renamed from: e */
            public final /* synthetic */ InterfaceC53426d3 f93202e;

            /* renamed from: f */
            public final /* synthetic */ InterfaceC53426d3 f93203f;

            public a(InterfaceC53492s1 interfaceC53492s1, InterfaceC53426d3 interfaceC53426d3, InterfaceC53426d3 interfaceC53426d32) {
                this.f93202e = interfaceC53426d3;
                this.f93203f = interfaceC53426d32;
                this.f93201d = interfaceC53492s1;
            }

            /* renamed from: a */
            public final void m76535a(C74273y signal) {
                Intrinsics.checkNotNullParameter(signal, "signal");
                if (((Boolean) C74251m0.m233996d(this.f93202e).invoke(signal)).booleanValue()) {
                    this.f93201d.setValue(Integer.valueOf(this.f93201d.getValue().intValue() + 1));
                } else if (this.f93201d.getValue().intValue() != 0 && ((Boolean) C74251m0.m233997e(this.f93203f).invoke(signal)).booleanValue()) {
                    this.f93201d.setValue(Integer.valueOf(this.f93201d.getValue().intValue() - 1));
                }
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(C74273y c74273y) {
                m76535a(c74273y);
                return Unit.f159932a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(InterfaceC77835d interfaceC77835d, InterfaceC84103o0 interfaceC84103o0, InterfaceC53426d3 interfaceC53426d3, InterfaceC53426d3 interfaceC53426d32, Continuation continuation) {
            super(2, continuation);
            this.f93197f = interfaceC77835d;
            this.f93198g = interfaceC84103o0;
            this.f93199h = interfaceC53426d3;
            this.f93200i = interfaceC53426d32;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            d dVar = new d(this.f93197f, this.f93198g, this.f93199h, this.f93200i, continuation);
            dVar.f93196e = obj;
            return dVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f93195d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC84046b2 interfaceC84046b2M244739a = InterfaceC77835d.a.m244739a(this.f93197f, Reflection.m123839c(C74273y.class), this.f93198g, null, null, new a((InterfaceC53492s1) this.f93196e, this.f93199h, this.f93200i), 12, null);
                this.f93195d = 1;
                if (interfaceC84046b2M244739a.mo264435l0(this) == objM68194g) {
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
        public final Object invoke(InterfaceC53492s1<Integer> interfaceC53492s1, Continuation<? super Unit> continuation) {
            return ((d) create(interfaceC53492s1, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: SaveUnsaveTripItemMutation.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ev2.b$e */
    public /* synthetic */ class e extends FunctionReferenceImpl implements Function0<ContextInput> {
        public e(Object obj) {
            super(0, obj, InterfaceC74575g.class, "contextInput", "contextInput()Lcom/bex/graphqlmodels/type/ContextInput;", 0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* renamed from: r, reason: merged with bridge method [inline-methods] */
        public final ContextInput invoke() {
            return ((InterfaceC74575g) this.receiver).contextInput();
        }
    }

    /* renamed from: h */
    public static final DateRangeInput m76523h(TripsUISaveTripItemsPrimer tripsUISaveTripItemsPrimer) {
        if (tripsUISaveTripItemsPrimer.getStartDate() == null || tripsUISaveTripItemsPrimer.getEndDate() == null) {
            return null;
        }
        return new DateRangeInput(m76527l(tripsUISaveTripItemsPrimer.getEndDate().getDate()), m76527l(tripsUISaveTripItemsPrimer.getStartDate().getDate()));
    }

    /* renamed from: i */
    public static final boolean m76524i(InterfaceC77835d interfaceC77835d, InterfaceC3048a interfaceC3048a, int i14, int i15) {
        interfaceC3048a.mo12271u(-1562163072);
        if ((i15 & 1) != 0) {
            interfaceC77835d = (InterfaceC77835d) interfaceC3048a.mo12231e(C66903q.m209713L());
        }
        InterfaceC77835d interfaceC77835d2 = interfaceC77835d;
        if (C3049b.m12463J()) {
            C3049b.m12472S(-1562163072, i14, -1, "com.eg.shareduicomponents.trips.mutation.saveUnsaveTripItem.isSaveUnSaveTripItemMutationProcessing (SaveUnsaveTripItemMutation.kt:66)");
        }
        C74226a c74226a = C74226a.f299965a;
        List listM123518e = C41062e.m123518e(c74226a.m233938f());
        List listM123530q = C41063f.m123530q(c74226a.m233936d(), c74226a.m233937e());
        interfaceC3048a.mo12271u(-1205619408);
        C74251m0.m233999g(listM123518e, listM123530q);
        interfaceC3048a.mo12271u(-94604666);
        boolean zMo12203Q = interfaceC3048a.mo12203Q(listM123518e);
        Object objMo12199O = interfaceC3048a.mo12199O();
        if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
            objMo12199O = new b(listM123518e);
            interfaceC3048a.mo12187I(objMo12199O);
        }
        Function1 function1 = (Function1) objMo12199O;
        interfaceC3048a.mo12262r();
        interfaceC3048a.mo12271u(-94598394);
        boolean zMo12203Q2 = interfaceC3048a.mo12203Q(listM123530q);
        Object objMo12199O2 = interfaceC3048a.mo12199O();
        if (zMo12203Q2 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
            objMo12199O2 = new c(listM123530q);
            interfaceC3048a.mo12187I(objMo12199O2);
        }
        Function1 function12 = (Function1) objMo12199O2;
        interfaceC3048a.mo12262r();
        interfaceC3048a.mo12271u(-1523871414);
        Object objMo12199O3 = interfaceC3048a.mo12199O();
        InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
        if (objMo12199O3 == companion.m12453a()) {
            Object c53498u = new C53498u(C90423g0.m167431k(EmptyCoroutineContext.f160155d, interfaceC3048a));
            interfaceC3048a.mo12187I(c53498u);
            objMo12199O3 = c53498u;
        }
        InterfaceC84103o0 coroutineScope = ((C53498u) objMo12199O3).getCoroutineScope();
        InterfaceC53426d3 interfaceC53426d3M167631r = C53493s2.m167631r(function1, interfaceC3048a, 0);
        InterfaceC53426d3 interfaceC53426d3M167631r2 = C53493s2.m167631r(function12, interfaceC3048a, 0);
        interfaceC3048a.mo12271u(-94548711);
        boolean zMo12203Q3 = interfaceC3048a.mo12203Q(interfaceC77835d2) | interfaceC3048a.mo12203Q(coroutineScope) | interfaceC3048a.mo12268t(interfaceC53426d3M167631r) | interfaceC3048a.mo12268t(interfaceC53426d3M167631r2);
        Object objMo12199O4 = interfaceC3048a.mo12199O();
        if (zMo12203Q3 || objMo12199O4 == companion.m12453a()) {
            objMo12199O4 = new d(interfaceC77835d2, coroutineScope, interfaceC53426d3M167631r, interfaceC53426d3M167631r2, null);
            interfaceC3048a.mo12187I(objMo12199O4);
        }
        interfaceC3048a.mo12262r();
        boolean z14 = C74251m0.m233998f(C53493s2.m167628o(0, (Function2) objMo12199O4, interfaceC3048a, 6)) > 0;
        interfaceC3048a.mo12262r();
        interfaceC3048a.mo12262r();
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return z14;
    }

    @NotNull
    /* renamed from: j */
    public static final Function1<AbstractC74267u0, InterfaceC78415a> m76525j(final InterfaceC77835d interfaceC77835d, C0083j c0083j, InterfaceC3048a interfaceC3048a, int i14, int i15) {
        interfaceC3048a.mo12271u(379535435);
        if ((i15 & 1) != 0) {
            interfaceC77835d = (InterfaceC77835d) interfaceC3048a.mo12231e(C66903q.m209713L());
        }
        if ((i15 & 2) != 0) {
            c0083j = C66892f0.m209696u(interfaceC3048a, 0);
        }
        if (C3049b.m12463J()) {
            C3049b.m12472S(379535435, i14, -1, "com.eg.shareduicomponents.trips.mutation.saveUnsaveTripItem.saveUnsaveTripItemMutationFactory (SaveUnsaveTripItemMutation.kt:46)");
        }
        InterfaceC74575g interfaceC74575g = (InterfaceC74575g) interfaceC3048a.mo12231e(C66903q.m209712K());
        Context context = (Context) interfaceC3048a.mo12231e(AndroidCompositionLocals_androidKt.m14820g());
        interfaceC3048a.mo12271u(-284768676);
        boolean zMo12268t = interfaceC3048a.mo12268t(interfaceC74575g) | ((((i14 & 112) ^ 48) > 32 && interfaceC3048a.mo12268t(c0083j)) || (i14 & 48) == 32);
        Object objMo12199O = interfaceC3048a.mo12199O();
        if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
            objMo12199O = new C25780f(c0083j, new e(interfaceC74575g), new Function1() { // from class: ev2.a
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return C25776b.m76526k(interfaceC77835d, (List) obj);
                }
            }, context);
            interfaceC3048a.mo12187I(objMo12199O);
        }
        C25780f c25780f = (C25780f) objMo12199O;
        interfaceC3048a.mo12262r();
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return c25780f;
    }

    /* renamed from: k */
    public static final Unit m76526k(InterfaceC77835d interfaceC77835d, List signals) {
        Intrinsics.checkNotNullParameter(signals, "signals");
        Iterator it = signals.iterator();
        while (it.hasNext()) {
            interfaceC77835d.publish((AbstractC74249l0) it.next());
        }
        return Unit.f159932a;
    }

    /* renamed from: l */
    public static final DateInput m76527l(Date date) {
        return new DateInput(date.getDay(), date.getMonth(), date.getYear());
    }

    /* renamed from: m */
    public static final TripsUITripContextInput m76528m(TripsUIUpdateTripItemTripPrimer.TripContext tripContext) {
        return new TripsUITripContextInput(tripContext.getTripsUITripContext().getFromTripId(), AbstractC46506w0.INSTANCE.m146519c(tripContext.getTripsUITripContext().getToTripId()));
    }

    /* renamed from: n */
    public static final C74268v m76529n(SharedUIAndroid_UpdateTripItemTripMutation.Data data) {
        if (a.f93192a[data.getUpdateTripItemTrip().getStatus().ordinal()] == 1) {
            return new C74268v();
        }
        return null;
    }

    /* renamed from: o */
    public static final C74268v m76530o(SharedUIAndroid_SaveTripItemsMutation.Data bVar) {
        if (a.f93192a[bVar.getSaveTripItems().getTripsUISaveTripItemsResponse().getStatus().ordinal()] == 1) {
            return new C74268v();
        }
        return null;
    }

    /* renamed from: p */
    public static final C74247k0 m76531p(SharedUIAndroid_UpdateTripItemTripMutation.Data data) {
        return new C74247k0(C74265t0.m234031a(data.getUpdateTripItemTrip().getToast().getTripsUIToast()));
    }

    /* renamed from: q */
    public static final C74247k0 m76532q(SharedUIAndroid_SaveTripItemsMutation.Data bVar) {
        TripsUISaveTripItemsResponse.Toast toast = bVar.getSaveTripItems().getTripsUISaveTripItemsResponse().getToast();
        TripsUIToast tripsUIToast = toast != null ? toast.getTripsUIToast() : null;
        if (tripsUIToast == null) {
            return null;
        }
        return new C74247k0(C74265t0.m234031a(tripsUIToast));
    }
}
