package fp1;

import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.p019ui.Modifier;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.cars.utils.CarConstants;
import com.p063eg.shareduicomponents.checkout.common.ModulePresentedEvent;
import cp1.C20419a;
import du3.C23268a;
import fp1.C27716j;
import iz2.InterfaceC35841c;
import jm1.C37249l0;
import jm1.C37256n;
import jm1.C37276t1;
import jm1.EnumC37216d;
import km1.C40854h;
import km1.EnumC40847a;
import kotlin.C53512x1;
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
import md0.xx1;
import org.jetbrains.annotations.NotNull;
import p741xi.ProductSummaryQuery;
import tz2.InterfaceC74589u;
import tz2.InterfaceC74590v;
import uz2.AbstractC76863d;
import vj0.InterfaceC77835d;
import vq1.C78226i;
import xv3.C84060e1;
import xv3.InterfaceC84103o0;

/* compiled from: ProductSummaryContainer.kt */
@Metadata(m122959d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\u001aA\u0010\f\u001a\u00020\u000b2\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\tH\u0001¢\u0006\u0004\b\f\u0010\r\u001a'\u0010\u0012\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0010H\u0000¢\u0006\u0004\b\u0012\u0010\u0013\u001a)\u0010\u0016\u001a\u00020\u000b2\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0015\u001a\u00020\u0014H\u0001¢\u0006\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, m122960d2 = {"Luz2/d;", "Lxi/a$c;", "result", "", "checkoutSessionId", "Lmd0/xx1;", CarConstants.KEY_LINE_OF_BUSINESS, "Landroidx/compose/ui/Modifier;", "modifier", "Liz2/c;", "refreshDataAction", "", "i", "(Luz2/d;Ljava/lang/String;Lmd0/xx1;Landroidx/compose/ui/Modifier;Liz2/c;Landroidx/compose/runtime/a;II)V", "Lxv3/o0;", "scope", "Lvj0/d;", "signalProvider", "n", "(Liz2/c;Lxv3/o0;Lvj0/d;)V", "", "isCollapsible", "g", "(Ljava/lang/String;Lmd0/xx1;ZLandroidx/compose/runtime/a;II)V", "checkout_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: fp1.j */
/* loaded from: classes18.dex */
public final class C27716j {

    /* compiled from: ProductSummaryContainer.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.checkout.productSummary.presentation.ui.variant.standard.ProductSummaryContainerKt$NoData$1$1", m123675f = "ProductSummaryContainer.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: fp1.j$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f102405d;

        /* renamed from: e */
        public final /* synthetic */ boolean f102406e;

        /* renamed from: f */
        public final /* synthetic */ xx1 f102407f;

        /* renamed from: g */
        public final /* synthetic */ String f102408g;

        /* renamed from: h */
        public final /* synthetic */ InterfaceC74589u f102409h;

        /* renamed from: i */
        public final /* synthetic */ InterfaceC77835d f102410i;

        /* renamed from: j */
        public final /* synthetic */ boolean f102411j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(boolean z14, xx1 xx1Var, String str, InterfaceC74589u interfaceC74589u, InterfaceC77835d interfaceC77835d, boolean z15, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f102406e = z14;
            this.f102407f = xx1Var;
            this.f102408g = str;
            this.f102409h = interfaceC74589u;
            this.f102410i = interfaceC77835d;
            this.f102411j = z15;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f102406e, this.f102407f, this.f102408g, this.f102409h, this.f102410i, this.f102411j, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f102405d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            C40854h.m122562b(this.f102406e ? "product_summary_collapsible" : "product_summary", null, EnumC40847a.f158879d, this.f102407f, this.f102408g, this.f102409h, this.f102410i, this.f102411j, 2, null);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: ProductSummaryContainer.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.checkout.productSummary.presentation.ui.variant.standard.ProductSummaryContainerKt$ProductSummaryContainer$3$1", m123675f = "ProductSummaryContainer.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: fp1.j$b */
    public static final class b extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f102412d;

        /* renamed from: e */
        public /* synthetic */ Object f102413e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC35841c f102414f;

        /* renamed from: g */
        public final /* synthetic */ InterfaceC77835d f102415g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(InterfaceC35841c interfaceC35841c, InterfaceC77835d interfaceC77835d, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f102414f = interfaceC35841c;
            this.f102415g = interfaceC77835d;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            b bVar = new b(this.f102414f, this.f102415g, continuation);
            bVar.f102413e = obj;
            return bVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f102412d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            C27716j.m82609n(this.f102414f, (InterfaceC84103o0) this.f102413e, this.f102415g);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((b) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: ProductSummaryContainer.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: fp1.j$c */
    public static final class c implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ AbstractC76863d<ProductSummaryQuery.Data> f102416d;

        /* renamed from: e */
        public final /* synthetic */ Modifier f102417e;

        /* renamed from: f */
        public final /* synthetic */ String f102418f;

        /* renamed from: g */
        public final /* synthetic */ xx1 f102419g;

        /* renamed from: h */
        public final /* synthetic */ InterfaceC74589u f102420h;

        /* renamed from: i */
        public final /* synthetic */ InterfaceC74590v f102421i;

        public c(AbstractC76863d<ProductSummaryQuery.Data> abstractC76863d, Modifier modifier, String str, xx1 xx1Var, InterfaceC74589u interfaceC74589u, InterfaceC74590v interfaceC74590v) {
            this.f102416d = abstractC76863d;
            this.f102417e = modifier;
            this.f102418f = str;
            this.f102419g = xx1Var;
            this.f102420h = interfaceC74589u;
            this.f102421i = interfaceC74590v;
        }

        /* renamed from: h */
        public static final Unit m82612h(InterfaceC74589u interfaceC74589u, String str, xx1 xx1Var, InterfaceC74590v interfaceC74590v) {
            C37256n.f143137a.m111428d(interfaceC74589u, new ModulePresentedEvent("product_summary", null, null, str, null, xx1Var, 22, null));
            InterfaceC74590v.a.m234671e(interfaceC74590v, C20419a.f70158a.m59350b(str, xx1Var, "", ""), xx1Var.name(), null, 4, null);
            return Unit.f159932a;
        }

        /* renamed from: g */
        public final void m82613g(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1007036655, i14, -1, "com.eg.shareduicomponents.checkout.productSummary.presentation.ui.variant.standard.ProductSummaryContainer.<anonymous> (ProductSummaryContainer.kt:91)");
            }
            AbstractC76863d<ProductSummaryQuery.Data> abstractC76863d = this.f102416d;
            if (abstractC76863d instanceof AbstractC76863d.Loading) {
                interfaceC3048a.mo12271u(1397214523);
                C37249l0.m111400b(C2043r1.m7573h(this.f102417e, 0.0f, 1, null), interfaceC3048a, 0);
                interfaceC3048a.mo12262r();
            } else if (abstractC76863d instanceof AbstractC76863d.Success) {
                interfaceC3048a.mo12271u(364106866);
                interfaceC3048a.mo12271u(1397217658);
                if (((ProductSummaryQuery.Data) ((AbstractC76863d.Success) this.f102416d).mo240752a()).getProductSummary() == null) {
                    C27716j.m82602g(this.f102418f, this.f102419g, false, interfaceC3048a, 0, 4);
                }
                interfaceC3048a.mo12262r();
                ProductSummaryQuery.ProductSummary productSummary = ((ProductSummaryQuery.Data) ((AbstractC76863d.Success) this.f102416d).mo240752a()).getProductSummary();
                if (productSummary != null) {
                    Modifier modifier = this.f102417e;
                    final InterfaceC74589u interfaceC74589u = this.f102420h;
                    final String str = this.f102418f;
                    final xx1 xx1Var = this.f102419g;
                    final InterfaceC74590v interfaceC74590v = this.f102421i;
                    interfaceC3048a.mo12271u(-1816398362);
                    boolean zMo12203Q = interfaceC3048a.mo12203Q(interfaceC74589u) | interfaceC3048a.mo12268t(str) | interfaceC3048a.mo12268t(xx1Var) | interfaceC3048a.mo12203Q(interfaceC74590v);
                    Object objMo12199O = interfaceC3048a.mo12199O();
                    if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                        objMo12199O = new Function0() { // from class: fp1.k
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return C27716j.c.m82612h(interfaceC74589u, str, xx1Var, interfaceC74590v);
                            }
                        };
                        interfaceC3048a.mo12187I(objMo12199O);
                    }
                    interfaceC3048a.mo12262r();
                    C27709c.m82593b(productSummary, str, C78226i.m245677h(modifier, "product_summary", false, true, (Function0) objMo12199O, 2, null), xx1Var, interfaceC3048a, 0, 0);
                    Unit unit = Unit.f159932a;
                }
                interfaceC3048a.mo12262r();
            } else {
                if (!(abstractC76863d instanceof AbstractC76863d.Error)) {
                    interfaceC3048a.mo12271u(1397214876);
                    interfaceC3048a.mo12262r();
                    throw new NoWhenBranchMatchedException();
                }
                interfaceC3048a.mo12271u(365919498);
                interfaceC3048a.mo12262r();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m82613g(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: ProductSummaryContainer.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: fp1.j$d */
    public /* synthetic */ class d {

        /* renamed from: a */
        public static final /* synthetic */ int[] f102422a;

        static {
            int[] iArr = new int[EnumC37216d.values().length];
            try {
                iArr[EnumC37216d.f143024j.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC37216d.f143029o.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC37216d.f143038x.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f102422a = iArr;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00c6  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00e6  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0106  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0110  */
    /* JADX WARN: Removed duplicated region for block: B:72:? A[RETURN, SYNTHETIC] */
    /* renamed from: g */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m82602g(@org.jetbrains.annotations.NotNull final java.lang.String r16, @org.jetbrains.annotations.NotNull final md0.xx1 r17, boolean r18, androidx.compose.runtime.InterfaceC3048a r19, final int r20, final int r21) {
        /*
            Method dump skipped, instructions count: 288
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: fp1.C27716j.m82602g(java.lang.String, md0.xx1, boolean, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: h */
    public static final Unit m82603h(String str, xx1 xx1Var, boolean z14, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m82602g(str, xx1Var, z14, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:103:0x01e9  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x01f9  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x022f  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x023b  */
    /* JADX WARN: Removed duplicated region for block: B:117:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00bd  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00c6  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00c9  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0114  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x012e  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0130  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0136  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0138  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x014e  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x01c2  */
    /* renamed from: i */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m82604i(@org.jetbrains.annotations.NotNull final uz2.AbstractC76863d<p741xi.ProductSummaryQuery.Data> r28, @org.jetbrains.annotations.NotNull final java.lang.String r29, @org.jetbrains.annotations.NotNull final md0.xx1 r30, androidx.compose.p019ui.Modifier r31, iz2.InterfaceC35841c r32, androidx.compose.runtime.InterfaceC3048a r33, final int r34, final int r35) {
        /*
            Method dump skipped, instructions count: 590
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: fp1.C27716j.m82604i(uz2.d, java.lang.String, md0.xx1, androidx.compose.ui.Modifier, iz2.c, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: j */
    public static final Unit m82605j(InterfaceC35841c interfaceC35841c) {
        interfaceC35841c.invoke();
        return Unit.f159932a;
    }

    /* renamed from: k */
    public static final Unit m82606k(xx1 xx1Var, String str, InterfaceC74590v interfaceC74590v, AbstractC76863d.Error errorResponse) {
        Intrinsics.checkNotNullParameter(errorResponse, "errorResponse");
        InterfaceC74590v.a.m234671e(interfaceC74590v, C20419a.f70158a.m59349a(str, errorResponse.m240754c(), xx1Var), xx1Var.name(), null, 4, null);
        return Unit.f159932a;
    }

    /* renamed from: l */
    public static final boolean m82607l(AbstractC76863d abstractC76863d) {
        return abstractC76863d instanceof AbstractC76863d.Success;
    }

    /* renamed from: m */
    public static final Unit m82608m(AbstractC76863d abstractC76863d, String str, xx1 xx1Var, Modifier modifier, InterfaceC35841c interfaceC35841c, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m82604i(abstractC76863d, str, xx1Var, modifier, interfaceC35841c, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: n */
    public static final void m82609n(@NotNull final InterfaceC35841c refreshDataAction, @NotNull InterfaceC84103o0 scope, @NotNull InterfaceC77835d signalProvider) {
        Intrinsics.checkNotNullParameter(refreshDataAction, "refreshDataAction");
        Intrinsics.checkNotNullParameter(scope, "scope");
        Intrinsics.checkNotNullParameter(signalProvider, "signalProvider");
        Function1 function1 = new Function1() { // from class: fp1.d
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C27716j.m82610o(refreshDataAction, (C37276t1) obj);
            }
        };
        signalProvider.subscribe(Reflection.m123839c(C37276t1.class), scope, C84060e1.m264496c(), null, function1);
    }

    /* renamed from: o */
    public static final Unit m82610o(InterfaceC35841c interfaceC35841c, C37276t1 signal) {
        Intrinsics.checkNotNullParameter(signal, "signal");
        int i14 = d.f102422a[signal.getPayload().getSignal().ordinal()];
        if (i14 == 1 || i14 == 2 || i14 == 3) {
            interfaceC35841c.invoke();
        }
        return Unit.f159932a;
    }
}
