package zg2;

import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import du3.C23268a;
import java.util.List;
import kotlin.C20520z;
import kotlin.C53512x1;
import kotlin.FullScreenDialogData;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import mc2.C46636l;
import md0.PropertySearchCriteriaInput;
import mr1.AbstractC53096e;
import mr1.TravelerSelectorSignal;
import p658v0.C76975c;
import q10.EGDSBasicTravelerSelectorFragment;
import q10.EgdsSearchFormTravelersField;
import vj0.InterfaceC77835d;
import xv3.InterfaceC84103o0;
import zg2.C87246c2;

/* compiled from: PropertyPriceSummaryTravelerSelector.kt */
@Metadata(m122959d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\u001a\u0082\u0001\u0010\u0011\u001a\u00020\u000f2\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042S\u0010\u0010\u001aO\u0012\u0013\u0012\u00110\u0007¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\n\u0012\u001b\u0012\u0019\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u000b¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\f\u0012\u0013\u0012\u00110\r¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\u000e\u0012\u0004\u0012\u00020\u000f0\u0006H\u0001¢\u0006\u0004\b\u0011\u0010\u0012\u001aM\u0010\u001a\u001a\u00020\u000f2\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u00152\u0016\b\u0002\u0010\u0018\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0013\u0012\u0004\u0012\u00020\u000f0\u00172\u0014\b\u0002\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u000f0\u0017H\u0002¢\u0006\u0004\b\u001a\u0010\u001b\u001a\u001b\u0010\u001c\u001a\u00020\r*\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u001c\u0010\u001d¨\u0006\u001e"}, m122960d2 = {"Lq10/k1;", "data", "Lmd0/w23;", "propertySearchCriteriaInput", "Lzg2/q1;", "config", "Lkotlin/Function3;", "", "Lkotlin/ParameterName;", "name", "adults", "", "children", "", "pets", "", "action", "l", "(Lq10/k1;Lmd0/w23;Lzg2/q1;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/a;II)V", "Lq10/i;", "fragment", "Lcq1/z;", "dialogHelper", "Lkotlin/Function1;", "onClose", "onDone", "x", "(Lq10/i;Lcq1/z;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V", "w", "(Lq10/i;Lq10/i;)Z", "lodging_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: zg2.c2 */
/* loaded from: classes19.dex */
public final class C87246c2 {

    /* compiled from: SignalExtensions.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.android.core.signals.SignalExtensionsKt$subscribeComposable$1$1", m123675f = "SignalExtensions.kt", m123676l = {}, m123677m = "invokeSuspend")
    @SourceDebugExtension
    /* renamed from: zg2.c2$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f361180d;

        /* renamed from: e */
        public /* synthetic */ Object f361181e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC77835d f361182f;

        /* renamed from: g */
        public final /* synthetic */ CoroutineContext f361183g;

        /* renamed from: h */
        public final /* synthetic */ Function1 f361184h;

        /* renamed from: i */
        public final /* synthetic */ Function1 f361185i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(InterfaceC77835d interfaceC77835d, CoroutineContext coroutineContext, Function1 function1, Function1 function12, Continuation continuation) {
            super(2, continuation);
            this.f361182f = interfaceC77835d;
            this.f361183g = coroutineContext;
            this.f361184h = function1;
            this.f361185i = function12;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            a aVar = new a(this.f361182f, this.f361183g, this.f361184h, this.f361185i, continuation);
            aVar.f361181e = obj;
            return aVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f361180d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            InterfaceC84103o0 interfaceC84103o0 = (InterfaceC84103o0) this.f361181e;
            this.f361182f.subscribe(Reflection.m123839c(C87315u.class), interfaceC84103o0, this.f361183g, this.f361184h, this.f361185i);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: SignalExtensions.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.android.core.signals.SignalExtensionsKt$subscribeComposable$1$1", m123675f = "SignalExtensions.kt", m123676l = {}, m123677m = "invokeSuspend")
    @SourceDebugExtension
    /* renamed from: zg2.c2$b */
    public static final class b extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f361186d;

        /* renamed from: e */
        public /* synthetic */ Object f361187e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC77835d f361188f;

        /* renamed from: g */
        public final /* synthetic */ CoroutineContext f361189g;

        /* renamed from: h */
        public final /* synthetic */ Function1 f361190h;

        /* renamed from: i */
        public final /* synthetic */ Function1 f361191i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(InterfaceC77835d interfaceC77835d, CoroutineContext coroutineContext, Function1 function1, Function1 function12, Continuation continuation) {
            super(2, continuation);
            this.f361188f = interfaceC77835d;
            this.f361189g = coroutineContext;
            this.f361190h = function1;
            this.f361191i = function12;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            b bVar = new b(this.f361188f, this.f361189g, this.f361190h, this.f361191i, continuation);
            bVar.f361187e = obj;
            return bVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f361186d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            InterfaceC84103o0 interfaceC84103o0 = (InterfaceC84103o0) this.f361187e;
            this.f361188f.subscribe(Reflection.m123839c(TravelerSelectorSignal.class), interfaceC84103o0, this.f361189g, this.f361190h, this.f361191i);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((b) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: PropertyPriceSummaryTravelerSelector.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: zg2.c2$c */
    public static final class c implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ EGDSBasicTravelerSelectorFragment f361192d;

        /* renamed from: e */
        public final /* synthetic */ C20520z f361193e;

        /* renamed from: f */
        public final /* synthetic */ Function1<EGDSBasicTravelerSelectorFragment, Unit> f361194f;

        /* renamed from: g */
        public final /* synthetic */ Function1<EGDSBasicTravelerSelectorFragment, Unit> f361195g;

        /* JADX WARN: Multi-variable type inference failed */
        public c(EGDSBasicTravelerSelectorFragment eGDSBasicTravelerSelectorFragment, C20520z c20520z, Function1<? super EGDSBasicTravelerSelectorFragment, Unit> function1, Function1<? super EGDSBasicTravelerSelectorFragment, Unit> function12) {
            this.f361192d = eGDSBasicTravelerSelectorFragment;
            this.f361193e = c20520z;
            this.f361194f = function1;
            this.f361195g = function12;
        }

        /* renamed from: i */
        public static final Unit m274104i(C20520z c20520z, EGDSBasicTravelerSelectorFragment eGDSBasicTravelerSelectorFragment, Function1 function1, EGDSBasicTravelerSelectorFragment it) {
            Intrinsics.checkNotNullParameter(it, "it");
            c20520z.m59847g();
            if (C87246c2.m274098w(it, eGDSBasicTravelerSelectorFragment)) {
                return Unit.f159932a;
            }
            function1.invoke(it);
            return Unit.f159932a;
        }

        /* renamed from: k */
        public static final Unit m274105k(C20520z c20520z, Function1 function1, EGDSBasicTravelerSelectorFragment eGDSBasicTravelerSelectorFragment) {
            c20520z.m59847g();
            function1.invoke(eGDSBasicTravelerSelectorFragment);
            return Unit.f159932a;
        }

        /* renamed from: h */
        public final void m274106h(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1725048720, i14, -1, "com.eg.shareduicomponents.lodging.propertydetails.propertypricesummary.showTravelerSelector.<anonymous> (PropertyPriceSummaryTravelerSelector.kt:120)");
            }
            EGDSBasicTravelerSelectorFragment eGDSBasicTravelerSelectorFragment = this.f361192d;
            interfaceC3048a.mo12271u(-614618830);
            boolean zMo12203Q = interfaceC3048a.mo12203Q(this.f361193e) | interfaceC3048a.mo12203Q(this.f361192d) | interfaceC3048a.mo12268t(this.f361194f);
            final C20520z c20520z = this.f361193e;
            final EGDSBasicTravelerSelectorFragment eGDSBasicTravelerSelectorFragment2 = this.f361192d;
            final Function1<EGDSBasicTravelerSelectorFragment, Unit> function1 = this.f361194f;
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: zg2.d2
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C87246c2.c.m274104i(c20520z, eGDSBasicTravelerSelectorFragment2, function1, (EGDSBasicTravelerSelectorFragment) obj);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            Function1 function12 = (Function1) objMo12199O;
            interfaceC3048a.mo12262r();
            interfaceC3048a.mo12271u(-614611961);
            boolean zMo12203Q2 = interfaceC3048a.mo12203Q(this.f361193e) | interfaceC3048a.mo12268t(this.f361195g);
            final C20520z c20520z2 = this.f361193e;
            final Function1<EGDSBasicTravelerSelectorFragment, Unit> function13 = this.f361195g;
            Object objMo12199O2 = interfaceC3048a.mo12199O();
            if (zMo12203Q2 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O2 = new Function1() { // from class: zg2.e2
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C87246c2.c.m274105k(c20520z2, function13, (EGDSBasicTravelerSelectorFragment) obj);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O2);
            }
            interfaceC3048a.mo12262r();
            C46636l.m146878l(eGDSBasicTravelerSelectorFragment, function12, (Function1) objMo12199O2, interfaceC3048a, 0, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m274106h(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* renamed from: A */
    public static final Unit m274075A(EGDSBasicTravelerSelectorFragment it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:64:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00dc  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00f1  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00fd  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x013c  */
    /* renamed from: l */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m274087l(final q10.EgdsSearchFormTravelersField r21, final md0.PropertySearchCriteriaInput r22, zg2.PropertyPriceSummaryTravelerSelectorConfig r23, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function3<? super java.lang.Integer, ? super java.util.List<java.lang.Integer>, ? super java.lang.Boolean, kotlin.Unit> r24, androidx.compose.runtime.InterfaceC3048a r25, final int r26, final int r27) {
        /*
            Method dump skipped, instructions count: 710
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: zg2.C87246c2.m274087l(q10.k1, md0.w23, zg2.q1, kotlin.jvm.functions.Function3, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: m */
    public static final Unit m274088m(EgdsSearchFormTravelersField egdsSearchFormTravelersField, PropertySearchCriteriaInput propertySearchCriteriaInput, PropertyPriceSummaryTravelerSelectorConfig propertyPriceSummaryTravelerSelectorConfig, Function3 function3, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m274087l(egdsSearchFormTravelersField, propertySearchCriteriaInput, propertyPriceSummaryTravelerSelectorConfig, function3, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: n */
    public static final Unit m274089n(EGDSBasicTravelerSelectorFragment eGDSBasicTravelerSelectorFragment, C20520z c20520z, final Function3 function3) {
        m274100y(eGDSBasicTravelerSelectorFragment, c20520z, null, new Function1() { // from class: zg2.y1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C87246c2.m274090o(function3, (EGDSBasicTravelerSelectorFragment) obj);
            }
        }, 4, null);
        return Unit.f159932a;
    }

    /* renamed from: o */
    public static final Unit m274090o(Function3 function3, EGDSBasicTravelerSelectorFragment it) {
        Intrinsics.checkNotNullParameter(it, "it");
        function3.invoke(Integer.valueOf(C87314t2.m274289a(it)), C87314t2.m274291c(it), Boolean.valueOf(C87314t2.m274294f(it)));
        return Unit.f159932a;
    }

    /* renamed from: p */
    public static final Unit m274091p(EgdsSearchFormTravelersField egdsSearchFormTravelersField, PropertySearchCriteriaInput propertySearchCriteriaInput, PropertyPriceSummaryTravelerSelectorConfig propertyPriceSummaryTravelerSelectorConfig, Function3 function3, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m274087l(egdsSearchFormTravelersField, propertySearchCriteriaInput, propertyPriceSummaryTravelerSelectorConfig, function3, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: q */
    public static final Unit m274092q(EGDSBasicTravelerSelectorFragment eGDSBasicTravelerSelectorFragment, C20520z c20520z, final Function3 function3, C87315u it) {
        Intrinsics.checkNotNullParameter(it, "it");
        m274100y(eGDSBasicTravelerSelectorFragment, c20520z, null, new Function1() { // from class: zg2.x1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C87246c2.m274093r(function3, (EGDSBasicTravelerSelectorFragment) obj);
            }
        }, 4, null);
        return Unit.f159932a;
    }

    /* renamed from: r */
    public static final Unit m274093r(Function3 function3, EGDSBasicTravelerSelectorFragment it) {
        Intrinsics.checkNotNullParameter(it, "it");
        function3.invoke(Integer.valueOf(C87314t2.m274289a(it)), C87314t2.m274291c(it), Boolean.valueOf(C87314t2.m274294f(it)));
        return Unit.f159932a;
    }

    /* renamed from: s */
    public static final Unit m274094s(C20520z c20520z, final InterfaceC77835d interfaceC77835d, TravelerSelectorSignal signal) {
        Intrinsics.checkNotNullParameter(signal, "signal");
        if (signal.getPayload() != null && (signal.getTopic() instanceof AbstractC53096e.h.c)) {
            EGDSBasicTravelerSelectorFragment payload = signal.getPayload();
            Intrinsics.m123813h(payload, "null cannot be cast to non-null type com.bex.graphqlmodels.spinner.searchTools.forms.internal.travelers.fragment.EGDSBasicTravelerSelectorFragment");
            m274099x(payload, c20520z, new Function1() { // from class: zg2.z1
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return C87246c2.m274095t(interfaceC77835d, (EGDSBasicTravelerSelectorFragment) obj);
                }
            }, new Function1() { // from class: zg2.a2
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return C87246c2.m274096u(interfaceC77835d, (EGDSBasicTravelerSelectorFragment) obj);
                }
            });
        }
        return Unit.f159932a;
    }

    /* renamed from: t */
    public static final Unit m274095t(InterfaceC77835d interfaceC77835d, EGDSBasicTravelerSelectorFragment eGDSBasicTravelerSelectorFragment) {
        interfaceC77835d.publish(new TravelerSelectorSignal(AbstractC53096e.h.a.f212933a, eGDSBasicTravelerSelectorFragment));
        return Unit.f159932a;
    }

    /* renamed from: u */
    public static final Unit m274096u(InterfaceC77835d interfaceC77835d, EGDSBasicTravelerSelectorFragment it) {
        Intrinsics.checkNotNullParameter(it, "it");
        interfaceC77835d.publish(new TravelerSelectorSignal(AbstractC53096e.h.b.f212934a, it));
        return Unit.f159932a;
    }

    /* renamed from: w */
    public static final boolean m274098w(EGDSBasicTravelerSelectorFragment eGDSBasicTravelerSelectorFragment, EGDSBasicTravelerSelectorFragment eGDSBasicTravelerSelectorFragment2) {
        List listE1;
        List listE12;
        if (C87314t2.m274289a(eGDSBasicTravelerSelectorFragment) != C87314t2.m274289a(eGDSBasicTravelerSelectorFragment2) || C87314t2.m274292d(eGDSBasicTravelerSelectorFragment) != C87314t2.m274292d(eGDSBasicTravelerSelectorFragment2)) {
            return false;
        }
        List<Integer> listM274291c = C87314t2.m274291c(eGDSBasicTravelerSelectorFragment);
        String strE0 = null;
        String strE02 = (listM274291c == null || (listE12 = CollectionsKt.m123328e1(listM274291c)) == null) ? null : CollectionsKt.m123302E0(listE12, null, null, null, 0, null, null, 63, null);
        List<Integer> listM274291c2 = C87314t2.m274291c(eGDSBasicTravelerSelectorFragment2);
        if (listM274291c2 != null && (listE1 = CollectionsKt.m123328e1(listM274291c2)) != null) {
            strE0 = CollectionsKt.m123302E0(listE1, null, null, null, 0, null, null, 63, null);
        }
        return Intrinsics.m123810e(strE02, strE0) && C87314t2.m274294f(eGDSBasicTravelerSelectorFragment) == C87314t2.m274294f(eGDSBasicTravelerSelectorFragment2);
    }

    /* renamed from: x */
    public static final void m274099x(EGDSBasicTravelerSelectorFragment eGDSBasicTravelerSelectorFragment, C20520z c20520z, Function1<? super EGDSBasicTravelerSelectorFragment, Unit> function1, Function1<? super EGDSBasicTravelerSelectorFragment, Unit> function12) {
        c20520z.m59848h(new FullScreenDialogData(null, null, null, null, null, null, C76975c.m241306c(1725048720, true, new c(eGDSBasicTravelerSelectorFragment, c20520z, function12, function1)), 0, null, 439, null));
    }

    /* renamed from: y */
    public static /* synthetic */ void m274100y(EGDSBasicTravelerSelectorFragment eGDSBasicTravelerSelectorFragment, C20520z c20520z, Function1 function1, Function1 function12, int i14, Object obj) {
        if ((i14 & 4) != 0) {
            function1 = new Function1() { // from class: zg2.b2
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return C87246c2.m274101z((EGDSBasicTravelerSelectorFragment) obj2);
                }
            };
        }
        if ((i14 & 8) != 0) {
            function12 = new Function1() { // from class: zg2.s1
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return C87246c2.m274075A((EGDSBasicTravelerSelectorFragment) obj2);
                }
            };
        }
        m274099x(eGDSBasicTravelerSelectorFragment, c20520z, function1, function12);
    }

    /* renamed from: z */
    public static final Unit m274101z(EGDSBasicTravelerSelectorFragment eGDSBasicTravelerSelectorFragment) {
        return Unit.f159932a;
    }
}
