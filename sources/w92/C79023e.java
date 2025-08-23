package w92;

import android.content.res.Configuration;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.InterfaceC2030n;
import androidx.compose.foundation.pager.C2287l;
import androidx.compose.foundation.pager.InterfaceC2281f;
import androidx.compose.foundation.pager.InterfaceC2296u;
import androidx.compose.foundation.pager.PagerState;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.C3351x0;
import androidx.compose.p019ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import aw3.C5608k;
import aw3.InterfaceC5604i;
import aw3.InterfaceC5606j;
import com.expedia.bookingservicing.common.tracking.TrackingConstantsKt;
import com.expediagroup.egds.tokens.C18518c;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LayoutFlexItemElement;
import du3.C23268a;
import kotlin.C53493s2;
import kotlin.C53512x1;
import kotlin.InterfaceC53449i1;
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
import kotlin.jvm.functions.Function5;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import lu3.C45420c;
import ma3.EnumC46542e;
import p396l2.C42759h;
import p396l2.C42769r;
import p658v0.C76975c;
import w92.C79023e;
import xv3.C84086k;
import xv3.InterfaceC84103o0;

/* compiled from: InsurtechCarousel.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\u001a{\u0010\u000f\u001a\u00020\n2\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00002\b\b\u0002\u0010\b\u001a\u00020\u00072\u0014\b\u0002\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\n0\t2$\u0010\u000e\u001a \u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\r\u0012\u0004\u0012\u00020\n0\fH\u0001¢\u0006\u0004\b\u000f\u0010\u0010\u001a\u0017\u0010\u0012\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\u0004H\u0003¢\u0006\u0004\b\u0012\u0010\u0013\u001a\u000f\u0010\u0014\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u0014\u0010\u0015¨\u0006\u0017²\u0006\u000e\u0010\u0016\u001a\u00020\u00008\n@\nX\u008a\u008e\u0002"}, m122960d2 = {"", "size", "Landroidx/compose/ui/Modifier;", "modifier", "Ll2/h;", "pageSpacing", "initialPageIndex", "Landroidx/compose/foundation/pager/PagerState;", "state", "Lkotlin/Function1;", "", "onPageChanged", "Lkotlin/Function3;", "Lkotlin/Function0;", "content", "d", "(ILandroidx/compose/ui/Modifier;FILandroidx/compose/foundation/pager/PagerState;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function5;Landroidx/compose/runtime/a;II)V", LayoutFlexItemElement.JSON_PROPERTY_MAX_WIDTH, "m", "(FLandroidx/compose/runtime/a;I)F", "n", "(Landroidx/compose/runtime/a;I)I", "pageHeight", "insurtech_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: w92.e */
/* loaded from: classes19.dex */
public final class C79023e {

    /* compiled from: InsurtechCarousel.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.insurtech.internal.insurtechCarousel.InsurtechCarouselKt$InsurtechCarousel$3$1", m123675f = "InsurtechCarousel.kt", m123676l = {TrackingConstantsKt.BOOKING_SERVICING_CANCEL_SCREEN_CONFIRM_FUNNEL_LOC_FLIGHT}, m123677m = "invokeSuspend")
    /* renamed from: w92.e$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f324341d;

        /* renamed from: e */
        public final /* synthetic */ PagerState f324342e;

        /* renamed from: f */
        public final /* synthetic */ Function1<Integer, Unit> f324343f;

        /* compiled from: InsurtechCarousel.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: w92.e$a$a, reason: collision with other inner class name */
        public static final class C90279a<T> implements InterfaceC5606j {

            /* renamed from: d */
            public final /* synthetic */ Function1<Integer, Unit> f324344d;

            /* JADX WARN: Multi-variable type inference failed */
            public C90279a(Function1<? super Integer, Unit> function1) {
                this.f324344d = function1;
            }

            /* renamed from: a */
            public final Object m248066a(int i14, Continuation<? super Unit> continuation) {
                this.f324344d.invoke(Boxing.m123672d(i14));
                return Unit.f159932a;
            }

            @Override // aw3.InterfaceC5606j
            public /* bridge */ /* synthetic */ Object emit(Object obj, Continuation continuation) {
                return m248066a(((Number) obj).intValue(), continuation);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(PagerState pagerState, Function1<? super Integer, Unit> function1, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f324342e = pagerState;
            this.f324343f = function1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f324342e, this.f324343f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f324341d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                final PagerState pagerState = this.f324342e;
                InterfaceC5604i interfaceC5604iM25707t = C5608k.m25707t(C53493s2.m167632s(new Function0() { // from class: w92.d
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return Integer.valueOf(pagerState.getCurrentPage());
                    }
                }));
                C90279a c90279a = new C90279a(this.f324343f);
                this.f324341d = 1;
                if (interfaceC5604iM25707t.collect(c90279a, this) == objM68194g) {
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

    /* compiled from: InsurtechCarousel.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: w92.e$b */
    public static final class b implements Function3<InterfaceC2030n, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Modifier f324345d;

        /* renamed from: e */
        public final /* synthetic */ PagerState f324346e;

        /* renamed from: f */
        public final /* synthetic */ int f324347f;

        /* renamed from: g */
        public final /* synthetic */ float f324348g;

        /* renamed from: h */
        public final /* synthetic */ InterfaceC53449i1<Integer> f324349h;

        /* renamed from: i */
        public final /* synthetic */ Function5<Integer, Integer, Function0<Unit>, InterfaceC3048a, Integer, Unit> f324350i;

        /* renamed from: j */
        public final /* synthetic */ InterfaceC84103o0 f324351j;

        /* compiled from: InsurtechCarousel.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        @SourceDebugExtension
        /* renamed from: w92.e$b$a */
        public static final class a implements Function4<InterfaceC2296u, Integer, InterfaceC3048a, Integer, Unit> {

            /* renamed from: d */
            public final /* synthetic */ Function5<Integer, Integer, Function0<Unit>, InterfaceC3048a, Integer, Unit> f324352d;

            /* renamed from: e */
            public final /* synthetic */ InterfaceC84103o0 f324353e;

            /* renamed from: f */
            public final /* synthetic */ PagerState f324354f;

            /* renamed from: g */
            public final /* synthetic */ InterfaceC53449i1<Integer> f324355g;

            /* compiled from: InsurtechCarousel.kt */
            @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
            @DebugMetadata(m123674c = "com.eg.shareduicomponents.insurtech.internal.insurtechCarousel.InsurtechCarouselKt$InsurtechCarousel$4$2$1$1$1", m123675f = "InsurtechCarousel.kt", m123676l = {90}, m123677m = "invokeSuspend")
            /* renamed from: w92.e$b$a$a, reason: collision with other inner class name */
            public static final class C90280a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

                /* renamed from: d */
                public int f324356d;

                /* renamed from: e */
                public final /* synthetic */ PagerState f324357e;

                /* renamed from: f */
                public final /* synthetic */ int f324358f;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C90280a(PagerState pagerState, int i14, Continuation<? super C90280a> continuation) {
                    super(2, continuation);
                    this.f324357e = pagerState;
                    this.f324358f = i14;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    return new C90280a(this.f324357e, this.f324358f, continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    Object objM68194g = C23268a.m68194g();
                    int i14 = this.f324356d;
                    if (i14 == 0) {
                        ResultKt.m122984b(obj);
                        PagerState pagerState = this.f324357e;
                        int i15 = this.f324358f;
                        this.f324356d = 1;
                        if (PagerState.scrollToPage$default(pagerState, i15, 0.0f, this, 2, null) == objM68194g) {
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
                    return ((C90280a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
                }
            }

            /* JADX WARN: Multi-variable type inference failed */
            public a(Function5<? super Integer, ? super Integer, ? super Function0<Unit>, ? super InterfaceC3048a, ? super Integer, Unit> function5, InterfaceC84103o0 interfaceC84103o0, PagerState pagerState, InterfaceC53449i1<Integer> interfaceC53449i1) {
                this.f324352d = function5;
                this.f324353e = interfaceC84103o0;
                this.f324354f = pagerState;
                this.f324355g = interfaceC53449i1;
            }

            /* renamed from: h */
            public static final Unit m248071h(InterfaceC84103o0 interfaceC84103o0, PagerState pagerState, int i14) {
                C84086k.m264625d(interfaceC84103o0, null, null, new C90280a(pagerState, i14, null), 3, null);
                return Unit.f159932a;
            }

            /* renamed from: g */
            public final void m248072g(InterfaceC2296u HorizontalPager, final int i14, InterfaceC3048a interfaceC3048a, int i15) {
                Intrinsics.checkNotNullParameter(HorizontalPager, "$this$HorizontalPager");
                if (C3049b.m12463J()) {
                    C3049b.m12472S(1976754679, i15, -1, "com.eg.shareduicomponents.insurtech.internal.insurtechCarousel.InsurtechCarousel.<anonymous>.<anonymous> (InsurtechCarousel.kt:87)");
                }
                Function5<Integer, Integer, Function0<Unit>, InterfaceC3048a, Integer, Unit> function5 = this.f324352d;
                Integer numValueOf = Integer.valueOf(i14);
                Integer numValueOf2 = Integer.valueOf(C79023e.m248057g(this.f324355g));
                interfaceC3048a.mo12271u(-661428644);
                boolean zMo12203Q = interfaceC3048a.mo12203Q(this.f324353e) | interfaceC3048a.mo12268t(this.f324354f) | ((((i15 & 112) ^ 48) > 32 && interfaceC3048a.mo12283y(i14)) || (i15 & 48) == 32);
                final InterfaceC84103o0 interfaceC84103o0 = this.f324353e;
                final PagerState pagerState = this.f324354f;
                Object objMo12199O = interfaceC3048a.mo12199O();
                if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function0() { // from class: w92.g
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C79023e.b.a.m248071h(interfaceC84103o0, pagerState, i14);
                        }
                    };
                    interfaceC3048a.mo12187I(objMo12199O);
                }
                interfaceC3048a.mo12262r();
                function5.invoke(numValueOf, numValueOf2, (Function0) objMo12199O, interfaceC3048a, Integer.valueOf((i15 >> 3) & 14));
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }

            @Override // kotlin.jvm.functions.Function4
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2296u interfaceC2296u, Integer num, InterfaceC3048a interfaceC3048a, Integer num2) {
                m248072g(interfaceC2296u, num.intValue(), interfaceC3048a, num2.intValue());
                return Unit.f159932a;
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public b(Modifier modifier, PagerState pagerState, int i14, float f14, InterfaceC53449i1<Integer> interfaceC53449i1, Function5<? super Integer, ? super Integer, ? super Function0<Unit>, ? super InterfaceC3048a, ? super Integer, Unit> function5, InterfaceC84103o0 interfaceC84103o0) {
            this.f324345d = modifier;
            this.f324346e = pagerState;
            this.f324347f = i14;
            this.f324348g = f14;
            this.f324349h = interfaceC53449i1;
            this.f324350i = function5;
            this.f324351j = interfaceC84103o0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: h */
        public static final Unit m248068h(InterfaceC53449i1 interfaceC53449i1, C42769r c42769r) {
            C79023e.m248058h(interfaceC53449i1, C42769r.m134845f(c42769r.getPackedValue()));
            return Unit.f159932a;
        }

        /* renamed from: g */
        public final void m248069g(InterfaceC2030n BoxWithConstraints, InterfaceC3048a interfaceC3048a, int i14) {
            int i15;
            Intrinsics.checkNotNullParameter(BoxWithConstraints, "$this$BoxWithConstraints");
            if ((i14 & 6) == 0) {
                i15 = i14 | (interfaceC3048a.mo12268t(BoxWithConstraints) ? 4 : 2);
            } else {
                i15 = i14;
            }
            if ((i15 & 19) == 18 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-800553767, i15, -1, "com.eg.shareduicomponents.insurtech.internal.insurtechCarousel.InsurtechCarousel.<anonymous> (InsurtechCarousel.kt:75)");
            }
            Modifier modifierM7569d = C2043r1.m7569d(this.f324345d, 0.0f, 1, null);
            interfaceC3048a.mo12271u(-2128967607);
            final InterfaceC53449i1<Integer> interfaceC53449i1 = this.f324349h;
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: w92.f
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C79023e.b.m248068h(interfaceC53449i1, (C42769r) obj);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            Modifier modifierM15206a = C3519q2.m15206a(C3351x0.m14163a(modifierM7569d, (Function1) objMo12199O), "Insurtech Carousel");
            InterfaceC2281f.b bVar = new InterfaceC2281f.b(C42759h.m134762p(C79023e.m248063m(BoxWithConstraints.mo7530f(), interfaceC3048a, 0) - C18518c.f60317a.m48509y5(interfaceC3048a, C18518c.f60318b)), null);
            InterfaceC3070c.c cVarM12809l = InterfaceC3070c.INSTANCE.m12809l();
            PagerState pagerState = this.f324346e;
            C2287l.m8566a(pagerState, modifierM15206a, null, bVar, this.f324347f, this.f324348g, cVarM12809l, null, true, false, null, null, null, C76975c.m241308e(1976754679, true, new a(this.f324350i, this.f324351j, pagerState, this.f324349h), interfaceC3048a, 54), interfaceC3048a, 102236160, 3072, 7812);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2030n interfaceC2030n, InterfaceC3048a interfaceC3048a, Integer num) {
            m248069g(interfaceC2030n, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0120  */
    /* JADX WARN: Removed duplicated region for block: B:101:0x012b  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x012e  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x0131  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x0136  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x0172  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x0178  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x019e  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x01ae  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x01c0  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x01e6  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x021a  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x0224  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x022a  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x0268  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x0276  */
    /* JADX WARN: Removed duplicated region for block: B:157:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x004b  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00bf  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x00eb  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0117  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0119  */
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m248054d(final int r22, androidx.compose.p019ui.Modifier r23, float r24, int r25, androidx.compose.foundation.pager.PagerState r26, kotlin.jvm.functions.Function1<? super java.lang.Integer, kotlin.Unit> r27, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function5<? super java.lang.Integer, ? super java.lang.Integer, ? super kotlin.jvm.functions.Function0<kotlin.Unit>, ? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r28, androidx.compose.runtime.InterfaceC3048a r29, final int r30, final int r31) {
        /*
            Method dump skipped, instructions count: 645
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: w92.C79023e.m248054d(int, androidx.compose.ui.Modifier, float, int, androidx.compose.foundation.pager.PagerState, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function5, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: f */
    public static final Unit m248056f(int i14) {
        return Unit.f159932a;
    }

    /* renamed from: g */
    public static final int m248057g(InterfaceC53449i1<Integer> interfaceC53449i1) {
        return interfaceC53449i1.getValue().intValue();
    }

    /* renamed from: h */
    public static final void m248058h(InterfaceC53449i1<Integer> interfaceC53449i1, int i14) {
        interfaceC53449i1.setValue(Integer.valueOf(i14));
    }

    /* renamed from: i */
    public static final Unit m248059i(int i14, Modifier modifier, float f14, int i15, PagerState pagerState, Function1 function1, Function5 function5, int i16, int i17, InterfaceC3048a interfaceC3048a, int i18) {
        m248054d(i14, modifier, f14, i15, pagerState, function1, function5, interfaceC3048a, C53512x1.m167679a(i16 | 1), i17);
        return Unit.f159932a;
    }

    /* renamed from: m */
    public static final float m248063m(float f14, InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(-1265342808);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-1265342808, i14, -1, "com.eg.shareduicomponents.insurtech.internal.insurtechCarousel.getMinWidth (InsurtechCarousel.kt:97)");
        }
        float fM134762p = C42759h.m134762p(f14 / m248064n(interfaceC3048a, 0));
        C18518c c18518c = C18518c.f60317a;
        int i15 = C18518c.f60318b;
        if (C42759h.m134761m(fM134762p, c18518c.m48271U4(interfaceC3048a, i15)) > 0) {
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            interfaceC3048a.mo12262r();
            return fM134762p;
        }
        float fM48271U4 = c18518c.m48271U4(interfaceC3048a, i15);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return fM48271U4;
    }

    /* renamed from: n */
    public static final int m248064n(InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(-1889091017);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-1889091017, i14, -1, "com.eg.shareduicomponents.insurtech.internal.insurtechCarousel.getVisibleInsurtechShoppingCardCount (InsurtechCarousel.kt:108)");
        }
        float fM134762p = C42759h.m134762p(((Configuration) interfaceC3048a.mo12231e(AndroidCompositionLocals_androidKt.m14819f())).screenWidthDp);
        C42759h c42759hM134760k = C42759h.m134760k(C18518c.f60317a.m48469t5(interfaceC3048a, C18518c.f60318b));
        EnumC46542e enumC46542e = EnumC46542e.f187004e;
        int i15 = C45420c.m143231d(c42759hM134760k, C42759h.m134760k(enumC46542e.getCom.expediagroup.ui.platform.mojo.protocol.model.LayoutFlexItemElement.JSON_PROPERTY_MAX_WIDTH java.lang.String())).mo123922b(C42759h.m134760k(fM134762p)) ? 1 : C45420c.m143231d(C42759h.m134760k(enumC46542e.getCom.expediagroup.ui.platform.mojo.protocol.model.LayoutFlexItemElement.JSON_PROPERTY_MAX_WIDTH java.lang.String()), C42759h.m134760k(EnumC46542e.f187005f.getCom.expediagroup.ui.platform.mojo.protocol.model.LayoutFlexItemElement.JSON_PROPERTY_MAX_WIDTH java.lang.String())).mo123922b(C42759h.m134760k(fM134762p)) ? 2 : 3;
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return i15;
    }

    /* renamed from: e */
    public static final int m248055e(int i14) {
        return i14;
    }
}
