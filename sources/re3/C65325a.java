package re3;

import androidx.compose.foundation.gestures.C1934q0;
import androidx.compose.foundation.gestures.InterfaceC1908d0;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.C2024l;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.draw.C3073a;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import androidx.media3.exoplayer.InterfaceC4371k;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expedia.hotels.searchresults.helpers.TripsIconAnimationConstants;
import com.expediagroup.egds.components.core.composables.EGDSButtonKt;
import com.expediagroup.egds.components.one_graph.C18504R;
import du3.C23268a;
import kotlin.C53423d0;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.C76886c;
import kotlin.C76914j;
import kotlin.InterfaceC53418c0;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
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
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p165d1.C21061g;
import p421m1.InterfaceC45853e0;
import ve3.C77727c;
import ve3.EGDSTeamVideoGestureControlsParams;
import ve3.InterfaceC77729e;
import xb3.AbstractC82436f;
import xb3.AbstractC82441k;
import xb3.EGDSButtonAttributes;
import xb3.EnumC82438h;
import xv3.C84086k;
import xv3.C84143y0;
import xv3.InterfaceC84046b2;
import xv3.InterfaceC84103o0;

/* compiled from: EGDSTeamVideoGestureControls.kt */
@Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u0007\n\u0002\b\u0002\u001a\u007f\u0010\u0010\u001a\u00020\f2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00042\b\b\u0002\u0010\b\u001a\u00020\u00042\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t2\u0010\b\u0002\u0010\r\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b2\u0016\b\u0002\u0010\u000f\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\f\u0018\u00010\u000eH\u0007¢\u0006\u0004\b\u0010\u0010\u0011\u001a-\u0010\u0014\u001a\u00020\f2\u0006\u0010\u0012\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u00042\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000bH\u0003¢\u0006\u0004\b\u0014\u0010\u0015\u001a'\u0010\u0018\u001a\u00020\f2\b\u0010\n\u001a\u0004\u0018\u00010\t2\u0006\u0010\u0016\u001a\u00020\u00042\u0006\u0010\u0017\u001a\u00020\u0004¢\u0006\u0004\b\u0018\u0010\u0019¨\u0006\u001e²\u0006\f\u0010\u0012\u001a\u00020\u00048\nX\u008a\u0084\u0002²\u0006\f\u0010\u0013\u001a\u00020\u00048\nX\u008a\u0084\u0002²\u0006\f\u0010\u001a\u001a\u00020\u00048\nX\u008a\u0084\u0002²\u0006\u000e\u0010\u001b\u001a\u00020\u00048\n@\nX\u008a\u008e\u0002²\u0006\f\u0010\u001d\u001a\u00020\u001c8\nX\u008a\u0084\u0002"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "Lve3/b;", "videoParams", "", "isVideoPlaying", "isVideoMuted", "gesturesEnabled", "showIcons", "Lve3/e;", "playerEventCallback", "Lkotlin/Function0;", "", "onToggleMute", "Lkotlin/Function1;", "onTogglePlay", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Landroidx/compose/ui/Modifier;Lve3/b;ZZZZLve3/e;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "isMuted", "showMuteIcon", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(ZZLkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;I)V", "currentlyPlaying", "willBePlaying", "o", "(Lve3/e;ZZ)V", "isPlaying", "isLongPress", "", "muteAlpha", "one-graph_travelocityRelease"}, m122961k = 2, m122962mv = {1, 9, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: re3.a */
/* loaded from: classes9.dex */
public final class C65325a {

    /* compiled from: EGDSTeamVideoGestureControls.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: re3.a$a */
    public static final class a extends Lambda implements Function0<Unit> {

        /* renamed from: d */
        public final /* synthetic */ Function0<Unit> f261684d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(Function0<Unit> function0) {
            super(0);
            this.f261684d = function0;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            this.f261684d.invoke();
        }
    }

    /* compiled from: EGDSTeamVideoGestureControls.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: re3.a$b */
    public static final class b extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ boolean f261685d;

        /* renamed from: e */
        public final /* synthetic */ boolean f261686e;

        /* renamed from: f */
        public final /* synthetic */ Function0<Unit> f261687f;

        /* renamed from: g */
        public final /* synthetic */ int f261688g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(boolean z14, boolean z15, Function0<Unit> function0, int i14) {
            super(2);
            this.f261685d = z14;
            this.f261686e = z15;
            this.f261687f = function0;
            this.f261688g = i14;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C65325a.m204360a(this.f261685d, this.f261686e, this.f261687f, interfaceC3048a, C53512x1.m167679a(this.f261688g | 1));
        }
    }

    /* compiled from: EGDSTeamVideoGestureControls.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: re3.a$c */
    public static final class c extends Lambda implements Function0<Unit> {

        /* renamed from: d */
        public final /* synthetic */ C77727c f261689d;

        /* renamed from: e */
        public final /* synthetic */ boolean f261690e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC4371k f261691f;

        /* renamed from: g */
        public final /* synthetic */ boolean f261692g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(C77727c c77727c, boolean z14, InterfaceC4371k interfaceC4371k, boolean z15) {
            super(0);
            this.f261689d = c77727c;
            this.f261690e = z14;
            this.f261691f = interfaceC4371k;
            this.f261692g = z15;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            this.f261689d.m243826z3(this.f261690e);
            this.f261691f.mo20946Q(this.f261690e);
            this.f261689d.m243824x3(this.f261692g);
            this.f261691f.mo20976h(this.f261692g ? 0.0f : 1.0f);
        }
    }

    /* compiled from: EGDSTeamVideoGestureControls.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Ln0/d0;", "Ln0/c0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ln0/d0;)Ln0/c0;"}, m122961k = 3, m122962mv = {1, 9, 0})
    @SourceDebugExtension
    /* renamed from: re3.a$d */
    public static final class d extends Lambda implements Function1<C53423d0, InterfaceC53418c0> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC4371k f261693d;

        /* compiled from: Effects.kt */
        @Metadata(m122959d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m122960d2 = {"re3/a$d$a", "Ln0/c0;", "", "dispose", "()V", "runtime_release"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
        @SourceDebugExtension
        /* renamed from: re3.a$d$a */
        public static final class a implements InterfaceC53418c0 {

            /* renamed from: a */
            public final /* synthetic */ InterfaceC4371k f261694a;

            public a(InterfaceC4371k interfaceC4371k) {
                this.f261694a = interfaceC4371k;
            }

            @Override // kotlin.InterfaceC53418c0
            public void dispose() {
                this.f261694a.release();
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(InterfaceC4371k interfaceC4371k) {
            super(1);
            this.f261693d = interfaceC4371k;
        }

        @Override // kotlin.jvm.functions.Function1
        @NotNull
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final InterfaceC53418c0 invoke(@NotNull C53423d0 DisposableEffect) {
            Intrinsics.checkNotNullParameter(DisposableEffect, "$this$DisposableEffect");
            return new a(this.f261693d);
        }
    }

    /* compiled from: EGDSTeamVideoGestureControls.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lm1/e0;", "", "<anonymous>", "(Lm1/e0;)V"}, m122961k = 3, m122962mv = {1, 9, 0})
    @DebugMetadata(m123674c = "com.expediagroup.egds.components.one_graph.composables.video.EGDSTeamVideoGestureControlsKt$EGDSTeamVideoGestureControls$3$1$1", m123675f = "EGDSTeamVideoGestureControls.kt", m123676l = {161}, m123677m = "invokeSuspend")
    /* renamed from: re3.a$e */
    public static final class e extends SuspendLambda implements Function2<InterfaceC45853e0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f261695d;

        /* renamed from: e */
        public /* synthetic */ Object f261696e;

        /* renamed from: f */
        public final /* synthetic */ boolean f261697f;

        /* renamed from: g */
        public final /* synthetic */ InterfaceC77729e f261698g;

        /* renamed from: h */
        public final /* synthetic */ C77727c f261699h;

        /* renamed from: i */
        public final /* synthetic */ InterfaceC4371k f261700i;

        /* renamed from: j */
        public final /* synthetic */ Function1<Boolean, Unit> f261701j;

        /* renamed from: k */
        public final /* synthetic */ InterfaceC53426d3<Boolean> f261702k;

        /* renamed from: l */
        public final /* synthetic */ InterfaceC84103o0 f261703l;

        /* renamed from: m */
        public final /* synthetic */ InterfaceC53449i1<Boolean> f261704m;

        /* renamed from: n */
        public final /* synthetic */ Function0<Unit> f261705n;

        /* renamed from: o */
        public final /* synthetic */ InterfaceC53426d3<Boolean> f261706o;

        /* compiled from: EGDSTeamVideoGestureControls.kt */
        @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Ld1/g;", "it", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(J)V"}, m122961k = 3, m122962mv = {1, 9, 0})
        /* renamed from: re3.a$e$a */
        public static final class a extends Lambda implements Function1<C21061g, Unit> {

            /* renamed from: d */
            public final /* synthetic */ InterfaceC77729e f261707d;

            /* renamed from: e */
            public final /* synthetic */ C77727c f261708e;

            /* renamed from: f */
            public final /* synthetic */ InterfaceC4371k f261709f;

            /* renamed from: g */
            public final /* synthetic */ Function1<Boolean, Unit> f261710g;

            /* renamed from: h */
            public final /* synthetic */ InterfaceC53426d3<Boolean> f261711h;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public a(InterfaceC77729e interfaceC77729e, C77727c c77727c, InterfaceC4371k interfaceC4371k, Function1<? super Boolean, Unit> function1, InterfaceC53426d3<Boolean> interfaceC53426d3) {
                super(1);
                this.f261707d = interfaceC77729e;
                this.f261708e = c77727c;
                this.f261709f = interfaceC4371k;
                this.f261710g = function1;
                this.f261711h = interfaceC53426d3;
            }

            /* renamed from: a */
            public final void m204376a(long j14) {
                C65325a.m204374o(this.f261707d, C65325a.m204365f(this.f261711h), false);
                this.f261708e.m243826z3(false);
                this.f261709f.mo20946Q(false);
                Function1<Boolean, Unit> function1 = this.f261710g;
                if (function1 != null) {
                    function1.invoke(Boolean.FALSE);
                }
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(C21061g c21061g) {
                m204376a(c21061g.getPackedValue());
                return Unit.f159932a;
            }
        }

        /* compiled from: EGDSTeamVideoGestureControls.kt */
        @Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u008a@¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"Landroidx/compose/foundation/gestures/d0;", "Ld1/g;", "it", "", "<anonymous>", "(Landroidx/compose/foundation/gestures/d0;Ld1/g;)V"}, m122961k = 3, m122962mv = {1, 9, 0})
        @DebugMetadata(m123674c = "com.expediagroup.egds.components.one_graph.composables.video.EGDSTeamVideoGestureControlsKt$EGDSTeamVideoGestureControls$3$1$1$2", m123675f = "EGDSTeamVideoGestureControls.kt", m123676l = {195}, m123677m = "invokeSuspend")
        /* renamed from: re3.a$e$b */
        public static final class b extends SuspendLambda implements Function3<InterfaceC1908d0, C21061g, Continuation<? super Unit>, Object> {

            /* renamed from: d */
            public int f261712d;

            /* renamed from: e */
            public /* synthetic */ Object f261713e;

            /* renamed from: f */
            public final /* synthetic */ InterfaceC84103o0 f261714f;

            /* renamed from: g */
            public final /* synthetic */ InterfaceC77729e f261715g;

            /* renamed from: h */
            public final /* synthetic */ C77727c f261716h;

            /* renamed from: i */
            public final /* synthetic */ InterfaceC4371k f261717i;

            /* renamed from: j */
            public final /* synthetic */ Function1<Boolean, Unit> f261718j;

            /* renamed from: k */
            public final /* synthetic */ InterfaceC53449i1<Boolean> f261719k;

            /* renamed from: l */
            public final /* synthetic */ InterfaceC53426d3<Boolean> f261720l;

            /* compiled from: EGDSTeamVideoGestureControls.kt */
            @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {1, 9, 0})
            @DebugMetadata(m123674c = "com.expediagroup.egds.components.one_graph.composables.video.EGDSTeamVideoGestureControlsKt$EGDSTeamVideoGestureControls$3$1$1$2$pressJob$1", m123675f = "EGDSTeamVideoGestureControls.kt", m123676l = {183}, m123677m = "invokeSuspend")
            /* renamed from: re3.a$e$b$a */
            public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

                /* renamed from: d */
                public int f261721d;

                /* renamed from: e */
                public final /* synthetic */ InterfaceC77729e f261722e;

                /* renamed from: f */
                public final /* synthetic */ C77727c f261723f;

                /* renamed from: g */
                public final /* synthetic */ InterfaceC4371k f261724g;

                /* renamed from: h */
                public final /* synthetic */ Function1<Boolean, Unit> f261725h;

                /* renamed from: i */
                public final /* synthetic */ InterfaceC53449i1<Boolean> f261726i;

                /* renamed from: j */
                public final /* synthetic */ InterfaceC53426d3<Boolean> f261727j;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                public a(InterfaceC77729e interfaceC77729e, C77727c c77727c, InterfaceC4371k interfaceC4371k, Function1<? super Boolean, Unit> function1, InterfaceC53449i1<Boolean> interfaceC53449i1, InterfaceC53426d3<Boolean> interfaceC53426d3, Continuation<? super a> continuation) {
                    super(2, continuation);
                    this.f261722e = interfaceC77729e;
                    this.f261723f = c77727c;
                    this.f261724g = interfaceC4371k;
                    this.f261725h = function1;
                    this.f261726i = interfaceC53449i1;
                    this.f261727j = interfaceC53426d3;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                @NotNull
                public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
                    return new a(this.f261722e, this.f261723f, this.f261724g, this.f261725h, this.f261726i, this.f261727j, continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(@NotNull Object obj) {
                    Object objM68194g = C23268a.m68194g();
                    int i14 = this.f261721d;
                    if (i14 == 0) {
                        ResultKt.m122984b(obj);
                        this.f261721d = 1;
                        if (C84143y0.m264760b(400L, this) == objM68194g) {
                            return objM68194g;
                        }
                    } else {
                        if (i14 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.m122984b(obj);
                    }
                    C65325a.m204367h(this.f261726i, true);
                    C65325a.m204374o(this.f261722e, C65325a.m204365f(this.f261727j), false);
                    this.f261723f.m243826z3(false);
                    this.f261724g.mo20946Q(false);
                    Function1<Boolean, Unit> function1 = this.f261725h;
                    if (function1 != null) {
                        function1.invoke(Boxing.m123669a(false));
                    }
                    return Unit.f159932a;
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(@NotNull InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
                    return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public b(InterfaceC84103o0 interfaceC84103o0, InterfaceC77729e interfaceC77729e, C77727c c77727c, InterfaceC4371k interfaceC4371k, Function1<? super Boolean, Unit> function1, InterfaceC53449i1<Boolean> interfaceC53449i1, InterfaceC53426d3<Boolean> interfaceC53426d3, Continuation<? super b> continuation) {
                super(3, continuation);
                this.f261714f = interfaceC84103o0;
                this.f261715g = interfaceC77729e;
                this.f261716h = c77727c;
                this.f261717i = interfaceC4371k;
                this.f261718j = function1;
                this.f261719k = interfaceC53449i1;
                this.f261720l = interfaceC53426d3;
            }

            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Object invoke(InterfaceC1908d0 interfaceC1908d0, C21061g c21061g, Continuation<? super Unit> continuation) {
                return m280460invoked4ec7I(interfaceC1908d0, c21061g.getPackedValue(), continuation);
            }

            /* renamed from: invoke-d-4ec7I, reason: not valid java name */
            public final Object m280460invoked4ec7I(@NotNull InterfaceC1908d0 interfaceC1908d0, long j14, Continuation<? super Unit> continuation) {
                b bVar = new b(this.f261714f, this.f261715g, this.f261716h, this.f261717i, this.f261718j, this.f261719k, this.f261720l, continuation);
                bVar.f261713e = interfaceC1908d0;
                return bVar.invokeSuspend(Unit.f159932a);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(@NotNull Object obj) {
                InterfaceC84046b2 interfaceC84046b2;
                Object objM68194g = C23268a.m68194g();
                int i14 = this.f261712d;
                if (i14 == 0) {
                    ResultKt.m122984b(obj);
                    InterfaceC1908d0 interfaceC1908d0 = (InterfaceC1908d0) this.f261713e;
                    InterfaceC84046b2 interfaceC84046b2M264625d = C84086k.m264625d(this.f261714f, null, null, new a(this.f261715g, this.f261716h, this.f261717i, this.f261718j, this.f261719k, this.f261720l, null), 3, null);
                    this.f261713e = interfaceC84046b2M264625d;
                    this.f261712d = 1;
                    if (interfaceC1908d0.mo6863U0(this) == objM68194g) {
                        return objM68194g;
                    }
                    interfaceC84046b2 = interfaceC84046b2M264625d;
                } else {
                    if (i14 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    interfaceC84046b2 = (InterfaceC84046b2) this.f261713e;
                    ResultKt.m122984b(obj);
                }
                InterfaceC84046b2.a.m264439a(interfaceC84046b2, null, 1, null);
                if (C65325a.m204366g(this.f261719k)) {
                    C65325a.m204374o(this.f261715g, C65325a.m204365f(this.f261720l), true);
                    this.f261716h.m243826z3(true);
                    this.f261717i.mo20946Q(true);
                    Function1<Boolean, Unit> function1 = this.f261718j;
                    if (function1 != null) {
                        function1.invoke(Boxing.m123669a(true));
                    }
                }
                C65325a.m204367h(this.f261719k, false);
                return Unit.f159932a;
            }
        }

        /* compiled from: EGDSTeamVideoGestureControls.kt */
        @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Ld1/g;", "it", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(J)V"}, m122961k = 3, m122962mv = {1, 9, 0})
        /* renamed from: re3.a$e$c */
        public static final class c extends Lambda implements Function1<C21061g, Unit> {

            /* renamed from: d */
            public final /* synthetic */ C77727c f261728d;

            /* renamed from: e */
            public final /* synthetic */ InterfaceC4371k f261729e;

            /* renamed from: f */
            public final /* synthetic */ Function0<Unit> f261730f;

            /* renamed from: g */
            public final /* synthetic */ InterfaceC53449i1<Boolean> f261731g;

            /* renamed from: h */
            public final /* synthetic */ InterfaceC53426d3<Boolean> f261732h;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public c(C77727c c77727c, InterfaceC4371k interfaceC4371k, Function0<Unit> function0, InterfaceC53449i1<Boolean> interfaceC53449i1, InterfaceC53426d3<Boolean> interfaceC53426d3) {
                super(1);
                this.f261728d = c77727c;
                this.f261729e = interfaceC4371k;
                this.f261730f = function0;
                this.f261731g = interfaceC53449i1;
                this.f261732h = interfaceC53426d3;
            }

            /* renamed from: a */
            public final void m204377a(long j14) {
                if (!C65325a.m204366g(this.f261731g)) {
                    this.f261728d.m243825y3();
                    this.f261728d.m243824x3(!C65325a.m204363d(this.f261732h));
                    this.f261729e.mo20976h(C65325a.m204363d(this.f261732h) ? 0.0f : 1.0f);
                    Function0<Unit> function0 = this.f261730f;
                    if (function0 != null) {
                        function0.invoke();
                    }
                }
                C65325a.m204367h(this.f261731g, false);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(C21061g c21061g) {
                m204377a(c21061g.getPackedValue());
                return Unit.f159932a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public e(boolean z14, InterfaceC77729e interfaceC77729e, C77727c c77727c, InterfaceC4371k interfaceC4371k, Function1<? super Boolean, Unit> function1, InterfaceC53426d3<Boolean> interfaceC53426d3, InterfaceC84103o0 interfaceC84103o0, InterfaceC53449i1<Boolean> interfaceC53449i1, Function0<Unit> function0, InterfaceC53426d3<Boolean> interfaceC53426d32, Continuation<? super e> continuation) {
            super(2, continuation);
            this.f261697f = z14;
            this.f261698g = interfaceC77729e;
            this.f261699h = c77727c;
            this.f261700i = interfaceC4371k;
            this.f261701j = function1;
            this.f261702k = interfaceC53426d3;
            this.f261703l = interfaceC84103o0;
            this.f261704m = interfaceC53449i1;
            this.f261705n = function0;
            this.f261706o = interfaceC53426d32;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
            e eVar = new e(this.f261697f, this.f261698g, this.f261699h, this.f261700i, this.f261701j, this.f261702k, this.f261703l, this.f261704m, this.f261705n, this.f261706o, continuation);
            eVar.f261696e = obj;
            return eVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f261695d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC45853e0 interfaceC45853e0 = (InterfaceC45853e0) this.f261696e;
                if (this.f261697f) {
                    a aVar = new a(this.f261698g, this.f261699h, this.f261700i, this.f261701j, this.f261702k);
                    b bVar = new b(this.f261703l, this.f261698g, this.f261699h, this.f261700i, this.f261701j, this.f261704m, this.f261702k, null);
                    c cVar = new c(this.f261699h, this.f261700i, this.f261705n, this.f261704m, this.f261706o);
                    this.f261695d = 1;
                    if (C1934q0.m7069j(interfaceC45853e0, null, aVar, bVar, cVar, this, 1, null) == objM68194g) {
                        return objM68194g;
                    }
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
        public final Object invoke(@NotNull InterfaceC45853e0 interfaceC45853e0, Continuation<? super Unit> continuation) {
            return ((e) create(interfaceC45853e0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: EGDSTeamVideoGestureControls.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: re3.a$f */
    public static final class f extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Modifier f261733d;

        /* renamed from: e */
        public final /* synthetic */ EGDSTeamVideoGestureControlsParams f261734e;

        /* renamed from: f */
        public final /* synthetic */ boolean f261735f;

        /* renamed from: g */
        public final /* synthetic */ boolean f261736g;

        /* renamed from: h */
        public final /* synthetic */ boolean f261737h;

        /* renamed from: i */
        public final /* synthetic */ boolean f261738i;

        /* renamed from: j */
        public final /* synthetic */ InterfaceC77729e f261739j;

        /* renamed from: k */
        public final /* synthetic */ Function0<Unit> f261740k;

        /* renamed from: l */
        public final /* synthetic */ Function1<Boolean, Unit> f261741l;

        /* renamed from: m */
        public final /* synthetic */ int f261742m;

        /* renamed from: n */
        public final /* synthetic */ int f261743n;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public f(Modifier modifier, EGDSTeamVideoGestureControlsParams eGDSTeamVideoGestureControlsParams, boolean z14, boolean z15, boolean z16, boolean z17, InterfaceC77729e interfaceC77729e, Function0<Unit> function0, Function1<? super Boolean, Unit> function1, int i14, int i15) {
            super(2);
            this.f261733d = modifier;
            this.f261734e = eGDSTeamVideoGestureControlsParams;
            this.f261735f = z14;
            this.f261736g = z15;
            this.f261737h = z16;
            this.f261738i = z17;
            this.f261739j = interfaceC77729e;
            this.f261740k = function0;
            this.f261741l = function1;
            this.f261742m = i14;
            this.f261743n = i15;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C65325a.m204362c(this.f261733d, this.f261734e, this.f261735f, this.f261736g, this.f261737h, this.f261738i, this.f261739j, this.f261740k, this.f261741l, interfaceC3048a, C53512x1.m167679a(this.f261742m | 1), this.f261743n);
        }
    }

    /* compiled from: EGDSTeamVideoGestureControls.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\u000b¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"", "invoke", "(Landroidx/compose/runtime/a;I)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: re3.a$g */
    public static final class g extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC53426d3<Boolean> f261744d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC53426d3<Boolean> f261745e;

        /* renamed from: f */
        public final /* synthetic */ C77727c f261746f;

        /* renamed from: g */
        public final /* synthetic */ InterfaceC4371k f261747g;

        /* renamed from: h */
        public final /* synthetic */ Function0<Unit> f261748h;

        /* compiled from: EGDSTeamVideoGestureControls.kt */
        @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
        /* renamed from: re3.a$g$a */
        public static final class a extends Lambda implements Function0<Unit> {

            /* renamed from: d */
            public final /* synthetic */ C77727c f261749d;

            /* renamed from: e */
            public final /* synthetic */ InterfaceC4371k f261750e;

            /* renamed from: f */
            public final /* synthetic */ Function0<Unit> f261751f;

            /* renamed from: g */
            public final /* synthetic */ InterfaceC53426d3<Boolean> f261752g;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(C77727c c77727c, InterfaceC4371k interfaceC4371k, Function0<Unit> function0, InterfaceC53426d3<Boolean> interfaceC53426d3) {
                super(0);
                this.f261749d = c77727c;
                this.f261750e = interfaceC4371k;
                this.f261751f = function0;
                this.f261752g = interfaceC53426d3;
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.f159932a;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                this.f261749d.m243825y3();
                this.f261749d.m243824x3(!C65325a.m204363d(this.f261752g));
                this.f261750e.mo20976h(C65325a.m204363d(this.f261752g) ? 0.0f : 1.0f);
                Function0<Unit> function0 = this.f261751f;
                if (function0 != null) {
                    function0.invoke();
                }
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(InterfaceC53426d3<Boolean> interfaceC53426d3, InterfaceC53426d3<Boolean> interfaceC53426d32, C77727c c77727c, InterfaceC4371k interfaceC4371k, Function0<Unit> function0) {
            super(2);
            this.f261744d = interfaceC53426d3;
            this.f261745e = interfaceC53426d32;
            this.f261746f = c77727c;
            this.f261747g = interfaceC4371k;
            this.f261748h = function0;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 11) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(374597671, i14, -1, "com.expediagroup.egds.components.one_graph.composables.video.EGDSTeamVideoGestureControls.<anonymous> (EGDSTeamVideoGestureControls.kt:132)");
            }
            C65325a.m204360a(C65325a.m204363d(this.f261744d), C65325a.m204364e(this.f261745e), new a(this.f261746f, this.f261747g, this.f261748h, this.f261744d), interfaceC3048a, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
    }

    /* renamed from: a */
    public static final void m204360a(boolean z14, boolean z15, Function0<Unit> function0, InterfaceC3048a interfaceC3048a, int i14) {
        int i15;
        InterfaceC3048a interfaceC3048a2;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(385134066);
        if ((i14 & 14) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12274v(z14) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 112) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12274v(z15) ? 32 : 16;
        }
        if ((i14 & 896) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function0) ? 256 : 128;
        }
        int i16 = i15;
        if ((i16 & 731) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(385134066, i16, -1, "com.expediagroup.egds.components.one_graph.composables.video.CustomMidSectionContent (EGDSTeamVideoGestureControls.kt:231)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            Modifier modifierM15206a = C3519q2.m15206a(C2043r1.m7573h(companion, 0.0f, 1, null), "VideoIconsContainer");
            InterfaceC3070c.Companion companion2 = InterfaceC3070c.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(companion2.m12812o(), false);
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7207h, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion3.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion3.m14362f());
            C2024l c2024l = C2024l.f10204a;
            InterfaceC53426d3<Float> interfaceC53426d3M240890d = C76886c.m240890d(z15 ? 1.0f : 0.0f, C76914j.m240974n(TripsIconAnimationConstants.RingAnimation.ANIMATION_SCALE_DELAY, 0, null, 6, null), 0.0f, "", null, interfaceC3048aMo12172C, 3120, 20);
            EGDSButtonAttributes eGDSButtonAttributes = new EGDSButtonAttributes(new AbstractC82441k.Overlay(EnumC82438h.f340257k), z14 ? new AbstractC82436f.IconOnly(C18504R.drawable.icon__volume_off, null, 2, null) : new AbstractC82436f.IconOnly(C18504R.drawable.icon__volume_up, null, 2, null), null, false, false, false, null, 124, null);
            Modifier modifierM12816a = C3073a.m12816a(c2024l.mo7508d(C3519q2.m15206a(companion, z14 ? "MuteIcon" : "UnmuteIcon"), companion2.m12802e()), m204361b(interfaceC53426d3M240890d));
            interfaceC3048aMo12172C.mo12271u(1203997783);
            boolean z16 = (i16 & 896) == 256;
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (z16 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new a(function0);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            EGDSButtonKt.m45617f(eGDSButtonAttributes, (Function0) objMo12199O, modifierM12816a, null, interfaceC3048aMo12172C, 0, 8);
            interfaceC3048a2 = interfaceC3048aMo12172C;
            interfaceC3048a2.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new b(z14, z15, function0, i14));
        }
    }

    /* renamed from: b */
    public static final float m204361b(InterfaceC53426d3<Float> interfaceC53426d3) {
        return interfaceC53426d3.getValue().floatValue();
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0130  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x0148  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x014a  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x014f  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x0152  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0154  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0157  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x015a  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x015e  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x0161  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x0163  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0167  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x016a  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x016e  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x0171  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x0179  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x01a0  */
    /* JADX WARN: Removed duplicated region for block: B:181:0x0486  */
    /* JADX WARN: Removed duplicated region for block: B:183:0x0491  */
    /* JADX WARN: Removed duplicated region for block: B:185:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00a7  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00c7  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00e0  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00e9  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0104  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x010d  */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m204362c(androidx.compose.p019ui.Modifier r45, @org.jetbrains.annotations.NotNull ve3.EGDSTeamVideoGestureControlsParams r46, boolean r47, boolean r48, boolean r49, boolean r50, ve3.InterfaceC77729e r51, kotlin.jvm.functions.Function0<kotlin.Unit> r52, kotlin.jvm.functions.Function1<? super java.lang.Boolean, kotlin.Unit> r53, androidx.compose.runtime.InterfaceC3048a r54, int r55, int r56) {
        /*
            Method dump skipped, instructions count: 1177
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: re3.C65325a.m204362c(androidx.compose.ui.Modifier, ve3.b, boolean, boolean, boolean, boolean, ve3.e, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: d */
    public static final boolean m204363d(InterfaceC53426d3<Boolean> interfaceC53426d3) {
        return interfaceC53426d3.getValue().booleanValue();
    }

    /* renamed from: e */
    public static final boolean m204364e(InterfaceC53426d3<Boolean> interfaceC53426d3) {
        return interfaceC53426d3.getValue().booleanValue();
    }

    /* renamed from: f */
    public static final boolean m204365f(InterfaceC53426d3<Boolean> interfaceC53426d3) {
        return interfaceC53426d3.getValue().booleanValue();
    }

    /* renamed from: g */
    public static final boolean m204366g(InterfaceC53449i1<Boolean> interfaceC53449i1) {
        return interfaceC53449i1.getValue().booleanValue();
    }

    /* renamed from: h */
    public static final void m204367h(InterfaceC53449i1<Boolean> interfaceC53449i1, boolean z14) {
        interfaceC53449i1.setValue(Boolean.valueOf(z14));
    }

    /* renamed from: o */
    public static final void m204374o(InterfaceC77729e interfaceC77729e, boolean z14, boolean z15) {
        if (z14 == z15 || interfaceC77729e == null) {
            return;
        }
        if (z15) {
            interfaceC77729e.mo138627h();
        } else {
            interfaceC77729e.mo138626g();
        }
    }
}
