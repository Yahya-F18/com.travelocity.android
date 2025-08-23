package dn2;

import a00.GuestImages;
import an2.C1407h;
import an2.C1424y;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.layout.C2049t1;
import androidx.compose.foundation.lazy.InterfaceC2082c;
import androidx.compose.foundation.lazy.InterfaceC2252x;
import androidx.compose.foundation.lazy.LazyListState;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import bn2.EnumC6753b;
import bn2.ReviewsListData;
import cn2.C8417q;
import com.expediagroup.egds.tokens.C18518c;
import dn2.AbstractC22780c1;
import dn2.C22795j0;
import du3.C23268a;
import en2.AbstractC25284i;
import en2.AbstractC25287l;
import en2.ProductReviewsOverlayState;
import en2.ReviewFilterData;
import f00.ProductReviewFragment;
import f00.ProductReviews;
import f00.SortAndFilterFragment;
import fn2.AbstractC27658a;
import hn2.C32437d0;
import hn2.C32473p0;
import hn2.C32483s1;
import java.util.Iterator;
import java.util.List;
import kn2.C40941j;
import kotlin.C53423d0;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.InterfaceC53418c0;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53486r;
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
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import md0.ProductIdentifierInput;
import p427m7.C46343a;
import p658v0.C76975c;
import p793yz.ProductReviewDetailsQuery;
import vq1.C78233p;
import vz2.AbstractC78634e;
import xv3.C84086k;
import xv3.InterfaceC84103o0;

/* compiled from: ProductReviewsList.kt */
@Metadata(m122959d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\u001al\u0010\u0011\u001a\u00020\f2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062!\u0010\r\u001a\u001d\u0012\u0013\u0012\u00110\u0004¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\u000b\u0012\u0004\u0012\u00020\f0\b2\b\b\u0002\u0010\u000f\u001a\u00020\u000e2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0004H\u0007¢\u0006\u0004\b\u0011\u0010\u0012\u001a!\u0010\u0016\u001a\u00020\u0015*\b\u0012\u0004\u0012\u00020\u00140\u00132\u0006\u0010\u0010\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0016\u0010\u0017¨\u0006\u001a²\u0006\f\u0010\u0019\u001a\u00020\u00188\nX\u008a\u0084\u0002"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "Lvz2/e;", "batching", "", "productId", "Lmd0/jx2;", "productIdentifierInput", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "url", "", "launchUrl", "Ldn2/q0;", "productReviewsViewModel", "selectedId", "g", "(Landroidx/compose/ui/Modifier;Lvz2/e;Ljava/lang/String;Lmd0/jx2;Lkotlin/jvm/functions/Function1;Ldn2/q0;Ljava/lang/String;Landroidx/compose/runtime/a;II)V", "Lm7/a;", "Lf00/f0$a;", "Len2/l;", "p", "(Lm7/a;Ljava/lang/String;)Len2/l;", "", "totalItemsInList", "product_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: dn2.j0 */
/* loaded from: classes2.dex */
public final class C22795j0 {

    /* compiled from: ProductReviewsList.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.product.reviewDetails.reviewslist.ProductReviewsListKt$ProductReviewsList$3$1", m123675f = "ProductReviewsList.kt", m123676l = {}, m123677m = "invokeSuspend")
    @SourceDebugExtension
    /* renamed from: dn2.j0$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f78913d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC53426d3<AbstractC27658a> f78914e;

        /* renamed from: f */
        public final /* synthetic */ C46343a<ProductReviews.Detail> f78915f;

        /* renamed from: g */
        public final /* synthetic */ InterfaceC53449i1<EnumC6753b> f78916g;

        /* renamed from: h */
        public final /* synthetic */ InterfaceC53426d3<ProductReviewsOverlayState> f78917h;

        /* renamed from: i */
        public final /* synthetic */ InterfaceC84103o0 f78918i;

        /* renamed from: j */
        public final /* synthetic */ List<EnumC6753b> f78919j;

        /* renamed from: k */
        public final /* synthetic */ InterfaceC53426d3<Integer> f78920k;

        /* renamed from: l */
        public final /* synthetic */ LazyListState f78921l;

        /* compiled from: ProductReviewsList.kt */
        @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
        @DebugMetadata(m123674c = "com.eg.shareduicomponents.product.reviewDetails.reviewslist.ProductReviewsListKt$ProductReviewsList$3$1$1", m123675f = "ProductReviewsList.kt", m123676l = {145, 146}, m123677m = "invokeSuspend")
        /* renamed from: dn2.j0$a$a, reason: collision with other inner class name */
        public static final class C89638a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

            /* renamed from: d */
            public int f78922d;

            /* renamed from: e */
            public final /* synthetic */ InterfaceC53449i1<EnumC6753b> f78923e;

            /* renamed from: f */
            public final /* synthetic */ LazyListState f78924f;

            /* renamed from: g */
            public final /* synthetic */ int f78925g;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C89638a(InterfaceC53449i1<EnumC6753b> interfaceC53449i1, LazyListState lazyListState, int i14, Continuation<? super C89638a> continuation) {
                super(2, continuation);
                this.f78923e = interfaceC53449i1;
                this.f78924f = lazyListState;
                this.f78925g = i14;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C89638a(this.f78923e, this.f78924f, this.f78925g, continuation);
            }

            /* JADX WARN: Code restructure failed: missing block: B:14:0x0040, code lost:
            
                if (androidx.compose.foundation.lazy.LazyListState.m7693h(r3, r4, 0, r9, 2, null) == r0) goto L15;
             */
            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.Object invokeSuspend(java.lang.Object r10) {
                /*
                    r9 = this;
                    java.lang.Object r0 = du3.C23268a.m68194g()
                    int r1 = r9.f78922d
                    r2 = 2
                    r3 = 1
                    if (r1 == 0) goto L1e
                    if (r1 == r3) goto L1a
                    if (r1 != r2) goto L12
                    kotlin.ResultKt.m122984b(r10)
                    goto L43
                L12:
                    java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
                    java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
                    r9.<init>(r10)
                    throw r9
                L1a:
                    kotlin.ResultKt.m122984b(r10)
                    goto L32
                L1e:
                    kotlin.ResultKt.m122984b(r10)
                    n0.i1<bn2.b> r10 = r9.f78923e
                    r1 = 0
                    r10.setValue(r1)
                    r9.f78922d = r3
                    r3 = 200(0xc8, double:9.9E-322)
                    java.lang.Object r10 = xv3.C84143y0.m264760b(r3, r9)
                    if (r10 != r0) goto L32
                    goto L42
                L32:
                    androidx.compose.foundation.lazy.LazyListState r3 = r9.f78924f
                    int r4 = r9.f78925g
                    r9.f78922d = r2
                    r5 = 0
                    r7 = 2
                    r8 = 0
                    r6 = r9
                    java.lang.Object r9 = androidx.compose.foundation.lazy.LazyListState.m7693h(r3, r4, r5, r6, r7, r8)
                    if (r9 != r0) goto L43
                L42:
                    return r0
                L43:
                    kotlin.Unit r9 = kotlin.Unit.f159932a
                    return r9
                */
                throw new UnsupportedOperationException("Method not decompiled: dn2.C22795j0.a.C89638a.invokeSuspend(java.lang.Object):java.lang.Object");
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
                return ((C89638a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
            }
        }

        /* compiled from: ProductReviewsList.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: dn2.j0$a$b */
        public /* synthetic */ class b {

            /* renamed from: a */
            public static final /* synthetic */ int[] f78926a;

            static {
                int[] iArr = new int[EnumC6753b.values().length];
                try {
                    iArr[EnumC6753b.f35335g.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                f78926a = iArr;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(InterfaceC53426d3<? extends AbstractC27658a> interfaceC53426d3, C46343a<ProductReviews.Detail> c46343a, InterfaceC53449i1<EnumC6753b> interfaceC53449i1, InterfaceC53426d3<ProductReviewsOverlayState> interfaceC53426d32, InterfaceC84103o0 interfaceC84103o0, List<? extends EnumC6753b> list, InterfaceC53426d3<Integer> interfaceC53426d33, LazyListState lazyListState, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f78914e = interfaceC53426d3;
            this.f78915f = c46343a;
            this.f78916g = interfaceC53449i1;
            this.f78917h = interfaceC53426d32;
            this.f78918i = interfaceC84103o0;
            this.f78919j = list;
            this.f78920k = interfaceC53426d33;
            this.f78921l = lazyListState;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f78914e, this.f78915f, this.f78916g, this.f78917h, this.f78918i, this.f78919j, this.f78920k, this.f78921l, continuation);
        }

        /* JADX WARN: Removed duplicated region for block: B:41:0x008e  */
        /* JADX WARN: Removed duplicated region for block: B:43:0x0091  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r10) {
            /*
                r9 = this;
                du3.C23268a.m68194g()
                int r0 = r9.f78913d
                if (r0 != 0) goto Lb0
                kotlin.ResultKt.m122984b(r10)
                n0.d3<fn2.a> r10 = r9.f78914e
                java.lang.Object r10 = r10.getValue()
                fn2.a$d r0 = fn2.AbstractC27658a.d.f101951a
                boolean r10 = kotlin.jvm.internal.Intrinsics.m123810e(r10, r0)
                if (r10 == 0) goto Lad
                m7.a<f00.f0$a> r10 = r9.f78915f
                int r10 = r10.m145986g()
                if (r10 > 0) goto L22
                goto Lad
            L22:
                n0.i1<bn2.b> r10 = r9.f78916g
                java.lang.Object r10 = r10.getValue()
                bn2.b r10 = (bn2.EnumC6753b) r10
                if (r10 == 0) goto Laa
                java.util.List<bn2.b> r0 = r9.f78919j
                java.util.Iterator r0 = r0.iterator()
                r1 = 0
                r2 = r1
            L34:
                boolean r3 = r0.hasNext()
                r4 = -1
                if (r3 == 0) goto L47
                java.lang.Object r3 = r0.next()
                bn2.b r3 = (bn2.EnumC6753b) r3
                if (r3 != r10) goto L44
                goto L48
            L44:
                int r2 = r2 + 1
                goto L34
            L47:
                r2 = r4
            L48:
                r10 = 1
                if (r2 == r4) goto L55
                n0.d3<java.lang.Integer> r0 = r9.f78920k
                int r0 = dn2.C22795j0.m66827o(r0)
                if (r2 >= r0) goto L55
                r0 = r10
                goto L56
            L55:
                r0 = r1
            L56:
                n0.i1<bn2.b> r3 = r9.f78916g
                java.lang.Object r3 = r3.getValue()
                bn2.b r3 = (bn2.EnumC6753b) r3
                if (r3 != 0) goto L61
                goto L69
            L61:
                int[] r4 = dn2.C22795j0.a.b.f78926a
                int r3 = r3.ordinal()
                r4 = r4[r3]
            L69:
                if (r4 != r10) goto L92
                if (r0 == 0) goto L92
                n0.d3<en2.h> r0 = r9.f78917h
                java.lang.Object r0 = r0.getValue()
                en2.h r0 = (en2.ProductReviewsOverlayState) r0
                en2.j r0 = r0.getReviewFilterData()
                if (r0 == 0) goto L8e
                java.lang.String r0 = r0.getSearchTerm()
                if (r0 == 0) goto L8e
                int r0 = r0.length()
                if (r0 <= 0) goto L89
                r0 = r10
                goto L8a
            L89:
                r0 = r1
            L8a:
                if (r0 != r10) goto L8e
                r0 = r10
                goto L8f
            L8e:
                r0 = r1
            L8f:
                if (r0 == 0) goto L92
                r1 = r10
            L92:
                if (r1 == 0) goto La7
                xv3.o0 r3 = r9.f78918i
                dn2.j0$a$a r6 = new dn2.j0$a$a
                n0.i1<bn2.b> r10 = r9.f78916g
                androidx.compose.foundation.lazy.LazyListState r9 = r9.f78921l
                r0 = 0
                r6.<init>(r10, r9, r2, r0)
                r7 = 3
                r8 = 0
                r4 = 0
                r5 = 0
                xv3.C84078i.m264603d(r3, r4, r5, r6, r7, r8)
            La7:
                kotlin.Unit r9 = kotlin.Unit.f159932a
                return r9
            Laa:
                kotlin.Unit r9 = kotlin.Unit.f159932a
                return r9
            Lad:
                kotlin.Unit r9 = kotlin.Unit.f159932a
                return r9
            Lb0:
                java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
                java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
                r9.<init>(r10)
                throw r9
            */
            throw new UnsupportedOperationException("Method not decompiled: dn2.C22795j0.a.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: ProductReviewsList.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: dn2.j0$b */
    public static final class b implements Function3<InterfaceC2082c, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC53426d3<ProductReviewsOverlayState> f78927d;

        /* renamed from: e */
        public final /* synthetic */ Function1<String, Unit> f78928e;

        /* JADX WARN: Multi-variable type inference failed */
        public b(InterfaceC53426d3<ProductReviewsOverlayState> interfaceC53426d3, Function1<? super String, Unit> function1) {
            this.f78927d = interfaceC53426d3;
            this.f78928e = function1;
        }

        /* renamed from: a */
        public final void m66829a(InterfaceC2082c item, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(item, "$this$item");
            if ((i14 & 17) == 16 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(407623155, i14, -1, "com.eg.shareduicomponents.product.reviewDetails.reviewslist.ProductReviewsList.<anonymous>.<anonymous>.<anonymous>.<anonymous> (ProductReviewsList.kt:170)");
            }
            C1424y.m4463A(this.f78927d.getValue().getReviewsDetail(), this.f78928e, interfaceC3048a, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2082c interfaceC2082c, InterfaceC3048a interfaceC3048a, Integer num) {
            m66829a(interfaceC2082c, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: ProductReviewsList.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: dn2.j0$c */
    public static final class c implements Function3<InterfaceC2082c, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC53426d3<ProductReviewsOverlayState> f78929d;

        /* renamed from: e */
        public final /* synthetic */ boolean f78930e;

        public c(InterfaceC53426d3<ProductReviewsOverlayState> interfaceC53426d3, boolean z14) {
            this.f78929d = interfaceC53426d3;
            this.f78930e = z14;
        }

        /* renamed from: a */
        public final void m66830a(InterfaceC2082c item, InterfaceC3048a interfaceC3048a, int i14) {
            ProductReviewDetailsQuery.ProductReviewDetails productReviewDetails;
            Intrinsics.checkNotNullParameter(item, "$this$item");
            if ((i14 & 17) == 16 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(400242834, i14, -1, "com.eg.shareduicomponents.product.reviewDetails.reviewslist.ProductReviewsList.<anonymous>.<anonymous>.<anonymous>.<anonymous> (ProductReviewsList.kt:179)");
            }
            InterfaceC53426d3<ProductReviewsOverlayState> interfaceC53426d3 = this.f78929d;
            boolean z14 = this.f78930e;
            Modifier.Companion companion = Modifier.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048a, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, companion);
            InterfaceC3377c.Companion companion2 = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion2.m14357a();
            if (interfaceC3048a.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048a.mo12250n();
            if (interfaceC3048a.getInserting()) {
                interfaceC3048a.mo12213V(function0M14357a);
            } else {
                interfaceC3048a.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a = C53451i3.m167455a(interfaceC3048a);
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion2.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion2.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion2.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion2.m14362f());
            C2044s c2044s = C2044s.f10280a;
            C2049t1.m7612a(C2043r1.m7574i(companion, C18518c.f60317a.m48240Q5(interfaceC3048a, C18518c.f60318b)), interfaceC3048a, 0);
            ProductReviewDetailsQuery.Data reviewsDetail = interfaceC53426d3.getValue().getReviewsDetail();
            C1407h.m4451h((reviewsDetail == null || (productReviewDetails = reviewsDetail.getProductReviewDetails()) == null) ? null : productReviewDetails.getCategories(), z14, interfaceC3048a, 0, 0);
            interfaceC3048a.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2082c interfaceC2082c, InterfaceC3048a interfaceC3048a, Integer num) {
            m66830a(interfaceC2082c, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: ProductReviewsList.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: dn2.j0$d */
    public static final class d implements Function3<InterfaceC2082c, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ boolean f78931d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC53426d3<ProductReviewsOverlayState> f78932e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC22809q0 f78933f;

        /* renamed from: g */
        public final /* synthetic */ InterfaceC53449i1<EnumC6753b> f78934g;

        public d(boolean z14, InterfaceC53426d3<ProductReviewsOverlayState> interfaceC53426d3, InterfaceC22809q0 interfaceC22809q0, InterfaceC53449i1<EnumC6753b> interfaceC53449i1) {
            this.f78931d = z14;
            this.f78932e = interfaceC53426d3;
            this.f78933f = interfaceC22809q0;
            this.f78934g = interfaceC53449i1;
        }

        /* renamed from: h */
        public static final Unit m66832h(InterfaceC22809q0 interfaceC22809q0, InterfaceC53449i1 interfaceC53449i1, AbstractC25284i filter) {
            Intrinsics.checkNotNullParameter(filter, "filter");
            interfaceC22809q0.mo66854M(filter);
            interfaceC53449i1.setValue(EnumC6753b.f35335g);
            return Unit.f159932a;
        }

        /* renamed from: g */
        public final void m66833g(InterfaceC2082c item, InterfaceC3048a interfaceC3048a, int i14) {
            float fM48461s5;
            float fM48128C5;
            Intrinsics.checkNotNullParameter(item, "$this$item");
            if ((i14 & 17) == 16 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(392862513, i14, -1, "com.eg.shareduicomponents.product.reviewDetails.reviewslist.ProductReviewsList.<anonymous>.<anonymous>.<anonymous>.<anonymous> (ProductReviewsList.kt:191)");
            }
            Modifier modifierM7573h = C2043r1.m7573h(Modifier.INSTANCE, 0.0f, 1, null);
            if (this.f78931d) {
                interfaceC3048a.mo12271u(-1332620742);
                fM48461s5 = C18518c.f60317a.m48256S5(interfaceC3048a, C18518c.f60318b);
                interfaceC3048a.mo12262r();
            } else {
                interfaceC3048a.mo12271u(-1332618041);
                fM48461s5 = C18518c.f60317a.m48461s5(interfaceC3048a, C18518c.f60318b);
                interfaceC3048a.mo12262r();
            }
            float f14 = fM48461s5;
            if (this.f78931d) {
                interfaceC3048a.mo12271u(-1332614969);
                fM48128C5 = C18518c.f60317a.m48461s5(interfaceC3048a, C18518c.f60318b);
                interfaceC3048a.mo12262r();
            } else {
                interfaceC3048a.mo12271u(-1332612857);
                fM48128C5 = C18518c.f60317a.m48128C5(interfaceC3048a, C18518c.f60318b);
                interfaceC3048a.mo12262r();
            }
            Modifier modifierM7561E = C2043r1.m7561E(C1998d1.m7352o(modifierM7573h, 0.0f, f14, 0.0f, fM48128C5, 5, null), null, false, 3, null);
            ReviewFilterData reviewFilterData = this.f78932e.getValue().getReviewFilterData();
            SortAndFilterFragment.SortAndFilter searchData = reviewFilterData != null ? reviewFilterData.getSearchData() : null;
            ReviewFilterData reviewFilterData2 = this.f78932e.getValue().getReviewFilterData();
            String searchTerm = reviewFilterData2 != null ? reviewFilterData2.getSearchTerm() : null;
            if (searchTerm == null) {
                searchTerm = "";
            }
            String str = searchTerm;
            boolean z14 = this.f78931d;
            interfaceC3048a.mo12271u(-1332598252);
            boolean zMo12203Q = interfaceC3048a.mo12203Q(this.f78933f);
            final InterfaceC22809q0 interfaceC22809q0 = this.f78933f;
            final InterfaceC53449i1<EnumC6753b> interfaceC53449i1 = this.f78934g;
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: dn2.k0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C22795j0.d.m66832h(interfaceC22809q0, interfaceC53449i1, (AbstractC25284i) obj);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            C32473p0.m96082l(modifierM7561E, str, searchData, z14, (Function1) objMo12199O, interfaceC3048a, 0, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2082c interfaceC2082c, InterfaceC3048a interfaceC3048a, Integer num) {
            m66833g(interfaceC2082c, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: ProductReviewsList.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: dn2.j0$e */
    public static final class e implements Function3<InterfaceC2082c, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC53426d3<ProductReviewsOverlayState> f78935d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC22809q0 f78936e;

        public e(InterfaceC53426d3<ProductReviewsOverlayState> interfaceC53426d3, InterfaceC22809q0 interfaceC22809q0) {
            this.f78935d = interfaceC53426d3;
            this.f78936e = interfaceC22809q0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: i */
        public static final Unit m66836i() {
            return Unit.f159932a;
        }

        /* renamed from: k */
        public static final Unit m66837k(InterfaceC22809q0 interfaceC22809q0, AbstractC25284i filter) {
            Intrinsics.checkNotNullParameter(filter, "filter");
            interfaceC22809q0.mo66854M(filter);
            return Unit.f159932a;
        }

        /* renamed from: h */
        public final void m66838h(InterfaceC2082c item, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(item, "$this$item");
            if ((i14 & 17) == 16 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(385482192, i14, -1, "com.eg.shareduicomponents.product.reviewDetails.reviewslist.ProductReviewsList.<anonymous>.<anonymous>.<anonymous>.<anonymous> (ProductReviewsList.kt:215)");
            }
            if (this.f78935d.getValue().getReviewFilterData() != null) {
                Modifier modifierM7352o = C1998d1.m7352o(Modifier.INSTANCE, 0.0f, C18518c.f60317a.m48240Q5(interfaceC3048a, C18518c.f60318b), 0.0f, 0.0f, 13, null);
                ReviewFilterData reviewFilterData = this.f78935d.getValue().getReviewFilterData();
                interfaceC3048a.mo12271u(-1332570674);
                Object objMo12199O = interfaceC3048a.mo12199O();
                InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
                if (objMo12199O == companion.m12453a()) {
                    objMo12199O = new Function0() { // from class: dn2.l0
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C22795j0.e.m66836i();
                        }
                    };
                    interfaceC3048a.mo12187I(objMo12199O);
                }
                Function0 function0 = (Function0) objMo12199O;
                interfaceC3048a.mo12262r();
                interfaceC3048a.mo12271u(-1332564788);
                boolean zMo12203Q = interfaceC3048a.mo12203Q(this.f78936e);
                final InterfaceC22809q0 interfaceC22809q0 = this.f78936e;
                Object objMo12199O2 = interfaceC3048a.mo12199O();
                if (zMo12203Q || objMo12199O2 == companion.m12453a()) {
                    objMo12199O2 = new Function1() { // from class: dn2.m0
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C22795j0.e.m66837k(interfaceC22809q0, (AbstractC25284i) obj);
                        }
                    };
                    interfaceC3048a.mo12187I(objMo12199O2);
                }
                interfaceC3048a.mo12262r();
                C32483s1.m96134s(modifierM7352o, reviewFilterData, function0, (Function1) objMo12199O2, interfaceC3048a, 384, 0);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2082c interfaceC2082c, InterfaceC3048a interfaceC3048a, Integer num) {
            m66838h(interfaceC2082c, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: ProductReviewsList.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: dn2.j0$f */
    public static final class f implements Function3<InterfaceC2082c, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC53426d3<ProductReviewsOverlayState> f78937d;

        public f(InterfaceC53426d3<ProductReviewsOverlayState> interfaceC53426d3) {
            this.f78937d = interfaceC53426d3;
        }

        /* renamed from: a */
        public final void m66839a(InterfaceC2082c item, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(item, "$this$item");
            if ((i14 & 17) == 16 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(378101871, i14, -1, "com.eg.shareduicomponents.product.reviewDetails.reviewslist.ProductReviewsList.<anonymous>.<anonymous>.<anonymous>.<anonymous> (ProductReviewsList.kt:232)");
            }
            if (this.f78937d.getValue().getReviewSummarization() != null) {
                Modifier modifierM7352o = C1998d1.m7352o(Modifier.INSTANCE, 0.0f, C18518c.f60317a.m48240Q5(interfaceC3048a, C18518c.f60318b), 0.0f, 0.0f, 13, null);
                InterfaceC53426d3<ProductReviewsOverlayState> interfaceC53426d3 = this.f78937d;
                InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048a, 0);
                int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
                InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
                Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, modifierM7352o);
                InterfaceC3377c.Companion companion = InterfaceC3377c.INSTANCE;
                Function0<InterfaceC3377c> function0M14357a = companion.m14357a();
                if (interfaceC3048a.mo12178E() == null) {
                    C53447i.m167447c();
                }
                interfaceC3048a.mo12250n();
                if (interfaceC3048a.getInserting()) {
                    interfaceC3048a.mo12213V(function0M14357a);
                } else {
                    interfaceC3048a.mo12241j();
                }
                InterfaceC3048a interfaceC3048aM167455a = C53451i3.m167455a(interfaceC3048a);
                C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion.m14361e());
                C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion.m14363g());
                Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion.m14358b();
                if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                    interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                    interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
                }
                C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion.m14362f());
                C2044s c2044s = C2044s.f10280a;
                C40941j.m122750i(interfaceC53426d3.getValue().getReviewSummarization(), interfaceC3048a, 0);
                interfaceC3048a.mo12244l();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2082c interfaceC2082c, InterfaceC3048a interfaceC3048a, Integer num) {
            m66839a(interfaceC2082c, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: ProductReviewsList.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: dn2.j0$g */
    public static final class g implements Function3<InterfaceC2082c, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC53426d3<ProductReviewsOverlayState> f78938d;

        public g(InterfaceC53426d3<ProductReviewsOverlayState> interfaceC53426d3) {
            this.f78938d = interfaceC53426d3;
        }

        /* renamed from: a */
        public final void m66840a(InterfaceC2082c item, InterfaceC3048a interfaceC3048a, int i14) {
            ProductReviewDetailsQuery.ProductReviewDetails productReviewDetails;
            ProductReviewDetailsQuery.Images images;
            Intrinsics.checkNotNullParameter(item, "$this$item");
            if ((i14 & 17) == 16 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(363341229, i14, -1, "com.eg.shareduicomponents.product.reviewDetails.reviewslist.ProductReviewsList.<anonymous>.<anonymous>.<anonymous>.<anonymous> (ProductReviewsList.kt:252)");
            }
            ProductReviewDetailsQuery.Data reviewsDetail = this.f78938d.getValue().getReviewsDetail();
            GuestImages guestImages = (reviewsDetail == null || (productReviewDetails = reviewsDetail.getProductReviewDetails()) == null || (images = productReviewDetails.getImages()) == null) ? null : images.getGuestImages();
            if (guestImages != null) {
                C8417q.m34333t(C1998d1.m7350m(Modifier.INSTANCE, 0.0f, C18518c.f60317a.m48128C5(interfaceC3048a, C18518c.f60318b), 1, null), guestImages, 0.0f, false, interfaceC3048a, 0, 12);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2082c interfaceC2082c, InterfaceC3048a interfaceC3048a, Integer num) {
            m66840a(interfaceC2082c, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: ProductReviewsList.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: dn2.j0$h */
    public static final class h implements Function4<InterfaceC2082c, Integer, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ C46343a<ProductReviews.Detail> f78939d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC22809q0 f78940e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC53426d3<ReviewsListData> f78941f;

        /* renamed from: g */
        public final /* synthetic */ InterfaceC53449i1<AbstractC25287l> f78942g;

        /* renamed from: h */
        public final /* synthetic */ String f78943h;

        /* renamed from: i */
        public final /* synthetic */ InterfaceC53449i1<AbstractC22780c1> f78944i;

        public h(C46343a<ProductReviews.Detail> c46343a, InterfaceC22809q0 interfaceC22809q0, InterfaceC53426d3<ReviewsListData> interfaceC53426d3, InterfaceC53449i1<AbstractC25287l> interfaceC53449i1, String str, InterfaceC53449i1<AbstractC22780c1> interfaceC53449i12) {
            this.f78939d = c46343a;
            this.f78940e = interfaceC22809q0;
            this.f78941f = interfaceC53426d3;
            this.f78942g = interfaceC53449i1;
            this.f78943h = str;
            this.f78944i = interfaceC53449i12;
        }

        /* renamed from: i */
        public static final Unit m66843i(InterfaceC22809q0 interfaceC22809q0, int i14, ProductReviews.Detail detail, InterfaceC53426d3 interfaceC53426d3) {
            String id4 = detail.getProductReviewFragment().getId();
            String impressionAnalytics = detail.getProductReviewFragment().getImpressionAnalytics();
            ReviewsListData reviewsListData = (ReviewsListData) interfaceC53426d3.getValue();
            interfaceC22809q0.mo66855O2(i14, id4, impressionAnalytics, reviewsListData != null ? reviewsListData.getImpressionAnalytics() : null);
            return Unit.f159932a;
        }

        /* renamed from: k */
        public static final Unit m66844k(InterfaceC53449i1 interfaceC53449i1, AbstractC22780c1 it) {
            Intrinsics.checkNotNullParameter(it, "it");
            if (!(it instanceof AbstractC22780c1.a)) {
                throw new NoWhenBranchMatchedException();
            }
            interfaceC53449i1.setValue(it);
            return Unit.f159932a;
        }

        /* renamed from: h */
        public final void m66845h(InterfaceC2082c items, final int i14, InterfaceC3048a interfaceC3048a, int i15) {
            int i16;
            Intrinsics.checkNotNullParameter(items, "$this$items");
            if ((i15 & 48) == 0) {
                i16 = i15 | (interfaceC3048a.mo12283y(i14) ? 32 : 16);
            } else {
                i16 = i15;
            }
            if ((i16 & 145) == 144 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-2040877502, i16, -1, "com.eg.shareduicomponents.product.reviewDetails.reviewslist.ProductReviewsList.<anonymous>.<anonymous>.<anonymous> (ProductReviewsList.kt:268)");
            }
            final ProductReviews.Detail detailM145985f = this.f78939d.m145985f(i14);
            if (detailM145985f != null) {
                int i17 = i16;
                final InterfaceC22809q0 interfaceC22809q0 = this.f78940e;
                final InterfaceC53426d3<ReviewsListData> interfaceC53426d3 = this.f78941f;
                InterfaceC53449i1<AbstractC25287l> interfaceC53449i1 = this.f78942g;
                String str = this.f78943h;
                final InterfaceC53449i1<AbstractC22780c1> interfaceC53449i12 = this.f78944i;
                Modifier.Companion companion = Modifier.INSTANCE;
                String id4 = detailM145985f.getProductReviewFragment().getId();
                interfaceC3048a.mo12271u(-1332490163);
                boolean zMo12203Q = ((i17 & 112) == 32) | interfaceC3048a.mo12203Q(interfaceC22809q0) | interfaceC3048a.mo12203Q(detailM145985f) | interfaceC3048a.mo12268t(interfaceC53426d3);
                Object objMo12199O = interfaceC3048a.mo12199O();
                if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function0() { // from class: dn2.n0
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C22795j0.h.m66843i(interfaceC22809q0, i14, detailM145985f, interfaceC53426d3);
                        }
                    };
                    interfaceC3048a.mo12187I(objMo12199O);
                }
                interfaceC3048a.mo12262r();
                Modifier modifierM245735z = C78233p.m245735z(companion, id4, null, false, true, false, null, (Function0) objMo12199O, 50, null);
                ProductReviewFragment productReviewFragment = detailM145985f.getProductReviewFragment();
                AbstractC25287l value = interfaceC53449i1.getValue();
                AbstractC25287l.ScrollTo scrollTo = value instanceof AbstractC25287l.ScrollTo ? (AbstractC25287l.ScrollTo) value : null;
                Integer numValueOf = scrollTo != null ? Integer.valueOf(scrollTo.getIndex()) : null;
                interfaceC3048a.mo12271u(-1332463354);
                Object objMo12199O2 = interfaceC3048a.mo12199O();
                if (objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O2 = new Function1() { // from class: dn2.o0
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C22795j0.h.m66844k(interfaceC53449i12, (AbstractC22780c1) obj);
                        }
                    };
                    interfaceC3048a.mo12187I(objMo12199O2);
                }
                interfaceC3048a.mo12262r();
                C22779c0.m66767X(i14, str, interfaceC22809q0, productReviewFragment, (Function1) objMo12199O2, modifierM245735z, numValueOf, interfaceC3048a, ((i17 >> 3) & 14) | 24576, 0);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function4
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2082c interfaceC2082c, Integer num, InterfaceC3048a interfaceC3048a, Integer num2) {
            m66845h(interfaceC2082c, num.intValue(), interfaceC3048a, num2.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: ProductReviewsList.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: dn2.j0$i */
    public static final class i implements Function3<InterfaceC2082c, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC53426d3<ReviewsListData> f78945d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC22809q0 f78946e;

        public i(InterfaceC53426d3<ReviewsListData> interfaceC53426d3, InterfaceC22809q0 interfaceC22809q0) {
            this.f78945d = interfaceC53426d3;
            this.f78946e = interfaceC22809q0;
        }

        /* renamed from: h */
        public static final Unit m66847h(InterfaceC22809q0 interfaceC22809q0, InterfaceC53426d3 interfaceC53426d3) {
            ReviewsListData reviewsListData = (ReviewsListData) interfaceC53426d3.getValue();
            interfaceC22809q0.mo66850C(reviewsListData != null ? reviewsListData.getImpressionAnalytics() : null);
            return Unit.f159932a;
        }

        /* renamed from: g */
        public final void m66848g(InterfaceC2082c item, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(item, "$this$item");
            if ((i14 & 17) == 16 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1911693648, i14, -1, "com.eg.shareduicomponents.product.reviewDetails.reviewslist.ProductReviewsList.<anonymous>.<anonymous>.<anonymous> (ProductReviewsList.kt:303)");
            }
            Modifier modifierM7350m = C1998d1.m7350m(Modifier.INSTANCE, 0.0f, C18518c.f60317a.m48128C5(interfaceC3048a, C18518c.f60318b), 1, null);
            ReviewsListData value = this.f78945d.getValue();
            String strValueOf = String.valueOf(value != null ? value.hashCode() : 0);
            interfaceC3048a.mo12271u(-789768015);
            boolean zMo12203Q = interfaceC3048a.mo12203Q(this.f78946e) | interfaceC3048a.mo12268t(this.f78945d);
            final InterfaceC22809q0 interfaceC22809q0 = this.f78946e;
            final InterfaceC53426d3<ReviewsListData> interfaceC53426d3 = this.f78945d;
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: dn2.p0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C22795j0.i.m66847h(interfaceC22809q0, interfaceC53426d3);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            Modifier modifierM245735z = C78233p.m245735z(modifierM7350m, strValueOf, null, false, true, false, null, (Function0) objMo12199O, 50, null);
            ReviewsListData value2 = this.f78945d.getValue();
            C32437d0.m96045d(value2 != null ? value2.getNoResultsMessage() : null, modifierM245735z, interfaceC3048a, 0, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2082c interfaceC2082c, InterfaceC3048a interfaceC3048a, Integer num) {
            m66848g(interfaceC2082c, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: ProductReviewsList.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.product.reviewDetails.reviewslist.ProductReviewsListKt$ProductReviewsList$5$1", m123675f = "ProductReviewsList.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: dn2.j0$j */
    public static final class j extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f78947d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC53449i1<AbstractC25287l> f78948e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC84103o0 f78949f;

        /* renamed from: g */
        public final /* synthetic */ LazyListState f78950g;

        /* renamed from: h */
        public final /* synthetic */ List<EnumC6753b> f78951h;

        /* compiled from: ProductReviewsList.kt */
        @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
        @DebugMetadata(m123674c = "com.eg.shareduicomponents.product.reviewDetails.reviewslist.ProductReviewsListKt$ProductReviewsList$5$1$1", m123675f = "ProductReviewsList.kt", m123676l = {335}, m123677m = "invokeSuspend")
        /* renamed from: dn2.j0$j$a */
        public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

            /* renamed from: d */
            public int f78952d;

            /* renamed from: e */
            public final /* synthetic */ LazyListState f78953e;

            /* renamed from: f */
            public final /* synthetic */ AbstractC25287l f78954f;

            /* renamed from: g */
            public final /* synthetic */ List<EnumC6753b> f78955g;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public a(LazyListState lazyListState, AbstractC25287l abstractC25287l, List<? extends EnumC6753b> list, Continuation<? super a> continuation) {
                super(2, continuation);
                this.f78953e = lazyListState;
                this.f78954f = abstractC25287l;
                this.f78955g = list;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new a(this.f78953e, this.f78954f, this.f78955g, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object objM68194g = C23268a.m68194g();
                int i14 = this.f78952d;
                if (i14 == 0) {
                    ResultKt.m122984b(obj);
                    LazyListState lazyListState = this.f78953e;
                    int index = ((AbstractC25287l.ScrollTo) this.f78954f).getIndex() + this.f78955g.size();
                    this.f78952d = 1;
                    if (LazyListState.m7687H(lazyListState, index, 0, this, 2, null) == objM68194g) {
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
            public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
                return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public j(InterfaceC53449i1<AbstractC25287l> interfaceC53449i1, InterfaceC84103o0 interfaceC84103o0, LazyListState lazyListState, List<? extends EnumC6753b> list, Continuation<? super j> continuation) {
            super(2, continuation);
            this.f78948e = interfaceC53449i1;
            this.f78949f = interfaceC84103o0;
            this.f78950g = lazyListState;
            this.f78951h = list;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new j(this.f78948e, this.f78949f, this.f78950g, this.f78951h, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f78947d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            AbstractC25287l value = this.f78948e.getValue();
            if (value instanceof AbstractC25287l.ScrollTo) {
                C84086k.m264625d(this.f78949f, null, null, new a(this.f78950g, value, this.f78951h, null), 3, null);
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((j) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: Effects.kt */
    @Metadata(m122959d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m122960d2 = {"dn2/j0$k", "Ln0/c0;", "", "dispose", "()V", "runtime_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: dn2.j0$k */
    public static final class k implements InterfaceC53418c0 {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC22809q0 f78956a;

        public k(InterfaceC22809q0 interfaceC22809q0) {
            this.f78956a = interfaceC22809q0;
        }

        @Override // kotlin.InterfaceC53418c0
        public void dispose() {
            this.f78956a.dispose();
        }
    }

    /* compiled from: ProductReviewsList.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: dn2.j0$l */
    public /* synthetic */ class l {

        /* renamed from: a */
        public static final /* synthetic */ int[] f78957a;

        static {
            int[] iArr = new int[EnumC6753b.values().length];
            try {
                iArr[EnumC6753b.f35332d.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC6753b.f35333e.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC6753b.f35334f.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[EnumC6753b.f35335g.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[EnumC6753b.f35336h.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[EnumC6753b.f35337i.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[EnumC6753b.f35338j.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[EnumC6753b.f35339k.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            f78957a = iArr;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:107:0x0155  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x016d  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x018c  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x01b1  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x0227  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0242  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x027f  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x0294  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x02b0  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x02c3  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x02d9  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x02eb  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x02f7  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x0310  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x0365  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x03a0  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x03bf  */
    /* JADX WARN: Removed duplicated region for block: B:188:0x04b6  */
    /* JADX WARN: Removed duplicated region for block: B:199:0x04f6  */
    /* JADX WARN: Removed duplicated region for block: B:201:0x04fc  */
    /* JADX WARN: Removed duplicated region for block: B:204:0x0513  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00c2  */
    /* renamed from: g */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m66819g(androidx.compose.p019ui.Modifier r42, vz2.AbstractC78634e r43, @org.jetbrains.annotations.NotNull final java.lang.String r44, @org.jetbrains.annotations.NotNull final md0.ProductIdentifierInput r45, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> r46, dn2.InterfaceC22809q0 r47, java.lang.String r48, androidx.compose.runtime.InterfaceC3048a r49, final int r50, final int r51) {
        /*
            Method dump skipped, instructions count: 1334
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: dn2.C22795j0.m66819g(androidx.compose.ui.Modifier, vz2.e, java.lang.String, md0.jx2, kotlin.jvm.functions.Function1, dn2.q0, java.lang.String, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: h */
    public static final int m66820h(LazyListState lazyListState) {
        return lazyListState.m7718t().getTotalItemsCount();
    }

    /* renamed from: i */
    public static final int m66821i(InterfaceC53426d3<Integer> interfaceC53426d3) {
        return interfaceC53426d3.getValue().intValue();
    }

    /* renamed from: j */
    public static final Unit m66822j(List list, InterfaceC53426d3 interfaceC53426d3, C46343a c46343a, InterfaceC53426d3 interfaceC53426d32, InterfaceC53426d3 interfaceC53426d33, Function1 function1, boolean z14, InterfaceC22809q0 interfaceC22809q0, InterfaceC53449i1 interfaceC53449i1, InterfaceC53449i1 interfaceC53449i12, String str, InterfaceC53449i1 interfaceC53449i13, InterfaceC2252x interfaceC2252x) {
        InterfaceC2252x LazyColumn = interfaceC2252x;
        Intrinsics.checkNotNullParameter(LazyColumn, "$this$LazyColumn");
        Iterator it = list.iterator();
        while (it.hasNext()) {
            switch (l.f78957a[((EnumC6753b) it.next()).ordinal()]) {
                case 1:
                    InterfaceC2252x.m8447f(interfaceC2252x, null, null, C22772a.f78803a.m66735a(), 3, null);
                    LazyColumn = interfaceC2252x;
                case 2:
                    InterfaceC2252x.m8447f(interfaceC2252x, null, null, C76975c.m241306c(407623155, true, new b(interfaceC53426d33, function1)), 3, null);
                    LazyColumn = interfaceC2252x;
                case 3:
                    InterfaceC2252x.m8447f(interfaceC2252x, null, null, C76975c.m241306c(400242834, true, new c(interfaceC53426d33, z14)), 3, null);
                    LazyColumn = interfaceC2252x;
                case 4:
                    InterfaceC2252x.m8447f(interfaceC2252x, null, null, C76975c.m241306c(392862513, true, new d(z14, interfaceC53426d33, interfaceC22809q0, interfaceC53449i1)), 3, null);
                    LazyColumn = interfaceC2252x;
                case 5:
                    InterfaceC2252x.m8447f(interfaceC2252x, null, null, C76975c.m241306c(385482192, true, new e(interfaceC53426d33, interfaceC22809q0)), 3, null);
                    LazyColumn = interfaceC2252x;
                case 6:
                    InterfaceC2252x.m8447f(interfaceC2252x, null, null, C76975c.m241306c(378101871, true, new f(interfaceC53426d33)), 3, null);
                    LazyColumn = interfaceC2252x;
                case 7:
                    InterfaceC2252x.m8447f(interfaceC2252x, null, null, C22772a.f78803a.m66736b(), 3, null);
                    LazyColumn = interfaceC2252x;
                case 8:
                    InterfaceC2252x.m8447f(LazyColumn, null, null, C76975c.m241306c(363341229, true, new g(interfaceC53426d33)), 3, null);
                    LazyColumn = interfaceC2252x;
                default:
                    throw new NoWhenBranchMatchedException();
            }
        }
        if (((AbstractC27658a) interfaceC53426d3.getValue()).m82231a()) {
            InterfaceC2252x.m8446e(interfaceC2252x, c46343a.m145986g(), null, null, C76975c.m241306c(-2040877502, true, new h(c46343a, interfaceC22809q0, interfaceC53426d32, interfaceC53449i12, str, interfaceC53449i13)), 6, null);
        }
        ReviewsListData reviewsListData = (ReviewsListData) interfaceC53426d32.getValue();
        if ((reviewsListData != null ? reviewsListData.getNoResultsMessage() : null) != null) {
            InterfaceC2252x.m8447f(interfaceC2252x, null, null, C76975c.m241306c(-1911693648, true, new i(interfaceC53426d32, interfaceC22809q0)), 3, null);
        }
        if (((AbstractC27658a) interfaceC53426d3.getValue()).m82232b()) {
            InterfaceC2252x.m8447f(interfaceC2252x, null, null, C22772a.f78803a.m66737c(), 3, null);
        }
        return Unit.f159932a;
    }

    /* renamed from: k */
    public static final InterfaceC53418c0 m66823k(InterfaceC22809q0 interfaceC22809q0, C53423d0 DisposableEffect) {
        Intrinsics.checkNotNullParameter(DisposableEffect, "$this$DisposableEffect");
        return new k(interfaceC22809q0);
    }

    /* renamed from: l */
    public static final Unit m66824l(Modifier modifier, AbstractC78634e abstractC78634e, String str, ProductIdentifierInput productIdentifierInput, Function1 function1, InterfaceC22809q0 interfaceC22809q0, String str2, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m66819g(modifier, abstractC78634e, str, productIdentifierInput, function1, interfaceC22809q0, str2, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: m */
    public static final Unit m66825m(InterfaceC53449i1 interfaceC53449i1) {
        interfaceC53449i1.setValue(null);
        return Unit.f159932a;
    }

    /* renamed from: n */
    public static final boolean m66826n(InterfaceC53426d3 interfaceC53426d3, InterfaceC53426d3 interfaceC53426d32, C46343a c46343a) {
        if (!((ProductReviewsOverlayState) interfaceC53426d3.getValue()).m75034f()) {
            return false;
        }
        ReviewsListData reviewsListData = (ReviewsListData) interfaceC53426d32.getValue();
        return (reviewsListData != null ? reviewsListData.getNoResultsMessage() : null) == null && c46343a.m145986g() == 0;
    }

    /* renamed from: p */
    public static final AbstractC25287l m66828p(C46343a<ProductReviews.Detail> c46343a, String str) {
        ProductReviewFragment productReviewFragment;
        if (StringsKt.m130339n0(str) || c46343a.m145986g() > 10) {
            return AbstractC25287l.a.f91164a;
        }
        if (c46343a.m145986g() <= 0) {
            return AbstractC25287l.c.f91166a;
        }
        int iM145986g = c46343a.m145986g();
        for (int i14 = 0; i14 < iM145986g; i14++) {
            ProductReviews.Detail detailM145989j = c46343a.m145989j(i14);
            if (Intrinsics.m123810e((detailM145989j == null || (productReviewFragment = detailM145989j.getProductReviewFragment()) == null) ? null : productReviewFragment.getId(), str)) {
                return new AbstractC25287l.ScrollTo(i14);
            }
        }
        return AbstractC25287l.a.f91164a;
    }
}
