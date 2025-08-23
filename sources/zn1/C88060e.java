package zn1;

import androidx.compose.p019ui.Modifier;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import ao1.C4966b;
import ao1.EnumC4965a;
import du3.C23268a;
import iz2.InterfaceC35841c;
import jm1.C37271s;
import jm1.C37276t1;
import jm1.EnumC37216d;
import kotlin.C53512x1;
import kotlin.C90423g0;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53449i1;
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
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import ma.AbstractC46506w0;
import md0.xx1;
import rz2.C66903q;
import tz2.InterfaceC74590v;
import uz2.AbstractC76863d;
import vj0.InterfaceC77835d;
import xv3.C84060e1;
import xv3.InterfaceC84103o0;
import zn1.C88060e;

/* compiled from: OKCCModule.kt */
@Metadata(m122959d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\u001ai\u0010\u0011\u001a\u00020\u00072\b\b\u0002\u0010\u0001\u001a\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u00052\u0006\u0010\n\u001a\u00020\t2\u0010\b\u0002\u0010\f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u000b2\b\b\u0002\u0010\u000e\u001a\u00020\r2\b\b\u0002\u0010\u0010\u001a\u00020\u000fH\u0001¢\u0006\u0004\b\u0011\u0010\u0012\u001a/\u0010\u0017\u001a\u00020\u00072\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000fH\u0003¢\u0006\u0004\b\u0017\u0010\u0018¨\u0006\u001a²\u0006\u0010\u0010\u0019\u001a\u0004\u0018\u00010\u00068\n@\nX\u008a\u008e\u0002²\u0006\f\u0010\u0016\u001a\u00020\u00158\nX\u008a\u0084\u0002"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "Luz2/d;", "Ldi/a$i;", "result", "Lkotlin/Function1;", "", "", "onCardClick", "Lmd0/xx1;", "lineOfBusinessDomain", "Lma/w0;", "checkoutSessionId", "Liz2/c;", "refreshDataAction", "Lzn1/h;", "okccViewModel", "d", "(Landroidx/compose/ui/Modifier;Luz2/d;Lkotlin/jvm/functions/Function1;Lmd0/xx1;Lma/w0;Liz2/c;Lzn1/h;Landroidx/compose/runtime/a;II)V", "Lxv3/o0;", "scope", "", "refreshOnPriceUpdate", "l", "(Lxv3/o0;ZLiz2/c;Lzn1/h;Landroidx/compose/runtime/a;I)V", "webViewUrl", "checkout_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: zn1.e */
/* loaded from: classes18.dex */
public final class C88060e {

    /* compiled from: OKCCModule.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: zn1.e$a */
    public /* synthetic */ class a extends FunctionReferenceImpl implements Function1<String, Unit> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC53449i1<String> f364330d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(InterfaceC53449i1<String> interfaceC53449i1) {
            super(1, Intrinsics.Kotlin.class, "openWebView", "OKCCModule$openWebView(Landroidx/compose/runtime/MutableState;Ljava/lang/String;)V", 0);
            this.f364330d = interfaceC53449i1;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(String str) {
            invoke2(str);
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(String str) {
            C88060e.m277150k(this.f364330d, str);
        }
    }

    /* compiled from: OKCCModule.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: zn1.e$b */
    public /* synthetic */ class b extends FunctionReferenceImpl implements Function0<Unit> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC53449i1<String> f364331d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(InterfaceC53449i1<String> interfaceC53449i1) {
            super(0, Intrinsics.Kotlin.class, "closeWebView", "OKCCModule$closeWebView(Landroidx/compose/runtime/MutableState;)V", 0);
            this.f364331d = interfaceC53449i1;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            C88060e.m277144e(this.f364331d);
        }
    }

    /* compiled from: OKCCModule.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.checkout.okcc.OKCCModuleKt$ObserveSignals$1$1", m123675f = "OKCCModule.kt", m123676l = {}, m123677m = "invokeSuspend")
    @SourceDebugExtension
    /* renamed from: zn1.e$c */
    public static final class c extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f364332d;

        /* renamed from: e */
        public /* synthetic */ Object f364333e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC77835d f364334f;

        /* renamed from: g */
        public final /* synthetic */ InterfaceC84103o0 f364335g;

        /* renamed from: h */
        public final /* synthetic */ C88063h f364336h;

        /* renamed from: i */
        public final /* synthetic */ InterfaceC35841c f364337i;

        /* renamed from: j */
        public final /* synthetic */ boolean f364338j;

        /* compiled from: OKCCModule.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: zn1.e$c$a */
        public /* synthetic */ class a {

            /* renamed from: a */
            public static final /* synthetic */ int[] f364339a;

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
                f364339a = iArr;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(InterfaceC77835d interfaceC77835d, InterfaceC84103o0 interfaceC84103o0, C88063h c88063h, InterfaceC35841c interfaceC35841c, boolean z14, Continuation<? super c> continuation) {
            super(2, continuation);
            this.f364334f = interfaceC77835d;
            this.f364335g = interfaceC84103o0;
            this.f364336h = c88063h;
            this.f364337i = interfaceC35841c;
            this.f364338j = z14;
        }

        /* renamed from: w */
        public static final Unit m277157w(C88063h c88063h, InterfaceC35841c interfaceC35841c, C37271s c37271s) {
            if (Intrinsics.m123810e(c37271s.getPayload().getTargetModule(), "OneKeyCreditCardModule")) {
                c88063h.m277162r3(false);
                interfaceC35841c.invoke();
            }
            return Unit.f159932a;
        }

        /* renamed from: x */
        public static final Unit m277158x(boolean z14, InterfaceC35841c interfaceC35841c, C37276t1 c37276t1) {
            int i14 = a.f364339a[c37276t1.getPayload().getSignal().ordinal()];
            if ((i14 == 1 || i14 == 2 || i14 == 3) && (c37276t1.getPayload().getSignal() == EnumC37216d.f143037w || z14)) {
                interfaceC35841c.invoke();
            }
            return Unit.f159932a;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            c cVar = new c(this.f364334f, this.f364335g, this.f364336h, this.f364337i, this.f364338j, continuation);
            cVar.f364333e = obj;
            return cVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f364332d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            InterfaceC84103o0 interfaceC84103o0 = (InterfaceC84103o0) this.f364333e;
            InterfaceC77835d interfaceC77835d = this.f364334f;
            InterfaceC84103o0 interfaceC84103o02 = this.f364335g;
            final C88063h c88063h = this.f364336h;
            final InterfaceC35841c interfaceC35841c = this.f364337i;
            Function1 function1 = new Function1() { // from class: zn1.f
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return C88060e.c.m277157w(c88063h, interfaceC35841c, (C37271s) obj2);
                }
            };
            interfaceC77835d.subscribe(Reflection.m123839c(C37271s.class), interfaceC84103o02, C84060e1.m264496c(), null, function1);
            InterfaceC77835d interfaceC77835d2 = this.f364334f;
            final boolean z14 = this.f364338j;
            final InterfaceC35841c interfaceC35841c2 = this.f364337i;
            Function1 function12 = new Function1() { // from class: zn1.g
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return C88060e.c.m277158x(z14, interfaceC35841c2, (C37276t1) obj2);
                }
            };
            interfaceC77835d2.subscribe(Reflection.m123839c(C37276t1.class), interfaceC84103o0, C84060e1.m264496c(), null, function12);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((c) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x012b  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x0130  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x0139  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x013e  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x0143  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0149  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x018c  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x019c  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x01c1  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x01e7  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x0232  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x029a  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x02a9  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x0394  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x03a5  */
    /* JADX WARN: Removed duplicated region for block: B:172:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00c8  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00dd  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x00f9  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0125  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0127  */
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m277143d(androidx.compose.p019ui.Modifier r34, @org.jetbrains.annotations.NotNull uz2.AbstractC76863d<p181di.CreditCardApplicationPlacementQuery.Data> r35, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> r36, @org.jetbrains.annotations.NotNull final md0.xx1 r37, ma.AbstractC46506w0<java.lang.String> r38, iz2.InterfaceC35841c r39, zn1.C88063h r40, androidx.compose.runtime.InterfaceC3048a r41, final int r42, final int r43) {
        /*
            Method dump skipped, instructions count: 966
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: zn1.C88060e.m277143d(androidx.compose.ui.Modifier, uz2.d, kotlin.jvm.functions.Function1, md0.xx1, ma.w0, iz2.c, zn1.h, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: e */
    public static final void m277144e(InterfaceC53449i1<String> interfaceC53449i1) {
        m277147h(interfaceC53449i1, null);
    }

    /* renamed from: f */
    public static final Unit m277145f(Modifier modifier, AbstractC76863d abstractC76863d, Function1 function1, xx1 xx1Var, AbstractC46506w0 abstractC46506w0, InterfaceC35841c interfaceC35841c, C88063h c88063h, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m277143d(modifier, abstractC76863d, function1, xx1Var, abstractC46506w0, interfaceC35841c, c88063h, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: g */
    public static final String m277146g(InterfaceC53449i1<String> interfaceC53449i1) {
        return interfaceC53449i1.getValue();
    }

    /* renamed from: h */
    public static final void m277147h(InterfaceC53449i1<String> interfaceC53449i1, String str) {
        interfaceC53449i1.setValue(str);
    }

    /* renamed from: i */
    public static final boolean m277148i(InterfaceC53426d3<Boolean> interfaceC53426d3) {
        return interfaceC53426d3.getValue().booleanValue();
    }

    /* renamed from: j */
    public static final Unit m277149j(xx1 xx1Var, AbstractC46506w0 abstractC46506w0, InterfaceC74590v interfaceC74590v, EnumC4965a event, String componentName) {
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(componentName, "componentName");
        String strName = xx1Var.name();
        String str = (String) abstractC46506w0.m146515a();
        if (str == null) {
            str = "";
        }
        InterfaceC74590v.a.m234671e(interfaceC74590v, C4966b.m23619a(event, str, componentName, xx1Var), strName, null, 4, null);
        return Unit.f159932a;
    }

    /* renamed from: k */
    public static final void m277150k(InterfaceC53449i1<String> interfaceC53449i1, String str) {
        m277147h(interfaceC53449i1, str);
    }

    /* renamed from: l */
    public static final void m277151l(final InterfaceC84103o0 interfaceC84103o0, final boolean z14, final InterfaceC35841c interfaceC35841c, final C88063h c88063h, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1297826170);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(interfaceC84103o0) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12274v(z14) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(interfaceC35841c) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(c88063h) ? 2048 : 1024;
        }
        if ((i15 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1297826170, i15, -1, "com.eg.shareduicomponents.checkout.okcc.ObserveSignals (OKCCModule.kt:139)");
            }
            InterfaceC77835d interfaceC77835d = (InterfaceC77835d) interfaceC3048aMo12172C.mo12231e(C66903q.m209713L());
            Unit unit = Unit.f159932a;
            interfaceC3048aMo12172C.mo12271u(-813436176);
            boolean zMo12203Q = ((i15 & 112) == 32) | interfaceC3048aMo12172C.mo12203Q(interfaceC77835d) | interfaceC3048aMo12172C.mo12203Q(interfaceC84103o0) | interfaceC3048aMo12172C.mo12203Q(c88063h) | interfaceC3048aMo12172C.mo12203Q(interfaceC35841c);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                c cVar = new c(interfaceC77835d, interfaceC84103o0, c88063h, interfaceC35841c, z14, null);
                interfaceC3048aMo12172C.mo12187I(cVar);
                objMo12199O = cVar;
            }
            interfaceC3048aMo12172C.mo12262r();
            C90423g0.m167427g(unit, (Function2) objMo12199O, interfaceC3048aMo12172C, 6);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: zn1.b
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C88060e.m277152m(interfaceC84103o0, z14, interfaceC35841c, c88063h, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: m */
    public static final Unit m277152m(InterfaceC84103o0 interfaceC84103o0, boolean z14, InterfaceC35841c interfaceC35841c, C88063h c88063h, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m277151l(interfaceC84103o0, z14, interfaceC35841c, c88063h, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }
}
