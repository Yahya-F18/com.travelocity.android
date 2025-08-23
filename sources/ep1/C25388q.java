package ep1;

import androidx.compose.foundation.ScrollKt;
import androidx.compose.foundation.gestures.C1922k0;
import androidx.compose.foundation.gestures.EnumC1906c0;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.lazy.C2080b;
import androidx.compose.foundation.lazy.InterfaceC2082c;
import androidx.compose.foundation.lazy.InterfaceC2252x;
import androidx.compose.p019ui.Modifier;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.cars.utils.CarConstants;
import com.expediagroup.egds.tokens.C18518c;
import com.p063eg.shareduicomponents.checkout.common.ModuleFullSheetViewedEvent;
import com.p063eg.shareduicomponents.checkout.common.ModulePresentedEvent;
import cp1.C20419a;
import dp1.C22873r;
import du3.C23268a;
import ep1.C25388q;
import fp1.C27716j;
import iz2.InterfaceC35841c;
import jm1.C37256n;
import jm1.C37257n0;
import kotlin.C53512x1;
import kotlin.InterfaceC53449i1;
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
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.xx1;
import p658v0.C76975c;
import p741xi.ProductSummaryQuery;
import tz2.InterfaceC74589u;
import tz2.InterfaceC74590v;
import uz2.AbstractC76863d;
import vj0.InterfaceC77835d;
import vq1.C78226i;
import xv3.InterfaceC84103o0;

/* compiled from: ProductSummaryCollapsibleContainer.kt */
@Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u001aA\u0010\f\u001a\u00020\u000b2\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\tH\u0001¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, m122960d2 = {"Luz2/d;", "Lxi/a$c;", "result", "", "checkoutSessionId", "Lmd0/xx1;", CarConstants.KEY_LINE_OF_BUSINESS, "Landroidx/compose/ui/Modifier;", "modifier", "Liz2/c;", "refreshDataAction", "", "i", "(Luz2/d;Ljava/lang/String;Lmd0/xx1;Landroidx/compose/ui/Modifier;Liz2/c;Landroidx/compose/runtime/a;II)V", "checkout_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: ep1.q */
/* loaded from: classes18.dex */
public final class C25388q {

    /* compiled from: ProductSummaryCollapsibleContainer.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: ep1.q$a */
    public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ ProductSummaryQuery.ProductSummary f91500d;

        /* renamed from: e */
        public final /* synthetic */ String f91501e;

        /* renamed from: f */
        public final /* synthetic */ xx1 f91502f;

        /* compiled from: ProductSummaryCollapsibleContainer.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: ep1.q$a$a, reason: collision with other inner class name */
        public static final class C89664a implements Function3<InterfaceC2082c, InterfaceC3048a, Integer, Unit> {

            /* renamed from: d */
            public final /* synthetic */ ProductSummaryQuery.ProductSummary f91503d;

            /* renamed from: e */
            public final /* synthetic */ String f91504e;

            /* renamed from: f */
            public final /* synthetic */ xx1 f91505f;

            public C89664a(ProductSummaryQuery.ProductSummary productSummary, String str, xx1 xx1Var) {
                this.f91503d = productSummary;
                this.f91504e = str;
                this.f91505f = xx1Var;
            }

            /* renamed from: a */
            public final void m75303a(InterfaceC2082c item, InterfaceC3048a interfaceC3048a, int i14) {
                Intrinsics.checkNotNullParameter(item, "$this$item");
                if ((i14 & 17) == 16 && interfaceC3048a.mo12229d()) {
                    interfaceC3048a.mo12256p();
                    return;
                }
                if (C3049b.m12463J()) {
                    C3049b.m12472S(-290324748, i14, -1, "com.eg.shareduicomponents.checkout.productSummary.presentation.ui.variant.collapsible.ProductSummaryCollapsibleContainer.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (ProductSummaryCollapsibleContainer.kt:112)");
                }
                C22873r.m66978j(this.f91503d, this.f91504e, this.f91505f, true, interfaceC3048a, 3072, 0);
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }

            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2082c interfaceC2082c, InterfaceC3048a interfaceC3048a, Integer num) {
                m75303a(interfaceC2082c, interfaceC3048a, num.intValue());
                return Unit.f159932a;
            }
        }

        public a(ProductSummaryQuery.ProductSummary productSummary, String str, xx1 xx1Var) {
            this.f91500d = productSummary;
            this.f91501e = str;
            this.f91502f = xx1Var;
        }

        /* renamed from: h */
        public static final Unit m75301h(ProductSummaryQuery.ProductSummary productSummary, String str, xx1 xx1Var, InterfaceC2252x LazyColumn) {
            Intrinsics.checkNotNullParameter(LazyColumn, "$this$LazyColumn");
            InterfaceC2252x.m8447f(LazyColumn, null, null, C76975c.m241306c(-290324748, true, new C89664a(productSummary, str, xx1Var)), 3, null);
            return Unit.f159932a;
        }

        /* renamed from: g */
        public final void m75302g(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1523852040, i14, -1, "com.eg.shareduicomponents.checkout.productSummary.presentation.ui.variant.collapsible.ProductSummaryCollapsibleContainer.<anonymous>.<anonymous> (ProductSummaryCollapsibleContainer.kt:103)");
            }
            Modifier modifierM6937i = C1922k0.m6937i(C1998d1.m7348k(Modifier.INSTANCE, C18518c.f60317a.m48144E5(interfaceC3048a, C18518c.f60318b)), ScrollKt.m6664c(0, interfaceC3048a, 6, 0), EnumC1906c0.Vertical, false, false, null, null, 60, null);
            interfaceC3048a.mo12271u(-1810885989);
            boolean zMo12203Q = interfaceC3048a.mo12203Q(this.f91500d) | interfaceC3048a.mo12268t(this.f91501e) | interfaceC3048a.mo12268t(this.f91502f);
            final ProductSummaryQuery.ProductSummary productSummary = this.f91500d;
            final String str = this.f91501e;
            final xx1 xx1Var = this.f91502f;
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: ep1.p
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C25388q.a.m75301h(productSummary, str, xx1Var, (InterfaceC2252x) obj);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            C2080b.m7739a(modifierM6937i, null, null, false, null, null, null, false, (Function1) objMo12199O, interfaceC3048a, 0, 254);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m75302g(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: ProductSummaryCollapsibleContainer.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.checkout.productSummary.presentation.ui.variant.collapsible.ProductSummaryCollapsibleContainerKt$ProductSummaryCollapsibleContainer$4$1", m123675f = "ProductSummaryCollapsibleContainer.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: ep1.q$b */
    public static final class b extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f91506d;

        /* renamed from: e */
        public /* synthetic */ Object f91507e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC35841c f91508f;

        /* renamed from: g */
        public final /* synthetic */ InterfaceC77835d f91509g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(InterfaceC35841c interfaceC35841c, InterfaceC77835d interfaceC77835d, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f91508f = interfaceC35841c;
            this.f91509g = interfaceC77835d;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            b bVar = new b(this.f91508f, this.f91509g, continuation);
            bVar.f91507e = obj;
            return bVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f91506d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            C27716j.m82609n(this.f91508f, (InterfaceC84103o0) this.f91507e, this.f91509g);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((b) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: ProductSummaryCollapsibleContainer.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: ep1.q$c */
    public static final class c implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ AbstractC76863d<ProductSummaryQuery.Data> f91510d;

        /* renamed from: e */
        public final /* synthetic */ Modifier f91511e;

        /* renamed from: f */
        public final /* synthetic */ String f91512f;

        /* renamed from: g */
        public final /* synthetic */ xx1 f91513g;

        /* renamed from: h */
        public final /* synthetic */ InterfaceC74589u f91514h;

        /* renamed from: i */
        public final /* synthetic */ InterfaceC74590v f91515i;

        /* renamed from: j */
        public final /* synthetic */ InterfaceC53449i1<Boolean> f91516j;

        public c(AbstractC76863d<ProductSummaryQuery.Data> abstractC76863d, Modifier modifier, String str, xx1 xx1Var, InterfaceC74589u interfaceC74589u, InterfaceC74590v interfaceC74590v, InterfaceC53449i1<Boolean> interfaceC53449i1) {
            this.f91510d = abstractC76863d;
            this.f91511e = modifier;
            this.f91512f = str;
            this.f91513g = xx1Var;
            this.f91514h = interfaceC74589u;
            this.f91515i = interfaceC74590v;
            this.f91516j = interfaceC53449i1;
        }

        /* renamed from: i */
        public static final Unit m75306i(InterfaceC74589u interfaceC74589u, String str, xx1 xx1Var, InterfaceC74590v interfaceC74590v) {
            C37256n.f143137a.m111428d(interfaceC74589u, new ModulePresentedEvent("product_summary_collapsible", null, null, str, null, xx1Var, 22, null));
            InterfaceC74590v.a.m234671e(interfaceC74590v, C20419a.f70158a.m59350b(str, xx1Var, "collapsible", "collapsible"), xx1Var.name(), null, 4, null);
            return Unit.f159932a;
        }

        /* renamed from: k */
        public static final Unit m75307k(InterfaceC53449i1 interfaceC53449i1) {
            interfaceC53449i1.setValue(Boolean.TRUE);
            return Unit.f159932a;
        }

        /* renamed from: h */
        public final void m75308h(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(75602316, i14, -1, "com.eg.shareduicomponents.checkout.productSummary.presentation.ui.variant.collapsible.ProductSummaryCollapsibleContainer.<anonymous> (ProductSummaryCollapsibleContainer.kt:165)");
            }
            AbstractC76863d<ProductSummaryQuery.Data> abstractC76863d = this.f91510d;
            if (abstractC76863d instanceof AbstractC76863d.Loading) {
                interfaceC3048a.mo12271u(-1470013318);
                C37257n0.m111430b(C2043r1.m7574i(C2043r1.m7573h(this.f91511e, 0.0f, 1, null), C18518c.f60317a.m48263T4(interfaceC3048a, C18518c.f60318b)), null, interfaceC3048a, 0, 2);
                interfaceC3048a.mo12262r();
            } else if (abstractC76863d instanceof AbstractC76863d.Success) {
                interfaceC3048a.mo12271u(-1469735527);
                interfaceC3048a.mo12271u(506777313);
                if (((ProductSummaryQuery.Data) ((AbstractC76863d.Success) this.f91510d).mo240752a()).getProductSummary() == null) {
                    C27716j.m82602g(this.f91512f, this.f91513g, true, interfaceC3048a, 384, 0);
                }
                interfaceC3048a.mo12262r();
                ProductSummaryQuery.ProductSummary productSummary = ((ProductSummaryQuery.Data) ((AbstractC76863d.Success) this.f91510d).mo240752a()).getProductSummary();
                if (productSummary != null) {
                    Modifier modifier = this.f91511e;
                    final InterfaceC74589u interfaceC74589u = this.f91514h;
                    final String str = this.f91512f;
                    final xx1 xx1Var = this.f91513g;
                    final InterfaceC74590v interfaceC74590v = this.f91515i;
                    final InterfaceC53449i1<Boolean> interfaceC53449i1 = this.f91516j;
                    interfaceC3048a.mo12271u(-1810777040);
                    boolean zMo12203Q = interfaceC3048a.mo12203Q(interfaceC74589u) | interfaceC3048a.mo12268t(str) | interfaceC3048a.mo12268t(xx1Var) | interfaceC3048a.mo12203Q(interfaceC74590v);
                    Object objMo12199O = interfaceC3048a.mo12199O();
                    if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                        objMo12199O = new Function0() { // from class: ep1.r
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return C25388q.c.m75306i(interfaceC74589u, str, xx1Var, interfaceC74590v);
                            }
                        };
                        interfaceC3048a.mo12187I(objMo12199O);
                    }
                    interfaceC3048a.mo12262r();
                    Modifier modifierM245677h = C78226i.m245677h(modifier, "product_summary_collapsible", false, true, (Function0) objMo12199O, 2, null);
                    interfaceC3048a.mo12271u(-1810742010);
                    Object objMo12199O2 = interfaceC3048a.mo12199O();
                    if (objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                        objMo12199O2 = new Function0() { // from class: ep1.s
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return C25388q.c.m75307k(interfaceC53449i1);
                            }
                        };
                        interfaceC3048a.mo12187I(objMo12199O2);
                    }
                    interfaceC3048a.mo12262r();
                    C25378g.m75271h(productSummary, str, modifierM245677h, xx1Var, (Function0) objMo12199O2, interfaceC3048a, 24576, 0);
                    Unit unit = Unit.f159932a;
                }
                interfaceC3048a.mo12262r();
            } else {
                if (!(abstractC76863d instanceof AbstractC76863d.Error)) {
                    interfaceC3048a.mo12271u(506770089);
                    interfaceC3048a.mo12262r();
                    throw new NoWhenBranchMatchedException();
                }
                interfaceC3048a.mo12271u(-1467738383);
                interfaceC3048a.mo12262r();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m75308h(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:126:0x02f6  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x031f  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x0346  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x0354  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x0388  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x0393  */
    /* JADX WARN: Removed duplicated region for block: B:152:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:49:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00bd  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00c6  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00c9  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x010b  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x012a  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x014f  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x016a  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x016d  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0175  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0178  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x018e  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0204  */
    /* renamed from: i */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m75291i(@org.jetbrains.annotations.NotNull final uz2.AbstractC76863d<p741xi.ProductSummaryQuery.Data> r48, @org.jetbrains.annotations.NotNull final java.lang.String r49, @org.jetbrains.annotations.NotNull final md0.xx1 r50, androidx.compose.p019ui.Modifier r51, iz2.InterfaceC35841c r52, androidx.compose.runtime.InterfaceC3048a r53, final int r54, final int r55) {
        /*
            Method dump skipped, instructions count: 934
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ep1.C25388q.m75291i(uz2.d, java.lang.String, md0.xx1, androidx.compose.ui.Modifier, iz2.c, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: j */
    public static final Unit m75292j(InterfaceC74589u interfaceC74589u, String str, xx1 xx1Var, InterfaceC74590v interfaceC74590v) {
        C37256n.f143137a.m111428d(interfaceC74589u, new ModuleFullSheetViewedEvent("product_summary_collapsible", null, null, str, xx1Var, 6, null));
        InterfaceC74590v.a.m234671e(interfaceC74590v, C20419a.f70158a.m59350b(str, xx1Var, "collapsed_full_sheet", "collapsed_full_sheet"), xx1Var.name(), null, 4, null);
        return Unit.f159932a;
    }

    /* renamed from: k */
    public static final Unit m75293k(Function0 function0) {
        function0.invoke();
        return Unit.f159932a;
    }

    /* renamed from: l */
    public static final Unit m75294l(Function0 function0) {
        function0.invoke();
        return Unit.f159932a;
    }

    /* renamed from: m */
    public static final boolean m75295m(AbstractC76863d abstractC76863d) {
        return abstractC76863d instanceof AbstractC76863d.Success;
    }

    /* renamed from: n */
    public static final Unit m75296n(AbstractC76863d abstractC76863d, String str, xx1 xx1Var, Modifier modifier, InterfaceC35841c interfaceC35841c, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m75291i(abstractC76863d, str, xx1Var, modifier, interfaceC35841c, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: o */
    public static final Unit m75297o(InterfaceC53449i1 interfaceC53449i1) {
        interfaceC53449i1.setValue(Boolean.FALSE);
        return Unit.f159932a;
    }

    /* renamed from: p */
    public static final Unit m75298p(InterfaceC35841c interfaceC35841c) {
        interfaceC35841c.invoke();
        return Unit.f159932a;
    }

    /* renamed from: q */
    public static final Unit m75299q(xx1 xx1Var, String str, InterfaceC74590v interfaceC74590v, AbstractC76863d.Error errorResponse) {
        Intrinsics.checkNotNullParameter(errorResponse, "errorResponse");
        InterfaceC74590v.a.m234671e(interfaceC74590v, C20419a.f70158a.m59349a(str, errorResponse.m240754c(), xx1Var), xx1Var.name(), null, 4, null);
        return Unit.f159932a;
    }
}
