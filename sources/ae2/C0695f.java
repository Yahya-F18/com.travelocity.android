package ae2;

import ae2.C0695f;
import ae2.InterfaceC0701h;
import androidx.compose.p019ui.Modifier;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import br2.InterfaceC6925j;
import cd2.AbstractC7918j1;
import du3.C23268a;
import kotlin.C53512x1;
import kotlin.InterfaceC53426d3;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import le2.C43724m;
import ma.AbstractC46506w0;
import md0.ProductShoppingCriteriaInput;
import md0.PropertySearchCriteriaInput;
import md0.ShoppingSearchCriteriaInput;
import td2.LodgingPropertiesInputState;
import xv3.InterfaceC84103o0;

/* compiled from: PropertyDynamicMap.kt */
@Metadata(m122959d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a§\u0001\u0010\u0016\u001a\u00020\t2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\u0014\b\u0002\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u00072\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\r2\b\b\u0002\u0010\u0010\u001a\u00020\u000f2\u0014\b\u0002\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\t0\u00072\u0012\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\t0\u00072\u0016\b\u0002\u0010\u0015\u001a\u0010\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\t\u0018\u00010\u0007H\u0007¢\u0006\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "Ln0/d3;", "Ltd2/b;", "inputParamsState", "Lbr2/j;", "sortAndFilterFooterProvider", "Lkotlin/Function1;", "", "", "onError", "Lae2/x0;", "propertyMapConfiguration", "Lae2/j1;", "mapListViewModel", "", "mergeDescendants", "", "markerClickedCallback", "Lae2/h;", "mapInteraction", "propertyQuickFilterBar", "d", "(Landroidx/compose/ui/Modifier;Ln0/d3;Lbr2/j;Lkotlin/jvm/functions/Function3;Lae2/x0;Lae2/j1;ZLkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/a;II)V", "lodging_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: ae2.f */
/* loaded from: classes19.dex */
public final class C0695f {

    /* compiled from: PropertyDynamicMap.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.lodging.propertyListing.map.PropertyDynamicMapKt$PropertyDynamicMap$4$1", m123675f = "PropertyDynamicMap.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: ae2.f$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f3339d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC53426d3<LodgingPropertiesInputState> f3340e;

        /* renamed from: f */
        public final /* synthetic */ C0709j1 f3341f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(InterfaceC53426d3<LodgingPropertiesInputState> interfaceC53426d3, C0709j1 c0709j1, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f3340e = interfaceC53426d3;
            this.f3341f = c0709j1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f3340e, this.f3341f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            AbstractC46506w0<ShoppingSearchCriteriaInput> abstractC46506w0M161537d;
            AbstractC46506w0<ShoppingSearchCriteriaInput> abstractC46506w0M158845d;
            C23268a.m68194g();
            if (this.f3339d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            PropertySearchCriteriaInput propertySearchCriteria = this.f3340e.getValue().getPropertySearchCriteria();
            ShoppingSearchCriteriaInput shoppingSearchCriteriaInputM146515a = null;
            this.f3341f.m2250S4(propertySearchCriteria != null ? propertySearchCriteria.getPrimary() : null);
            ProductShoppingCriteriaInput productShoppingCriteriaInput = this.f3340e.getValue().getProductShoppingCriteriaInput();
            this.f3341f.m2252T4((productShoppingCriteriaInput == null || (abstractC46506w0M158845d = productShoppingCriteriaInput.m158845d()) == null) ? null : abstractC46506w0M158845d.m146515a());
            if (this.f3341f.getSecondaryShoppingSearchCriteria() == null) {
                PropertySearchCriteriaInput propertySearchCriteria2 = this.f3340e.getValue().getPropertySearchCriteria();
                if (propertySearchCriteria2 != null && (abstractC46506w0M161537d = propertySearchCriteria2.m161537d()) != null) {
                    shoppingSearchCriteriaInputM146515a = abstractC46506w0M161537d.m146515a();
                }
                this.f3341f.m2252T4(shoppingSearchCriteriaInputM146515a);
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: PropertyDynamicMap.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.lodging.propertyListing.map.PropertyDynamicMapKt$PropertyDynamicMap$5$1", m123675f = "PropertyDynamicMap.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: ae2.f$b */
    public static final class b extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f3342d;

        /* renamed from: e */
        public final /* synthetic */ C0709j1 f3343e;

        /* renamed from: f */
        public final /* synthetic */ String f3344f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(C0709j1 c0709j1, String str, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f3343e = c0709j1;
            this.f3344f = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new b(this.f3343e, this.f3344f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f3342d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            this.f3343e.m2248R4(this.f3344f);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((b) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: PropertyDynamicMap.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: ae2.f$c */
    public static final class c implements Function3<C0709j1, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ C0709j1 f3345d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC6925j f3346e;

        /* renamed from: f */
        public final /* synthetic */ Function1<InterfaceC0701h, Unit> f3347f;

        /* renamed from: g */
        public final /* synthetic */ PropertySearchCriteriaInput f3348g;

        /* renamed from: h */
        public final /* synthetic */ ProductShoppingCriteriaInput f3349h;

        /* JADX WARN: Multi-variable type inference failed */
        public c(C0709j1 c0709j1, InterfaceC6925j interfaceC6925j, Function1<? super InterfaceC0701h, Unit> function1, PropertySearchCriteriaInput propertySearchCriteriaInput, ProductShoppingCriteriaInput productShoppingCriteriaInput) {
            this.f3345d = c0709j1;
            this.f3346e = interfaceC6925j;
            this.f3347f = function1;
            this.f3348g = propertySearchCriteriaInput;
            this.f3349h = productShoppingCriteriaInput;
        }

        /* renamed from: h */
        public static final Unit m2177h(Function1 function1, AbstractC7918j1 it) {
            Intrinsics.checkNotNullParameter(it, "it");
            function1.invoke(new InterfaceC0701h.CardInteraction(it));
            return Unit.f159932a;
        }

        /* renamed from: g */
        public final void m2178g(C0709j1 it, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(it, "it");
            if ((i14 & 17) == 16 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(670079397, i14, -1, "com.eg.shareduicomponents.lodging.propertyListing.map.PropertyDynamicMap.<anonymous> (PropertyDynamicMap.kt:78)");
            }
            ShoppingSearchCriteriaInput shoppingSearchCriteriaInputM2257W3 = this.f3345d.getSecondaryShoppingSearchCriteria();
            InterfaceC6925j interfaceC6925j = this.f3346e;
            interfaceC3048a.mo12271u(173557673);
            boolean zMo12268t = interfaceC3048a.mo12268t(this.f3347f);
            final Function1<InterfaceC0701h, Unit> function1 = this.f3347f;
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: ae2.g
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C0695f.c.m2177h(function1, (AbstractC7918j1) obj);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            C43724m.m137249o(shoppingSearchCriteriaInputM2257W3, interfaceC6925j, (Function1) objMo12199O, this.f3345d, this.f3347f, true, false, null, this.f3348g, this.f3349h, interfaceC3048a, 196608, 192);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(C0709j1 c0709j1, InterfaceC3048a interfaceC3048a, Integer num) {
            m2178g(c0709j1, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0126  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x0145  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x015b  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x015d  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x0162  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x0167  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x0169  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x016c  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0175  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x017a  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x017d  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x0181  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x01a3  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x01a7  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x01aa  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x01b2  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x01bd  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x01c4  */
    /* JADX WARN: Removed duplicated region for block: B:218:0x03e1  */
    /* JADX WARN: Removed duplicated region for block: B:222:0x03fa  */
    /* JADX WARN: Removed duplicated region for block: B:225:0x0403  */
    /* JADX WARN: Removed duplicated region for block: B:227:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:228:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00b0  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00c6  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00e4  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00eb  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0106  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0109  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x011f  */
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m2172d(androidx.compose.p019ui.Modifier r49, final kotlin.InterfaceC53426d3<td2.LodgingPropertiesInputState> r50, br2.InterfaceC6925j r51, kotlin.jvm.functions.Function3<? super java.lang.Throwable, ? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r52, @org.jetbrains.annotations.NotNull final ae2.PropertyMapConfiguration r53, @org.jetbrains.annotations.NotNull final ae2.C0709j1 r54, boolean r55, kotlin.jvm.functions.Function1<? super java.lang.Integer, kotlin.Unit> r56, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super ae2.InterfaceC0701h, kotlin.Unit> r57, kotlin.jvm.functions.Function3<? super ae2.C0709j1, ? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r58, androidx.compose.runtime.InterfaceC3048a r59, final int r60, final int r61) {
        /*
            Method dump skipped, instructions count: 1054
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ae2.C0695f.m2172d(androidx.compose.ui.Modifier, n0.d3, br2.j, kotlin.jvm.functions.Function3, ae2.x0, ae2.j1, boolean, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function3, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: e */
    public static final Unit m2173e(int i14) {
        return Unit.f159932a;
    }

    /* renamed from: f */
    public static final Unit m2174f(Modifier modifier, InterfaceC53426d3 interfaceC53426d3, InterfaceC6925j interfaceC6925j, Function3 function3, PropertyMapConfiguration c0741x0, C0709j1 c0709j1, boolean z14, Function1 function1, Function1 function12, Function3 function32, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m2172d(modifier, interfaceC53426d3, interfaceC6925j, function3, c0741x0, c0709j1, z14, function1, function12, function32, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: g */
    public static final Unit m2175g(Modifier modifier, InterfaceC53426d3 interfaceC53426d3, InterfaceC6925j interfaceC6925j, Function3 function3, PropertyMapConfiguration c0741x0, C0709j1 c0709j1, boolean z14, Function1 function1, Function1 function12, Function3 function32, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m2172d(modifier, interfaceC53426d3, interfaceC6925j, function3, c0741x0, c0709j1, z14, function1, function12, function32, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }
}
