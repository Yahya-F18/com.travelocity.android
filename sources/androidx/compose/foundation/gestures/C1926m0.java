package androidx.compose.foundation.gestures;

import android.view.KeyEvent;
import androidx.compose.animation.C1847x0;
import androidx.compose.foundation.C1954h0;
import androidx.compose.foundation.EnumC2657v0;
import androidx.compose.foundation.InterfaceC1870b1;
import androidx.compose.foundation.gestures.AbstractC1929o;
import androidx.compose.foundation.relocation.C2313i;
import androidx.compose.p019ui.focus.C3120i0;
import androidx.compose.p019ui.focus.InterfaceC3136r;
import androidx.compose.p019ui.focus.InterfaceC3139u;
import androidx.compose.p019ui.input.key.C3252b;
import androidx.compose.p019ui.input.key.C3254d;
import androidx.compose.p019ui.input.key.C3255e;
import androidx.compose.p019ui.input.key.InterfaceC3257g;
import androidx.compose.p019ui.input.nestedscroll.C3262b;
import androidx.compose.p019ui.input.nestedscroll.C3265e;
import androidx.compose.p019ui.input.nestedscroll.C3266f;
import androidx.compose.p019ui.layout.InterfaceC3348w;
import androidx.compose.p019ui.platform.C3448c1;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ListElement;
import du3.C23268a;
import io.ably.lib.transport.Defaults;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p002a0.InterfaceC0016l;
import p165d1.C21061g;
import p165d1.C21062h;
import p396l2.C42769r;
import p396l2.InterfaceC42755d;
import p421m1.C45868m;
import p421m1.C45874p;
import p421m1.EnumC45872o;
import p421m1.PointerInputChange;
import p501p1.C59263f;
import p501p1.C59269h;
import p501p1.C59271h1;
import p501p1.C59301t0;
import p501p1.InterfaceC59260e;
import p501p1.InterfaceC59268g1;
import p501p1.InterfaceC59299s0;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import xv3.C84086k;
import xv3.InterfaceC84103o0;

/* compiled from: Scrollable.kt */
@Metadata(m122959d1 = {"\u0000ê\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0007\b\u0002\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u00042\u00020\u00052\u00020\u0006BO\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\u0006\u0010\u0010\u001a\u00020\u000f\u0012\u0006\u0010\u0011\u001a\u00020\u000f\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012\u0012\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014¢\u0006\u0004\b\u0016\u0010\u0017JO\u0010\"\u001a\u00020\u001e2=\u0010!\u001a9\b\u0001\u0012\u001f\u0012\u001d\u0012\u0013\u0012\u00110\u001a¢\u0006\f\b\u001b\u0012\b\b\u001c\u0012\u0004\b\b(\u001d\u0012\u0004\u0012\u00020\u001e0\u0019\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001e0\u001f\u0012\u0006\u0012\u0004\u0018\u00010 0\u0018H\u0096@¢\u0006\u0004\b\"\u0010#J\u001a\u0010&\u001a\u00020\u001e2\u0006\u0010%\u001a\u00020$H\u0016ø\u0001\u0000¢\u0006\u0004\b&\u0010'J\u001a\u0010*\u001a\u00020\u001e2\u0006\u0010)\u001a\u00020(H\u0016ø\u0001\u0000¢\u0006\u0004\b*\u0010'J\u000f\u0010+\u001a\u00020\u000fH\u0016¢\u0006\u0004\b+\u0010,JU\u0010-\u001a\u00020\u001e2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\r2\b\u0010\n\u001a\u0004\u0018\u00010\t2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u000f2\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\u0010\u0013\u001a\u0004\u0018\u00010\u00122\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014¢\u0006\u0004\b-\u0010.J\u000f\u0010/\u001a\u00020\u001eH\u0016¢\u0006\u0004\b/\u00100J\u000f\u00101\u001a\u00020\u001eH\u0016¢\u0006\u0004\b1\u00100J\u0017\u00104\u001a\u00020\u001e2\u0006\u00103\u001a\u000202H\u0016¢\u0006\u0004\b4\u00105J\u001a\u00108\u001a\u00020\u000f2\u0006\u00107\u001a\u000206H\u0016ø\u0001\u0000¢\u0006\u0004\b8\u00109J\u001a\u0010:\u001a\u00020\u000f2\u0006\u00107\u001a\u000206H\u0016ø\u0001\u0000¢\u0006\u0004\b:\u00109J*\u0010A\u001a\u00020\u001e2\u0006\u0010<\u001a\u00020;2\u0006\u0010>\u001a\u00020=2\u0006\u0010@\u001a\u00020?H\u0016ø\u0001\u0000¢\u0006\u0004\bA\u0010BJ\u0013\u0010D\u001a\u00020\u001e*\u00020CH\u0016¢\u0006\u0004\bD\u0010EJ\u000f\u0010F\u001a\u00020\u001eH\u0002¢\u0006\u0004\bF\u00100J\u000f\u0010G\u001a\u00020\u001eH\u0002¢\u0006\u0004\bG\u00100J\u000f\u0010H\u001a\u00020\u001eH\u0002¢\u0006\u0004\bH\u00100J\"\u0010J\u001a\u00020\u001e2\u0006\u00107\u001a\u00020;2\u0006\u0010I\u001a\u00020?H\u0002ø\u0001\u0000¢\u0006\u0004\bJ\u0010KR\u0018\u0010\n\u001a\u0004\u0018\u00010\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bL\u0010MR\u0018\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bN\u0010OR\u001a\u0010R\u001a\u00020\u000f8\u0016X\u0096D¢\u0006\f\n\u0004\bP\u0010:\u001a\u0004\bQ\u0010,R\u0014\u0010V\u001a\u00020S8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bT\u0010UR\u0014\u0010Z\u001a\u00020W8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bX\u0010YR\u0014\u0010^\u001a\u00020[8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\\\u0010]R\u0014\u0010b\u001a\u00020_8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b`\u0010aR\u0014\u0010f\u001a\u00020c8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bd\u0010eR\u0014\u0010j\u001a\u00020g8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bh\u0010iR\u0018\u0010n\u001a\u0004\u0018\u00010k8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bl\u0010mRH\u0010t\u001a4\u0012\u0013\u0012\u00110o¢\u0006\f\b\u001b\u0012\b\b\u001c\u0012\u0004\b\b(p\u0012\u0013\u0012\u00110o¢\u0006\f\b\u001b\u0012\b\b\u001c\u0012\u0004\b\b(q\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\br\u0010sR4\u0010u\u001a \b\u0001\u0012\u0004\u0012\u00020$\u0012\n\u0012\b\u0012\u0004\u0012\u00020$0\u001f\u0012\u0006\u0012\u0004\u0018\u00010 \u0018\u00010\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bp\u0010s\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006v"}, m122960d2 = {"Landroidx/compose/foundation/gestures/m0;", "Landroidx/compose/foundation/gestures/q;", "Lp1/s0;", "Lp1/e;", "Landroidx/compose/ui/focus/u;", "Landroidx/compose/ui/input/key/g;", "Lp1/g1;", "Landroidx/compose/foundation/gestures/n0;", "state", "Landroidx/compose/foundation/b1;", "overscrollEffect", "Landroidx/compose/foundation/gestures/z;", "flingBehavior", "Landroidx/compose/foundation/gestures/c0;", ListElement.JSON_PROPERTY_ORIENTATION, "", "enabled", "reverseDirection", "La0/l;", "interactionSource", "Landroidx/compose/foundation/gestures/h;", "bringIntoViewSpec", "<init>", "(Landroidx/compose/foundation/gestures/n0;Landroidx/compose/foundation/b1;Landroidx/compose/foundation/gestures/z;Landroidx/compose/foundation/gestures/c0;ZZLa0/l;Landroidx/compose/foundation/gestures/h;)V", "Lkotlin/Function2;", "Lkotlin/Function1;", "Landroidx/compose/foundation/gestures/o$b;", "Lkotlin/ParameterName;", "name", "dragDelta", "", "Lkotlin/coroutines/Continuation;", "", "forEachDelta", "Q1", "(Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Ld1/g;", "startedPosition", "U1", "(J)V", "Ll2/y;", "velocity", "V1", "Z1", "()Z", "j2", "(Landroidx/compose/foundation/gestures/n0;Landroidx/compose/foundation/gestures/c0;Landroidx/compose/foundation/b1;ZZLandroidx/compose/foundation/gestures/z;La0/l;Landroidx/compose/foundation/gestures/h;)V", "onAttach", "()V", "P0", "Landroidx/compose/ui/focus/r;", "focusProperties", "h1", "(Landroidx/compose/ui/focus/r;)V", "Landroidx/compose/ui/input/key/c;", "event", "l1", "(Landroid/view/KeyEvent;)Z", "Z", "Lm1/m;", "pointerEvent", "Lm1/o;", "pass", "Ll2/r;", "bounds", "R0", "(Lm1/m;Lm1/o;J)V", "Lv1/w;", "applySemantics", "(Lv1/w;)V", "k2", "i2", "g2", "size", "h2", "(Lm1/m;J)V", "m", "Landroidx/compose/foundation/b1;", "n", "Landroidx/compose/foundation/gestures/z;", "o", "getShouldAutoInvalidate", "shouldAutoInvalidate", "Landroidx/compose/ui/input/nestedscroll/b;", "p", "Landroidx/compose/ui/input/nestedscroll/b;", "nestedScrollDispatcher", "Landroidx/compose/foundation/gestures/i0;", "q", "Landroidx/compose/foundation/gestures/i0;", "scrollableContainerNode", "Landroidx/compose/foundation/gestures/l;", "r", "Landroidx/compose/foundation/gestures/l;", "defaultFlingBehavior", "Landroidx/compose/foundation/gestures/p0;", "s", "Landroidx/compose/foundation/gestures/p0;", "scrollingLogic", "Landroidx/compose/foundation/gestures/l0;", "t", "Landroidx/compose/foundation/gestures/l0;", "nestedScrollConnection", "Landroidx/compose/foundation/gestures/j;", "u", "Landroidx/compose/foundation/gestures/j;", "contentInViewNode", "Landroidx/compose/foundation/gestures/f0;", Defaults.ABLY_VERSION_PARAM, "Landroidx/compose/foundation/gestures/f0;", "scrollConfig", "", "x", "y", "w", "Lkotlin/jvm/functions/Function2;", "scrollByAction", "scrollByOffsetAction", "foundation_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: androidx.compose.foundation.gestures.m0 */
/* loaded from: classes.dex */
public final class C1926m0 extends AbstractC1933q implements InterfaceC59299s0, InterfaceC59260e, InterfaceC3139u, InterfaceC3257g, InterfaceC59268g1 {

    /* renamed from: m, reason: from kotlin metadata */
    public InterfaceC1870b1 overscrollEffect;

    /* renamed from: n, reason: from kotlin metadata */
    public InterfaceC1951z flingBehavior;

    /* renamed from: o, reason: from kotlin metadata */
    public final boolean shouldAutoInvalidate;

    /* renamed from: p, reason: from kotlin metadata */
    @NotNull
    public final C3262b nestedScrollDispatcher;

    /* renamed from: q, reason: from kotlin metadata */
    @NotNull
    public final C1918i0 scrollableContainerNode;

    /* renamed from: r, reason: from kotlin metadata */
    @NotNull
    public final C1923l defaultFlingBehavior;

    /* renamed from: s, reason: from kotlin metadata */
    @NotNull
    public final C1932p0 scrollingLogic;

    /* renamed from: t, reason: from kotlin metadata */
    @NotNull
    public final C1924l0 nestedScrollConnection;

    /* renamed from: u, reason: from kotlin metadata */
    @NotNull
    public final C1919j contentInViewNode;

    /* renamed from: v, reason: from kotlin metadata */
    public InterfaceC1912f0 scrollConfig;

    /* renamed from: w, reason: from kotlin metadata */
    public Function2<? super Float, ? super Float, Boolean> scrollByAction;

    /* renamed from: x, reason: from kotlin metadata */
    public Function2<? super C21061g, ? super Continuation<? super C21061g>, ? extends Object> scrollByOffsetAction;

    /* compiled from: Scrollable.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\b\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Landroidx/compose/ui/layout/w;", "it", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/ui/layout/w;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.foundation.gestures.m0$a */
    public static final class a extends Lambda implements Function1<InterfaceC3348w, Unit> {
        public a() {
            super(1);
        }

        /* renamed from: a */
        public final void m6964a(InterfaceC3348w interfaceC3348w) {
            C1926m0.this.contentInViewNode.m6913b2(interfaceC3348w);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3348w interfaceC3348w) {
            m6964a(interfaceC3348w);
            return Unit.f159932a;
        }
    }

    /* compiled from: Scrollable.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Landroidx/compose/foundation/gestures/b0;", "", "<anonymous>", "(Landroidx/compose/foundation/gestures/b0;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    @DebugMetadata(m123674c = "androidx.compose.foundation.gestures.ScrollableNode$drag$2$1", m123675f = "Scrollable.kt", m123676l = {344}, m123677m = "invokeSuspend")
    /* renamed from: androidx.compose.foundation.gestures.m0$b */
    public static final class b extends SuspendLambda implements Function2<InterfaceC1903b0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f9438d;

        /* renamed from: e */
        public /* synthetic */ Object f9439e;

        /* renamed from: f */
        public final /* synthetic */ Function2<Function1<? super AbstractC1929o.b, Unit>, Continuation<? super Unit>, Object> f9440f;

        /* renamed from: g */
        public final /* synthetic */ C1932p0 f9441g;

        /* compiled from: Scrollable.kt */
        @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Landroidx/compose/foundation/gestures/o$b;", "it", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/foundation/gestures/o$b;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
        /* renamed from: androidx.compose.foundation.gestures.m0$b$a */
        public static final class a extends Lambda implements Function1<AbstractC1929o.b, Unit> {

            /* renamed from: d */
            public final /* synthetic */ InterfaceC1903b0 f9442d;

            /* renamed from: e */
            public final /* synthetic */ C1932p0 f9443e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(InterfaceC1903b0 interfaceC1903b0, C1932p0 c1932p0) {
                super(1);
                this.f9442d = interfaceC1903b0;
                this.f9443e = c1932p0;
            }

            /* renamed from: a */
            public final void m6966a(@NotNull AbstractC1929o.b bVar) {
                this.f9442d.mo6823a(this.f9443e.m7030x(bVar.getDelta()), C3266f.INSTANCE.m13870d());
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(AbstractC1929o.b bVar) {
                m6966a(bVar);
                return Unit.f159932a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public b(Function2<? super Function1<? super AbstractC1929o.b, Unit>, ? super Continuation<? super Unit>, ? extends Object> function2, C1932p0 c1932p0, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f9440f = function2;
            this.f9441g = c1932p0;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
            b bVar = new b(this.f9440f, this.f9441g, continuation);
            bVar.f9439e = obj;
            return bVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f9438d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC1903b0 interfaceC1903b0 = (InterfaceC1903b0) this.f9439e;
                Function2<Function1<? super AbstractC1929o.b, Unit>, Continuation<? super Unit>, Object> function2 = this.f9440f;
                a aVar = new a(interfaceC1903b0, this.f9441g);
                this.f9438d = 1;
                if (function2.invoke(aVar, this) == objM68194g) {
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
        /* renamed from: m, reason: merged with bridge method [inline-methods] */
        public final Object invoke(@NotNull InterfaceC1903b0 interfaceC1903b0, Continuation<? super Unit> continuation) {
            return ((b) create(interfaceC1903b0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: Scrollable.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    @DebugMetadata(m123674c = "androidx.compose.foundation.gestures.ScrollableNode$onDragStopped$1", m123675f = "Scrollable.kt", m123676l = {358}, m123677m = "invokeSuspend")
    /* renamed from: androidx.compose.foundation.gestures.m0$c */
    public static final class c extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f9444d;

        /* renamed from: f */
        public final /* synthetic */ long f9446f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(long j14, Continuation<? super c> continuation) {
            super(2, continuation);
            this.f9446f = j14;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
            return C1926m0.this.new c(this.f9446f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f9444d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                C1932p0 c1932p0 = C1926m0.this.scrollingLogic;
                long j14 = this.f9446f;
                this.f9444d = 1;
                if (c1932p0.m7023q(j14, this) == objM68194g) {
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
        public final Object invoke(@NotNull InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((c) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: Scrollable.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    @DebugMetadata(m123674c = "androidx.compose.foundation.gestures.ScrollableNode$onKeyEvent$1", m123675f = "Scrollable.kt", m123676l = {477}, m123677m = "invokeSuspend")
    /* renamed from: androidx.compose.foundation.gestures.m0$d */
    public static final class d extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f9447d;

        /* renamed from: f */
        public final /* synthetic */ long f9449f;

        /* compiled from: Scrollable.kt */
        @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Landroidx/compose/foundation/gestures/b0;", "", "<anonymous>", "(Landroidx/compose/foundation/gestures/b0;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
        @DebugMetadata(m123674c = "androidx.compose.foundation.gestures.ScrollableNode$onKeyEvent$1$1", m123675f = "Scrollable.kt", m123676l = {}, m123677m = "invokeSuspend")
        /* renamed from: androidx.compose.foundation.gestures.m0$d$a */
        public static final class a extends SuspendLambda implements Function2<InterfaceC1903b0, Continuation<? super Unit>, Object> {

            /* renamed from: d */
            public int f9450d;

            /* renamed from: e */
            public /* synthetic */ Object f9451e;

            /* renamed from: f */
            public final /* synthetic */ long f9452f;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(long j14, Continuation<? super a> continuation) {
                super(2, continuation);
                this.f9452f = j14;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            @NotNull
            public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
                a aVar = new a(this.f9452f, continuation);
                aVar.f9451e = obj;
                return aVar;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(@NotNull Object obj) {
                C23268a.m68194g();
                if (this.f9450d != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
                ((InterfaceC1903b0) this.f9451e).mo6824b(this.f9452f, C3266f.INSTANCE.m13870d());
                return Unit.f159932a;
            }

            @Override // kotlin.jvm.functions.Function2
            /* renamed from: m, reason: merged with bridge method [inline-methods] */
            public final Object invoke(@NotNull InterfaceC1903b0 interfaceC1903b0, Continuation<? super Unit> continuation) {
                return ((a) create(interfaceC1903b0, continuation)).invokeSuspend(Unit.f159932a);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(long j14, Continuation<? super d> continuation) {
            super(2, continuation);
            this.f9449f = j14;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
            return C1926m0.this.new d(this.f9449f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f9447d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                C1932p0 c1932p0 = C1926m0.this.scrollingLogic;
                EnumC2657v0 enumC2657v0 = EnumC2657v0.UserInput;
                a aVar = new a(this.f9449f, null);
                this.f9447d = 1;
                if (c1932p0.m7028v(enumC2657v0, aVar, this) == objM68194g) {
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
        public final Object invoke(@NotNull InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((d) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: Scrollable.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    @DebugMetadata(m123674c = "androidx.compose.foundation.gestures.ScrollableNode$processMouseWheelEvent$2$1", m123675f = "Scrollable.kt", m123676l = {549}, m123677m = "invokeSuspend")
    /* renamed from: androidx.compose.foundation.gestures.m0$e */
    public static final class e extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f9453d;

        /* renamed from: f */
        public final /* synthetic */ long f9455f;

        /* compiled from: Scrollable.kt */
        @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Landroidx/compose/foundation/gestures/b0;", "", "<anonymous>", "(Landroidx/compose/foundation/gestures/b0;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
        @DebugMetadata(m123674c = "androidx.compose.foundation.gestures.ScrollableNode$processMouseWheelEvent$2$1$1", m123675f = "Scrollable.kt", m123676l = {}, m123677m = "invokeSuspend")
        /* renamed from: androidx.compose.foundation.gestures.m0$e$a */
        public static final class a extends SuspendLambda implements Function2<InterfaceC1903b0, Continuation<? super Unit>, Object> {

            /* renamed from: d */
            public int f9456d;

            /* renamed from: e */
            public /* synthetic */ Object f9457e;

            /* renamed from: f */
            public final /* synthetic */ long f9458f;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(long j14, Continuation<? super a> continuation) {
                super(2, continuation);
                this.f9458f = j14;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            @NotNull
            public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
                a aVar = new a(this.f9458f, continuation);
                aVar.f9457e = obj;
                return aVar;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(@NotNull Object obj) {
                C23268a.m68194g();
                if (this.f9456d != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
                ((InterfaceC1903b0) this.f9457e).mo6824b(this.f9458f, C3266f.INSTANCE.m13870d());
                return Unit.f159932a;
            }

            @Override // kotlin.jvm.functions.Function2
            /* renamed from: m, reason: merged with bridge method [inline-methods] */
            public final Object invoke(@NotNull InterfaceC1903b0 interfaceC1903b0, Continuation<? super Unit> continuation) {
                return ((a) create(interfaceC1903b0, continuation)).invokeSuspend(Unit.f159932a);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(long j14, Continuation<? super e> continuation) {
            super(2, continuation);
            this.f9455f = j14;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
            return C1926m0.this.new e(this.f9455f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f9453d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                C1932p0 c1932p0 = C1926m0.this.scrollingLogic;
                EnumC2657v0 enumC2657v0 = EnumC2657v0.UserInput;
                a aVar = new a(this.f9455f, null);
                this.f9453d = 1;
                if (c1932p0.m7028v(enumC2657v0, aVar, this) == objM68194g) {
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
        public final Object invoke(@NotNull InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((e) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: Scrollable.kt */
    @Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"", "x", "y", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(FF)Ljava/lang/Boolean;"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.foundation.gestures.m0$f */
    public static final class f extends Lambda implements Function2<Float, Float, Boolean> {

        /* compiled from: Scrollable.kt */
        @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
        @DebugMetadata(m123674c = "androidx.compose.foundation.gestures.ScrollableNode$setScrollSemanticsActions$1$1", m123675f = "Scrollable.kt", m123676l = {522}, m123677m = "invokeSuspend")
        /* renamed from: androidx.compose.foundation.gestures.m0$f$a */
        public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

            /* renamed from: d */
            public int f9460d;

            /* renamed from: e */
            public final /* synthetic */ C1926m0 f9461e;

            /* renamed from: f */
            public final /* synthetic */ float f9462f;

            /* renamed from: g */
            public final /* synthetic */ float f9463g;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(C1926m0 c1926m0, float f14, float f15, Continuation<? super a> continuation) {
                super(2, continuation);
                this.f9461e = c1926m0;
                this.f9462f = f14;
                this.f9463g = f15;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            @NotNull
            public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
                return new a(this.f9461e, this.f9462f, this.f9463g, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(@NotNull Object obj) {
                Object objM68194g = C23268a.m68194g();
                int i14 = this.f9460d;
                if (i14 == 0) {
                    ResultKt.m122984b(obj);
                    C1932p0 c1932p0 = this.f9461e.scrollingLogic;
                    long jM61909a = C21062h.m61909a(this.f9462f, this.f9463g);
                    this.f9460d = 1;
                    if (C1922k0.m6938j(c1932p0, jM61909a, this) == objM68194g) {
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
            public final Object invoke(@NotNull InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
                return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
            }
        }

        public f() {
            super(2);
        }

        @NotNull
        /* renamed from: a */
        public final Boolean m6969a(float f14, float f15) {
            C84086k.m264625d(C1926m0.this.getCoroutineScope(), null, null, new a(C1926m0.this, f14, f15, null), 3, null);
            return Boolean.TRUE;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Boolean invoke(Float f14, Float f15) {
            return m6969a(f14.floatValue(), f15.floatValue());
        }
    }

    /* compiled from: Scrollable.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Ld1/g;", "offset", "<anonymous>", "(Ld1/g;)Ld1/g;"}, m122961k = 3, m122962mv = {1, 8, 0})
    @DebugMetadata(m123674c = "androidx.compose.foundation.gestures.ScrollableNode$setScrollSemanticsActions$2", m123675f = "Scrollable.kt", m123676l = {527}, m123677m = "invokeSuspend")
    /* renamed from: androidx.compose.foundation.gestures.m0$g */
    public static final class g extends SuspendLambda implements Function2<C21061g, Continuation<? super C21061g>, Object> {

        /* renamed from: d */
        public int f9464d;

        /* renamed from: e */
        public /* synthetic */ long f9465e;

        public g(Continuation<? super g> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
            g gVar = C1926m0.this.new g(continuation);
            gVar.f9465e = ((C21061g) obj).getPackedValue();
            return gVar;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(C21061g c21061g, Continuation<? super C21061g> continuation) {
            return m6970m(c21061g.getPackedValue(), continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f9464d;
            if (i14 != 0) {
                if (i14 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
                return obj;
            }
            ResultKt.m122984b(obj);
            long j14 = this.f9465e;
            C1932p0 c1932p0 = C1926m0.this.scrollingLogic;
            this.f9464d = 1;
            Object objM6938j = C1922k0.m6938j(c1932p0, j14, this);
            return objM6938j == objM68194g ? objM68194g : objM6938j;
        }

        /* renamed from: m */
        public final Object m6970m(long j14, Continuation<? super C21061g> continuation) {
            return ((g) create(C21061g.m61887d(j14), continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: Scrollable.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.foundation.gestures.m0$h */
    public static final class h extends Lambda implements Function0<Unit> {
        public h() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            C1926m0.this.defaultFlingBehavior.m6945f(C1847x0.m6621c((InterfaceC42755d) C59263f.m185257a(C1926m0.this, C3448c1.m14926g())));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v3, types: [androidx.compose.foundation.gestures.z] */
    public C1926m0(@NotNull InterfaceC1928n0 interfaceC1928n0, InterfaceC1870b1 interfaceC1870b1, InterfaceC1951z interfaceC1951z, @NotNull EnumC1906c0 enumC1906c0, boolean z14, boolean z15, InterfaceC0016l interfaceC0016l, InterfaceC1915h interfaceC1915h) {
        super(C1922k0.f9376a, z14, interfaceC0016l, enumC1906c0);
        this.overscrollEffect = interfaceC1870b1;
        this.flingBehavior = interfaceC1951z;
        C3262b c3262b = new C3262b();
        this.nestedScrollDispatcher = c3262b;
        this.scrollableContainerNode = (C1918i0) delegate(new C1918i0(z14));
        C1923l c1923l = new C1923l(C1847x0.m6621c(C1922k0.f9379d), null, 2, null);
        this.defaultFlingBehavior = c1923l;
        InterfaceC1870b1 interfaceC1870b12 = this.overscrollEffect;
        ?? r14 = this.flingBehavior;
        C1932p0 c1932p0 = new C1932p0(interfaceC1928n0, interfaceC1870b12, r14 == 0 ? c1923l : r14, enumC1906c0, z15, c3262b);
        this.scrollingLogic = c1932p0;
        C1924l0 c1924l0 = new C1924l0(c1932p0, z14);
        this.nestedScrollConnection = c1924l0;
        C1919j c1919j = (C1919j) delegate(new C1919j(enumC1906c0, c1932p0, z15, interfaceC1915h));
        this.contentInViewNode = c1919j;
        delegate(C3265e.m13860a(c1924l0, c3262b));
        delegate(C3120i0.m12979a());
        delegate(new C2313i(c1919j));
        delegate(new C1954h0(new a()));
    }

    @Override // p501p1.InterfaceC59299s0
    /* renamed from: P0 */
    public void mo6781P0() {
        m6963k2();
    }

    @Override // androidx.compose.foundation.gestures.AbstractC1933q
    /* renamed from: Q1 */
    public Object mo6846Q1(@NotNull Function2<? super Function1<? super AbstractC1929o.b, Unit>, ? super Continuation<? super Unit>, ? extends Object> function2, @NotNull Continuation<? super Unit> continuation) {
        C1932p0 c1932p0 = this.scrollingLogic;
        Object objM7028v = c1932p0.m7028v(EnumC2657v0.UserInput, new b(function2, c1932p0, null), continuation);
        return objM7028v == C23268a.m68194g() ? objM7028v : Unit.f159932a;
    }

    @Override // androidx.compose.foundation.gestures.AbstractC1933q, p501p1.InterfaceC59256c1
    /* renamed from: R0 */
    public void mo6698R0(@NotNull C45868m pointerEvent, @NotNull EnumC45872o pass, long bounds) {
        List<PointerInputChange> listM144477c = pointerEvent.m144477c();
        int size = listM144477c.size();
        int i14 = 0;
        while (true) {
            if (i14 >= size) {
                break;
            }
            if (m7047R1().invoke(listM144477c.get(i14)).booleanValue()) {
                super.mo6698R0(pointerEvent, pass, bounds);
                break;
            }
            i14++;
        }
        if (pass == EnumC45872o.Main && C45874p.m144509i(pointerEvent.getType(), C45874p.INSTANCE.m144515f())) {
            m6960h2(pointerEvent, bounds);
        }
    }

    @Override // androidx.compose.foundation.gestures.AbstractC1933q
    /* renamed from: V1 */
    public void mo6848V1(long velocity) {
        C84086k.m264625d(this.nestedScrollDispatcher.m13841e(), null, null, new c(velocity, null), 3, null);
    }

    @Override // androidx.compose.p019ui.input.key.InterfaceC3257g
    /* renamed from: Z */
    public boolean mo6707Z(@NotNull KeyEvent event) {
        return false;
    }

    @Override // androidx.compose.foundation.gestures.AbstractC1933q
    /* renamed from: Z1 */
    public boolean getStartDragImmediately() {
        return this.scrollingLogic.m7029w();
    }

    @Override // p501p1.InterfaceC59268g1
    public void applySemantics(@NotNull InterfaceC77038w interfaceC77038w) {
        if (getEnabled() && (this.scrollByAction == null || this.scrollByOffsetAction == null)) {
            m6961i2();
        }
        Function2<? super Float, ? super Float, Boolean> function2 = this.scrollByAction;
        if (function2 != null) {
            C77035t.m241620V(interfaceC77038w, null, function2, 1, null);
        }
        Function2<? super C21061g, ? super Continuation<? super C21061g>, ? extends Object> function22 = this.scrollByOffsetAction;
        if (function22 != null) {
            C77035t.m241621W(interfaceC77038w, function22);
        }
    }

    /* renamed from: g2 */
    public final void m6959g2() {
        this.scrollByAction = null;
        this.scrollByOffsetAction = null;
    }

    @Override // androidx.compose.p019ui.Modifier.AbstractC3066a
    public boolean getShouldAutoInvalidate() {
        return this.shouldAutoInvalidate;
    }

    @Override // androidx.compose.p019ui.focus.InterfaceC3139u
    /* renamed from: h1 */
    public void mo6733h1(@NotNull InterfaceC3136r focusProperties) {
        focusProperties.mo13073r(false);
    }

    /* renamed from: h2 */
    public final void m6960h2(C45868m event, long size) {
        List<PointerInputChange> listM144477c = event.m144477c();
        int size2 = listM144477c.size();
        for (int i14 = 0; i14 < size2; i14++) {
            if (listM144477c.get(i14).m144584p()) {
                return;
            }
        }
        InterfaceC1912f0 interfaceC1912f0 = this.scrollConfig;
        Intrinsics.m123812g(interfaceC1912f0);
        C84086k.m264625d(getCoroutineScope(), null, null, new e(interfaceC1912f0.mo6865a(C59269h.m185267i(this), event, size), null), 3, null);
        List<PointerInputChange> listM144477c2 = event.m144477c();
        int size3 = listM144477c2.size();
        for (int i15 = 0; i15 < size3; i15++) {
            listM144477c2.get(i15).m144570a();
        }
    }

    /* renamed from: i2 */
    public final void m6961i2() {
        this.scrollByAction = new f();
        this.scrollByOffsetAction = new g(null);
    }

    /* renamed from: j2 */
    public final void m6962j2(@NotNull InterfaceC1928n0 state, @NotNull EnumC1906c0 orientation, InterfaceC1870b1 overscrollEffect, boolean enabled, boolean reverseDirection, InterfaceC1951z flingBehavior, InterfaceC0016l interactionSource, InterfaceC1915h bringIntoViewSpec) {
        boolean z14;
        if (getEnabled() != enabled) {
            this.nestedScrollConnection.m6948a(enabled);
            this.scrollableContainerNode.m6892I1(enabled);
            z14 = true;
        } else {
            z14 = false;
        }
        boolean z15 = z14;
        boolean zM7018C = this.scrollingLogic.m7018C(state, orientation, overscrollEffect, reverseDirection, flingBehavior == null ? this.defaultFlingBehavior : flingBehavior, this.nestedScrollDispatcher);
        this.contentInViewNode.m6916e2(orientation, reverseDirection, bringIntoViewSpec);
        this.overscrollEffect = overscrollEffect;
        this.flingBehavior = flingBehavior;
        m7054b2(C1922k0.f9376a, enabled, interactionSource, this.scrollingLogic.m7022p() ? EnumC1906c0.Vertical : EnumC1906c0.Horizontal, zM7018C);
        if (z15) {
            m6959g2();
            C59271h1.m185274b(this);
        }
    }

    /* renamed from: k2 */
    public final void m6963k2() {
        C59301t0.m185447a(this, new h());
    }

    @Override // androidx.compose.p019ui.input.key.InterfaceC3257g
    /* renamed from: l1 */
    public boolean mo6709l1(@NotNull KeyEvent event) {
        long jM61909a;
        if (!getEnabled()) {
            return false;
        }
        long jM13823a = C3255e.m13823a(event);
        C3252b.Companion companion = C3252b.INSTANCE;
        if ((!C3252b.m13793p(jM13823a, companion.m13806j()) && !C3252b.m13793p(C3255e.m13823a(event), companion.m13807k())) || !C3254d.m13819e(C3255e.m13824b(event), C3254d.INSTANCE.m13820a()) || C3255e.m13827e(event)) {
            return false;
        }
        if (this.scrollingLogic.m7022p()) {
            int iM134845f = C42769r.m134845f(this.contentInViewNode.getViewportSize());
            jM61909a = C21062h.m61909a(0.0f, C3252b.m13793p(C3255e.m13823a(event), companion.m13807k()) ? iM134845f : -iM134845f);
        } else {
            int iM134846g = C42769r.m134846g(this.contentInViewNode.getViewportSize());
            jM61909a = C21062h.m61909a(C3252b.m13793p(C3255e.m13823a(event), companion.m13807k()) ? iM134846g : -iM134846g, 0.0f);
        }
        C84086k.m264625d(getCoroutineScope(), null, null, new d(jM61909a, null), 3, null);
        return true;
    }

    @Override // androidx.compose.p019ui.Modifier.AbstractC3066a
    public void onAttach() {
        m6963k2();
        this.scrollConfig = C1911f.m6869a(this);
    }

    @Override // androidx.compose.foundation.gestures.AbstractC1933q
    /* renamed from: U1 */
    public void mo6847U1(long startedPosition) {
    }
}
