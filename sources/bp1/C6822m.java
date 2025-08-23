package bp1;

import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import bp1.C6822m;
import com.expedia.cars.utils.CarConstants;
import com.expediagroup.egds.tokens.C18518c;
import com.p063eg.shareduicomponents.checkout.common.ModulePresentedEvent;
import du3.C23268a;
import iz2.InterfaceC35841c;
import jm1.C37256n;
import jm1.C37257n0;
import jm1.C37259o;
import jm1.C37271s;
import jm1.C37276t1;
import jm1.EnumC37216d;
import kotlin.C53512x1;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import ma.AbstractC46506w0;
import md0.xx1;
import si.PriceDetailsQuery;
import tz2.InterfaceC74589u;
import tz2.InterfaceC74590v;
import uz2.AbstractC76863d;
import vj0.InterfaceC77835d;
import vq1.C78226i;
import xv3.C84060e1;
import xv3.InterfaceC84103o0;

/* compiled from: PriceDetailsContainer.kt */
@Metadata(m122959d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u001aU\u0010\u000f\u001a\u00020\u000e2\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00032\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u00052\u0006\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\r\u001a\u00020\fH\u0007¢\u0006\u0004\b\u000f\u0010\u0010\u001a\u0017\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\u0004\u001a\u00020\u0003H\u0003¢\u0006\u0004\b\u0011\u0010\u0012\u001a-\u0010\u0019\u001a\u00020\u000e2\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u00152\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0017H\u0002¢\u0006\u0004\b\u0019\u0010\u001a¨\u0006\u001b"}, m122960d2 = {"Luz2/d;", "Lsi/a$b;", "result", "Landroidx/compose/ui/Modifier;", "modifier", "Lma/w0;", "", "sessionId", "Lmd0/xx1;", CarConstants.KEY_LINE_OF_BUSINESS, "Liz2/c;", "refreshDataAction", "", "isPriceDetailsOptimisationEnabled", "", "k", "(Luz2/d;Landroidx/compose/ui/Modifier;Lma/w0;Lmd0/xx1;Liz2/c;ZLandroidx/compose/runtime/a;II)V", "i", "(Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;I)V", "Lvj0/d;", "signalProvider", "Lxv3/o0;", "scope", "Lkotlin/Function0;", "onModuleRefreshRequested", "r", "(Lvj0/d;Lxv3/o0;Lkotlin/jvm/functions/Function0;)V", "checkout_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: bp1.m */
/* loaded from: classes18.dex */
public final class C6822m {

    /* compiled from: PriceDetailsContainer.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.checkout.priceDetails.PriceDetailsContainerKt$PriceDetailsContainer$3$1", m123675f = "PriceDetailsContainer.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: bp1.m$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f35638d;

        /* renamed from: e */
        public /* synthetic */ Object f35639e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC77835d f35640f;

        /* renamed from: g */
        public final /* synthetic */ InterfaceC35841c f35641g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(InterfaceC77835d interfaceC77835d, InterfaceC35841c interfaceC35841c, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f35640f = interfaceC77835d;
            this.f35641g = interfaceC35841c;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: n */
        public static final Unit m29411n(InterfaceC35841c interfaceC35841c) {
            interfaceC35841c.invoke();
            return Unit.f159932a;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            a aVar = new a(this.f35640f, this.f35641g, continuation);
            aVar.f35639e = obj;
            return aVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f35638d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            InterfaceC84103o0 interfaceC84103o0 = (InterfaceC84103o0) this.f35639e;
            InterfaceC77835d interfaceC77835d = this.f35640f;
            final InterfaceC35841c interfaceC35841c = this.f35641g;
            C6822m.m29406r(interfaceC77835d, interfaceC84103o0, new Function0() { // from class: bp1.l
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return C6822m.a.m29411n(interfaceC35841c);
                }
            });
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: PriceDetailsContainer.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: bp1.m$b */
    public static final class b implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ AbstractC76863d<PriceDetailsQuery.Data> f35642d;

        /* renamed from: e */
        public final /* synthetic */ Modifier f35643e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC74589u f35644f;

        /* renamed from: g */
        public final /* synthetic */ AbstractC46506w0<String> f35645g;

        /* renamed from: h */
        public final /* synthetic */ xx1 f35646h;

        /* renamed from: i */
        public final /* synthetic */ InterfaceC74590v f35647i;

        /* renamed from: j */
        public final /* synthetic */ boolean f35648j;

        public b(AbstractC76863d<PriceDetailsQuery.Data> abstractC76863d, Modifier modifier, InterfaceC74589u interfaceC74589u, AbstractC46506w0<String> abstractC46506w0, xx1 xx1Var, InterfaceC74590v interfaceC74590v, boolean z14) {
            this.f35642d = abstractC76863d;
            this.f35643e = modifier;
            this.f35644f = interfaceC74589u;
            this.f35645g = abstractC46506w0;
            this.f35646h = xx1Var;
            this.f35647i = interfaceC74590v;
            this.f35648j = z14;
        }

        /* renamed from: h */
        public static final Unit m29413h(InterfaceC74589u interfaceC74589u, AbstractC46506w0 abstractC46506w0, xx1 xx1Var, InterfaceC74590v interfaceC74590v) {
            C37256n c37256n = C37256n.f143137a;
            String str = (String) abstractC46506w0.m146515a();
            if (str == null) {
                str = "";
            }
            c37256n.m111428d(interfaceC74589u, new ModulePresentedEvent("price_details", null, null, str, null, xx1Var, 22, null));
            InterfaceC74590v.a.m234671e(interfaceC74590v, C6829t.m29445b((String) abstractC46506w0.m146515a(), xx1Var), xx1Var.name(), null, 4, null);
            return Unit.f159932a;
        }

        /* renamed from: g */
        public final void m29414g(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-272328636, i14, -1, "com.eg.shareduicomponents.checkout.priceDetails.PriceDetailsContainer.<anonymous> (PriceDetailsContainer.kt:93)");
            }
            AbstractC76863d<PriceDetailsQuery.Data> abstractC76863d = this.f35642d;
            if (abstractC76863d instanceof AbstractC76863d.Loading) {
                interfaceC3048a.mo12271u(37087807);
                C6822m.m29397i(this.f35643e, interfaceC3048a, 0);
                interfaceC3048a.mo12262r();
            } else if (abstractC76863d instanceof AbstractC76863d.Success) {
                interfaceC3048a.mo12271u(1149844314);
                PriceDetailsQuery.PriceDetails priceDetails = ((PriceDetailsQuery.Data) ((AbstractC76863d.Success) this.f35642d).mo240752a()).getPriceDetails();
                Modifier modifierM15206a = C3519q2.m15206a(C2043r1.m7573h(this.f35643e, 0.0f, 1, null), "price_details");
                interfaceC3048a.mo12271u(37104681);
                boolean zMo12203Q = interfaceC3048a.mo12203Q(this.f35644f) | interfaceC3048a.mo12203Q(this.f35645g) | interfaceC3048a.mo12268t(this.f35646h) | interfaceC3048a.mo12203Q(this.f35647i);
                final InterfaceC74589u interfaceC74589u = this.f35644f;
                final AbstractC46506w0<String> abstractC46506w0 = this.f35645g;
                final xx1 xx1Var = this.f35646h;
                final InterfaceC74590v interfaceC74590v = this.f35647i;
                Object objMo12199O = interfaceC3048a.mo12199O();
                if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function0() { // from class: bp1.n
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C6822m.b.m29413h(interfaceC74589u, abstractC46506w0, xx1Var, interfaceC74590v);
                        }
                    };
                    interfaceC3048a.mo12187I(objMo12199O);
                }
                interfaceC3048a.mo12262r();
                Modifier modifierM245677h = C78226i.m245677h(modifierM15206a, "price_details", false, true, (Function0) objMo12199O, 2, null);
                boolean z14 = this.f35648j;
                String strM146515a = this.f35645g.m146515a();
                if (strM146515a == null) {
                    strM146515a = "";
                }
                C6826q.m29419e(priceDetails, modifierM245677h, z14, strM146515a, this.f35646h, interfaceC3048a, 0, 0);
                interfaceC3048a.mo12262r();
            } else {
                if (!(abstractC76863d instanceof AbstractC76863d.Error)) {
                    interfaceC3048a.mo12271u(37087955);
                    interfaceC3048a.mo12262r();
                    throw new NoWhenBranchMatchedException();
                }
                interfaceC3048a.mo12271u(1151460902);
                interfaceC3048a.mo12262r();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m29414g(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: PriceDetailsContainer.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: bp1.m$c */
    public /* synthetic */ class c {

        /* renamed from: a */
        public static final /* synthetic */ int[] f35649a;

        static {
            int[] iArr = new int[EnumC37216d.values().length];
            try {
                iArr[EnumC37216d.f143029o.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC37216d.f143028n.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC37216d.f143037w.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f35649a = iArr;
        }
    }

    /* renamed from: i */
    public static final void m29397i(final Modifier modifier, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1359254531);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(modifier) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1359254531, i15, -1, "com.eg.shareduicomponents.checkout.priceDetails.LoadingContainer (PriceDetailsContainer.kt:135)");
            }
            C37257n0.m111430b(C3519q2.m15206a(C2043r1.m7574i(C2043r1.m7573h(modifier, 0.0f, 1, null), C18518c.f60317a.m48263T4(interfaceC3048aMo12172C, C18518c.f60318b)), "LoadingBlock"), null, interfaceC3048aMo12172C, 0, 2);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: bp1.g
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C6822m.m29398j(modifier, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: j */
    public static final Unit m29398j(Modifier modifier, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m29397i(modifier, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0162  */
    /* JADX WARN: Removed duplicated region for block: B:102:0x016a  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x0182  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x0184  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x019e  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x0209  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x0230  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x0240  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x0279  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x0286  */
    /* JADX WARN: Removed duplicated region for block: B:137:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0058  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x008b  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00c6  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x00f7  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x00f9  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0100  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x010b  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0110  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0120  */
    /* renamed from: k */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m29399k(@org.jetbrains.annotations.NotNull final uz2.AbstractC76863d<si.PriceDetailsQuery.Data> r30, androidx.compose.p019ui.Modifier r31, ma.AbstractC46506w0<java.lang.String> r32, @org.jetbrains.annotations.NotNull final md0.xx1 r33, iz2.InterfaceC35841c r34, boolean r35, androidx.compose.runtime.InterfaceC3048a r36, final int r37, final int r38) {
        /*
            Method dump skipped, instructions count: 663
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: bp1.C6822m.m29399k(uz2.d, androidx.compose.ui.Modifier, ma.w0, md0.xx1, iz2.c, boolean, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: l */
    public static final Unit m29400l(InterfaceC35841c interfaceC35841c) {
        interfaceC35841c.invoke();
        return Unit.f159932a;
    }

    /* renamed from: m */
    public static final Unit m29401m(xx1 xx1Var, AbstractC46506w0 abstractC46506w0, InterfaceC74590v interfaceC74590v, AbstractC76863d.Error it) {
        Intrinsics.checkNotNullParameter(it, "it");
        InterfaceC74590v.a.m234671e(interfaceC74590v, C6829t.m29444a((String) abstractC46506w0.m146515a(), xx1Var), xx1Var.name(), null, 4, null);
        return Unit.f159932a;
    }

    /* renamed from: n */
    public static final boolean m29402n(AbstractC76863d abstractC76863d) {
        return abstractC76863d instanceof AbstractC76863d.Success;
    }

    /* renamed from: o */
    public static final Unit m29403o(AbstractC76863d abstractC76863d, Modifier modifier, AbstractC46506w0 abstractC46506w0, xx1 xx1Var, InterfaceC35841c interfaceC35841c, boolean z14, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m29399k(abstractC76863d, modifier, abstractC46506w0, xx1Var, interfaceC35841c, z14, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: r */
    public static final void m29406r(InterfaceC77835d interfaceC77835d, InterfaceC84103o0 interfaceC84103o0, final Function0<Unit> function0) {
        Function1 function1 = new Function1() { // from class: bp1.d
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C6822m.m29409u(function0, (C37276t1) obj);
            }
        };
        interfaceC77835d.subscribe(Reflection.m123839c(C37276t1.class), interfaceC84103o0, C84060e1.m264496c(), null, function1);
        Function1 function12 = new Function1() { // from class: bp1.e
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C6822m.m29407s(function0, (C37259o) obj);
            }
        };
        interfaceC77835d.subscribe(Reflection.m123839c(C37259o.class), interfaceC84103o0, C84060e1.m264496c(), null, function12);
        Function1 function13 = new Function1() { // from class: bp1.f
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C6822m.m29408t(function0, (C37271s) obj);
            }
        };
        interfaceC77835d.subscribe(Reflection.m123839c(C37271s.class), interfaceC84103o0, C84060e1.m264496c(), null, function13);
    }

    /* renamed from: s */
    public static final Unit m29407s(Function0 function0, C37259o signal) {
        Intrinsics.checkNotNullParameter(signal, "signal");
        if (signal.getModuleName().equals("gift_card_module")) {
            function0.invoke();
        }
        return Unit.f159932a;
    }

    /* renamed from: t */
    public static final Unit m29408t(Function0 function0, C37271s signal) {
        Intrinsics.checkNotNullParameter(signal, "signal");
        if (Intrinsics.m123810e(signal.getModuleName(), "PayPal")) {
            function0.invoke();
        }
        return Unit.f159932a;
    }

    /* renamed from: u */
    public static final Unit m29409u(Function0 function0, C37276t1 signal) {
        Intrinsics.checkNotNullParameter(signal, "signal");
        int i14 = c.f35649a[signal.getPayload().getSignal().ordinal()];
        if (i14 == 1 || i14 == 2 || i14 == 3) {
            function0.invoke();
        }
        return Unit.f159932a;
    }
}
