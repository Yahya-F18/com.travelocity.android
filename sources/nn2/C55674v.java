package nn2;

import androidx.compose.foundation.C1882e;
import androidx.compose.foundation.FocusableKt;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2024l;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.layout.C2049t1;
import androidx.compose.foundation.layout.InterfaceC2039q;
import androidx.compose.foundation.lazy.C2079a0;
import androidx.compose.foundation.lazy.C2080b;
import androidx.compose.foundation.lazy.InterfaceC2082c;
import androidx.compose.foundation.lazy.InterfaceC2252x;
import androidx.compose.foundation.lazy.LazyListState;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.focus.C3143y;
import androidx.compose.p019ui.focus.C3144z;
import androidx.compose.p019ui.focus.InterfaceC3127m;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3448c1;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expediagroup.egds.components.core.composables.C18424f;
import com.expediagroup.egds.components.core.composables.EGDSButtonKt;
import com.expediagroup.egds.tokens.C18516a;
import com.expediagroup.egds.tokens.C18518c;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStatePropertyMutation;
import du3.C23268a;
import gb3.C29279h;
import java.util.List;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.C90423g0;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import ln2.AbstractC44426a;
import ln2.ProductTravelerSelectorUiState;
import ln2.TravelerValidationError;
import nd3.AbstractC54976y;
import nd3.EnumC54971t;
import nd3.EnumC54973v;
import okhttp3.internal.http2.Http2;
import okhttp3.internal.p482ws.WebSocketProtocol;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import p607t1.C71327f;
import p658v0.C76975c;
import q10.EGDSRoomsTravelerSelectorFragment;
import sb3.EGDSErrorSummaryAttributes;
import vx3.C78546a;
import xb3.AbstractC82441k;
import xb3.EGDSButtonAttributes;
import xb3.EnumC82438h;
import xv3.InterfaceC84103o0;

/* compiled from: ProductTravelerRoomSelector.kt */
@Metadata(m122959d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\u001a5\u0010\b\u001a\u00020\u00062\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004H\u0001¢\u0006\u0004\b\b\u0010\t\u001a+\u0010\f\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\n2\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004H\u0001¢\u0006\u0004\b\f\u0010\r\u001aK\u0010\u0016\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u00142\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004H\u0001¢\u0006\u0004\b\u0016\u0010\u0017\u001a5\u0010\u0018\u001a\u00020\u00062\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u000b\u001a\u00020\n2\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004H\u0001¢\u0006\u0004\b\u0018\u0010\u0019\u001a=\u0010\u001b\u001a\u00020\u00062\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u001a\u001a\u00020\u00102\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004H\u0001¢\u0006\u0004\b\u001b\u0010\u001c\u001a\u0013\u0010\u001d\u001a\u00020\u0006*\u00020\u0010H\u0000¢\u0006\u0004\b\u001d\u0010\u001e¨\u0006\u001f"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "Lln2/b;", "travelerSelectorState", "Lkotlin/Function1;", "Lln2/a;", "", "onAction", "t", "(Landroidx/compose/ui/Modifier;Lln2/b;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "Lq10/s;", "travelerSelector", "k", "(Lq10/s;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "Lln2/c;", "validationError", "Landroidx/compose/ui/focus/y;", "accessibilityFocusRequester", "", "addButtonFocusRequest", "Landroidx/compose/foundation/lazy/LazyListState;", "listState", "q", "(Lq10/s;Lln2/c;Landroidx/compose/ui/focus/y;ZLandroidx/compose/foundation/lazy/LazyListState;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "w", "(Landroidx/compose/ui/Modifier;Lq10/s;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "focusRequester", "n", "(Landroidx/compose/ui/Modifier;Lq10/s;Landroidx/compose/ui/focus/y;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "z", "(Landroidx/compose/ui/focus/y;)V", "product_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: nn2.v */
/* loaded from: classes2.dex */
public final class C55674v {

    /* compiled from: ProductTravelerRoomSelector.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: nn2.v$a */
    public static final class a implements Function3<InterfaceC2082c, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ TravelerValidationError f220682d;

        /* renamed from: e */
        public final /* synthetic */ C3143y f220683e;

        public a(TravelerValidationError travelerValidationError, C3143y c3143y) {
            this.f220682d = travelerValidationError;
            this.f220683e = c3143y;
        }

        /* renamed from: a */
        public final void m173643a(InterfaceC2082c item, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(item, "$this$item");
            if ((i14 & 17) == 16 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(947020739, i14, -1, "com.eg.shareduicomponents.product.selector.ui.ProductTravelerRoomSelections.<anonymous>.<anonymous>.<anonymous>.<anonymous> (ProductTravelerRoomSelector.kt:129)");
            }
            String errorMessage = this.f220682d.getErrorMessage();
            if (this.f220682d.getShowValidationError() && errorMessage != null) {
                C18424f.m45871b(new EGDSErrorSummaryAttributes(errorMessage, null, 2, null), C3519q2.m15206a(FocusableKt.m6657c(C3144z.m13102a(C1998d1.m7352o(Modifier.INSTANCE, 0.0f, 0.0f, 0.0f, C18518c.f60317a.m48112A5(interfaceC3048a, C18518c.f60318b), 7, null), this.f220683e), false, null, 3, null), "ProductTravelerRoomSelectorErrorSummary"), interfaceC3048a, 0, 0);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2082c interfaceC2082c, InterfaceC3048a interfaceC3048a, Integer num) {
            m173643a(interfaceC2082c, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: ProductTravelerRoomSelector.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: nn2.v$b */
    public static final class b implements Function3<InterfaceC2082c, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ EGDSRoomsTravelerSelectorFragment f220684d;

        /* renamed from: e */
        public final /* synthetic */ C3143y f220685e;

        /* renamed from: f */
        public final /* synthetic */ Function1<AbstractC44426a, Unit> f220686f;

        /* JADX WARN: Multi-variable type inference failed */
        public b(EGDSRoomsTravelerSelectorFragment eGDSRoomsTravelerSelectorFragment, C3143y c3143y, Function1<? super AbstractC44426a, Unit> function1) {
            this.f220684d = eGDSRoomsTravelerSelectorFragment;
            this.f220685e = c3143y;
            this.f220686f = function1;
        }

        /* renamed from: a */
        public final void m173644a(InterfaceC2082c item, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(item, "$this$item");
            if ((i14 & 17) == 16 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-351918726, i14, -1, "com.eg.shareduicomponents.product.selector.ui.ProductTravelerRoomSelections.<anonymous>.<anonymous>.<anonymous>.<anonymous> (ProductTravelerRoomSelector.kt:151)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            C2049t1.m7612a(C2043r1.m7574i(companion, C18518c.f60317a.m48120B5(interfaceC3048a, C18518c.f60318b)), interfaceC3048a, 0);
            C55674v.m173630n(C2043r1.m7574i(C2043r1.m7573h(companion, 0.0f, 1, null), C71327f.m223050a(EnumC82438h.f340253g.getDimens().getHeight(), interfaceC3048a, 0)), this.f220684d, this.f220685e, this.f220686f, interfaceC3048a, 384, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2082c interfaceC2082c, InterfaceC3048a interfaceC3048a, Integer num) {
            m173644a(interfaceC2082c, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: ProductTravelerRoomSelector.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.product.selector.ui.ProductTravelerRoomSelectorKt$ProductTravelerRoomSelections$1$2$1", m123675f = "ProductTravelerRoomSelector.kt", m123676l = {166}, m123677m = "invokeSuspend")
    /* renamed from: nn2.v$c */
    public static final class c extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f220687d;

        /* renamed from: e */
        public final /* synthetic */ boolean f220688e;

        /* renamed from: f */
        public final /* synthetic */ LazyListState f220689f;

        /* renamed from: g */
        public final /* synthetic */ List<EGDSRoomsTravelerSelectorFragment.Room> f220690g;

        /* renamed from: h */
        public final /* synthetic */ C3143y f220691h;

        /* renamed from: i */
        public final /* synthetic */ Function1<AbstractC44426a, Unit> f220692i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public c(boolean z14, LazyListState lazyListState, List<EGDSRoomsTravelerSelectorFragment.Room> list, C3143y c3143y, Function1<? super AbstractC44426a, Unit> function1, Continuation<? super c> continuation) {
            super(2, continuation);
            this.f220688e = z14;
            this.f220689f = lazyListState;
            this.f220690g = list;
            this.f220691h = c3143y;
            this.f220692i = function1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new c(this.f220688e, this.f220689f, this.f220690g, this.f220691h, this.f220692i, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            c cVar;
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f220687d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                if (this.f220688e) {
                    LazyListState lazyListState = this.f220689f;
                    int size = this.f220690g.size() - 1;
                    this.f220687d = 1;
                    cVar = this;
                    if (LazyListState.m7693h(lazyListState, size, 0, cVar, 2, null) == objM68194g) {
                        return objM68194g;
                    }
                }
                return Unit.f159932a;
            }
            if (i14 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            cVar = this;
            C55674v.m173642z(cVar.f220691h);
            cVar.f220692i.invoke(AbstractC44426a.c.f178318a);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((c) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: LazyDsl.kt */
    @Metadata(m122959d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u0003\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"T", "", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "", "invoke", "(I)Ljava/lang/Object;", "<anonymous>"}, m122961k = 3, m122962mv = {2, 0, 0})
    @SourceDebugExtension
    /* renamed from: nn2.v$d */
    public static final class d extends Lambda implements Function1<Integer, Object> {

        /* renamed from: d */
        public final /* synthetic */ List f220693d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(List list) {
            super(1);
            this.f220693d = list;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Integer num) {
            return invoke(num.intValue());
        }

        public final Object invoke(int i14) {
            this.f220693d.get(i14);
            return null;
        }
    }

    /* compiled from: LazyDsl.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0007\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u0000*\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u0002H\u000b¢\u0006\u0004\b\u0005\u0010\u0006"}, m122960d2 = {"T", "Landroidx/compose/foundation/lazy/c;", "", "it", "", "invoke", "(Landroidx/compose/foundation/lazy/c;ILandroidx/compose/runtime/a;I)V", "<anonymous>"}, m122961k = 3, m122962mv = {2, 0, 0})
    @SourceDebugExtension
    /* renamed from: nn2.v$e */
    public static final class e extends Lambda implements Function4<InterfaceC2082c, Integer, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ List f220694d;

        /* renamed from: e */
        public final /* synthetic */ List f220695e;

        /* renamed from: f */
        public final /* synthetic */ Function1 f220696f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(List list, List list2, Function1 function1) {
            super(4);
            this.f220694d = list;
            this.f220695e = list2;
            this.f220696f = function1;
        }

        @Override // kotlin.jvm.functions.Function4
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2082c interfaceC2082c, Integer num, InterfaceC3048a interfaceC3048a, Integer num2) {
            invoke(interfaceC2082c, num.intValue(), interfaceC3048a, num2.intValue());
            return Unit.f159932a;
        }

        public final void invoke(@NotNull InterfaceC2082c interfaceC2082c, int i14, InterfaceC3048a interfaceC3048a, int i15) {
            int i16;
            if ((i15 & 6) == 0) {
                i16 = (interfaceC3048a.mo12268t(interfaceC2082c) ? 4 : 2) | i15;
            } else {
                i16 = i15;
            }
            if ((i15 & 48) == 0) {
                i16 |= interfaceC3048a.mo12283y(i14) ? 32 : 16;
            }
            if ((i16 & 147) == 146 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1091073711, i16, -1, "androidx.compose.foundation.lazy.itemsIndexed.<anonymous> (LazyDsl.kt:188)");
            }
            Object obj = this.f220694d.get(i14);
            int i17 = i16 & WebSocketProtocol.PAYLOAD_SHORT;
            interfaceC3048a.mo12271u(-1007734794);
            C55670r0.m173613l(C2043r1.m7573h(Modifier.INSTANCE, 0.0f, 1, null), this.f220695e.size(), i14, ((EGDSRoomsTravelerSelectorFragment.Room) obj).getEGDSTravelerSelectorRoomFragment(), this.f220696f, interfaceC3048a, ((i17 << 3) & 896) | 6, 0);
            interfaceC3048a.mo12262r();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
    }

    /* compiled from: ProductTravelerRoomSelector.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.product.selector.ui.ProductTravelerRoomSelectorKt$ProductTravelerRoomSelector$2$1", m123675f = "ProductTravelerRoomSelector.kt", m123676l = {57}, m123677m = "invokeSuspend")
    /* renamed from: nn2.v$f */
    public static final class f extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f220697d;

        /* renamed from: e */
        public final /* synthetic */ ProductTravelerSelectorUiState f220698e;

        /* renamed from: f */
        public final /* synthetic */ LazyListState f220699f;

        /* renamed from: g */
        public final /* synthetic */ InterfaceC3127m f220700g;

        /* renamed from: h */
        public final /* synthetic */ C3143y f220701h;

        /* renamed from: i */
        public final /* synthetic */ Function1<AbstractC44426a, Unit> f220702i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public f(ProductTravelerSelectorUiState productTravelerSelectorUiState, LazyListState lazyListState, InterfaceC3127m interfaceC3127m, C3143y c3143y, Function1<? super AbstractC44426a, Unit> function1, Continuation<? super f> continuation) {
            super(2, continuation);
            this.f220698e = productTravelerSelectorUiState;
            this.f220699f = lazyListState;
            this.f220700g = interfaceC3127m;
            this.f220701h = c3143y;
            this.f220702i = function1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new f(this.f220698e, this.f220699f, this.f220700g, this.f220701h, this.f220702i, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            f fVar;
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f220697d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                if (this.f220698e.getErrorFocusRequest()) {
                    LazyListState lazyListState = this.f220699f;
                    this.f220697d = 1;
                    fVar = this;
                    if (LazyListState.m7693h(lazyListState, 0, 0, fVar, 2, null) == objM68194g) {
                        return objM68194g;
                    }
                }
                return Unit.f159932a;
            }
            if (i14 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            fVar = this;
            InterfaceC3127m.m13023e(fVar.f220700g, false, 1, null);
            fVar.f220701h.m13095g();
            fVar.f220702i.invoke(AbstractC44426a.d.f178319a);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((f) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* renamed from: k */
    public static final void m173627k(@NotNull final EGDSRoomsTravelerSelectorFragment travelerSelector, @NotNull final Function1<? super AbstractC44426a, Unit> onAction, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048a2;
        Intrinsics.checkNotNullParameter(travelerSelector, "travelerSelector");
        Intrinsics.checkNotNullParameter(onAction, "onAction");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-17630161);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(travelerSelector) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onAction) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-17630161, i15, -1, "com.eg.shareduicomponents.product.selector.ui.ProductRoomTravelerSelectorToolbar (ProductTravelerRoomSelector.kt:99)");
            }
            String accessibility = travelerSelector.getCloseButton().getEgdsButton().getAccessibility();
            if (accessibility == null) {
                accessibility = "";
            }
            String str = accessibility;
            AbstractC54976y.a aVar = new AbstractC54976y.a(EnumC54973v.f217488e);
            int i16 = i15;
            EnumC54971t enumC54971t = EnumC54971t.f217476f;
            String title = travelerSelector.getTitle();
            Modifier modifierM15206a = C3519q2.m15206a(Modifier.INSTANCE, "ProductTravelerRoomSelectorToolbar");
            interfaceC3048aMo12172C.mo12271u(1573022662);
            boolean z14 = (i16 & 112) == 32;
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (z14 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: nn2.n
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C55674v.m173628l(onAction);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048a2 = interfaceC3048aMo12172C;
            C29279h.m87161b(aVar, enumC54971t, (Function0) objMo12199O, modifierM15206a, title, null, null, false, str, null, null, null, null, interfaceC3048a2, AbstractC54976y.a.f217507d | 3120, 0, 7904);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: nn2.o
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C55674v.m173629m(travelerSelector, onAction, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: l */
    public static final Unit m173628l(Function1 function1) {
        function1.invoke(AbstractC44426a.h.f178325a);
        return Unit.f159932a;
    }

    /* renamed from: m */
    public static final Unit m173629m(EGDSRoomsTravelerSelectorFragment eGDSRoomsTravelerSelectorFragment, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m173627k(eGDSRoomsTravelerSelectorFragment, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: n */
    public static final void m173630n(Modifier modifier, @NotNull final EGDSRoomsTravelerSelectorFragment travelerSelector, @NotNull final C3143y focusRequester, @NotNull final Function1<? super AbstractC44426a, Unit> onAction, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        Modifier modifier2;
        int i16;
        final Modifier modifier3;
        Intrinsics.checkNotNullParameter(travelerSelector, "travelerSelector");
        Intrinsics.checkNotNullParameter(focusRequester, "focusRequester");
        Intrinsics.checkNotNullParameter(onAction, "onAction");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(129500002);
        int i17 = i15 & 1;
        if (i17 != 0) {
            i16 = i14 | 6;
            modifier2 = modifier;
        } else if ((i14 & 6) == 0) {
            modifier2 = modifier;
            i16 = (interfaceC3048aMo12172C.mo12268t(modifier2) ? 4 : 2) | i14;
        } else {
            modifier2 = modifier;
            i16 = i14;
        }
        if ((i15 & 2) != 0) {
            i16 |= 48;
        } else if ((i14 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(travelerSelector) ? 32 : 16;
        }
        if ((i15 & 4) != 0) {
            i16 |= 384;
        } else if ((i14 & 384) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(focusRequester) ? 256 : 128;
        }
        if ((i15 & 8) != 0) {
            i16 |= 3072;
        } else if ((i14 & 3072) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(onAction) ? 2048 : 1024;
        }
        if ((i16 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            modifier3 = modifier2;
        } else {
            modifier3 = i17 != 0 ? Modifier.INSTANCE : modifier2;
            if (C3049b.m12463J()) {
                C3049b.m12472S(129500002, i16, -1, "com.eg.shareduicomponents.product.selector.ui.ProductTravelerAddMoreRoomButton (ProductTravelerRoomSelector.kt:206)");
            }
            final List<EGDSRoomsTravelerSelectorFragment.Room> listM192848h = travelerSelector.m192848h();
            int size = listM192848h.size();
            Integer maxRoomCount = travelerSelector.getMaxRoomCount();
            boolean z14 = maxRoomCount == null || size != maxRoomCount.intValue();
            InterfaceC3070c.Companion companion = InterfaceC3070c.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(companion.m12812o(), false);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifier3);
            InterfaceC3377c.Companion companion2 = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion2.m14357a();
            if (interfaceC3048aMo12172C.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048aMo12172C.mo12250n();
            if (interfaceC3048aMo12172C.getInserting()) {
                interfaceC3048aMo12172C.mo12213V(function0M14357a);
            } else {
                interfaceC3048aMo12172C.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a = C53451i3.m167455a(interfaceC3048aMo12172C);
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7207h, companion2.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion2.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion2.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion2.m14362f());
            C2024l c2024l = C2024l.f10204a;
            EGDSButtonAttributes eGDSButtonAttributes = new EGDSButtonAttributes(new AbstractC82441k.Tertiary(EnumC82438h.f340253g, null, 2, null), null, travelerSelector.getAddAnotherRoomButton().getEgdsButton().getPrimary(), false, z14, false, null, 106, null);
            interfaceC3048aMo12172C.mo12271u(1817977855);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(travelerSelector) | interfaceC3048aMo12172C.mo12203Q(listM192848h) | ((i16 & 7168) == 2048);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: nn2.t
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C55674v.m173631o(travelerSelector, listM192848h, onAction);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            EGDSButtonKt.m45617f(eGDSButtonAttributes, (Function0) objMo12199O, FocusableKt.m6657c(C3144z.m13102a(C3519q2.m15206a(c2024l.mo7508d(Modifier.INSTANCE, companion.m12811n()), "ProductTravelerRoomSelectorAddRoomButton"), focusRequester), false, null, 3, null), null, interfaceC3048aMo12172C, 0, 8);
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: nn2.u
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C55674v.m173632p(modifier3, travelerSelector, focusRequester, onAction, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: o */
    public static final Unit m173631o(EGDSRoomsTravelerSelectorFragment eGDSRoomsTravelerSelectorFragment, List list, Function1 function1) {
        Integer maxRoomCount = eGDSRoomsTravelerSelectorFragment.getMaxRoomCount();
        if (maxRoomCount != null) {
            if (list.size() < maxRoomCount.intValue() && !eGDSRoomsTravelerSelectorFragment.m192848h().isEmpty()) {
                function1.invoke(AbstractC44426a.a.f178316a);
            }
        }
        return Unit.f159932a;
    }

    /* renamed from: p */
    public static final Unit m173632p(Modifier modifier, EGDSRoomsTravelerSelectorFragment eGDSRoomsTravelerSelectorFragment, C3143y c3143y, Function1 function1, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m173630n(modifier, eGDSRoomsTravelerSelectorFragment, c3143y, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: q */
    public static final void m173633q(@NotNull final EGDSRoomsTravelerSelectorFragment travelerSelector, @NotNull final TravelerValidationError validationError, @NotNull final C3143y accessibilityFocusRequester, final boolean z14, @NotNull final LazyListState listState, @NotNull final Function1<? super AbstractC44426a, Unit> onAction, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        List<EGDSRoomsTravelerSelectorFragment.Room> list;
        C3143y c3143y;
        Intrinsics.checkNotNullParameter(travelerSelector, "travelerSelector");
        Intrinsics.checkNotNullParameter(validationError, "validationError");
        Intrinsics.checkNotNullParameter(accessibilityFocusRequester, "accessibilityFocusRequester");
        Intrinsics.checkNotNullParameter(listState, "listState");
        Intrinsics.checkNotNullParameter(onAction, "onAction");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-261287239);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(travelerSelector) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(validationError) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(accessibilityFocusRequester) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12274v(z14) ? 2048 : 1024;
        }
        if ((i14 & 24576) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(listState) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        if ((196608 & i14) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onAction) ? 131072 : 65536;
        }
        int i16 = i15;
        if ((74899 & i16) == 74898 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-261287239, i16, -1, "com.eg.shareduicomponents.product.selector.ui.ProductTravelerRoomSelections (ProductTravelerRoomSelector.kt:123)");
            }
            interfaceC3048aMo12172C.mo12271u(-1855502933);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion.m12453a()) {
                objMo12199O = new C3143y();
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            final C3143y c3143y2 = (C3143y) objMo12199O;
            interfaceC3048aMo12172C.mo12262r();
            final List<EGDSRoomsTravelerSelectorFragment.Room> listM192848h = travelerSelector.m192848h();
            Modifier.Companion companion2 = Modifier.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048aMo12172C, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, companion2);
            InterfaceC3377c.Companion companion3 = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion3.m14357a();
            if (interfaceC3048aMo12172C.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048aMo12172C.mo12250n();
            if (interfaceC3048aMo12172C.getInserting()) {
                interfaceC3048aMo12172C.mo12213V(function0M14357a);
            } else {
                interfaceC3048aMo12172C.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a = C53451i3.m167455a(interfaceC3048aMo12172C);
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion3.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion3.m14362f());
            C2044s c2044s = C2044s.f10280a;
            Modifier modifierM7561E = C2043r1.m7561E(companion2, null, false, 3, null);
            interfaceC3048aMo12172C.mo12271u(1303502140);
            int i17 = i16 & 458752;
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(validationError) | ((i16 & 896) == 256) | interfaceC3048aMo12172C.mo12203Q(listM192848h) | (i17 == 131072) | interfaceC3048aMo12172C.mo12203Q(travelerSelector);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O2 == companion.m12453a()) {
                Function1 function1 = new Function1() { // from class: nn2.r
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C55674v.m173634r(listM192848h, validationError, accessibilityFocusRequester, onAction, travelerSelector, c3143y2, (InterfaceC2252x) obj);
                    }
                };
                list = listM192848h;
                c3143y = c3143y2;
                interfaceC3048aMo12172C.mo12187I(function1);
                objMo12199O2 = function1;
            } else {
                list = listM192848h;
                c3143y = c3143y2;
            }
            interfaceC3048aMo12172C.mo12262r();
            int i18 = i16 >> 9;
            List<EGDSRoomsTravelerSelectorFragment.Room> list2 = list;
            C2080b.m7739a(modifierM7561E, listState, null, false, null, null, null, false, (Function1) objMo12199O2, interfaceC3048aMo12172C, (i18 & 112) | 6, 252);
            Boolean boolValueOf = Boolean.valueOf(z14);
            interfaceC3048aMo12172C.mo12271u(1303555957);
            boolean zMo12203Q2 = ((i16 & 7168) == 2048) | ((57344 & i16) == 16384) | interfaceC3048aMo12172C.mo12203Q(list2) | (i17 == 131072);
            Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q2 || objMo12199O3 == companion.m12453a()) {
                c cVar = new c(z14, listState, list2, c3143y, onAction, null);
                interfaceC3048aMo12172C.mo12187I(cVar);
                objMo12199O3 = cVar;
            }
            interfaceC3048aMo12172C.mo12262r();
            C90423g0.m167427g(boolValueOf, (Function2) objMo12199O3, interfaceC3048aMo12172C, i18 & 14);
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: nn2.s
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C55674v.m173635s(travelerSelector, validationError, accessibilityFocusRequester, z14, listState, onAction, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: r */
    public static final Unit m173634r(List list, TravelerValidationError travelerValidationError, C3143y c3143y, Function1 function1, EGDSRoomsTravelerSelectorFragment eGDSRoomsTravelerSelectorFragment, C3143y c3143y2, InterfaceC2252x LazyColumn) {
        Intrinsics.checkNotNullParameter(LazyColumn, "$this$LazyColumn");
        InterfaceC2252x.m8447f(LazyColumn, null, null, C76975c.m241306c(947020739, true, new a(travelerValidationError, c3143y)), 3, null);
        LazyColumn.mo7967j(list.size(), null, new d(list), C76975c.m241306c(-1091073711, true, new e(list, list, function1)));
        InterfaceC2252x.m8447f(LazyColumn, null, null, C76975c.m241306c(-351918726, true, new b(eGDSRoomsTravelerSelectorFragment, c3143y2, function1)), 3, null);
        return Unit.f159932a;
    }

    /* renamed from: s */
    public static final Unit m173635s(EGDSRoomsTravelerSelectorFragment eGDSRoomsTravelerSelectorFragment, TravelerValidationError travelerValidationError, C3143y c3143y, boolean z14, LazyListState lazyListState, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m173633q(eGDSRoomsTravelerSelectorFragment, travelerValidationError, c3143y, z14, lazyListState, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: t */
    public static final void m173636t(Modifier modifier, @NotNull final ProductTravelerSelectorUiState travelerSelectorState, @NotNull final Function1<? super AbstractC44426a, Unit> onAction, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        Modifier modifier2;
        int i16;
        LazyListState lazyListState;
        C3143y c3143y;
        Function1<? super AbstractC44426a, Unit> function1;
        InterfaceC3048a interfaceC3048a2;
        final Modifier modifier3;
        Intrinsics.checkNotNullParameter(travelerSelectorState, "travelerSelectorState");
        Intrinsics.checkNotNullParameter(onAction, "onAction");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1232664506);
        int i17 = i15 & 1;
        if (i17 != 0) {
            i16 = i14 | 6;
            modifier2 = modifier;
        } else if ((i14 & 6) == 0) {
            modifier2 = modifier;
            i16 = (interfaceC3048aMo12172C.mo12268t(modifier2) ? 4 : 2) | i14;
        } else {
            modifier2 = modifier;
            i16 = i14;
        }
        if ((i15 & 2) != 0) {
            i16 |= 48;
        } else if ((i14 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(travelerSelectorState) ? 32 : 16;
        }
        if ((i15 & 4) != 0) {
            i16 |= 384;
        } else if ((i14 & 384) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(onAction) ? 256 : 128;
        }
        int i18 = i16;
        if ((i18 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            modifier3 = modifier2;
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            Modifier modifier4 = i17 != 0 ? Modifier.INSTANCE : modifier2;
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1232664506, i18, -1, "com.eg.shareduicomponents.product.selector.ui.ProductTravelerRoomSelector (ProductTravelerRoomSelector.kt:49)");
            }
            if (travelerSelectorState.getRoomSelectorState() == null) {
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
                InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
                if (interfaceC53450i2Mo12181F != null) {
                    final Modifier modifier5 = modifier4;
                    interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: nn2.l
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return C55674v.m173637u(modifier5, travelerSelectorState, onAction, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                        }
                    });
                    return;
                }
                return;
            }
            LazyListState lazyListStateM7737c = C2079a0.m7737c(0, 0, interfaceC3048aMo12172C, 0, 3);
            InterfaceC3127m interfaceC3127m = (InterfaceC3127m) interfaceC3048aMo12172C.mo12231e(C3448c1.m14927h());
            interfaceC3048aMo12172C.mo12271u(838562627);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion.m12453a()) {
                objMo12199O = new C3143y();
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            C3143y c3143y2 = (C3143y) objMo12199O;
            interfaceC3048aMo12172C.mo12262r();
            Boolean boolValueOf = Boolean.valueOf(travelerSelectorState.getErrorFocusRequest());
            interfaceC3048aMo12172C.mo12271u(838565773);
            int i19 = i18 & 896;
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(travelerSelectorState) | interfaceC3048aMo12172C.mo12268t(lazyListStateM7737c) | interfaceC3048aMo12172C.mo12203Q(interfaceC3127m) | (i19 == 256);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O2 == companion.m12453a()) {
                lazyListState = lazyListStateM7737c;
                c3143y = c3143y2;
                f fVar = new f(travelerSelectorState, lazyListState, interfaceC3127m, c3143y, onAction, null);
                function1 = onAction;
                interfaceC3048aMo12172C.mo12187I(fVar);
                objMo12199O2 = fVar;
            } else {
                function1 = onAction;
                lazyListState = lazyListStateM7737c;
                c3143y = c3143y2;
            }
            interfaceC3048aMo12172C.mo12262r();
            C90423g0.m167427g(boolValueOf, (Function2) objMo12199O2, interfaceC3048aMo12172C, 0);
            Modifier modifierM15206a = C3519q2.m15206a(C1882e.m6778d(modifier4, C18516a.f60310a.m47704kp(interfaceC3048aMo12172C, C18516a.f60311b), null, 2, null), "ProductTravelerRoomSelector");
            C2008g c2008g = C2008g.f10113a;
            C2008g.m mVarM7427h = c2008g.m7427h();
            InterfaceC3070c.Companion companion2 = InterfaceC3070c.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(mVarM7427h, companion2.m12808k(), interfaceC3048aMo12172C, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM15206a);
            InterfaceC3377c.Companion companion3 = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion3.m14357a();
            if (interfaceC3048aMo12172C.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048aMo12172C.mo12250n();
            if (interfaceC3048aMo12172C.getInserting()) {
                interfaceC3048aMo12172C.mo12213V(function0M14357a);
            } else {
                interfaceC3048aMo12172C.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a = C53451i3.m167455a(interfaceC3048aMo12172C);
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion3.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion3.m14362f());
            C2044s c2044s = C2044s.f10280a;
            m173627k(travelerSelectorState.getRoomSelectorState(), function1, interfaceC3048aMo12172C, (i18 >> 3) & 112);
            Modifier.Companion companion4 = Modifier.INSTANCE;
            C18518c c18518c = C18518c.f60317a;
            int i24 = C18518c.f60318b;
            C2049t1.m7612a(C2043r1.m7574i(companion4, c18518c.m48120B5(interfaceC3048aMo12172C, i24)), interfaceC3048aMo12172C, 0);
            Modifier modifierM15206a2 = C3519q2.m15206a(InterfaceC2039q.m7546b(c2044s, C1998d1.m7350m(companion4, c18518c.m48128C5(interfaceC3048aMo12172C, i24), 0.0f, 2, null), 1.0f, false, 2, null), "ProductTravelerRoomSelectorMainContainer");
            InterfaceC3321k0 interfaceC3321k0M7539a2 = C2036p.m7539a(c2008g.m7427h(), companion2.m12808k(), interfaceC3048aMo12172C, 0);
            int iM167445a2 = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f2 = C3093f.m12883f(interfaceC3048aMo12172C, modifierM15206a2);
            Function0<InterfaceC3377c> function0M14357a2 = companion3.m14357a();
            if (interfaceC3048aMo12172C.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048aMo12172C.mo12250n();
            if (interfaceC3048aMo12172C.getInserting()) {
                interfaceC3048aMo12172C.mo12213V(function0M14357a2);
            } else {
                interfaceC3048aMo12172C.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a2 = C53451i3.m167455a(interfaceC3048aMo12172C);
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC3321k0M7539a2, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC53486rMo12239i2, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b2 = companion3.m14358b();
            if (interfaceC3048aM167455a2.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a2.mo12199O(), Integer.valueOf(iM167445a2))) {
                interfaceC3048aM167455a2.mo12187I(Integer.valueOf(iM167445a2));
                interfaceC3048aM167455a2.mo12235g(Integer.valueOf(iM167445a2), function2M14358b2);
            }
            C53451i3.m167457c(interfaceC3048aM167455a2, modifierM12883f2, companion3.m14362f());
            m173633q(travelerSelectorState.getRoomSelectorState(), travelerSelectorState.getValidationErrorSummary(), c3143y, travelerSelectorState.getAddButtonFocusRequest(), lazyListState, onAction, interfaceC3048aMo12172C, ((i18 << 9) & 458752) | 384);
            interfaceC3048a2 = interfaceC3048aMo12172C;
            interfaceC3048a2.mo12244l();
            m173639w(C2043r1.m7573h(companion4, 0.0f, 1, null), travelerSelectorState.getRoomSelectorState(), onAction, interfaceC3048a2, i19 | 6, 0);
            interfaceC3048a2.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            modifier3 = modifier4;
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F2 = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F2 != null) {
            interfaceC53450i2Mo12181F2.mo12535a(new Function2() { // from class: nn2.m
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C55674v.m173638v(modifier3, travelerSelectorState, onAction, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: u */
    public static final Unit m173637u(Modifier modifier, ProductTravelerSelectorUiState productTravelerSelectorUiState, Function1 function1, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m173636t(modifier, productTravelerSelectorUiState, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: v */
    public static final Unit m173638v(Modifier modifier, ProductTravelerSelectorUiState productTravelerSelectorUiState, Function1 function1, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m173636t(modifier, productTravelerSelectorUiState, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: w */
    public static final void m173639w(Modifier modifier, @NotNull final EGDSRoomsTravelerSelectorFragment travelerSelector, @NotNull final Function1<? super AbstractC44426a, Unit> onAction, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        Modifier modifier2;
        int i16;
        final Modifier modifier3;
        Intrinsics.checkNotNullParameter(travelerSelector, "travelerSelector");
        Intrinsics.checkNotNullParameter(onAction, "onAction");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-888703832);
        int i17 = i15 & 1;
        if (i17 != 0) {
            i16 = i14 | 6;
            modifier2 = modifier;
        } else if ((i14 & 6) == 0) {
            modifier2 = modifier;
            i16 = (interfaceC3048aMo12172C.mo12268t(modifier2) ? 4 : 2) | i14;
        } else {
            modifier2 = modifier;
            i16 = i14;
        }
        if ((i15 & 2) != 0) {
            i16 |= 48;
        } else if ((i14 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(travelerSelector) ? 32 : 16;
        }
        if ((i15 & 4) != 0) {
            i16 |= 384;
        } else if ((i14 & 384) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(onAction) ? 256 : 128;
        }
        if ((i16 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            modifier3 = modifier2;
        } else {
            modifier3 = i17 != 0 ? Modifier.INSTANCE : modifier2;
            if (C3049b.m12463J()) {
                C3049b.m12472S(-888703832, i16, -1, "com.eg.shareduicomponents.product.selector.ui.ProductTravelerSelectorDoneButton (ProductTravelerRoomSelector.kt:178)");
            }
            InterfaceC3070c.Companion companion = InterfaceC3070c.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(companion.m12812o(), false);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifier3);
            InterfaceC3377c.Companion companion2 = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion2.m14357a();
            if (interfaceC3048aMo12172C.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048aMo12172C.mo12250n();
            if (interfaceC3048aMo12172C.getInserting()) {
                interfaceC3048aMo12172C.mo12213V(function0M14357a);
            } else {
                interfaceC3048aMo12172C.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a = C53451i3.m167455a(interfaceC3048aMo12172C);
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7207h, companion2.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion2.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion2.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion2.m14362f());
            C2024l c2024l = C2024l.f10204a;
            AbstractC82441k.Primary primary = new AbstractC82441k.Primary(EnumC82438h.f340254h);
            String primary2 = travelerSelector.getDoneButton().getEgdsButton().getPrimary();
            Modifier.Companion companion3 = Modifier.INSTANCE;
            C18518c c18518c = C18518c.f60317a;
            int i18 = C18518c.f60318b;
            Modifier modifierM15206a = C3519q2.m15206a(C2043r1.m7573h(c2024l.mo7508d(C1998d1.m7349l(companion3, c18518c.m48112A5(interfaceC3048aMo12172C, i18), c18518c.m48120B5(interfaceC3048aMo12172C, i18)), companion.m12799b()), 0.0f, 1, null), "ProductTravelerRoomSelectorDoneButton");
            interfaceC3048aMo12172C.mo12271u(546743703);
            boolean z14 = (i16 & 896) == 256;
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (z14 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: nn2.p
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C55674v.m173640x(onAction);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            EGDSButtonKt.m45618g(primary, (Function0) objMo12199O, modifierM15206a, null, primary2, null, false, false, false, null, interfaceC3048aMo12172C, 6, 1000);
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: nn2.q
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C55674v.m173641y(modifier3, travelerSelector, onAction, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: x */
    public static final Unit m173640x(Function1 function1) {
        function1.invoke(AbstractC44426a.b.f178317a);
        return Unit.f159932a;
    }

    /* renamed from: y */
    public static final Unit m173641y(Modifier modifier, EGDSRoomsTravelerSelectorFragment eGDSRoomsTravelerSelectorFragment, Function1 function1, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m173639w(modifier, eGDSRoomsTravelerSelectorFragment, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: z */
    public static final void m173642z(@NotNull C3143y c3143y) {
        Intrinsics.checkNotNullParameter(c3143y, "<this>");
        try {
            c3143y.m13095g();
        } catch (Exception e14) {
            C78546a.INSTANCE.mo246644j(e14);
        }
    }
}
