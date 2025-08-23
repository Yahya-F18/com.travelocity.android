package d32;

import android.content.res.Configuration;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.InterfaceC2021k;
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
import d32.C21231f;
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
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import lu3.C45420c;
import ma3.EnumC46542e;
import p396l2.C42759h;
import p396l2.C42769r;
import p658v0.C76975c;
import xv3.InterfaceC84103o0;

/* compiled from: FlightsFareCarousel.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\u001ao\u0010\u000e\u001a\u00020\n2\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00002\b\b\u0002\u0010\b\u001a\u00020\u00072\u0014\b\u0002\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\n0\t2\u0018\u0010\r\u001a\u0014\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\n0\fH\u0007¢\u0006\u0004\b\u000e\u0010\u000f\u001a\u0017\u0010\u0011\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u0004H\u0003¢\u0006\u0004\b\u0011\u0010\u0012\u001a\u000f\u0010\u0013\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u0013\u0010\u0014¨\u0006\u0016²\u0006\u000e\u0010\u0015\u001a\u00020\u00008\n@\nX\u008a\u008e\u0002"}, m122960d2 = {"", "totalFareCount", "Landroidx/compose/ui/Modifier;", "modifier", "Ll2/h;", "pageSpacing", "initialPageIndex", "Landroidx/compose/foundation/pager/PagerState;", "state", "Lkotlin/Function1;", "", "onPageChanged", "Lkotlin/Function2;", "content", "e", "(ILandroidx/compose/ui/Modifier;FILandroidx/compose/foundation/pager/PagerState;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function4;Landroidx/compose/runtime/a;II)V", LayoutFlexItemElement.JSON_PROPERTY_MAX_WIDTH, "o", "(FLandroidx/compose/runtime/a;I)F", "p", "(Landroidx/compose/runtime/a;I)I", "pageHeight", "flights_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: d32.f */
/* loaded from: classes19.dex */
public final class C21231f {

    /* compiled from: FlightsFareCarousel.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.flights.common.carousel.FlightsFareCarouselKt$FlightsFareCarousel$3$1", m123675f = "FlightsFareCarousel.kt", m123676l = {TrackingConstantsKt.BOOKING_SERVICING_CANCEL_SCREEN_CONFIRM_FUNNEL_LOC_FLIGHT}, m123677m = "invokeSuspend")
    /* renamed from: d32.f$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f73199d;

        /* renamed from: e */
        public final /* synthetic */ PagerState f73200e;

        /* renamed from: f */
        public final /* synthetic */ Function1<Integer, Unit> f73201f;

        /* compiled from: FlightsFareCarousel.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: d32.f$a$a, reason: collision with other inner class name */
        public static final class C89623a<T> implements InterfaceC5606j {

            /* renamed from: d */
            public final /* synthetic */ Function1<Integer, Unit> f73202d;

            /* JADX WARN: Multi-variable type inference failed */
            public C89623a(Function1<? super Integer, Unit> function1) {
                this.f73202d = function1;
            }

            /* renamed from: a */
            public final Object m62376a(int i14, Continuation<? super Unit> continuation) {
                this.f73202d.invoke(Boxing.m123672d(i14));
                return Unit.f159932a;
            }

            @Override // aw3.InterfaceC5606j
            public /* bridge */ /* synthetic */ Object emit(Object obj, Continuation continuation) {
                return m62376a(((Number) obj).intValue(), continuation);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(PagerState pagerState, Function1<? super Integer, Unit> function1, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f73200e = pagerState;
            this.f73201f = function1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f73200e, this.f73201f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f73199d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                final PagerState pagerState = this.f73200e;
                InterfaceC5604i interfaceC5604iM25707t = C5608k.m25707t(C53493s2.m167632s(new Function0() { // from class: d32.e
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return Integer.valueOf(pagerState.getCurrentPage());
                    }
                }));
                C89623a c89623a = new C89623a(this.f73201f);
                this.f73199d = 1;
                if (interfaceC5604iM25707t.collect(c89623a, this) == objM68194g) {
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

    /* compiled from: FlightsFareCarousel.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: d32.f$b */
    public static final class b implements Function4<InterfaceC2021k, Integer, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Function4<Integer, Integer, InterfaceC3048a, Integer, Unit> f73203d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC53449i1<Integer> f73204e;

        /* JADX WARN: Multi-variable type inference failed */
        public b(Function4<? super Integer, ? super Integer, ? super InterfaceC3048a, ? super Integer, Unit> function4, InterfaceC53449i1<Integer> interfaceC53449i1) {
            this.f73203d = function4;
            this.f73204e = interfaceC53449i1;
        }

        /* renamed from: a */
        public final void m62377a(InterfaceC2021k EGDSCarousel, int i14, InterfaceC3048a interfaceC3048a, int i15) {
            Intrinsics.checkNotNullParameter(EGDSCarousel, "$this$EGDSCarousel");
            if ((i15 & 48) == 0) {
                i15 |= interfaceC3048a.mo12283y(i14) ? 32 : 16;
            }
            if ((i15 & 145) == 144 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1470601925, i15, -1, "com.eg.shareduicomponents.flights.common.carousel.FlightsFareCarousel.<anonymous> (FlightsFareCarousel.kt:89)");
            }
            this.f73203d.invoke(Integer.valueOf(i14), Integer.valueOf(C21231f.m62367i(this.f73204e)), interfaceC3048a, Integer.valueOf((i15 >> 3) & 14));
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function4
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2021k interfaceC2021k, Integer num, InterfaceC3048a interfaceC3048a, Integer num2) {
            m62377a(interfaceC2021k, num.intValue(), interfaceC3048a, num2.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: FlightsFareCarousel.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: d32.f$c */
    public static final class c implements Function3<InterfaceC2030n, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Modifier f73205d;

        /* renamed from: e */
        public final /* synthetic */ PagerState f73206e;

        /* renamed from: f */
        public final /* synthetic */ int f73207f;

        /* renamed from: g */
        public final /* synthetic */ float f73208g;

        /* renamed from: h */
        public final /* synthetic */ InterfaceC53449i1<Integer> f73209h;

        /* renamed from: i */
        public final /* synthetic */ Function4<Integer, Integer, InterfaceC3048a, Integer, Unit> f73210i;

        /* compiled from: FlightsFareCarousel.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: d32.f$c$a */
        public static final class a implements Function4<InterfaceC2296u, Integer, InterfaceC3048a, Integer, Unit> {

            /* renamed from: d */
            public final /* synthetic */ Function4<Integer, Integer, InterfaceC3048a, Integer, Unit> f73211d;

            /* renamed from: e */
            public final /* synthetic */ InterfaceC53449i1<Integer> f73212e;

            /* JADX WARN: Multi-variable type inference failed */
            public a(Function4<? super Integer, ? super Integer, ? super InterfaceC3048a, ? super Integer, Unit> function4, InterfaceC53449i1<Integer> interfaceC53449i1) {
                this.f73211d = function4;
                this.f73212e = interfaceC53449i1;
            }

            /* renamed from: a */
            public final void m62381a(InterfaceC2296u HorizontalPager, int i14, InterfaceC3048a interfaceC3048a, int i15) {
                Intrinsics.checkNotNullParameter(HorizontalPager, "$this$HorizontalPager");
                if (C3049b.m12463J()) {
                    C3049b.m12472S(1623914803, i15, -1, "com.eg.shareduicomponents.flights.common.carousel.FlightsFareCarousel.<anonymous>.<anonymous> (FlightsFareCarousel.kt:105)");
                }
                this.f73211d.invoke(Integer.valueOf(i14), Integer.valueOf(C21231f.m62367i(this.f73212e)), interfaceC3048a, Integer.valueOf((i15 >> 3) & 14));
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }

            @Override // kotlin.jvm.functions.Function4
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2296u interfaceC2296u, Integer num, InterfaceC3048a interfaceC3048a, Integer num2) {
                m62381a(interfaceC2296u, num.intValue(), interfaceC3048a, num2.intValue());
                return Unit.f159932a;
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public c(Modifier modifier, PagerState pagerState, int i14, float f14, InterfaceC53449i1<Integer> interfaceC53449i1, Function4<? super Integer, ? super Integer, ? super InterfaceC3048a, ? super Integer, Unit> function4) {
            this.f73205d = modifier;
            this.f73206e = pagerState;
            this.f73207f = i14;
            this.f73208g = f14;
            this.f73209h = interfaceC53449i1;
            this.f73210i = function4;
        }

        /* renamed from: h */
        public static final Unit m62379h(InterfaceC53449i1 interfaceC53449i1, C42769r c42769r) {
            C21231f.m62368j(interfaceC53449i1, C42769r.m134845f(c42769r.getPackedValue()));
            return Unit.f159932a;
        }

        /* renamed from: g */
        public final void m62380g(InterfaceC2030n BoxWithConstraints, InterfaceC3048a interfaceC3048a, int i14) {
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
                C3049b.m12472S(-1652264431, i15, -1, "com.eg.shareduicomponents.flights.common.carousel.FlightsFareCarousel.<anonymous> (FlightsFareCarousel.kt:93)");
            }
            Modifier modifierM7569d = C2043r1.m7569d(this.f73205d, 0.0f, 1, null);
            interfaceC3048a.mo12271u(256540148);
            final InterfaceC53449i1<Integer> interfaceC53449i1 = this.f73209h;
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: d32.g
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C21231f.c.m62379h(interfaceC53449i1, (C42769r) obj);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            C2287l.m8566a(this.f73206e, C3519q2.m15206a(C3351x0.m14163a(modifierM7569d, (Function1) objMo12199O), "FlightsFareCarousel"), null, new InterfaceC2281f.b(C42759h.m134762p(C21231f.m62373o(BoxWithConstraints.mo7530f(), interfaceC3048a, 0) - C18518c.f60317a.m48509y5(interfaceC3048a, C18518c.f60318b)), null), this.f73207f, this.f73208g, InterfaceC3070c.INSTANCE.m12809l(), null, true, false, null, null, null, C76975c.m241308e(1623914803, true, new a(this.f73210i, this.f73209h), interfaceC3048a, 54), interfaceC3048a, 102236160, 3072, 7812);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2030n interfaceC2030n, InterfaceC3048a interfaceC3048a, Integer num) {
            m62380g(interfaceC2030n, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0121  */
    /* JADX WARN: Removed duplicated region for block: B:102:0x0130  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x0135  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x0138  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x013d  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x0176  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x017a  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x01a1  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x01b1  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x01cd  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x0203  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x020d  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x0213  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x0243  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x02c6  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x02ff  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x0312  */
    /* JADX WARN: Removed duplicated region for block: B:162:? A[RETURN, SYNTHETIC] */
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
    /* JADX WARN: Removed duplicated region for block: B:83:0x00eb  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0117  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0119  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x011c  */
    /* renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m62363e(final int r24, androidx.compose.p019ui.Modifier r25, float r26, int r27, androidx.compose.foundation.pager.PagerState r28, kotlin.jvm.functions.Function1<? super java.lang.Integer, kotlin.Unit> r29, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function4<? super java.lang.Integer, ? super java.lang.Integer, ? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r30, androidx.compose.runtime.InterfaceC3048a r31, final int r32, final int r33) {
        /*
            Method dump skipped, instructions count: 803
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: d32.C21231f.m62363e(int, androidx.compose.ui.Modifier, float, int, androidx.compose.foundation.pager.PagerState, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function4, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: g */
    public static final Unit m62365g(int i14, Modifier modifier, float f14, int i15, PagerState pagerState, Function1 function1, Function4 function4, int i16, int i17, InterfaceC3048a interfaceC3048a, int i18) {
        m62363e(i14, modifier, f14, i15, pagerState, function1, function4, interfaceC3048a, C53512x1.m167679a(i16 | 1), i17);
        return Unit.f159932a;
    }

    /* renamed from: h */
    public static final Unit m62366h(int i14) {
        return Unit.f159932a;
    }

    /* renamed from: i */
    public static final int m62367i(InterfaceC53449i1<Integer> interfaceC53449i1) {
        return interfaceC53449i1.getValue().intValue();
    }

    /* renamed from: j */
    public static final void m62368j(InterfaceC53449i1<Integer> interfaceC53449i1, int i14) {
        interfaceC53449i1.setValue(Integer.valueOf(i14));
    }

    /* renamed from: k */
    public static final Unit m62369k(InterfaceC53449i1 interfaceC53449i1, C42769r c42769r) {
        m62368j(interfaceC53449i1, C42769r.m134845f(c42769r.getPackedValue()));
        return Unit.f159932a;
    }

    /* renamed from: o */
    public static final float m62373o(float f14, InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(1456440365);
        if (C3049b.m12463J()) {
            C3049b.m12472S(1456440365, i14, -1, "com.eg.shareduicomponents.flights.common.carousel.getMinWidth (FlightsFareCarousel.kt:122)");
        }
        float fM134762p = C42759h.m134762p(f14 / m62374p(interfaceC3048a, 0));
        C18518c c18518c = C18518c.f60317a;
        int i15 = C18518c.f60318b;
        if (C42759h.m134761m(fM134762p, c18518c.m48302Y4(interfaceC3048a, i15)) > 0) {
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            interfaceC3048a.mo12262r();
            return fM134762p;
        }
        float fM48302Y4 = c18518c.m48302Y4(interfaceC3048a, i15);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return fM48302Y4;
    }

    /* renamed from: p */
    public static final int m62374p(InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(966811943);
        if (C3049b.m12463J()) {
            C3049b.m12472S(966811943, i14, -1, "com.eg.shareduicomponents.flights.common.carousel.getVisibleFlightFareCardCount (FlightsFareCarousel.kt:138)");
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

    /* renamed from: f */
    public static final int m62364f(int i14) {
        return i14;
    }
}
