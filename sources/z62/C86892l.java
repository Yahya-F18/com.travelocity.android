package z62;

import androidx.compose.foundation.C2258n;
import androidx.compose.foundation.gestures.C1934q0;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.pager.InterfaceC2296u;
import androidx.compose.foundation.pager.PagerState;
import androidx.compose.foundation.shape.C2329e;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.draw.C3080h;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expediagroup.egds.components.core.composables.C18470y;
import com.expediagroup.egds.tokens.C18518c;
import du3.C23268a;
import java.util.List;
import ke.ClientSideAnalytics;
import kotlin.C53512x1;
import kotlin.InterfaceC53426d3;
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
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import okhttp3.internal.p482ws.WebSocketProtocol;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import p165d1.C21061g;
import p275h1.AbstractC31158c;
import p421m1.InterfaceC45853e0;
import p607t1.C71326e;
import p659v1.C77028m;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import pc3.EnumC59867a;
import s72.C68042r;
import tz2.InterfaceC74590v;
import us.HomeOverlayButton;
import w62.C78920h;
import xv3.C84086k;
import xv3.InterfaceC84103o0;
import z62.C86892l;

/* compiled from: VerticalPagerWithIndicator.kt */
@Metadata(m122959d1 = {"\u0000R\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0006\u001aU\u0010\u000e\u001a\u00020\f2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\t2\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\f0\u000bH\u0007¢\u0006\u0004\b\u000e\u0010\u000f\u001aG\u0010\u0019\u001a\u00020\f2\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0011\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u0012\u001a\u00020\u00002\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u00152\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\f0\u0017H\u0007¢\u0006\u0004\b\u0019\u0010\u001a\u001a0\u0010\u001e\u001a\u00020\f2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u001b\u001a\u00020\u00002\u0006\u0010\u001d\u001a\u00020\u001cH\u0082@¢\u0006\u0004\b\u001e\u0010\u001f\u001a0\u0010!\u001a\u00020\f2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u001b\u001a\u00020\u00002\u0006\u0010 \u001a\u00020\u001cH\u0082@¢\u0006\u0004\b!\u0010\u001f¨\u0006\"²\u0006\f\u0010\u001d\u001a\u00020\u001c8\nX\u008a\u0084\u0002²\u0006\f\u0010 \u001a\u00020\u001c8\nX\u008a\u0084\u0002"}, m122960d2 = {"", "numberOfPages", "Lz62/a;", "configuration", "", "Lz62/b;", "indicators", "Landroidx/compose/ui/Modifier;", "modifier", "Landroidx/compose/foundation/pager/PagerState;", "pagerState", "Lkotlin/Function1;", "", "content", "m", "(ILz62/a;Ljava/util/List;Landroidx/compose/ui/Modifier;Landroidx/compose/foundation/pager/PagerState;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/a;II)V", "Lus/a0;", "button", "defaultIconId", "", "testTag", "", "traversalIndex", "Lkotlin/Function0;", "onClick", "j", "(Lz62/a;Lus/a0;ILjava/lang/String;FLkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;I)V", "currentPage", "", "isFirstPage", "A", "(Lz62/a;Landroidx/compose/foundation/pager/PagerState;IZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "isLastPage", "B", "global-navigation_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: z62.l */
/* loaded from: classes19.dex */
public final class C86892l {

    /* compiled from: VerticalPagerWithIndicator.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: z62.l$a */
    public static final class a implements Function4<InterfaceC2296u, Integer, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Function3<Integer, InterfaceC3048a, Integer, Unit> f358745d;

        /* JADX WARN: Multi-variable type inference failed */
        public a(Function3<? super Integer, ? super InterfaceC3048a, ? super Integer, Unit> function3) {
            this.f358745d = function3;
        }

        /* renamed from: a */
        public final void m272688a(InterfaceC2296u VerticalPager, int i14, InterfaceC3048a interfaceC3048a, int i15) {
            Intrinsics.checkNotNullParameter(VerticalPager, "$this$VerticalPager");
            if (C3049b.m12463J()) {
                C3049b.m12472S(1874848926, i15, -1, "com.eg.shareduicomponents.globalnav.nextclickexperience.pagerwithindicators.VerticalPagerWithIndicators.<anonymous>.<anonymous> (VerticalPagerWithIndicator.kt:111)");
            }
            this.f358745d.invoke(Integer.valueOf(i14), interfaceC3048a, Integer.valueOf((i15 >> 3) & 14));
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function4
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2296u interfaceC2296u, Integer num, InterfaceC3048a interfaceC3048a, Integer num2) {
            m272688a(interfaceC2296u, num.intValue(), interfaceC3048a, num2.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: VerticalPagerWithIndicator.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.globalnav.nextclickexperience.pagerwithindicators.VerticalPagerWithIndicatorKt$VerticalPagerWithIndicators$3$2$1$1$2", m123675f = "VerticalPagerWithIndicator.kt", m123676l = {134}, m123677m = "invokeSuspend")
    /* renamed from: z62.l$b */
    public static final class b extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f358746d;

        /* renamed from: e */
        public final /* synthetic */ VerticalPagerConfiguration f358747e;

        /* renamed from: f */
        public final /* synthetic */ PagerState f358748f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(VerticalPagerConfiguration verticalPagerConfiguration, PagerState pagerState, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f358747e = verticalPagerConfiguration;
            this.f358748f = pagerState;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new b(this.f358747e, this.f358748f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f358746d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                VerticalPagerConfiguration verticalPagerConfiguration = this.f358747e;
                PagerState pagerState = this.f358748f;
                int currentPage = pagerState.getCurrentPage();
                this.f358746d = 1;
                if (C86892l.m272660A(verticalPagerConfiguration, pagerState, currentPage, false, this) == objM68194g) {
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

    /* compiled from: VerticalPagerWithIndicator.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.globalnav.nextclickexperience.pagerwithindicators.VerticalPagerWithIndicatorKt$VerticalPagerWithIndicators$3$2$3$1$2", m123675f = "VerticalPagerWithIndicator.kt", m123676l = {167}, m123677m = "invokeSuspend")
    /* renamed from: z62.l$c */
    public static final class c extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f358749d;

        /* renamed from: e */
        public final /* synthetic */ VerticalPagerConfiguration f358750e;

        /* renamed from: f */
        public final /* synthetic */ PagerState f358751f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(VerticalPagerConfiguration verticalPagerConfiguration, PagerState pagerState, Continuation<? super c> continuation) {
            super(2, continuation);
            this.f358750e = verticalPagerConfiguration;
            this.f358751f = pagerState;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new c(this.f358750e, this.f358751f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f358749d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                VerticalPagerConfiguration verticalPagerConfiguration = this.f358750e;
                PagerState pagerState = this.f358751f;
                int currentPage = pagerState.getCurrentPage();
                this.f358749d = 1;
                if (C86892l.m272661B(verticalPagerConfiguration, pagerState, currentPage, false, this) == objM68194g) {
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
            return ((c) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: VerticalPagerWithIndicator.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lm1/e0;", "", "<anonymous>", "(Lm1/e0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.globalnav.nextclickexperience.pagerwithindicators.VerticalPagerWithIndicatorKt$VerticalPagerWithIndicators$pagerModifier$1$1", m123675f = "VerticalPagerWithIndicator.kt", m123676l = {76}, m123677m = "invokeSuspend")
    /* renamed from: z62.l$d */
    public static final class d extends SuspendLambda implements Function2<InterfaceC45853e0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f358752d;

        /* renamed from: e */
        public /* synthetic */ Object f358753e;

        /* renamed from: f */
        public final /* synthetic */ int f358754f;

        /* renamed from: g */
        public final /* synthetic */ InterfaceC84103o0 f358755g;

        /* renamed from: h */
        public final /* synthetic */ VerticalPagerConfiguration f358756h;

        /* renamed from: i */
        public final /* synthetic */ PagerState f358757i;

        /* renamed from: j */
        public final /* synthetic */ InterfaceC53426d3<Boolean> f358758j;

        /* renamed from: k */
        public final /* synthetic */ InterfaceC53426d3<Boolean> f358759k;

        /* compiled from: VerticalPagerWithIndicator.kt */
        @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
        @DebugMetadata(m123674c = "com.eg.shareduicomponents.globalnav.nextclickexperience.pagerwithindicators.VerticalPagerWithIndicatorKt$VerticalPagerWithIndicators$pagerModifier$1$1$1$1", m123675f = "VerticalPagerWithIndicator.kt", m123676l = {79}, m123677m = "invokeSuspend")
        /* renamed from: z62.l$d$a */
        public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

            /* renamed from: d */
            public int f358760d;

            /* renamed from: e */
            public final /* synthetic */ VerticalPagerConfiguration f358761e;

            /* renamed from: f */
            public final /* synthetic */ PagerState f358762f;

            /* renamed from: g */
            public final /* synthetic */ InterfaceC53426d3<Boolean> f358763g;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(VerticalPagerConfiguration verticalPagerConfiguration, PagerState pagerState, InterfaceC53426d3<Boolean> interfaceC53426d3, Continuation<? super a> continuation) {
                super(2, continuation);
                this.f358761e = verticalPagerConfiguration;
                this.f358762f = pagerState;
                this.f358763g = interfaceC53426d3;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new a(this.f358761e, this.f358762f, this.f358763g, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object objM68194g = C23268a.m68194g();
                int i14 = this.f358760d;
                if (i14 == 0) {
                    ResultKt.m122984b(obj);
                    VerticalPagerConfiguration verticalPagerConfiguration = this.f358761e;
                    PagerState pagerState = this.f358762f;
                    int currentPage = pagerState.getCurrentPage();
                    boolean zM272681t = C86892l.m272681t(this.f358763g);
                    this.f358760d = 1;
                    if (C86892l.m272660A(verticalPagerConfiguration, pagerState, currentPage, zM272681t, this) == objM68194g) {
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

        /* compiled from: VerticalPagerWithIndicator.kt */
        @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
        @DebugMetadata(m123674c = "com.eg.shareduicomponents.globalnav.nextclickexperience.pagerwithindicators.VerticalPagerWithIndicatorKt$VerticalPagerWithIndicators$pagerModifier$1$1$1$2", m123675f = "VerticalPagerWithIndicator.kt", m123676l = {88}, m123677m = "invokeSuspend")
        /* renamed from: z62.l$d$b */
        public static final class b extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

            /* renamed from: d */
            public int f358764d;

            /* renamed from: e */
            public final /* synthetic */ VerticalPagerConfiguration f358765e;

            /* renamed from: f */
            public final /* synthetic */ PagerState f358766f;

            /* renamed from: g */
            public final /* synthetic */ InterfaceC53426d3<Boolean> f358767g;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(VerticalPagerConfiguration verticalPagerConfiguration, PagerState pagerState, InterfaceC53426d3<Boolean> interfaceC53426d3, Continuation<? super b> continuation) {
                super(2, continuation);
                this.f358765e = verticalPagerConfiguration;
                this.f358766f = pagerState;
                this.f358767g = interfaceC53426d3;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new b(this.f358765e, this.f358766f, this.f358767g, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object objM68194g = C23268a.m68194g();
                int i14 = this.f358764d;
                if (i14 == 0) {
                    ResultKt.m122984b(obj);
                    VerticalPagerConfiguration verticalPagerConfiguration = this.f358765e;
                    PagerState pagerState = this.f358766f;
                    int currentPage = pagerState.getCurrentPage();
                    boolean zM272683v = C86892l.m272683v(this.f358767g);
                    this.f358764d = 1;
                    if (C86892l.m272661B(verticalPagerConfiguration, pagerState, currentPage, zM272683v, this) == objM68194g) {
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
        public d(int i14, InterfaceC84103o0 interfaceC84103o0, VerticalPagerConfiguration verticalPagerConfiguration, PagerState pagerState, InterfaceC53426d3<Boolean> interfaceC53426d3, InterfaceC53426d3<Boolean> interfaceC53426d32, Continuation<? super d> continuation) {
            super(2, continuation);
            this.f358754f = i14;
            this.f358755g = interfaceC84103o0;
            this.f358756h = verticalPagerConfiguration;
            this.f358757i = pagerState;
            this.f358758j = interfaceC53426d3;
            this.f358759k = interfaceC53426d32;
        }

        /* renamed from: n */
        public static final Unit m272690n(int i14, InterfaceC84103o0 interfaceC84103o0, VerticalPagerConfiguration verticalPagerConfiguration, PagerState pagerState, InterfaceC53426d3 interfaceC53426d3, InterfaceC53426d3 interfaceC53426d32, C21061g c21061g) {
            if (C21061g.m61897n(c21061g.getPackedValue()) < i14) {
                C84086k.m264625d(interfaceC84103o0, null, null, new a(verticalPagerConfiguration, pagerState, interfaceC53426d3, null), 3, null);
            } else {
                C84086k.m264625d(interfaceC84103o0, null, null, new b(verticalPagerConfiguration, pagerState, interfaceC53426d32, null), 3, null);
            }
            return Unit.f159932a;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            d dVar = new d(this.f358754f, this.f358755g, this.f358756h, this.f358757i, this.f358758j, this.f358759k, continuation);
            dVar.f358753e = obj;
            return dVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f358752d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC45853e0 interfaceC45853e0 = (InterfaceC45853e0) this.f358753e;
                final int i15 = this.f358754f;
                final InterfaceC84103o0 interfaceC84103o0 = this.f358755g;
                final VerticalPagerConfiguration verticalPagerConfiguration = this.f358756h;
                final PagerState pagerState = this.f358757i;
                final InterfaceC53426d3<Boolean> interfaceC53426d3 = this.f358758j;
                final InterfaceC53426d3<Boolean> interfaceC53426d32 = this.f358759k;
                Function1 function1 = new Function1() { // from class: z62.m
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return C86892l.d.m272690n(i15, interfaceC84103o0, verticalPagerConfiguration, pagerState, interfaceC53426d3, interfaceC53426d32, (C21061g) obj2);
                    }
                };
                this.f358752d = 1;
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
            return ((d) create(interfaceC45853e0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* renamed from: A */
    public static final Object m272660A(VerticalPagerConfiguration verticalPagerConfiguration, PagerState pagerState, int i14, boolean z14, Continuation<? super Unit> continuation) throws Throwable {
        if (z14) {
            return Unit.f159932a;
        }
        Object objM247768v = C78920h.m247768v(pagerState, i14 - 1, verticalPagerConfiguration.getAnimatePageChange(), continuation);
        return objM247768v == C23268a.m68194g() ? objM247768v : Unit.f159932a;
    }

    /* renamed from: B */
    public static final Object m272661B(VerticalPagerConfiguration verticalPagerConfiguration, PagerState pagerState, int i14, boolean z14, Continuation<? super Unit> continuation) throws Throwable {
        if (z14) {
            return Unit.f159932a;
        }
        Object objM247768v = C78920h.m247768v(pagerState, i14 + 1, verticalPagerConfiguration.getAnimatePageChange(), continuation);
        return objM247768v == C23268a.m68194g() ? objM247768v : Unit.f159932a;
    }

    /* renamed from: j */
    public static final void m272671j(@NotNull final VerticalPagerConfiguration configuration, final HomeOverlayButton homeOverlayButton, final int i14, @NotNull final String testTag, final float f14, @NotNull final Function0<Unit> onClick, InterfaceC3048a interfaceC3048a, final int i15) {
        int i16;
        Intrinsics.checkNotNullParameter(configuration, "configuration");
        Intrinsics.checkNotNullParameter(testTag, "testTag");
        Intrinsics.checkNotNullParameter(onClick, "onClick");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-390832076);
        if ((i15 & 6) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12268t(configuration) ? 4 : 2) | i15;
        } else {
            i16 = i15;
        }
        if ((i15 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(homeOverlayButton) ? 32 : 16;
        }
        if ((i15 & 384) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12283y(i14) ? 256 : 128;
        }
        if ((i15 & 3072) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(testTag) ? 2048 : 1024;
        }
        if ((i15 & 24576) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12277w(f14) ? 16384 : Segment.SIZE;
        }
        if ((196608 & i15) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(onClick) ? 131072 : 65536;
        }
        int i17 = i16;
        if ((74899 & i17) == 74898 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-390832076, i17, -1, "com.eg.shareduicomponents.globalnav.nextclickexperience.pagerwithindicators.PagerIndicator (VerticalPagerWithIndicator.kt:187)");
            }
            AbstractC31158c abstractC31158cM223049c = C71326e.m223049c(C78920h.m247765s(homeOverlayButton, i14, interfaceC3048aMo12172C, (i17 >> 3) & WebSocketProtocol.PAYLOAD_SHORT), interfaceC3048aMo12172C, 0);
            String accessibility = homeOverlayButton != null ? homeOverlayButton.getAccessibility() : null;
            if (accessibility == null) {
                accessibility = "";
            }
            String str = accessibility;
            EnumC59867a enumC59867a = EnumC59867a.f237978i;
            long indicatorColor = configuration.getIndicatorColor();
            Modifier modifierM8471d = C2258n.m8471d(C3519q2.m15206a(C3080h.m12843a(C1998d1.m7348k(Modifier.INSTANCE, C18518c.f60317a.m48112A5(interfaceC3048aMo12172C, C18518c.f60318b)), C2329e.m8723g()), testTag), false, null, null, onClick, 7, null);
            interfaceC3048aMo12172C.mo12271u(-1309621490);
            boolean z14 = (57344 & i17) == 16384;
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (z14 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: z62.j
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C86892l.m272672k(f14, (InterfaceC77038w) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            C18470y.m46502c(abstractC31158cM223049c, enumC59867a, indicatorColor, C77028m.m241498f(modifierM8471d, false, (Function1) objMo12199O, 1, null), str, interfaceC3048aMo12172C, 48, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: z62.k
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C86892l.m272673l(configuration, homeOverlayButton, i14, testTag, f14, onClick, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: k */
    public static final Unit m272672k(float f14, InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77035t.m241600E0(semantics, f14);
        return Unit.f159932a;
    }

    /* renamed from: l */
    public static final Unit m272673l(VerticalPagerConfiguration verticalPagerConfiguration, HomeOverlayButton homeOverlayButton, int i14, String str, float f14, Function0 function0, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m272671j(verticalPagerConfiguration, homeOverlayButton, i14, str, f14, function0, interfaceC3048a, C53512x1.m167679a(i15 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x015b  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x0180  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x01a2  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x01d4  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x0277  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x02a2  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x02d8  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x02e4  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x02e8  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x0309  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x0317  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x0336  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x0338  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x03b6  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x03c2  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x03c6  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x03f3  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x0416  */
    /* JADX WARN: Removed duplicated region for block: B:185:0x04a1  */
    /* JADX WARN: Removed duplicated region for block: B:188:0x04ce  */
    /* JADX WARN: Removed duplicated region for block: B:218:0x05b1  */
    /* JADX WARN: Removed duplicated region for block: B:222:0x05bd  */
    /* JADX WARN: Removed duplicated region for block: B:224:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00a4  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00d3  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00f8 A[PHI: r18
  0x00f8: PHI (r18v3 androidx.compose.ui.Modifier) = (r18v1 androidx.compose.ui.Modifier), (r18v8 androidx.compose.ui.Modifier) binds: [B:86:0x0108, B:80:0x00f6] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:82:0x00fd  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x00ff  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0104  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x010a  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0149  */
    /* renamed from: m */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m272674m(final int r36, @org.jetbrains.annotations.NotNull final z62.VerticalPagerConfiguration r37, @org.jetbrains.annotations.NotNull final java.util.List<z62.VerticalPagerIndicators> r38, androidx.compose.p019ui.Modifier r39, androidx.compose.foundation.pager.PagerState r40, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function3<? super java.lang.Integer, ? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r41, androidx.compose.runtime.InterfaceC3048a r42, final int r43, final int r44) {
        /*
            Method dump skipped, instructions count: 1489
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: z62.C86892l.m272674m(int, z62.a, java.util.List, androidx.compose.ui.Modifier, androidx.compose.foundation.pager.PagerState, kotlin.jvm.functions.Function3, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: o */
    public static final Unit m272676o(InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77035t.m241598D0(semantics, true);
        return Unit.f159932a;
    }

    /* renamed from: p */
    public static final Unit m272677p(List list, PagerState pagerState, InterfaceC84103o0 interfaceC84103o0, InterfaceC74590v interfaceC74590v, VerticalPagerConfiguration verticalPagerConfiguration) {
        HomeOverlayButton.Analytics analytics;
        ClientSideAnalytics clientSideAnalytics;
        HomeOverlayButton prevButton = ((VerticalPagerIndicators) list.get(pagerState.getCurrentPage())).getPrevButton();
        if (prevButton != null && (analytics = prevButton.getAnalytics()) != null && (clientSideAnalytics = analytics.getClientSideAnalytics()) != null) {
            C68042r.m213549l(interfaceC74590v, clientSideAnalytics);
        }
        C84086k.m264625d(interfaceC84103o0, null, null, new b(verticalPagerConfiguration, pagerState, null), 3, null);
        return Unit.f159932a;
    }

    /* renamed from: q */
    public static final Unit m272678q(List list, PagerState pagerState, InterfaceC84103o0 interfaceC84103o0, InterfaceC74590v interfaceC74590v, VerticalPagerConfiguration verticalPagerConfiguration) {
        HomeOverlayButton.Analytics analytics;
        ClientSideAnalytics clientSideAnalytics;
        HomeOverlayButton nextButton = ((VerticalPagerIndicators) list.get(pagerState.getCurrentPage())).getNextButton();
        if (nextButton != null && (analytics = nextButton.getAnalytics()) != null && (clientSideAnalytics = analytics.getClientSideAnalytics()) != null) {
            C68042r.m213549l(interfaceC74590v, clientSideAnalytics);
        }
        C84086k.m264625d(interfaceC84103o0, null, null, new c(verticalPagerConfiguration, pagerState, null), 3, null);
        return Unit.f159932a;
    }

    /* renamed from: r */
    public static final Unit m272679r(int i14, VerticalPagerConfiguration verticalPagerConfiguration, List list, Modifier modifier, PagerState pagerState, Function3 function3, int i15, int i16, InterfaceC3048a interfaceC3048a, int i17) {
        m272674m(i14, verticalPagerConfiguration, list, modifier, pagerState, function3, interfaceC3048a, C53512x1.m167679a(i15 | 1), i16);
        return Unit.f159932a;
    }

    /* renamed from: s */
    public static final boolean m272680s(PagerState pagerState) {
        return pagerState.getCurrentPage() == 0;
    }

    /* renamed from: t */
    public static final boolean m272681t(InterfaceC53426d3<Boolean> interfaceC53426d3) {
        return interfaceC53426d3.getValue().booleanValue();
    }

    /* renamed from: u */
    public static final boolean m272682u(PagerState pagerState, int i14) {
        return pagerState.getCurrentPage() == i14 - 1;
    }

    /* renamed from: v */
    public static final boolean m272683v(InterfaceC53426d3<Boolean> interfaceC53426d3) {
        return interfaceC53426d3.getValue().booleanValue();
    }

    /* renamed from: n */
    public static final int m272675n(int i14) {
        return i14;
    }
}
