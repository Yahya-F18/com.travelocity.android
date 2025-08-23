package b72;

import androidx.compose.foundation.gestures.C1900a0;
import androidx.compose.foundation.gestures.C1934q0;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.C2024l;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.pager.InterfaceC2296u;
import androidx.compose.foundation.pager.PagerState;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import b72.C6135j;
import com.expedia.cars.utils.TimeFormattersKt;
import com.onetrust.otpublishers.headless.Public.OTUIDisplayReason.OTUIDisplayReasonCode;
import du3.C23268a;
import java.util.ArrayList;
import java.util.List;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53480p1;
import kotlin.C53512x1;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53429e1;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.C41063f;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import p165d1.C21061g;
import p421m1.InterfaceC45848c;
import p421m1.InterfaceC45853e0;
import w62.C78920h;
import xv3.C84086k;
import xv3.C84107p0;
import xv3.C84143y0;
import xv3.InterfaceC84103o0;

/* compiled from: StoriesSlider.kt */
@Metadata(m122959d1 = {"\u0000R\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u0006\u001a\u009d\u0001\u0010\u0014\u001a\u00020\u000f2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\b2\u0014\b\u0002\u0010\f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u000b0\n2\u000e\b\u0002\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00060\u000b2\u0016\b\u0002\u0010\u0010\u001a\u0010\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000e2\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u000f0\u00112\u0012\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u000f0\u000eH\u0007¢\u0006\u0004\b\u0014\u0010\u0015\u001a\u008b\u0001\u0010\u001b\u001a\u00020\u000f2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\u000e\b\u0002\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00060\u000b2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00060\u000b2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u0018\u001a\u00020\u00172\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00190\n2\u0016\b\u0002\u0010\u0010\u001a\u0010\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000e2\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0011H\u0003¢\u0006\u0004\b\u001b\u0010\u001c\u001aS\u0010!\u001a\u00020\u000f2\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0016\u001a\u00020\u00062\b\b\u0002\u0010\u001d\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u000e\b\u0002\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u001e0\u000b2\f\u0010 \u001a\b\u0012\u0004\u0012\u00020\u000f0\u0011H\u0007¢\u0006\u0004\b!\u0010\"¨\u0006$²\u0006\f\u0010#\u001a\u00020\u001e8\nX\u008a\u0084\u0002"}, m122960d2 = {"", "numberOfPages", "Lb72/b;", "configuration", "Landroidx/compose/ui/Modifier;", "modifier", "", "showLastPageProgress", "Landroidx/compose/foundation/pager/PagerState;", "pagerState", "", "Ln0/i1;", "slideStartProgress", "pauseTimer", "Lkotlin/Function1;", "", "onEveryStoryChange", "Lkotlin/Function0;", "onComplete", "content", "o", "(ILb72/b;Landroidx/compose/ui/Modifier;ZLandroidx/compose/foundation/pager/PagerState;Ljava/util/List;Ln0/i1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/a;II)V", "startProgress", "Lxv3/o0;", "coroutineScope", "Ln0/e1;", "reelsProgress", "h", "(ILb72/b;Landroidx/compose/ui/Modifier;Ln0/i1;Ln0/i1;Landroidx/compose/foundation/pager/PagerState;Lxv3/o0;Ljava/util/List;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;II)V", "onPauseTimer", "", "progress", "onAnimationEnd", "k", "(Landroidx/compose/ui/Modifier;ZZLb72/b;Ln0/i1;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;II)V", "animatedProgress", "global-navigation_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: b72.j */
/* loaded from: classes19.dex */
public final class C6135j {

    /* compiled from: StoriesSlider.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.globalnav.nextclickexperience.storiesslider.StoriesSliderKt$SliderIndicatorsRow$2$1$1$1", m123675f = "StoriesSlider.kt", m123676l = {OTUIDisplayReasonCode.UIShownCode.PC_SHOWN_SHOW_PC_CALLED}, m123677m = "invokeSuspend")
    /* renamed from: b72.j$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f32123d;

        /* renamed from: e */
        public int f32124e;

        /* renamed from: f */
        public final /* synthetic */ PagerState f32125f;

        /* renamed from: g */
        public final /* synthetic */ int f32126g;

        /* renamed from: h */
        public final /* synthetic */ Function1<Integer, Unit> f32127h;

        /* renamed from: i */
        public final /* synthetic */ StoriesSliderConfiguration f32128i;

        /* renamed from: j */
        public final /* synthetic */ Function0<Unit> f32129j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(PagerState pagerState, int i14, Function1<? super Integer, Unit> function1, StoriesSliderConfiguration storiesSliderConfiguration, Function0<Unit> function0, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f32125f = pagerState;
            this.f32126g = i14;
            this.f32127h = function1;
            this.f32128i = storiesSliderConfiguration;
            this.f32129j = function0;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f32125f, this.f32126g, this.f32127h, this.f32128i, this.f32129j, continuation);
        }

        /* JADX WARN: Removed duplicated region for block: B:20:0x004b  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r5) {
            /*
                r4 = this;
                java.lang.Object r0 = du3.C23268a.m68194g()
                int r1 = r4.f32124e
                r2 = 1
                if (r1 == 0) goto L19
                if (r1 != r2) goto L11
                int r0 = r4.f32123d
                kotlin.ResultKt.m122984b(r5)
                goto L46
            L11:
                java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                r4.<init>(r5)
                throw r4
            L19:
                kotlin.ResultKt.m122984b(r5)
                androidx.compose.foundation.pager.PagerState r5 = r4.f32125f
                int r5 = r5.getCurrentPage()
                int r5 = r5 + r2
                int r1 = r4.f32126g
                if (r5 >= r1) goto L47
                kotlin.jvm.functions.Function1<java.lang.Integer, kotlin.Unit> r1 = r4.f32127h
                if (r1 == 0) goto L32
                java.lang.Integer r3 = kotlin.coroutines.jvm.internal.Boxing.m123672d(r5)
                r1.invoke(r3)
            L32:
                androidx.compose.foundation.pager.PagerState r1 = r4.f32125f
                b72.b r3 = r4.f32128i
                boolean r3 = r3.getAnimatePageChange()
                r4.f32123d = r5
                r4.f32124e = r2
                java.lang.Object r1 = w62.C78920h.m247768v(r1, r5, r3, r4)
                if (r1 != r0) goto L45
                return r0
            L45:
                r0 = r5
            L46:
                r5 = r0
            L47:
                int r0 = r4.f32126g
                if (r5 != r0) goto L50
                kotlin.jvm.functions.Function0<kotlin.Unit> r4 = r4.f32129j
                r4.invoke()
            L50:
                kotlin.Unit r4 = kotlin.Unit.f159932a
                return r4
            */
            throw new UnsupportedOperationException("Method not decompiled: b72.C6135j.a.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: StoriesSlider.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.globalnav.nextclickexperience.storiesslider.StoriesSliderKt$SliderProgressIndicator$2$1", m123675f = "StoriesSlider.kt", m123676l = {247}, m123677m = "invokeSuspend")
    /* renamed from: b72.j$b */
    public static final class b extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f32130d;

        /* renamed from: e */
        public /* synthetic */ Object f32131e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC53449i1<Float> f32132f;

        /* renamed from: g */
        public final /* synthetic */ boolean f32133g;

        /* renamed from: h */
        public final /* synthetic */ long f32134h;

        /* renamed from: i */
        public final /* synthetic */ Function0<Unit> f32135i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(InterfaceC53449i1<Float> interfaceC53449i1, boolean z14, long j14, Function0<Unit> function0, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f32132f = interfaceC53449i1;
            this.f32133g = z14;
            this.f32134h = j14;
            this.f32135i = function0;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            b bVar = new b(this.f32132f, this.f32133g, this.f32134h, this.f32135i, continuation);
            bVar.f32131e = obj;
            return bVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            InterfaceC84103o0 interfaceC84103o0;
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f32130d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                interfaceC84103o0 = (InterfaceC84103o0) this.f32131e;
            } else {
                if (i14 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                interfaceC84103o0 = (InterfaceC84103o0) this.f32131e;
                ResultKt.m122984b(obj);
            }
            while (this.f32132f.getValue().floatValue() < 1.0f && C84107p0.m264720g(interfaceC84103o0) && !this.f32133g) {
                InterfaceC53449i1<Float> interfaceC53449i1 = this.f32132f;
                interfaceC53449i1.setValue(Boxing.m123671c(interfaceC53449i1.getValue().floatValue() + 0.01f));
                long j14 = this.f32134h;
                this.f32131e = interfaceC84103o0;
                this.f32130d = 1;
                if (C84143y0.m264760b(j14, this) == objM68194g) {
                    return objM68194g;
                }
            }
            if (!this.f32133g) {
                this.f32135i.invoke();
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((b) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: StoriesSlider.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.globalnav.nextclickexperience.storiesslider.StoriesSliderKt$StoriesSlider$4$1", m123675f = "StoriesSlider.kt", m123676l = {}, m123677m = "invokeSuspend")
    @SourceDebugExtension
    /* renamed from: b72.j$c */
    public static final class c extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f32136d;

        /* renamed from: e */
        public final /* synthetic */ List<InterfaceC53429e1> f32137e;

        /* renamed from: f */
        public final /* synthetic */ PagerState f32138f;

        /* renamed from: g */
        public final /* synthetic */ int f32139g;

        /* renamed from: h */
        public final /* synthetic */ boolean f32140h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public c(List<? extends InterfaceC53429e1> list, PagerState pagerState, int i14, boolean z14, Continuation<? super c> continuation) {
            super(2, continuation);
            this.f32137e = list;
            this.f32138f = pagerState;
            this.f32139g = i14;
            this.f32140h = z14;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new c(this.f32137e, this.f32138f, this.f32139g, this.f32140h, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f32136d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            List<InterfaceC53429e1> list = this.f32137e;
            PagerState pagerState = this.f32138f;
            int i14 = this.f32139g;
            boolean z14 = this.f32140h;
            int i15 = 0;
            for (Object obj2 : list) {
                int i16 = i15 + 1;
                if (i15 < 0) {
                    C41063f.m123537x();
                }
                InterfaceC53429e1 interfaceC53429e1 = (InterfaceC53429e1) obj2;
                if (i15 == pagerState.getCurrentPage()) {
                    if (i15 != i14 - 1 || z14) {
                        interfaceC53429e1.mo12772k(0.0f);
                    } else {
                        interfaceC53429e1.mo12772k(1.0f);
                    }
                } else if (list.get(i15).mo12771a() > 0.0f) {
                    interfaceC53429e1.mo12772k(1.0f);
                }
                i15 = i16;
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((c) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: StoriesSlider.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: b72.j$d */
    public static final class d implements Function4<InterfaceC2296u, Integer, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Function3<Integer, InterfaceC3048a, Integer, Unit> f32141d;

        /* JADX WARN: Multi-variable type inference failed */
        public d(Function3<? super Integer, ? super InterfaceC3048a, ? super Integer, Unit> function3) {
            this.f32141d = function3;
        }

        /* renamed from: a */
        public final void m27228a(InterfaceC2296u HorizontalPager, int i14, InterfaceC3048a interfaceC3048a, int i15) {
            Intrinsics.checkNotNullParameter(HorizontalPager, "$this$HorizontalPager");
            if (C3049b.m12463J()) {
                C3049b.m12472S(827120287, i15, -1, "com.eg.shareduicomponents.globalnav.nextclickexperience.storiesslider.StoriesSlider.<anonymous>.<anonymous> (StoriesSlider.kt:149)");
            }
            Modifier modifierM7571f = C2043r1.m7571f(Modifier.INSTANCE, 0.0f, 1, null);
            Function3<Integer, InterfaceC3048a, Integer, Unit> function3 = this.f32141d;
            InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(InterfaceC3070c.INSTANCE.m12812o(), false);
            int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, modifierM7571f);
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7207h, companion.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion.m14362f());
            C2024l c2024l = C2024l.f10204a;
            function3.invoke(Integer.valueOf(i14), interfaceC3048a, Integer.valueOf((i15 >> 3) & 14));
            interfaceC3048a.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function4
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2296u interfaceC2296u, Integer num, InterfaceC3048a interfaceC3048a, Integer num2) {
            m27228a(interfaceC2296u, num.intValue(), interfaceC3048a, num2.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: StoriesSlider.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lm1/e0;", "", "<anonymous>", "(Lm1/e0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.globalnav.nextclickexperience.storiesslider.StoriesSliderKt$StoriesSlider$pagerModifier$1$1", m123675f = "StoriesSlider.kt", m123676l = {91}, m123677m = "invokeSuspend")
    /* renamed from: b72.j$e */
    public static final class e extends SuspendLambda implements Function2<InterfaceC45853e0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f32142d;

        /* renamed from: e */
        public /* synthetic */ Object f32143e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC53449i1<Boolean> f32144f;

        /* compiled from: StoriesSlider.kt */
        @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lm1/c;", "", "<anonymous>", "(Lm1/c;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
        @DebugMetadata(m123674c = "com.eg.shareduicomponents.globalnav.nextclickexperience.storiesslider.StoriesSliderKt$StoriesSlider$pagerModifier$1$1$1", m123675f = "StoriesSlider.kt", m123676l = {92, TimeFormattersKt.CAR_MAX_TIME_INTERVAL_VALUE}, m123677m = "invokeSuspend")
        @SourceDebugExtension
        /* renamed from: b72.j$e$a */
        public static final class a extends RestrictedSuspendLambda implements Function2<InterfaceC45848c, Continuation<? super Unit>, Object> {

            /* renamed from: d */
            public int f32145d;

            /* renamed from: e */
            public /* synthetic */ Object f32146e;

            /* renamed from: f */
            public final /* synthetic */ InterfaceC53449i1<Boolean> f32147f;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(InterfaceC53449i1<Boolean> interfaceC53449i1, Continuation<? super a> continuation) {
                super(2, continuation);
                this.f32147f = interfaceC53449i1;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                a aVar = new a(this.f32147f, continuation);
                aVar.f32146e = obj;
                return aVar;
            }

            /* JADX WARN: Code restructure failed: missing block: B:16:0x0055, code lost:
            
                if (r11 != r0) goto L18;
             */
            /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:16:0x0055 -> B:18:0x0058). Please report as a decompilation issue!!! */
            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.Object invokeSuspend(java.lang.Object r11) {
                /*
                    r10 = this;
                    java.lang.Object r0 = du3.C23268a.m68194g()
                    int r1 = r10.f32145d
                    r2 = 2
                    r3 = 1
                    if (r1 == 0) goto L28
                    if (r1 == r3) goto L1f
                    if (r1 != r2) goto L17
                    java.lang.Object r1 = r10.f32146e
                    m1.c r1 = (p421m1.InterfaceC45848c) r1
                    kotlin.ResultKt.m122984b(r11)
                    r7 = r10
                    goto L58
                L17:
                    java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
                    java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
                    r10.<init>(r11)
                    throw r10
                L1f:
                    java.lang.Object r1 = r10.f32146e
                    m1.c r1 = (p421m1.InterfaceC45848c) r1
                    kotlin.ResultKt.m122984b(r11)
                    r7 = r10
                    goto L42
                L28:
                    kotlin.ResultKt.m122984b(r11)
                    java.lang.Object r11 = r10.f32146e
                    r4 = r11
                    m1.c r4 = (p421m1.InterfaceC45848c) r4
                    m1.o r6 = p421m1.EnumC45872o.Initial
                    r10.f32146e = r4
                    r10.f32145d = r3
                    r5 = 0
                    r8 = 1
                    r9 = 0
                    r7 = r10
                    java.lang.Object r10 = androidx.compose.foundation.gestures.C1934q0.m7064e(r4, r5, r6, r7, r8, r9)
                    if (r10 != r0) goto L41
                    goto L57
                L41:
                    r1 = r4
                L42:
                    n0.i1<java.lang.Boolean> r10 = r7.f32147f
                    java.lang.Boolean r11 = kotlin.coroutines.jvm.internal.Boxing.m123669a(r3)
                    r10.setValue(r11)
                L4b:
                    m1.o r10 = p421m1.EnumC45872o.Initial
                    r7.f32146e = r1
                    r7.f32145d = r2
                    java.lang.Object r11 = r1.mo144396b0(r10, r7)
                    if (r11 != r0) goto L58
                L57:
                    return r0
                L58:
                    m1.m r11 = (p421m1.C45868m) r11
                    java.util.List r10 = r11.m144477c()
                    java.lang.Iterable r10 = (java.lang.Iterable) r10
                    boolean r11 = r10 instanceof java.util.Collection
                    if (r11 == 0) goto L6e
                    r11 = r10
                    java.util.Collection r11 = (java.util.Collection) r11
                    boolean r11 = r11.isEmpty()
                    if (r11 == 0) goto L6e
                    goto L85
                L6e:
                    java.util.Iterator r10 = r10.iterator()
                L72:
                    boolean r11 = r10.hasNext()
                    if (r11 == 0) goto L85
                    java.lang.Object r11 = r10.next()
                    m1.x r11 = (p421m1.PointerInputChange) r11
                    boolean r11 = r11.getPressed()
                    if (r11 == 0) goto L72
                    goto L4b
                L85:
                    n0.i1<java.lang.Boolean> r10 = r7.f32147f
                    r11 = 0
                    java.lang.Boolean r11 = kotlin.coroutines.jvm.internal.Boxing.m123669a(r11)
                    r10.setValue(r11)
                    kotlin.Unit r10 = kotlin.Unit.f159932a
                    return r10
                */
                throw new UnsupportedOperationException("Method not decompiled: b72.C6135j.e.a.invokeSuspend(java.lang.Object):java.lang.Object");
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(InterfaceC45848c interfaceC45848c, Continuation<? super Unit> continuation) {
                return ((a) create(interfaceC45848c, continuation)).invokeSuspend(Unit.f159932a);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(InterfaceC53449i1<Boolean> interfaceC53449i1, Continuation<? super e> continuation) {
            super(2, continuation);
            this.f32144f = interfaceC53449i1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            e eVar = new e(this.f32144f, continuation);
            eVar.f32143e = obj;
            return eVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f32142d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC45853e0 interfaceC45853e0 = (InterfaceC45853e0) this.f32143e;
                a aVar = new a(this.f32144f, null);
                this.f32142d = 1;
                if (C1900a0.m6816d(interfaceC45853e0, aVar, this) == objM68194g) {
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
        public final Object invoke(InterfaceC45853e0 interfaceC45853e0, Continuation<? super Unit> continuation) {
            return ((e) create(interfaceC45853e0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: StoriesSlider.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lm1/e0;", "", "<anonymous>", "(Lm1/e0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.globalnav.nextclickexperience.storiesslider.StoriesSliderKt$StoriesSlider$pagerModifier$2$1", m123675f = "StoriesSlider.kt", m123676l = {110}, m123677m = "invokeSuspend")
    /* renamed from: b72.j$f */
    public static final class f extends SuspendLambda implements Function2<InterfaceC45853e0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f32148d;

        /* renamed from: e */
        public /* synthetic */ Object f32149e;

        /* renamed from: f */
        public final /* synthetic */ int f32150f;

        /* renamed from: g */
        public final /* synthetic */ PagerState f32151g;

        /* renamed from: h */
        public final /* synthetic */ InterfaceC84103o0 f32152h;

        /* renamed from: i */
        public final /* synthetic */ int f32153i;

        /* renamed from: j */
        public final /* synthetic */ StoriesSliderConfiguration f32154j;

        /* compiled from: StoriesSlider.kt */
        @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
        @DebugMetadata(m123674c = "com.eg.shareduicomponents.globalnav.nextclickexperience.storiesslider.StoriesSliderKt$StoriesSlider$pagerModifier$2$1$1$1", m123675f = "StoriesSlider.kt", m123676l = {114}, m123677m = "invokeSuspend")
        /* renamed from: b72.j$f$a */
        public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

            /* renamed from: d */
            public int f32155d;

            /* renamed from: e */
            public final /* synthetic */ PagerState f32156e;

            /* renamed from: f */
            public final /* synthetic */ StoriesSliderConfiguration f32157f;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(PagerState pagerState, StoriesSliderConfiguration storiesSliderConfiguration, Continuation<? super a> continuation) {
                super(2, continuation);
                this.f32156e = pagerState;
                this.f32157f = storiesSliderConfiguration;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new a(this.f32156e, this.f32157f, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object objM68194g = C23268a.m68194g();
                int i14 = this.f32155d;
                if (i14 == 0) {
                    ResultKt.m122984b(obj);
                    PagerState pagerState = this.f32156e;
                    int currentPage = pagerState.getCurrentPage() - 1;
                    boolean animatePageChange = this.f32157f.getAnimatePageChange();
                    this.f32155d = 1;
                    if (C78920h.m247768v(pagerState, currentPage, animatePageChange, this) == objM68194g) {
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

        /* compiled from: StoriesSlider.kt */
        @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
        @DebugMetadata(m123674c = "com.eg.shareduicomponents.globalnav.nextclickexperience.storiesslider.StoriesSliderKt$StoriesSlider$pagerModifier$2$1$1$2", m123675f = "StoriesSlider.kt", m123676l = {123}, m123677m = "invokeSuspend")
        /* renamed from: b72.j$f$b */
        public static final class b extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

            /* renamed from: d */
            public int f32158d;

            /* renamed from: e */
            public final /* synthetic */ PagerState f32159e;

            /* renamed from: f */
            public final /* synthetic */ StoriesSliderConfiguration f32160f;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(PagerState pagerState, StoriesSliderConfiguration storiesSliderConfiguration, Continuation<? super b> continuation) {
                super(2, continuation);
                this.f32159e = pagerState;
                this.f32160f = storiesSliderConfiguration;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new b(this.f32159e, this.f32160f, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object objM68194g = C23268a.m68194g();
                int i14 = this.f32158d;
                if (i14 == 0) {
                    ResultKt.m122984b(obj);
                    PagerState pagerState = this.f32159e;
                    int currentPage = pagerState.getCurrentPage() + 1;
                    boolean animatePageChange = this.f32160f.getAnimatePageChange();
                    this.f32158d = 1;
                    if (C78920h.m247768v(pagerState, currentPage, animatePageChange, this) == objM68194g) {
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
                return ((b) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(int i14, PagerState pagerState, InterfaceC84103o0 interfaceC84103o0, int i15, StoriesSliderConfiguration storiesSliderConfiguration, Continuation<? super f> continuation) {
            super(2, continuation);
            this.f32150f = i14;
            this.f32151g = pagerState;
            this.f32152h = interfaceC84103o0;
            this.f32153i = i15;
            this.f32154j = storiesSliderConfiguration;
        }

        /* renamed from: n */
        public static final Unit m27230n(int i14, PagerState pagerState, InterfaceC84103o0 interfaceC84103o0, int i15, StoriesSliderConfiguration storiesSliderConfiguration, C21061g c21061g) {
            if (C21061g.m61896m(c21061g.getPackedValue()) < i14) {
                if (pagerState.getCurrentPage() != 0) {
                    C84086k.m264625d(interfaceC84103o0, null, null, new a(pagerState, storiesSliderConfiguration, null), 3, null);
                }
            } else if (pagerState.getCurrentPage() != i15 - 1) {
                C84086k.m264625d(interfaceC84103o0, null, null, new b(pagerState, storiesSliderConfiguration, null), 3, null);
            }
            return Unit.f159932a;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            f fVar = new f(this.f32150f, this.f32151g, this.f32152h, this.f32153i, this.f32154j, continuation);
            fVar.f32149e = obj;
            return fVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f32148d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC45853e0 interfaceC45853e0 = (InterfaceC45853e0) this.f32149e;
                final int i15 = this.f32150f;
                final PagerState pagerState = this.f32151g;
                final InterfaceC84103o0 interfaceC84103o0 = this.f32152h;
                final int i16 = this.f32153i;
                final StoriesSliderConfiguration storiesSliderConfiguration = this.f32154j;
                Function1 function1 = new Function1() { // from class: b72.k
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return C6135j.f.m27230n(i15, pagerState, interfaceC84103o0, i16, storiesSliderConfiguration, (C21061g) obj2);
                    }
                };
                this.f32148d = 1;
                if (C1934q0.m7069j(interfaceC45853e0, null, null, null, function1, this, 7, null) == objM68194g) {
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
        public final Object invoke(InterfaceC45853e0 interfaceC45853e0, Continuation<? super Unit> continuation) {
            return ((f) create(interfaceC45853e0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: StoriesSlider.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: b72.j$g */
    public /* synthetic */ class g {

        /* renamed from: a */
        public static final /* synthetic */ int[] f32161a;

        static {
            int[] iArr = new int[EnumC6126a.values().length];
            try {
                iArr[EnumC6126a.f32067d.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC6126a.f32068e.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC6126a.f32069f.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f32161a = iArr;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0114  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x0131  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x0141  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x0143  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x0149  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x016d  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x0171  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x0173  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x017b  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x01b6  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x01c2  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x01c6  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x01f5  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x0215  */
    /* JADX WARN: Removed duplicated region for block: B:181:0x0321  */
    /* JADX WARN: Removed duplicated region for block: B:185:0x032f  */
    /* JADX WARN: Removed duplicated region for block: B:190:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00bf  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00d9  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x00ef  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x00f4  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x010f  */
    /* renamed from: h */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m27217h(final int r31, final b72.StoriesSliderConfiguration r32, androidx.compose.p019ui.Modifier r33, kotlin.InterfaceC53449i1<java.lang.Boolean> r34, final kotlin.InterfaceC53449i1<java.lang.Boolean> r35, final androidx.compose.foundation.pager.PagerState r36, final xv3.InterfaceC84103o0 r37, final java.util.List<? extends kotlin.InterfaceC53429e1> r38, kotlin.jvm.functions.Function1<? super java.lang.Integer, kotlin.Unit> r39, final kotlin.jvm.functions.Function0<kotlin.Unit> r40, androidx.compose.runtime.InterfaceC3048a r41, final int r42, final int r43) {
        /*
            Method dump skipped, instructions count: 837
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: b72.C6135j.m27217h(int, b72.b, androidx.compose.ui.Modifier, n0.i1, n0.i1, androidx.compose.foundation.pager.PagerState, xv3.o0, java.util.List, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function0, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: i */
    public static final Unit m27218i(InterfaceC84103o0 interfaceC84103o0, PagerState pagerState, int i14, Function1 function1, StoriesSliderConfiguration storiesSliderConfiguration, Function0 function0) {
        C84086k.m264625d(interfaceC84103o0, null, null, new a(pagerState, i14, function1, storiesSliderConfiguration, function0, null), 3, null);
        return Unit.f159932a;
    }

    /* renamed from: j */
    public static final Unit m27219j(int i14, StoriesSliderConfiguration storiesSliderConfiguration, Modifier modifier, InterfaceC53449i1 interfaceC53449i1, InterfaceC53449i1 interfaceC53449i12, PagerState pagerState, InterfaceC84103o0 interfaceC84103o0, List list, Function1 function1, Function0 function0, int i15, int i16, InterfaceC3048a interfaceC3048a, int i17) {
        m27217h(i14, storiesSliderConfiguration, modifier, interfaceC53449i1, interfaceC53449i12, pagerState, interfaceC84103o0, list, function1, function0, interfaceC3048a, C53512x1.m167679a(i15 | 1), i16);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x0186  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x01e0  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x01eb  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x021f  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x022c  */
    /* JADX WARN: Removed duplicated region for block: B:134:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00a6  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00a9  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00c4  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00d5  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00de  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00e1  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00e5  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00e7  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x00ea  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x010a  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0111  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0126  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0128  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0137  */
    /* renamed from: k */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m27220k(androidx.compose.p019ui.Modifier r22, boolean r23, boolean r24, @org.jetbrains.annotations.NotNull final b72.StoriesSliderConfiguration r25, kotlin.InterfaceC53449i1<java.lang.Float> r26, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function0<kotlin.Unit> r27, androidx.compose.runtime.InterfaceC3048a r28, final int r29, final int r30) {
        /*
            Method dump skipped, instructions count: 573
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: b72.C6135j.m27220k(androidx.compose.ui.Modifier, boolean, boolean, b72.b, n0.i1, kotlin.jvm.functions.Function0, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: l */
    public static final long m27221l(StoriesSliderConfiguration storiesSliderConfiguration) {
        return storiesSliderConfiguration.getSlideDuration() / 100;
    }

    /* renamed from: m */
    public static final float m27222m(InterfaceC53426d3<Float> interfaceC53426d3) {
        return interfaceC53426d3.getValue().floatValue();
    }

    /* renamed from: n */
    public static final Unit m27223n(Modifier modifier, boolean z14, boolean z15, StoriesSliderConfiguration storiesSliderConfiguration, InterfaceC53449i1 interfaceC53449i1, Function0 function0, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m27220k(modifier, z14, z15, storiesSliderConfiguration, interfaceC53449i1, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:108:0x013a  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x014e  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x0181  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x0183  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x0188  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x018d  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x01ca  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x01d0  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x020a  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x020e  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x0231  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x023d  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x0247  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x0253  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x0261  */
    /* JADX WARN: Removed duplicated region for block: B:170:0x0288  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x028b  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x0293  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x0299  */
    /* JADX WARN: Removed duplicated region for block: B:183:0x02e3  */
    /* JADX WARN: Removed duplicated region for block: B:186:0x02eb  */
    /* JADX WARN: Removed duplicated region for block: B:189:0x02f1  */
    /* JADX WARN: Removed duplicated region for block: B:190:0x02f3  */
    /* JADX WARN: Removed duplicated region for block: B:193:0x02fd  */
    /* JADX WARN: Removed duplicated region for block: B:194:0x02ff  */
    /* JADX WARN: Removed duplicated region for block: B:197:0x0308  */
    /* JADX WARN: Removed duplicated region for block: B:201:0x0316  */
    /* JADX WARN: Removed duplicated region for block: B:204:0x0346  */
    /* JADX WARN: Removed duplicated region for block: B:235:0x042a  */
    /* JADX WARN: Removed duplicated region for block: B:247:0x049e  */
    /* JADX WARN: Removed duplicated region for block: B:250:0x04aa  */
    /* JADX WARN: Removed duplicated region for block: B:251:0x04ae  */
    /* JADX WARN: Removed duplicated region for block: B:254:0x04cd  */
    /* JADX WARN: Removed duplicated region for block: B:256:0x04db  */
    /* JADX WARN: Removed duplicated region for block: B:259:0x04fa  */
    /* JADX WARN: Removed duplicated region for block: B:260:0x04fd  */
    /* JADX WARN: Removed duplicated region for block: B:263:0x0572  */
    /* JADX WARN: Removed duplicated region for block: B:266:0x057e  */
    /* JADX WARN: Removed duplicated region for block: B:267:0x0582  */
    /* JADX WARN: Removed duplicated region for block: B:272:0x05af  */
    /* JADX WARN: Removed duplicated region for block: B:275:0x060e  */
    /* JADX WARN: Removed duplicated region for block: B:279:0x061d  */
    /* JADX WARN: Removed duplicated region for block: B:282:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00ab  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00bf  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00c7  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00cc  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00e5  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00ea  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0103  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0106  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x011c  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x011f  */
    /* renamed from: o */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m27224o(final int r39, @org.jetbrains.annotations.NotNull final b72.StoriesSliderConfiguration r40, androidx.compose.p019ui.Modifier r41, boolean r42, androidx.compose.foundation.pager.PagerState r43, java.util.List<? extends kotlin.InterfaceC53449i1<java.lang.Boolean>> r44, kotlin.InterfaceC53449i1<java.lang.Boolean> r45, kotlin.jvm.functions.Function1<? super java.lang.Integer, kotlin.Unit> r46, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function0<kotlin.Unit> r47, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function3<? super java.lang.Integer, ? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r48, androidx.compose.runtime.InterfaceC3048a r49, final int r50, final int r51) {
        /*
            Method dump skipped, instructions count: 1585
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: b72.C6135j.m27224o(int, b72.b, androidx.compose.ui.Modifier, boolean, androidx.compose.foundation.pager.PagerState, java.util.List, n0.i1, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function3, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: q */
    public static final Unit m27226q(int i14, StoriesSliderConfiguration storiesSliderConfiguration, Modifier modifier, boolean z14, PagerState pagerState, List list, InterfaceC53449i1 interfaceC53449i1, Function1 function1, Function0 function0, Function3 function3, int i15, int i16, InterfaceC3048a interfaceC3048a, int i17) {
        m27224o(i14, storiesSliderConfiguration, modifier, z14, pagerState, list, interfaceC53449i1, function1, function0, function3, interfaceC3048a, C53512x1.m167679a(i15 | 1), i16);
        return Unit.f159932a;
    }

    /* renamed from: r */
    public static final List m27227r(int i14) {
        ArrayList arrayList = new ArrayList(i14);
        for (int i15 = 0; i15 < i14; i15++) {
            arrayList.add(C53480p1.m167583a(0.0f));
        }
        return arrayList;
    }

    /* renamed from: p */
    public static final int m27225p(int i14) {
        return i14;
    }
}
