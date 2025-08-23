package zq2;

import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2049t1;
import androidx.compose.foundation.layout.InterfaceC2006f1;
import androidx.compose.foundation.lazy.C2080b;
import androidx.compose.foundation.lazy.InterfaceC2082c;
import androidx.compose.foundation.lazy.InterfaceC2252x;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import ar2.C5118a;
import ar2.InterfaceC5119b;
import ar2.TextInputSelection;
import aw3.InterfaceC5605i0;
import aw3.InterfaceC5606j;
import br2.C6921f;
import br2.InterfaceC6925j;
import com.expediagroup.egds.components.core.composables.C18400a1;
import com.expediagroup.egds.components.core.composables.C18452r;
import com.expediagroup.egds.components.core.composables.EGDSTypographyAttributes;
import com.expediagroup.egds.tokens.C18518c;
import du3.C23268a;
import io.ably.lib.transport.Defaults;
import java.util.Iterator;
import java.util.List;
import kotlin.C53512x1;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import ma.AbstractC46506w0;
import md0.ProductShoppingCriteriaInput;
import md0.PropertySearchCriteriaInput;
import md0.ShoppingSearchCriteriaInput;
import md3.AbstractC52077e;
import okhttp3.internal.http2.Http2;
import okhttp3.internal.p482ws.WebSocketProtocol;
import okio.Segment;
import or2.AbstractC58284j;
import or2.C58282h;
import or2.SortAndFilterState;
import org.jetbrains.annotations.NotNull;
import p307i2.C33519j;
import p658v0.C76975c;
import p659v1.C77028m;
import p659v1.C77035t;
import p659v1.C77036u;
import p659v1.InterfaceC77038w;
import p813zj.ShoppingSortAndFilterField;
import p813zj.ShoppingSortAndFilterSection;
import p813zj.ShoppingSortAndFilters;
import p813zj.ShoppingTextInputField;
import p813zj.UiToolbar;
import xv3.InterfaceC84103o0;
import zq2.C88367q2;

/* compiled from: ShoppingSortAndFilters.kt */
@Metadata(m122959d1 = {"\u0000\u008c\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\u001aÑ\u0001\u0010\u001d\u001a\u00020\n2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0012\b\u0002\u0010\b\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0018\u00010\u00062\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t2/\b\u0002\u0010\u0012\u001a)\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\r\u0012\u0013\u0012\u00110\u000e¢\u0006\f\b\u000f\u0012\b\b\u0010\u0012\u0004\b\b(\u0011\u0012\u0004\u0012\u00020\n0\f2-\b\u0002\u0010\u0016\u001a'\u0012\u0004\u0012\u00020\u0007\u0012\u0013\u0012\u00110\u0013¢\u0006\f\b\u000f\u0012\b\b\u0010\u0012\u0004\b\b(\u0014\u0012\u0004\u0012\u00020\n0\fj\u0002`\u00152\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u00172\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u00192\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u001bH\u0007¢\u0006\u0004\b\u001d\u0010\u001e\u001a®\u0001\u0010&\u001a\u00020\n2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\f\u0010 \u001a\b\u0012\u0004\u0012\u00020\u001f0\u00062\u0014\b\u0002\u0010#\u001a\u000e\u0012\u0004\u0012\u00020\"\u0012\u0004\u0012\u00020\n0!2\u0014\b\u0002\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\n0!2\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t2-\b\u0002\u0010\u0016\u001a'\u0012\u0004\u0012\u00020\u0007\u0012\u0013\u0012\u00110\u0013¢\u0006\f\b\u000f\u0012\b\b\u0010\u0012\u0004\b\b(\u0014\u0012\u0004\u0012\u00020\n0\fj\u0002`\u00152\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u00172\u0006\u0010%\u001a\u00020$2\u0006\u0010\u0003\u001a\u00020\u0002H\u0001¢\u0006\u0004\b&\u0010'\u001ar\u0010-\u001a\u00020\n2\u000e\u0010*\u001a\n\u0012\u0004\u0012\u00020)\u0018\u00010(2\u0012\u0010+\u001a\u000e\u0012\u0004\u0012\u00020\"\u0012\u0004\u0012\u00020\n0!2+\u0010\u0016\u001a'\u0012\u0004\u0012\u00020\u0007\u0012\u0013\u0012\u00110\u0013¢\u0006\f\b\u000f\u0012\b\b\u0010\u0012\u0004\b\b(\u0014\u0012\u0004\u0012\u00020\n0\fj\u0002`\u00152\b\b\u0002\u0010,\u001a\u00020\u000e2\u0006\u0010%\u001a\u00020$H\u0001¢\u0006\u0004\b-\u0010.\u001aj\u00100\u001a\u00020\n2\u0012\u0010+\u001a\u000e\u0012\u0004\u0012\u00020\"\u0012\u0004\u0012\u00020\n0!2+\u0010\u0016\u001a'\u0012\u0004\u0012\u00020\u0007\u0012\u0013\u0012\u00110\u0013¢\u0006\f\b\u000f\u0012\b\b\u0010\u0012\u0004\b\b(\u0014\u0012\u0004\u0012\u00020\n0\fj\u0002`\u00152\u0006\u0010%\u001a\u00020$2\u0006\u0010/\u001a\u00020)2\b\b\u0002\u0010,\u001a\u00020\u000eH\u0001¢\u0006\u0004\b0\u00101\u001ax\u00107\u001a\u00020\n2\u0006\u00103\u001a\u0002022\u0012\u0010+\u001a\u000e\u0012\u0004\u0012\u00020\"\u0012\u0004\u0012\u00020\n0!2\u0006\u0010%\u001a\u00020$2+\u0010\u0016\u001a'\u0012\u0004\u0012\u00020\u0007\u0012\u0013\u0012\u00110\u0013¢\u0006\f\b\u000f\u0012\b\b\u0010\u0012\u0004\b\b(\u0014\u0012\u0004\u0012\u00020\n0\fj\u0002`\u00152\n\b\u0002\u00105\u001a\u0004\u0018\u0001042\n\b\u0002\u00106\u001a\u0004\u0018\u000104H\u0001¢\u0006\u0004\b7\u00108\u001a\u0019\u0010:\u001a\u00020\n2\b\u00109\u001a\u0004\u0018\u000104H\u0003¢\u0006\u0004\b:\u0010;\u001a\u000f\u0010<\u001a\u00020\nH\u0003¢\u0006\u0004\b<\u0010=¨\u0006>"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "Lmd0/ge3;", "searchCriteria", "Lzj/cb;", "sortAndFilter", "Ln0/d3;", "Lzj/wb;", "textInput", "Lkotlin/Function0;", "", "onCloseClick", "Lkotlin/Function2;", "Lma/w0;", "", "Lkotlin/ParameterName;", "name", "isDefaultSearchCriteria", "onDoneClick", "Lzq2/h;", "inputType", "Lcom/eg/shareduicomponents/sortandfilter/OnTextInputFieldClicked;", "onTextInputFieldClicked", "Lbr2/j;", "footerProvider", "Lmd0/w23;", "propertySearchCriteriaInput", "Lmd0/ty2;", "productShoppingCriteriaInput", "D", "(Landroidx/compose/ui/Modifier;Lmd0/ge3;Lzj/cb;Ln0/d3;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lbr2/j;Lmd0/w23;Lmd0/ty2;Landroidx/compose/runtime/a;II)V", "Lor2/c;", "state", "Lkotlin/Function1;", "Lar2/b;", "onFilterAction", "Lor2/h;", "viewModel", "K", "(Landroidx/compose/ui/Modifier;Ln0/d3;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function2;Lbr2/j;Lor2/h;Lmd0/ge3;Landroidx/compose/runtime/a;II)V", "", "Lzj/pa;", "sections", "action", "skipSpacing", "B", "(Ljava/util/List;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;ZLor2/h;Landroidx/compose/runtime/a;II)V", "section", "z", "(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;Lor2/h;Lzj/pa;ZLandroidx/compose/runtime/a;II)V", "Lzj/da;", "fragments", "", "mutexTitle", "textInputFieldTitle", "x", "(Lzj/da;Lkotlin/jvm/functions/Function1;Lor2/h;Lkotlin/jvm/functions/Function2;Ljava/lang/String;Ljava/lang/String;Landroidx/compose/runtime/a;II)V", "title", "s", "(Ljava/lang/String;Landroidx/compose/runtime/a;I)V", Defaults.ABLY_VERSION_PARAM, "(Landroidx/compose/runtime/a;I)V", "sort-and-filter_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: zq2.q2 */
/* loaded from: classes2.dex */
public final class C88367q2 {

    /* compiled from: ShoppingSortAndFilters.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.sortandfilter.ShoppingSortAndFiltersKt$ShoppingSortAndFilters$4$1$1", m123675f = "ShoppingSortAndFilters.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: zq2.q2$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f365684d;

        /* renamed from: e */
        public final /* synthetic */ C58282h f365685e;

        /* renamed from: f */
        public final /* synthetic */ ShoppingTextInputField f365686f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(C58282h c58282h, ShoppingTextInputField shoppingTextInputField, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f365685e = c58282h;
            this.f365686f = shoppingTextInputField;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f365685e, this.f365686f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f365684d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            this.f365685e.m182365U3().invoke(InterfaceC5119b.INSTANCE.m24122a(new TextInputSelection(this.f365686f, null, 2, null)));
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: ShoppingSortAndFilters.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.sortandfilter.ShoppingSortAndFiltersKt$ShoppingSortAndFilters$5$1", m123675f = "ShoppingSortAndFilters.kt", m123676l = {144}, m123677m = "invokeSuspend")
    /* renamed from: zq2.q2$b */
    public static final class b extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f365687d;

        /* renamed from: e */
        public final /* synthetic */ C58282h f365688e;

        /* renamed from: f */
        public final /* synthetic */ Function2<AbstractC46506w0<ShoppingSearchCriteriaInput>, Boolean, Unit> f365689f;

        /* compiled from: ShoppingSortAndFilters.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: zq2.q2$b$a */
        public static final class a<T> implements InterfaceC5606j {

            /* renamed from: d */
            public final /* synthetic */ Function2<AbstractC46506w0<ShoppingSearchCriteriaInput>, Boolean, Unit> f365690d;

            /* renamed from: e */
            public final /* synthetic */ C58282h f365691e;

            /* JADX WARN: Multi-variable type inference failed */
            public a(Function2<? super AbstractC46506w0<ShoppingSearchCriteriaInput>, ? super Boolean, Unit> function2, C58282h c58282h) {
                this.f365690d = function2;
                this.f365691e = c58282h;
            }

            @Override // aw3.InterfaceC5606j
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object emit(AbstractC46506w0<ShoppingSearchCriteriaInput> abstractC46506w0, Continuation<? super Unit> continuation) {
                this.f365690d.invoke(abstractC46506w0, Boxing.m123669a(this.f365691e.m182383n4()));
                return Unit.f159932a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public b(C58282h c58282h, Function2<? super AbstractC46506w0<ShoppingSearchCriteriaInput>, ? super Boolean, Unit> function2, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f365688e = c58282h;
            this.f365689f = function2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new b(this.f365688e, this.f365689f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f365687d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC5605i0<AbstractC46506w0<ShoppingSearchCriteriaInput>> interfaceC5605i0M182371a4 = this.f365688e.m182371a4();
                a aVar = new a(this.f365689f, this.f365688e);
                this.f365687d = 1;
                if (interfaceC5605i0M182371a4.collect(aVar, this) == objM68194g) {
                    return objM68194g;
                }
            } else {
                if (i14 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
            }
            throw new KotlinNothingValueException();
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((b) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: ShoppingSortAndFilters.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: zq2.q2$c */
    public static final class c implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC53426d3<SortAndFilterState> f365692d;

        /* renamed from: e */
        public final /* synthetic */ Function1<InterfaceC5119b, Unit> f365693e;

        /* renamed from: f */
        public final /* synthetic */ Function0<Unit> f365694f;

        /* renamed from: g */
        public final /* synthetic */ InterfaceC53449i1<Boolean> f365695g;

        /* JADX WARN: Multi-variable type inference failed */
        public c(InterfaceC53426d3<SortAndFilterState> interfaceC53426d3, Function1<? super InterfaceC5119b, Unit> function1, Function0<Unit> function0, InterfaceC53449i1<Boolean> interfaceC53449i1) {
            this.f365692d = interfaceC53426d3;
            this.f365693e = function1;
            this.f365694f = function0;
            this.f365695g = interfaceC53449i1;
        }

        /* renamed from: i */
        public static final Unit m278019i(Function1 function1, InterfaceC53449i1 interfaceC53449i1) {
            function1.invoke(InterfaceC5119b.INSTANCE.m24122a(C5118a.f27780a));
            interfaceC53449i1.setValue(Boolean.TRUE);
            return Unit.f159932a;
        }

        /* renamed from: k */
        public static final Unit m278020k(Function0 function0) {
            function0.invoke();
            return Unit.f159932a;
        }

        /* renamed from: h */
        public final void m278021h(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-596155184, i14, -1, "com.eg.shareduicomponents.sortandfilter.SortAndFiltersContent.<anonymous> (ShoppingSortAndFilters.kt:185)");
            }
            AbstractC58284j toolbar = this.f365692d.getValue().getToolbar();
            Intrinsics.m123813h(toolbar, "null cannot be cast to non-null type com.eg.shareduicomponents.sortandfilter.viewmodel.ToolbarState.Default");
            UiToolbar toolbar2 = ((AbstractC58284j.Default) toolbar).getToolbar();
            interfaceC3048a.mo12271u(-683298526);
            boolean zMo12268t = interfaceC3048a.mo12268t(this.f365693e);
            final Function1<InterfaceC5119b, Unit> function1 = this.f365693e;
            final InterfaceC53449i1<Boolean> interfaceC53449i1 = this.f365695g;
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: zq2.r2
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C88367q2.c.m278019i(function1, interfaceC53449i1);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            Function0 function0 = (Function0) objMo12199O;
            interfaceC3048a.mo12262r();
            interfaceC3048a.mo12271u(-683293013);
            boolean zMo12268t2 = interfaceC3048a.mo12268t(this.f365694f);
            final Function0<Unit> function02 = this.f365694f;
            Object objMo12199O2 = interfaceC3048a.mo12199O();
            if (zMo12268t2 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O2 = new Function0() { // from class: zq2.s2
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C88367q2.c.m278020k(function02);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O2);
            }
            interfaceC3048a.mo12262r();
            C88388u3.m278095d(toolbar2, null, function0, (Function0) objMo12199O2, interfaceC3048a, 0, 2);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m278021h(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: ShoppingSortAndFilters.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: zq2.q2$d */
    public static final class d implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC6925j f365696d;

        /* renamed from: e */
        public final /* synthetic */ ShoppingSearchCriteriaInput f365697e;

        /* renamed from: f */
        public final /* synthetic */ C58282h f365698f;

        /* renamed from: g */
        public final /* synthetic */ Function1<Boolean, Unit> f365699g;

        /* renamed from: h */
        public final /* synthetic */ InterfaceC53449i1<Boolean> f365700h;

        /* JADX WARN: Multi-variable type inference failed */
        public d(InterfaceC6925j interfaceC6925j, ShoppingSearchCriteriaInput shoppingSearchCriteriaInput, C58282h c58282h, Function1<? super Boolean, Unit> function1, InterfaceC53449i1<Boolean> interfaceC53449i1) {
            this.f365696d = interfaceC6925j;
            this.f365697e = shoppingSearchCriteriaInput;
            this.f365698f = c58282h;
            this.f365699g = function1;
            this.f365700h = interfaceC53449i1;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: h */
        public static final Unit m278023h(Function1 function1, InterfaceC53449i1 interfaceC53449i1) {
            function1.invoke(interfaceC53449i1.getValue());
            return Unit.f159932a;
        }

        /* renamed from: g */
        public final void m278024g(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1463767313, i14, -1, "com.eg.shareduicomponents.sortandfilter.SortAndFiltersContent.<anonymous> (ShoppingSortAndFilters.kt:195)");
            }
            InterfaceC6925j interfaceC6925j = this.f365696d;
            ShoppingSearchCriteriaInput shoppingSearchCriteriaInput = this.f365697e;
            C58282h c58282h = this.f365698f;
            interfaceC3048a.mo12271u(-683288510);
            boolean zMo12268t = interfaceC3048a.mo12268t(this.f365699g);
            final Function1<Boolean, Unit> function1 = this.f365699g;
            final InterfaceC53449i1<Boolean> interfaceC53449i1 = this.f365700h;
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: zq2.t2
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C88367q2.d.m278023h(function1, interfaceC53449i1);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            C6921f.m29719k(interfaceC6925j, shoppingSearchCriteriaInput, c58282h, (Function0) objMo12199O, interfaceC3048a, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m278024g(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: ShoppingSortAndFilters.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: zq2.q2$e */
    public static final class e implements Function3<InterfaceC2006f1, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC53426d3<SortAndFilterState> f365701d;

        /* renamed from: e */
        public final /* synthetic */ Function1<InterfaceC5119b, Unit> f365702e;

        /* renamed from: f */
        public final /* synthetic */ Function2<ShoppingTextInputField, AbstractC88319h, Unit> f365703f;

        /* renamed from: g */
        public final /* synthetic */ C58282h f365704g;

        /* compiled from: ShoppingSortAndFilters.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: zq2.q2$e$a */
        public static final class a implements Function4<InterfaceC2082c, Integer, InterfaceC3048a, Integer, Unit> {

            /* renamed from: d */
            public final /* synthetic */ Function1<InterfaceC5119b, Unit> f365705d;

            /* renamed from: e */
            public final /* synthetic */ Function2<ShoppingTextInputField, AbstractC88319h, Unit> f365706e;

            /* renamed from: f */
            public final /* synthetic */ C58282h f365707f;

            /* renamed from: g */
            public final /* synthetic */ InterfaceC53426d3<SortAndFilterState> f365708g;

            /* JADX WARN: Multi-variable type inference failed */
            public a(Function1<? super InterfaceC5119b, Unit> function1, Function2<? super ShoppingTextInputField, ? super AbstractC88319h, Unit> function2, C58282h c58282h, InterfaceC53426d3<SortAndFilterState> interfaceC53426d3) {
                this.f365705d = function1;
                this.f365706e = function2;
                this.f365707f = c58282h;
                this.f365708g = interfaceC53426d3;
            }

            /* renamed from: a */
            public final void m278030a(InterfaceC2082c items, int i14, InterfaceC3048a interfaceC3048a, int i15) {
                Intrinsics.checkNotNullParameter(items, "$this$items");
                if ((i15 & 48) == 0) {
                    i15 |= interfaceC3048a.mo12283y(i14) ? 32 : 16;
                }
                if ((i15 & 145) == 144 && interfaceC3048a.mo12229d()) {
                    interfaceC3048a.mo12256p();
                    return;
                }
                if (C3049b.m12463J()) {
                    C3049b.m12472S(177054374, i15, -1, "com.eg.shareduicomponents.sortandfilter.SortAndFiltersContent.<anonymous>.<anonymous>.<anonymous>.<anonymous> (ShoppingSortAndFilters.kt:215)");
                }
                C88367q2.m278015z(this.f365705d, this.f365706e, this.f365707f, this.f365708g.getValue().m182315d().get(i14), false, interfaceC3048a, 0, 16);
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }

            @Override // kotlin.jvm.functions.Function4
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2082c interfaceC2082c, Integer num, InterfaceC3048a interfaceC3048a, Integer num2) {
                m278030a(interfaceC2082c, num.intValue(), interfaceC3048a, num2.intValue());
                return Unit.f159932a;
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public e(InterfaceC53426d3<SortAndFilterState> interfaceC53426d3, Function1<? super InterfaceC5119b, Unit> function1, Function2<? super ShoppingTextInputField, ? super AbstractC88319h, Unit> function2, C58282h c58282h) {
            this.f365701d = interfaceC53426d3;
            this.f365702e = function1;
            this.f365703f = function2;
            this.f365704g = c58282h;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: i */
        public static final Unit m278027i(InterfaceC77038w semantics) {
            Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
            C77035t.m241600E0(semantics, 0.0f);
            return Unit.f159932a;
        }

        /* renamed from: k */
        public static final Unit m278028k(InterfaceC53426d3 interfaceC53426d3, Function1 function1, Function2 function2, C58282h c58282h, InterfaceC2252x LazyColumn) {
            Intrinsics.checkNotNullParameter(LazyColumn, "$this$LazyColumn");
            InterfaceC2252x.m8446e(LazyColumn, ((SortAndFilterState) interfaceC53426d3.getValue()).m182315d().size(), null, null, C76975c.m241306c(177054374, true, new a(function1, function2, c58282h, interfaceC53426d3)), 6, null);
            return Unit.f159932a;
        }

        /* renamed from: h */
        public final void m278029h(InterfaceC2006f1 it, InterfaceC3048a interfaceC3048a, int i14) {
            int i15;
            Intrinsics.checkNotNullParameter(it, "it");
            if ((i14 & 6) == 0) {
                i15 = (interfaceC3048a.mo12268t(it) ? 4 : 2) | i14;
            } else {
                i15 = i14;
            }
            if ((i15 & 19) == 18 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1724447991, i15, -1, "com.eg.shareduicomponents.sortandfilter.SortAndFiltersContent.<anonymous> (ShoppingSortAndFilters.kt:203)");
            }
            Modifier modifierM15206a = C3519q2.m15206a(Modifier.INSTANCE, "sortAndFilter");
            interfaceC3048a.mo12271u(-683277904);
            Object objMo12199O = interfaceC3048a.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion.m12453a()) {
                objMo12199O = new Function1() { // from class: zq2.u2
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C88367q2.e.m278027i((InterfaceC77038w) obj);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            Modifier modifierM241498f = C77028m.m241498f(modifierM15206a, false, (Function1) objMo12199O, 1, null);
            float top = it.getTop();
            C18518c c18518c = C18518c.f60317a;
            int i16 = C18518c.f60318b;
            Modifier modifierM7351n = C1998d1.m7351n(modifierM241498f, c18518c.m48144E5(interfaceC3048a, i16), top, c18518c.m48144E5(interfaceC3048a, i16), c18518c.m48493w5(interfaceC3048a, i16));
            interfaceC3048a.mo12271u(-683268626);
            boolean zMo12268t = interfaceC3048a.mo12268t(this.f365701d) | interfaceC3048a.mo12268t(this.f365702e) | interfaceC3048a.mo12268t(this.f365703f) | interfaceC3048a.mo12203Q(this.f365704g);
            final InterfaceC53426d3<SortAndFilterState> interfaceC53426d3 = this.f365701d;
            final Function1<InterfaceC5119b, Unit> function1 = this.f365702e;
            final Function2<ShoppingTextInputField, AbstractC88319h, Unit> function2 = this.f365703f;
            final C58282h c58282h = this.f365704g;
            Object objMo12199O2 = interfaceC3048a.mo12199O();
            if (zMo12268t || objMo12199O2 == companion.m12453a()) {
                objMo12199O2 = new Function1() { // from class: zq2.v2
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C88367q2.e.m278028k(interfaceC53426d3, function1, function2, c58282h, (InterfaceC2252x) obj);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O2);
            }
            interfaceC3048a.mo12262r();
            C2080b.m7739a(modifierM7351n, null, null, false, null, null, null, false, (Function1) objMo12199O2, interfaceC3048a, 0, 254);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2006f1 interfaceC2006f1, InterfaceC3048a interfaceC3048a, Integer num) {
            m278029h(interfaceC2006f1, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* renamed from: A */
    public static final Unit m277973A(Function1 function1, Function2 function2, C58282h c58282h, ShoppingSortAndFilterSection shoppingSortAndFilterSection, boolean z14, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m278015z(function1, function2, c58282h, shoppingSortAndFilterSection, z14, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: B */
    public static final void m277974B(final List<ShoppingSortAndFilterSection> list, @NotNull final Function1<? super InterfaceC5119b, Unit> action, @NotNull final Function2<? super ShoppingTextInputField, ? super AbstractC88319h, Unit> onTextInputFieldClicked, boolean z14, @NotNull final C58282h viewModel, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        int i16;
        final boolean z15;
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(onTextInputFieldClicked, "onTextInputFieldClicked");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1770476200);
        if ((i15 & 1) != 0) {
            i16 = i14 | 6;
        } else if ((i14 & 6) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12203Q(list) ? 4 : 2) | i14;
        } else {
            i16 = i14;
        }
        if ((i15 & 2) != 0) {
            i16 |= 48;
        } else if ((i14 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(action) ? 32 : 16;
        }
        if ((i15 & 4) != 0) {
            i16 |= 384;
        } else if ((i14 & 384) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(onTextInputFieldClicked) ? 256 : 128;
        }
        int i17 = i15 & 8;
        if (i17 != 0) {
            i16 |= 3072;
        } else if ((i14 & 3072) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12274v(z14) ? 2048 : 1024;
        }
        if ((i15 & 16) != 0) {
            i16 |= 24576;
        } else if ((i14 & 24576) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(viewModel) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        int i18 = i16;
        if ((i18 & 9363) == 9362 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            z15 = z14;
        } else {
            z15 = i17 != 0 ? false : z14;
            if (C3049b.m12463J()) {
                C3049b.m12472S(1770476200, i18, -1, "com.eg.shareduicomponents.sortandfilter.ShoppingSortAndFilterSections (ShoppingSortAndFilters.kt:234)");
            }
            interfaceC3048aMo12172C.mo12271u(393767641);
            if (!z15) {
                C2049t1.m7612a(C2043r1.m7574i(Modifier.INSTANCE, C18518c.f60317a.m48144E5(interfaceC3048aMo12172C, C18518c.f60318b)), interfaceC3048aMo12172C, 0);
            }
            interfaceC3048aMo12172C.mo12262r();
            if (list != null) {
                Iterator<T> it = list.iterator();
                while (it.hasNext()) {
                    m278015z(action, onTextInputFieldClicked, viewModel, (ShoppingSortAndFilterSection) it.next(), z15, interfaceC3048aMo12172C, ((i18 >> 3) & WebSocketProtocol.PAYLOAD_SHORT) | ((i18 >> 6) & 896) | (57344 & (i18 << 3)), 0);
                }
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: zq2.g2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C88367q2.m277975C(list, action, onTextInputFieldClicked, z15, viewModel, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: C */
    public static final Unit m277975C(List list, Function1 function1, Function2 function2, boolean z14, C58282h c58282h, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m277974B(list, function1, function2, z14, c58282h, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0127  */
    /* JADX WARN: Removed duplicated region for block: B:102:0x012e  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x014f  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x0169  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x016b  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x0170  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x0174  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0177  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x017b  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x019d  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x01a1  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x01c3  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x01e5  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x01e9  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x01ec  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x01f0  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x01f2  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x01f6  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x01f8  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x0200  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x0215  */
    /* JADX WARN: Removed duplicated region for block: B:182:0x02fb  */
    /* JADX WARN: Removed duplicated region for block: B:183:0x0302  */
    /* JADX WARN: Removed duplicated region for block: B:185:0x0306  */
    /* JADX WARN: Removed duplicated region for block: B:186:0x030e  */
    /* JADX WARN: Removed duplicated region for block: B:189:0x0317  */
    /* JADX WARN: Removed duplicated region for block: B:190:0x031a  */
    /* JADX WARN: Removed duplicated region for block: B:200:0x0363  */
    /* JADX WARN: Removed duplicated region for block: B:201:0x0366  */
    /* JADX WARN: Removed duplicated region for block: B:208:0x037a  */
    /* JADX WARN: Removed duplicated region for block: B:213:0x03ae  */
    /* JADX WARN: Removed duplicated region for block: B:218:0x03d3  */
    /* JADX WARN: Removed duplicated region for block: B:221:0x0404  */
    /* JADX WARN: Removed duplicated region for block: B:225:0x041a  */
    /* JADX WARN: Removed duplicated region for block: B:229:0x0430  */
    /* JADX WARN: Removed duplicated region for block: B:231:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00c3  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00c8  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00e1 A[PHI: r18
  0x00e1: PHI (r18v22 int) = (r18v4 int), (r18v10 int), (r18v11 int) binds: [B:76:0x00df, B:86:0x00fc, B:85:0x00f9] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00e4  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0105  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x010c  */
    /* renamed from: D */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m277976D(androidx.compose.p019ui.Modifier r32, @org.jetbrains.annotations.NotNull final md0.ShoppingSearchCriteriaInput r33, @org.jetbrains.annotations.NotNull p813zj.ShoppingSortAndFilters r34, kotlin.InterfaceC53426d3<p813zj.ShoppingTextInputField> r35, kotlin.jvm.functions.Function0<kotlin.Unit> r36, kotlin.jvm.functions.Function2<? super ma.AbstractC46506w0<md0.ShoppingSearchCriteriaInput>, ? super java.lang.Boolean, kotlin.Unit> r37, kotlin.jvm.functions.Function2<? super p813zj.ShoppingTextInputField, ? super zq2.AbstractC88319h, kotlin.Unit> r38, br2.InterfaceC6925j r39, md0.PropertySearchCriteriaInput r40, md0.ProductShoppingCriteriaInput r41, androidx.compose.runtime.InterfaceC3048a r42, final int r43, final int r44) {
        /*
            Method dump skipped, instructions count: 1078
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: zq2.C88367q2.m277976D(androidx.compose.ui.Modifier, md0.ge3, zj.cb, n0.d3, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function2, kotlin.jvm.functions.Function2, br2.j, md0.w23, md0.ty2, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: E */
    public static final Unit m277977E() {
        return Unit.f159932a;
    }

    /* renamed from: F */
    public static final Unit m277978F(C58282h c58282h, InterfaceC5119b it) {
        Intrinsics.checkNotNullParameter(it, "it");
        c58282h.m182365U3().invoke(it);
        return Unit.f159932a;
    }

    /* renamed from: G */
    public static final Unit m277979G(C58282h c58282h, boolean z14) {
        C58282h.m182332L4(c58282h, false, z14, 1, null);
        return Unit.f159932a;
    }

    /* renamed from: H */
    public static final Unit m277980H(Modifier modifier, ShoppingSearchCriteriaInput shoppingSearchCriteriaInput, ShoppingSortAndFilters shoppingSortAndFilters, InterfaceC53426d3 interfaceC53426d3, Function0 function0, Function2 function2, Function2 function22, InterfaceC6925j interfaceC6925j, PropertySearchCriteriaInput propertySearchCriteriaInput, ProductShoppingCriteriaInput productShoppingCriteriaInput, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m277976D(modifier, shoppingSearchCriteriaInput, shoppingSortAndFilters, interfaceC53426d3, function0, function2, function22, interfaceC6925j, propertySearchCriteriaInput, productShoppingCriteriaInput, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: I */
    public static final Unit m277981I(AbstractC46506w0 abstractC46506w0, boolean z14) {
        Intrinsics.checkNotNullParameter(abstractC46506w0, "<unused var>");
        return Unit.f159932a;
    }

    /* renamed from: J */
    public static final Unit m277982J(ShoppingTextInputField shoppingTextInputField, AbstractC88319h abstractC88319h) {
        Intrinsics.checkNotNullParameter(shoppingTextInputField, "<unused var>");
        Intrinsics.checkNotNullParameter(abstractC88319h, "<unused var>");
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0129  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x013f  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x0141  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x0144  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x0147  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0167  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x016a  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x018b  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x018e  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x01af  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x01b2  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x01d3  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x01d7  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x01d9  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x01e1  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x01fc  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x021c  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x0290  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x02a0  */
    /* JADX WARN: Removed duplicated region for block: B:151:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00d0 A[PHI: r20
  0x00d0: PHI (r20v12 int) = (r20v0 int), (r20v6 int), (r20v7 int) binds: [B:67:0x00ce, B:77:0x00eb, B:76:0x00e8] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00d3  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00f4  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00f7  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x010d  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0110  */
    /* renamed from: K */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m277983K(androidx.compose.p019ui.Modifier r39, @org.jetbrains.annotations.NotNull final kotlin.InterfaceC53426d3<or2.SortAndFilterState> r40, kotlin.jvm.functions.Function1<? super ar2.InterfaceC5119b, kotlin.Unit> r41, kotlin.jvm.functions.Function1<? super java.lang.Boolean, kotlin.Unit> r42, kotlin.jvm.functions.Function0<kotlin.Unit> r43, kotlin.jvm.functions.Function2<? super p813zj.ShoppingTextInputField, ? super zq2.AbstractC88319h, kotlin.Unit> r44, br2.InterfaceC6925j r45, @org.jetbrains.annotations.NotNull final or2.C58282h r46, @org.jetbrains.annotations.NotNull final md0.ShoppingSearchCriteriaInput r47, androidx.compose.runtime.InterfaceC3048a r48, final int r49, final int r50) {
        /*
            Method dump skipped, instructions count: 685
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: zq2.C88367q2.m277983K(androidx.compose.ui.Modifier, n0.d3, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function2, br2.j, or2.h, md0.ge3, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: L */
    public static final Unit m277984L(InterfaceC5119b it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }

    /* renamed from: M */
    public static final Unit m277985M(boolean z14) {
        return Unit.f159932a;
    }

    /* renamed from: N */
    public static final Unit m277986N() {
        return Unit.f159932a;
    }

    /* renamed from: O */
    public static final Unit m277987O(ShoppingTextInputField shoppingTextInputField, AbstractC88319h abstractC88319h) {
        Intrinsics.checkNotNullParameter(shoppingTextInputField, "<unused var>");
        Intrinsics.checkNotNullParameter(abstractC88319h, "<unused var>");
        return Unit.f159932a;
    }

    /* renamed from: P */
    public static final Unit m277988P(InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77036u.m241678a(semantics, true);
        C77035t.m241598D0(semantics, true);
        return Unit.f159932a;
    }

    /* renamed from: Q */
    public static final Unit m277989Q(Modifier modifier, InterfaceC53426d3 interfaceC53426d3, Function1 function1, Function1 function12, Function0 function0, Function2 function2, InterfaceC6925j interfaceC6925j, C58282h c58282h, ShoppingSearchCriteriaInput shoppingSearchCriteriaInput, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m277983K(modifier, interfaceC53426d3, function1, function12, function0, function2, interfaceC6925j, c58282h, shoppingSearchCriteriaInput, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: s */
    public static final void m278008s(final String str, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048a2;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-2140151595);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(str) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-2140151595, i15, -1, "com.eg.shareduicomponents.sortandfilter.SectionTitle (ShoppingSortAndFilters.kt:341)");
            }
            if (str == null || str.length() == 0) {
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
                InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
                if (interfaceC53450i2Mo12181F != null) {
                    interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: zq2.d2
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return C88367q2.m278009t(str, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                        }
                    });
                    return;
                }
                return;
            }
            interfaceC3048a2 = interfaceC3048aMo12172C;
            C18400a1.m45685a(null, new EGDSTypographyAttributes(str, null, true, null, C33519j.m99518h(C33519j.INSTANCE.m99530f()), 0, 42, null), AbstractC52077e.g.f208213b, interfaceC3048a2, (EGDSTypographyAttributes.f58720g << 3) | (AbstractC52077e.g.f208222k << 6), 1);
            C2049t1.m7612a(C2043r1.m7574i(Modifier.INSTANCE, C18518c.f60317a.m48120B5(interfaceC3048a2, C18518c.f60318b)), interfaceC3048a2, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F2 = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F2 != null) {
            interfaceC53450i2Mo12181F2.mo12535a(new Function2() { // from class: zq2.e2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C88367q2.m278010u(str, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: t */
    public static final Unit m278009t(String str, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m278008s(str, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: u */
    public static final Unit m278010u(String str, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m278008s(str, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: v */
    public static final void m278011v(InterfaceC3048a interfaceC3048a, final int i14) {
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1813767474);
        if (i14 == 0 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1813767474, i14, -1, "com.eg.shareduicomponents.sortandfilter.Separator (ShoppingSortAndFilters.kt:355)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            C18518c c18518c = C18518c.f60317a;
            int i15 = C18518c.f60318b;
            C2049t1.m7612a(C2043r1.m7574i(companion, c18518c.m48144E5(interfaceC3048aMo12172C, i15)), interfaceC3048aMo12172C, 0);
            C18452r.m46347a(companion, interfaceC3048aMo12172C, 6);
            C2049t1.m7612a(C2043r1.m7574i(companion, c18518c.m48144E5(interfaceC3048aMo12172C, i15)), interfaceC3048aMo12172C, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: zq2.f2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C88367q2.m278012w(i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: w */
    public static final Unit m278012w(int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m278011v(interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:103:0x0192  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x01b0  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x01cc  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x01e3  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x01f4  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x01ff  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x020a  */
    /* JADX WARN: Removed duplicated region for block: B:128:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:56:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00c8  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00cd  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x00ea  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0108  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0125  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0127  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x014f  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0151  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0174  */
    /* renamed from: x */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m278013x(@org.jetbrains.annotations.NotNull final p813zj.ShoppingSortAndFilterField r12, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super ar2.InterfaceC5119b, kotlin.Unit> r13, @org.jetbrains.annotations.NotNull final or2.C58282h r14, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function2<? super p813zj.ShoppingTextInputField, ? super zq2.AbstractC88319h, kotlin.Unit> r15, java.lang.String r16, java.lang.String r17, androidx.compose.runtime.InterfaceC3048a r18, final int r19, final int r20) {
        /*
            Method dump skipped, instructions count: 539
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: zq2.C88367q2.m278013x(zj.da, kotlin.jvm.functions.Function1, or2.h, kotlin.jvm.functions.Function2, java.lang.String, java.lang.String, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: y */
    public static final Unit m278014y(ShoppingSortAndFilterField shoppingSortAndFilterField, Function1 function1, C58282h c58282h, Function2 function2, String str, String str2, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m278013x(shoppingSortAndFilterField, function1, c58282h, function2, str, str2, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:104:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00e4  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x018c  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0196  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x01a0  */
    /* renamed from: z */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m278015z(@org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super ar2.InterfaceC5119b, kotlin.Unit> r20, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function2<? super p813zj.ShoppingTextInputField, ? super zq2.AbstractC88319h, kotlin.Unit> r21, @org.jetbrains.annotations.NotNull final or2.C58282h r22, @org.jetbrains.annotations.NotNull final p813zj.ShoppingSortAndFilterSection r23, boolean r24, androidx.compose.runtime.InterfaceC3048a r25, final int r26, final int r27) {
        /*
            Method dump skipped, instructions count: 435
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: zq2.C88367q2.m278015z(kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function2, or2.h, zj.pa, boolean, androidx.compose.runtime.a, int, int):void");
    }
}
