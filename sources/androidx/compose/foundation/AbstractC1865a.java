package androidx.compose.foundation;

import android.view.KeyEvent;
import androidx.compose.foundation.gestures.InterfaceC1908d0;
import androidx.compose.p019ui.focus.InterfaceC3114f0;
import androidx.compose.p019ui.focus.InterfaceC3115g;
import androidx.compose.p019ui.input.key.C3252b;
import androidx.compose.p019ui.input.key.C3255e;
import androidx.compose.p019ui.input.key.InterfaceC3257g;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import du3.C23268a;
import io.ably.lib.transport.Defaults;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p002a0.C0010f;
import p002a0.C0011g;
import p002a0.C0015k;
import p002a0.InterfaceC0016l;
import p002a0.InterfaceC0018n;
import p165d1.C21061g;
import p165d1.C21062h;
import p396l2.C42765n;
import p396l2.C42770s;
import p421m1.C45868m;
import p421m1.C45869m0;
import p421m1.C45874p;
import p421m1.EnumC45872o;
import p421m1.InterfaceC45853e0;
import p421m1.InterfaceC45873o0;
import p501p1.AbstractC59275j;
import p501p1.InterfaceC59256c1;
import p501p1.InterfaceC59266g;
import p501p1.InterfaceC59268g1;
import p501p1.InterfaceC59283l1;
import p659v1.C77024i;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import xv3.C84086k;
import xv3.C84107p0;
import xv3.C84143y0;
import xv3.InterfaceC84103o0;

/* compiled from: Clickable.kt */
@Metadata(m122959d1 = {"\u0000Ê\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u0000\n\u0002\b\n\b \u0018\u0000 \u0080\u00012\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u00042\u00020\u00052\u00020\u0006:\u0002\u0081\u0001BE\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\r\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f\u0012\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u001a\u0010\u0017J\u000f\u0010\u001b\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u001b\u0010\u0019J\u000f\u0010\u001c\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u001c\u0010\u0019J\u0014\u0010\u001e\u001a\u00020\u0012*\u00020\u001dH¦@¢\u0006\u0004\b\u001e\u0010\u001fJ\u0013\u0010!\u001a\u00020\u0012*\u00020 H\u0016¢\u0006\u0004\b!\u0010\"JP\u0010#\u001a\u00020\u00122\b\u0010\b\u001a\u0004\u0018\u00010\u00072\b\u0010\n\u001a\u0004\u0018\u00010\t2\u0006\u0010\f\u001a\u00020\u000b2\b\u0010\u000e\u001a\u0004\u0018\u00010\r2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011H\u0004ø\u0001\u0000¢\u0006\u0004\b#\u0010$J\r\u0010%\u001a\u00020\u0012¢\u0006\u0004\b%\u0010\u0019J\r\u0010&\u001a\u00020\u0012¢\u0006\u0004\b&\u0010\u0019J\u000f\u0010'\u001a\u00020\u0012H\u0004¢\u0006\u0004\b'\u0010\u0019J(\u0010.\u001a\u00020\u00122\u0006\u0010)\u001a\u00020(2\u0006\u0010+\u001a\u00020*2\u0006\u0010-\u001a\u00020,ø\u0001\u0000¢\u0006\u0004\b.\u0010/J\r\u00100\u001a\u00020\u0012¢\u0006\u0004\b0\u0010\u0019J\u0018\u00103\u001a\u00020\u000b2\u0006\u00102\u001a\u000201ø\u0001\u0000¢\u0006\u0004\b3\u00104J\u0018\u00105\u001a\u00020\u000b2\u0006\u00102\u001a\u000201ø\u0001\u0000¢\u0006\u0004\b5\u00104J\u0015\u00108\u001a\u00020\u00122\u0006\u00107\u001a\u000206¢\u0006\u0004\b8\u00109J\u0011\u0010:\u001a\u00020\u0012*\u00020 ¢\u0006\u0004\b:\u0010\"J\u0011\u0010;\u001a\u0004\u0018\u00010\u0012H\u0004¢\u0006\u0004\b;\u0010<J\u001f\u0010@\u001a\u00020\u0012*\u00020=2\u0006\u0010?\u001a\u00020>H\u0084@ø\u0001\u0000¢\u0006\u0004\b@\u0010AR\u0018\u0010\b\u001a\u0004\u0018\u00010\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bB\u0010CR\u0018\u0010\n\u001a\u0004\u0018\u00010\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bD\u0010ER\u0018\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bF\u0010GR\u001e\u0010\u0010\u001a\u0004\u0018\u00010\u000f8\u0002@\u0002X\u0082\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\n\u0004\bH\u0010IR$\u0010\f\u001a\u00020\u000b2\u0006\u0010J\u001a\u00020\u000b8\u0004@BX\u0084\u000e¢\u0006\f\n\u0004\bK\u00105\u001a\u0004\bL\u0010\u0017R0\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u00112\f\u0010J\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0004@BX\u0084\u000e¢\u0006\f\n\u0004\bM\u0010N\u001a\u0004\bO\u0010PR\u001a\u0010S\u001a\u00020\u000b8\u0006X\u0086D¢\u0006\f\n\u0004\bQ\u00105\u001a\u0004\bR\u0010\u0017R\u0014\u0010W\u001a\u00020T8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bU\u0010VR\u0014\u0010[\u001a\u00020X8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bY\u0010ZR\u0018\u0010_\u001a\u0004\u0018\u00010\\8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b]\u0010^R\u0018\u0010c\u001a\u0004\u0018\u00010`8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\ba\u0010bR\u0018\u0010g\u001a\u0004\u0018\u00010d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\be\u0010fR\u0018\u0010k\u001a\u0004\u0018\u00010h8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bi\u0010jR \u0010p\u001a\u000e\u0012\u0004\u0012\u00020m\u0012\u0004\u0012\u00020d0l8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bn\u0010oR\u001c\u0010s\u001a\u00020>8\u0002@\u0002X\u0082\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\n\u0004\bq\u0010rR\u0018\u0010u\u001a\u0004\u0018\u00010\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bt\u0010CR\u0016\u0010w\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bv\u00105R\u001a\u0010}\u001a\u00020x8\u0016X\u0096\u0004¢\u0006\f\n\u0004\by\u0010z\u001a\u0004\b{\u0010|R\u0011\u0010\u007f\u001a\u00020\u000b8F¢\u0006\u0006\u001a\u0004\b~\u0010\u0017\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\u0082\u0001"}, m122960d2 = {"Landroidx/compose/foundation/a;", "Lp1/j;", "Lp1/c1;", "Landroidx/compose/ui/input/key/g;", "Landroidx/compose/ui/focus/g;", "Lp1/g1;", "Lp1/l1;", "La0/l;", "interactionSource", "Landroidx/compose/foundation/p0;", "indicationNodeFactory", "", "enabled", "", "onClickLabel", "Lv1/i;", "role", "Lkotlin/Function0;", "", "onClick", "<init>", "(La0/l;Landroidx/compose/foundation/p0;ZLjava/lang/String;Lv1/i;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "Y1", "()Z", "W1", "()V", "P1", "R1", "S1", "Lm1/e0;", "O1", "(Lm1/e0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lv1/w;", "N1", "(Lv1/w;)V", "Z1", "(La0/l;Landroidx/compose/foundation/p0;ZLjava/lang/String;Lv1/i;Lkotlin/jvm/functions/Function0;)V", "onAttach", "onDetach", "Q1", "Lm1/m;", "pointerEvent", "Lm1/o;", "pass", "Ll2/r;", "bounds", "R0", "(Lm1/m;Lm1/o;J)V", "m0", "Landroidx/compose/ui/input/key/c;", "event", "l1", "(Landroid/view/KeyEvent;)Z", "Z", "Landroidx/compose/ui/focus/f0;", "focusState", "onFocusEvent", "(Landroidx/compose/ui/focus/f0;)V", "applySemantics", "X1", "()Lkotlin/Unit;", "Landroidx/compose/foundation/gestures/d0;", "Ld1/g;", "offset", "V1", "(Landroidx/compose/foundation/gestures/d0;JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "d", "La0/l;", "e", "Landroidx/compose/foundation/p0;", PhoneLaunchActivity.TAG, "Ljava/lang/String;", "g", "Lv1/i;", "<set-?>", "h", "T1", "i", "Lkotlin/jvm/functions/Function0;", "U1", "()Lkotlin/jvm/functions/Function0;", "j", "getShouldAutoInvalidate", "shouldAutoInvalidate", "Landroidx/compose/foundation/b0;", "k", "Landroidx/compose/foundation/b0;", "focusableInNonTouchMode", "Landroidx/compose/foundation/d0;", "l", "Landroidx/compose/foundation/d0;", "focusableNode", "Lm1/o0;", "m", "Lm1/o0;", "pointerInputNode", "Lp1/g;", "n", "Lp1/g;", "indicationNode", "La0/n$b;", "o", "La0/n$b;", "pressInteraction", "La0/f;", "p", "La0/f;", "hoverInteraction", "", "Landroidx/compose/ui/input/key/b;", "q", "Ljava/util/Map;", "currentKeyPressInteractions", "r", "J", "centerOffset", "s", "userProvidedInteractionSource", "t", "lazilyCreateIndication", "", "u", "Ljava/lang/Object;", "B0", "()Ljava/lang/Object;", "traverseKey", "getShouldMergeDescendantSemantics", "shouldMergeDescendantSemantics", Defaults.ABLY_VERSION_PARAM, PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "foundation_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: androidx.compose.foundation.a */
/* loaded from: classes.dex */
public abstract class AbstractC1865a extends AbstractC59275j implements InterfaceC59256c1, InterfaceC3257g, InterfaceC3115g, InterfaceC59268g1, InterfaceC59283l1 {

    /* renamed from: v, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: w */
    public static final int f9056w = 8;

    /* renamed from: d, reason: from kotlin metadata */
    public InterfaceC0016l interactionSource;

    /* renamed from: e, reason: from kotlin metadata */
    public InterfaceC2265p0 indicationNodeFactory;

    /* renamed from: f, reason: from kotlin metadata */
    public String onClickLabel;

    /* renamed from: g, reason: from kotlin metadata */
    public C77024i role;

    /* renamed from: h, reason: from kotlin metadata */
    public boolean enabled;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public Function0<Unit> onClick;

    /* renamed from: j, reason: from kotlin metadata */
    public final boolean shouldAutoInvalidate;

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public final C1869b0 focusableInNonTouchMode;

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public final C1875d0 focusableNode;

    /* renamed from: m, reason: from kotlin metadata */
    public InterfaceC45873o0 pointerInputNode;

    /* renamed from: n, reason: from kotlin metadata */
    public InterfaceC59266g indicationNode;

    /* renamed from: o, reason: from kotlin metadata */
    public InterfaceC0018n.b pressInteraction;

    /* renamed from: p, reason: from kotlin metadata */
    public C0010f hoverInteraction;

    /* renamed from: q, reason: from kotlin metadata */
    @NotNull
    public final Map<C3252b, InterfaceC0018n.b> currentKeyPressInteractions;

    /* renamed from: r, reason: from kotlin metadata */
    public long centerOffset;

    /* renamed from: s, reason: from kotlin metadata */
    public InterfaceC0016l userProvidedInteractionSource;

    /* renamed from: t, reason: from kotlin metadata */
    public boolean lazilyCreateIndication;

    /* renamed from: u, reason: from kotlin metadata */
    @NotNull
    public final Object traverseKey;

    /* compiled from: Clickable.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m122960d2 = {"Landroidx/compose/foundation/a$a;", "", "<init>", "()V", "foundation_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.foundation.a$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public Companion() {
        }
    }

    /* compiled from: Clickable.kt */
    @Metadata(m122959d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"<anonymous>", "", "invoke", "()Ljava/lang/Boolean;"}, m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.foundation.a$b */
    public static final class b extends Lambda implements Function0<Boolean> {
        public b() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final Boolean invoke() {
            AbstractC1865a.this.m6702U1().invoke();
            return Boolean.TRUE;
        }
    }

    /* compiled from: Clickable.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    @DebugMetadata(m123674c = "androidx.compose.foundation.AbstractClickableNode$emitHoverEnter$1$1", m123675f = "Clickable.kt", m123676l = {1174}, m123677m = "invokeSuspend")
    /* renamed from: androidx.compose.foundation.a$c */
    public static final class c extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f9076d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC0016l f9077e;

        /* renamed from: f */
        public final /* synthetic */ C0010f f9078f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(InterfaceC0016l interfaceC0016l, C0010f c0010f, Continuation<? super c> continuation) {
            super(2, continuation);
            this.f9077e = interfaceC0016l;
            this.f9078f = c0010f;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
            return new c(this.f9077e, this.f9078f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f9076d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC0016l interfaceC0016l = this.f9077e;
                C0010f c0010f = this.f9078f;
                this.f9076d = 1;
                if (interfaceC0016l.mo18b(c0010f, this) == objM68194g) {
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

    /* compiled from: Clickable.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    @DebugMetadata(m123674c = "androidx.compose.foundation.AbstractClickableNode$emitHoverExit$1$1$1", m123675f = "Clickable.kt", m123676l = {1186}, m123677m = "invokeSuspend")
    /* renamed from: androidx.compose.foundation.a$d */
    public static final class d extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f9079d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC0016l f9080e;

        /* renamed from: f */
        public final /* synthetic */ C0011g f9081f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(InterfaceC0016l interfaceC0016l, C0011g c0011g, Continuation<? super d> continuation) {
            super(2, continuation);
            this.f9080e = interfaceC0016l;
            this.f9081f = c0011g;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
            return new d(this.f9080e, this.f9081f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f9079d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC0016l interfaceC0016l = this.f9080e;
                C0011g c0011g = this.f9081f;
                this.f9079d = 1;
                if (interfaceC0016l.mo18b(c0011g, this) == objM68194g) {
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

    /* compiled from: Clickable.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    @DebugMetadata(m123674c = "androidx.compose.foundation.AbstractClickableNode$handlePressInteraction$2$1", m123675f = "Clickable.kt", m123676l = {1139, 1141, 1148, 1149, 1158}, m123677m = "invokeSuspend")
    /* renamed from: androidx.compose.foundation.a$e */
    public static final class e extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public boolean f9082d;

        /* renamed from: e */
        public int f9083e;

        /* renamed from: f */
        public /* synthetic */ Object f9084f;

        /* renamed from: g */
        public final /* synthetic */ InterfaceC1908d0 f9085g;

        /* renamed from: h */
        public final /* synthetic */ long f9086h;

        /* renamed from: i */
        public final /* synthetic */ InterfaceC0016l f9087i;

        /* renamed from: j */
        public final /* synthetic */ AbstractC1865a f9088j;

        /* compiled from: Clickable.kt */
        @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
        @DebugMetadata(m123674c = "androidx.compose.foundation.AbstractClickableNode$handlePressInteraction$2$1$delayJob$1", m123675f = "Clickable.kt", m123676l = {1133, 1136}, m123677m = "invokeSuspend")
        /* renamed from: androidx.compose.foundation.a$e$a */
        public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

            /* renamed from: d */
            public Object f9089d;

            /* renamed from: e */
            public int f9090e;

            /* renamed from: f */
            public final /* synthetic */ AbstractC1865a f9091f;

            /* renamed from: g */
            public final /* synthetic */ long f9092g;

            /* renamed from: h */
            public final /* synthetic */ InterfaceC0016l f9093h;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(AbstractC1865a abstractC1865a, long j14, InterfaceC0016l interfaceC0016l, Continuation<? super a> continuation) {
                super(2, continuation);
                this.f9091f = abstractC1865a;
                this.f9092g = j14;
                this.f9093h = interfaceC0016l;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            @NotNull
            public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
                return new a(this.f9091f, this.f9092g, this.f9093h, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(@NotNull Object obj) {
                InterfaceC0018n.b bVar;
                Object objM68194g = C23268a.m68194g();
                int i14 = this.f9090e;
                if (i14 == 0) {
                    ResultKt.m122984b(obj);
                    if (this.f9091f.m6696P1()) {
                        long jM8618a = C2302q.m8618a();
                        this.f9090e = 1;
                        if (C84143y0.m264760b(jM8618a, this) != objM68194g) {
                        }
                        return objM68194g;
                    }
                } else {
                    if (i14 != 1) {
                        if (i14 != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        bVar = (InterfaceC0018n.b) this.f9089d;
                        ResultKt.m122984b(obj);
                        this.f9091f.pressInteraction = bVar;
                        return Unit.f159932a;
                    }
                    ResultKt.m122984b(obj);
                }
                InterfaceC0018n.b bVar2 = new InterfaceC0018n.b(this.f9092g, null);
                InterfaceC0016l interfaceC0016l = this.f9093h;
                this.f9089d = bVar2;
                this.f9090e = 2;
                if (interfaceC0016l.mo18b(bVar2, this) != objM68194g) {
                    bVar = bVar2;
                    this.f9091f.pressInteraction = bVar;
                    return Unit.f159932a;
                }
                return objM68194g;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(@NotNull InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
                return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(InterfaceC1908d0 interfaceC1908d0, long j14, InterfaceC0016l interfaceC0016l, AbstractC1865a abstractC1865a, Continuation<? super e> continuation) {
            super(2, continuation);
            this.f9085g = interfaceC1908d0;
            this.f9086h = j14;
            this.f9087i = interfaceC0016l;
            this.f9088j = abstractC1865a;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
            e eVar = new e(this.f9085g, this.f9086h, this.f9087i, this.f9088j, continuation);
            eVar.f9084f = obj;
            return eVar;
        }

        /* JADX WARN: Code restructure failed: missing block: B:31:0x00ab, code lost:
        
            if (r3.mo18b(r2, r16) != r1) goto L42;
         */
        /* JADX WARN: Code restructure failed: missing block: B:40:0x00cd, code lost:
        
            if (r4.mo18b(r5, r16) == r1) goto L41;
         */
        /* JADX WARN: Removed duplicated region for block: B:26:0x0087  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r17) {
            /*
                Method dump skipped, instructions count: 216
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.AbstractC1865a.e.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(@NotNull InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((e) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: Clickable.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    @DebugMetadata(m123674c = "androidx.compose.foundation.AbstractClickableNode$onKeyEvent$1", m123675f = "Clickable.kt", m123676l = {1074}, m123677m = "invokeSuspend")
    /* renamed from: androidx.compose.foundation.a$f */
    public static final class f extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f9094d;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC0018n.b f9096f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(InterfaceC0018n.b bVar, Continuation<? super f> continuation) {
            super(2, continuation);
            this.f9096f = bVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
            return AbstractC1865a.this.new f(this.f9096f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f9094d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC0016l interfaceC0016l = AbstractC1865a.this.interactionSource;
                if (interfaceC0016l != null) {
                    InterfaceC0018n.b bVar = this.f9096f;
                    this.f9094d = 1;
                    if (interfaceC0016l.mo18b(bVar, this) == objM68194g) {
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
        public final Object invoke(@NotNull InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((f) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: Clickable.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    @DebugMetadata(m123674c = "androidx.compose.foundation.AbstractClickableNode$onKeyEvent$2$1", m123675f = "Clickable.kt", m123676l = {1085}, m123677m = "invokeSuspend")
    /* renamed from: androidx.compose.foundation.a$g */
    public static final class g extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f9097d;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC0018n.b f9099f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(InterfaceC0018n.b bVar, Continuation<? super g> continuation) {
            super(2, continuation);
            this.f9099f = bVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
            return AbstractC1865a.this.new g(this.f9099f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f9097d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC0016l interfaceC0016l = AbstractC1865a.this.interactionSource;
                if (interfaceC0016l != null) {
                    InterfaceC0018n.c cVar = new InterfaceC0018n.c(this.f9099f);
                    this.f9097d = 1;
                    if (interfaceC0016l.mo18b(cVar, this) == objM68194g) {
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
        public final Object invoke(@NotNull InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((g) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: Clickable.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    @DebugMetadata(m123674c = "androidx.compose.foundation.AbstractClickableNode$onPointerEvent$1", m123675f = "Clickable.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: androidx.compose.foundation.a$h */
    public static final class h extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f9100d;

        public h(Continuation<? super h> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
            return AbstractC1865a.this.new h(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            C23268a.m68194g();
            if (this.f9100d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            AbstractC1865a.this.m6699R1();
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(@NotNull InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((h) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: Clickable.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    @DebugMetadata(m123674c = "androidx.compose.foundation.AbstractClickableNode$onPointerEvent$2", m123675f = "Clickable.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: androidx.compose.foundation.a$i */
    public static final class i extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f9102d;

        public i(Continuation<? super i> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
            return AbstractC1865a.this.new i(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            C23268a.m68194g();
            if (this.f9102d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            AbstractC1865a.this.m6700S1();
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(@NotNull InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((i) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: Clickable.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lm1/e0;", "", "<anonymous>", "(Lm1/e0;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    @DebugMetadata(m123674c = "androidx.compose.foundation.AbstractClickableNode$onPointerEvent$3", m123675f = "Clickable.kt", m123676l = {1042}, m123677m = "invokeSuspend")
    /* renamed from: androidx.compose.foundation.a$j */
    public static final class j extends SuspendLambda implements Function2<InterfaceC45853e0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f9104d;

        /* renamed from: e */
        public /* synthetic */ Object f9105e;

        public j(Continuation<? super j> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
            j jVar = AbstractC1865a.this.new j(continuation);
            jVar.f9105e = obj;
            return jVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f9104d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC45853e0 interfaceC45853e0 = (InterfaceC45853e0) this.f9105e;
                AbstractC1865a abstractC1865a = AbstractC1865a.this;
                this.f9104d = 1;
                if (abstractC1865a.mo6695O1(interfaceC45853e0, this) == objM68194g) {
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
        public final Object invoke(@NotNull InterfaceC45853e0 interfaceC45853e0, Continuation<? super Unit> continuation) {
            return ((j) create(interfaceC45853e0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    public /* synthetic */ AbstractC1865a(InterfaceC0016l interfaceC0016l, InterfaceC2265p0 interfaceC2265p0, boolean z14, String str, C77024i c77024i, Function0 function0, DefaultConstructorMarker defaultConstructorMarker) {
        this(interfaceC0016l, interfaceC2265p0, z14, str, c77024i, function0);
    }

    @Override // p501p1.InterfaceC59283l1
    @NotNull
    /* renamed from: B0, reason: from getter */
    public Object getTraverseKey() {
        return this.traverseKey;
    }

    /* renamed from: O1 */
    public abstract Object mo6695O1(@NotNull InterfaceC45853e0 interfaceC45853e0, @NotNull Continuation<? super Unit> continuation);

    /* renamed from: P1 */
    public final boolean m6696P1() {
        return C2258n.m8476i(this) || C2302q.m8620c(this);
    }

    /* renamed from: Q1 */
    public final void m6697Q1() {
        InterfaceC0016l interfaceC0016l = this.interactionSource;
        if (interfaceC0016l != null) {
            InterfaceC0018n.b bVar = this.pressInteraction;
            if (bVar != null) {
                interfaceC0016l.mo17a(new InterfaceC0018n.a(bVar));
            }
            C0010f c0010f = this.hoverInteraction;
            if (c0010f != null) {
                interfaceC0016l.mo17a(new C0011g(c0010f));
            }
            Iterator<T> it = this.currentKeyPressInteractions.values().iterator();
            while (it.hasNext()) {
                interfaceC0016l.mo17a(new InterfaceC0018n.a((InterfaceC0018n.b) it.next()));
            }
        }
        this.pressInteraction = null;
        this.hoverInteraction = null;
        this.currentKeyPressInteractions.clear();
    }

    @Override // p501p1.InterfaceC59256c1
    /* renamed from: R0 */
    public final void mo6698R0(@NotNull C45868m pointerEvent, @NotNull EnumC45872o pass, long bounds) {
        long jM134852b = C42770s.m134852b(bounds);
        this.centerOffset = C21062h.m61909a(C42765n.m134810j(jM134852b), C42765n.m134811k(jM134852b));
        m6704W1();
        if (this.enabled && pass == EnumC45872o.Main) {
            int type = pointerEvent.getType();
            C45874p.Companion companion = C45874p.INSTANCE;
            if (C45874p.m144509i(type, companion.m144510a())) {
                C84086k.m264625d(getCoroutineScope(), null, null, new h(null), 3, null);
            } else if (C45874p.m144509i(type, companion.m144511b())) {
                C84086k.m264625d(getCoroutineScope(), null, null, new i(null), 3, null);
            }
        }
        if (this.pointerInputNode == null) {
            this.pointerInputNode = (InterfaceC45873o0) delegate(C45869m0.m144482a(new j(null)));
        }
        InterfaceC45873o0 interfaceC45873o0 = this.pointerInputNode;
        if (interfaceC45873o0 != null) {
            interfaceC45873o0.mo6698R0(pointerEvent, pass, bounds);
        }
    }

    /* renamed from: R1 */
    public final void m6699R1() {
        if (this.hoverInteraction == null) {
            C0010f c0010f = new C0010f();
            InterfaceC0016l interfaceC0016l = this.interactionSource;
            if (interfaceC0016l != null) {
                C84086k.m264625d(getCoroutineScope(), null, null, new c(interfaceC0016l, c0010f, null), 3, null);
            }
            this.hoverInteraction = c0010f;
        }
    }

    /* renamed from: S1 */
    public final void m6700S1() {
        C0010f c0010f = this.hoverInteraction;
        if (c0010f != null) {
            C0011g c0011g = new C0011g(c0010f);
            InterfaceC0016l interfaceC0016l = this.interactionSource;
            if (interfaceC0016l != null) {
                C84086k.m264625d(getCoroutineScope(), null, null, new d(interfaceC0016l, c0011g, null), 3, null);
            }
            this.hoverInteraction = null;
        }
    }

    /* renamed from: T1, reason: from getter */
    public final boolean getEnabled() {
        return this.enabled;
    }

    @NotNull
    /* renamed from: U1 */
    public final Function0<Unit> m6702U1() {
        return this.onClick;
    }

    /* renamed from: V1 */
    public final Object m6703V1(@NotNull InterfaceC1908d0 interfaceC1908d0, long j14, @NotNull Continuation<? super Unit> continuation) {
        Object objM264718e;
        InterfaceC0016l interfaceC0016l = this.interactionSource;
        return (interfaceC0016l == null || (objM264718e = C84107p0.m264718e(new e(interfaceC1908d0, j14, interfaceC0016l, this, null), continuation)) != C23268a.m68194g()) ? Unit.f159932a : objM264718e;
    }

    /* renamed from: W1 */
    public final void m6704W1() {
        InterfaceC2265p0 interfaceC2265p0;
        if (this.indicationNode == null && (interfaceC2265p0 = this.indicationNodeFactory) != null) {
            if (this.interactionSource == null) {
                this.interactionSource = C0015k.m16a();
            }
            this.focusableNode.m6743H1(this.interactionSource);
            InterfaceC0016l interfaceC0016l = this.interactionSource;
            Intrinsics.m123812g(interfaceC0016l);
            InterfaceC59266g interfaceC59266gMo8502b = interfaceC2265p0.mo8502b(interfaceC0016l);
            delegate(interfaceC59266gMo8502b);
            this.indicationNode = interfaceC59266gMo8502b;
        }
    }

    /* renamed from: X1 */
    public final Unit m6705X1() {
        InterfaceC45873o0 interfaceC45873o0 = this.pointerInputNode;
        if (interfaceC45873o0 == null) {
            return null;
        }
        interfaceC45873o0.mo144500Y0();
        return Unit.f159932a;
    }

    /* renamed from: Y1 */
    public final boolean m6706Y1() {
        return this.userProvidedInteractionSource == null && this.indicationNodeFactory != null;
    }

    @Override // androidx.compose.p019ui.input.key.InterfaceC3257g
    /* renamed from: Z */
    public final boolean mo6707Z(@NotNull KeyEvent event) {
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x0072  */
    /* renamed from: Z1 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void m6708Z1(p002a0.InterfaceC0016l r3, androidx.compose.foundation.InterfaceC2265p0 r4, boolean r5, java.lang.String r6, p659v1.C77024i r7, @org.jetbrains.annotations.NotNull kotlin.jvm.functions.Function0<kotlin.Unit> r8) {
        /*
            r2 = this;
            a0.l r0 = r2.userProvidedInteractionSource
            boolean r0 = kotlin.jvm.internal.Intrinsics.m123810e(r0, r3)
            r1 = 1
            if (r0 != 0) goto L12
            r2.m6697Q1()
            r2.userProvidedInteractionSource = r3
            r2.interactionSource = r3
            r3 = r1
            goto L13
        L12:
            r3 = 0
        L13:
            androidx.compose.foundation.p0 r0 = r2.indicationNodeFactory
            boolean r0 = kotlin.jvm.internal.Intrinsics.m123810e(r0, r4)
            if (r0 != 0) goto L1e
            r2.indicationNodeFactory = r4
            r3 = r1
        L1e:
            boolean r4 = r2.enabled
            if (r4 == r5) goto L41
            if (r5 == 0) goto L2f
            androidx.compose.foundation.b0 r4 = r2.focusableInNonTouchMode
            r2.delegate(r4)
            androidx.compose.foundation.d0 r4 = r2.focusableNode
            r2.delegate(r4)
            goto L3c
        L2f:
            androidx.compose.foundation.b0 r4 = r2.focusableInNonTouchMode
            r2.undelegate(r4)
            androidx.compose.foundation.d0 r4 = r2.focusableNode
            r2.undelegate(r4)
            r2.m6697Q1()
        L3c:
            p501p1.C59271h1.m185274b(r2)
            r2.enabled = r5
        L41:
            java.lang.String r4 = r2.onClickLabel
            boolean r4 = kotlin.jvm.internal.Intrinsics.m123810e(r4, r6)
            if (r4 != 0) goto L4e
            r2.onClickLabel = r6
            p501p1.C59271h1.m185274b(r2)
        L4e:
            v1.i r4 = r2.role
            boolean r4 = kotlin.jvm.internal.Intrinsics.m123810e(r4, r7)
            if (r4 != 0) goto L5b
            r2.role = r7
            p501p1.C59271h1.m185274b(r2)
        L5b:
            r2.onClick = r8
            boolean r4 = r2.lazilyCreateIndication
            boolean r5 = r2.m6706Y1()
            if (r4 == r5) goto L72
            boolean r4 = r2.m6706Y1()
            r2.lazilyCreateIndication = r4
            if (r4 != 0) goto L72
            p1.g r4 = r2.indicationNode
            if (r4 != 0) goto L72
            goto L73
        L72:
            r1 = r3
        L73:
            if (r1 == 0) goto L88
            p1.g r3 = r2.indicationNode
            if (r3 != 0) goto L7d
            boolean r4 = r2.lazilyCreateIndication
            if (r4 != 0) goto L88
        L7d:
            if (r3 == 0) goto L82
            r2.undelegate(r3)
        L82:
            r3 = 0
            r2.indicationNode = r3
            r2.m6704W1()
        L88:
            androidx.compose.foundation.d0 r3 = r2.focusableNode
            a0.l r2 = r2.interactionSource
            r3.m6743H1(r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.AbstractC1865a.m6708Z1(a0.l, androidx.compose.foundation.p0, boolean, java.lang.String, v1.i, kotlin.jvm.functions.Function0):void");
    }

    @Override // p501p1.InterfaceC59268g1
    public final void applySemantics(@NotNull InterfaceC77038w interfaceC77038w) {
        C77024i c77024i = this.role;
        if (c77024i != null) {
            Intrinsics.m123812g(c77024i);
            C77035t.m241654o0(interfaceC77038w, c77024i.getValue());
        }
        C77035t.m241591A(interfaceC77038w, this.onClickLabel, new b());
        if (this.enabled) {
            this.focusableNode.applySemantics(interfaceC77038w);
        } else {
            C77035t.m241647l(interfaceC77038w);
        }
        mo6694N1(interfaceC77038w);
    }

    @Override // androidx.compose.p019ui.Modifier.AbstractC3066a
    public final boolean getShouldAutoInvalidate() {
        return this.shouldAutoInvalidate;
    }

    @Override // p501p1.InterfaceC59268g1
    /* renamed from: getShouldMergeDescendantSemantics */
    public final boolean getMergeDescendants() {
        return true;
    }

    @Override // androidx.compose.p019ui.input.key.InterfaceC3257g
    /* renamed from: l1 */
    public final boolean mo6709l1(@NotNull KeyEvent event) {
        m6704W1();
        if (this.enabled && C2302q.m8623f(event)) {
            if (this.currentKeyPressInteractions.containsKey(C3252b.m13790m(C3255e.m13823a(event)))) {
                return false;
            }
            InterfaceC0018n.b bVar = new InterfaceC0018n.b(this.centerOffset, null);
            this.currentKeyPressInteractions.put(C3252b.m13790m(C3255e.m13823a(event)), bVar);
            if (this.interactionSource != null) {
                C84086k.m264625d(getCoroutineScope(), null, null, new f(bVar, null), 3, null);
            }
            return true;
        }
        if (!this.enabled || !C2302q.m8619b(event)) {
            return false;
        }
        InterfaceC0018n.b bVarRemove = this.currentKeyPressInteractions.remove(C3252b.m13790m(C3255e.m13823a(event)));
        if (bVarRemove != null && this.interactionSource != null) {
            C84086k.m264625d(getCoroutineScope(), null, null, new g(bVarRemove, null), 3, null);
        }
        this.onClick.invoke();
        return true;
    }

    @Override // p501p1.InterfaceC59256c1
    /* renamed from: m0 */
    public final void mo6710m0() {
        C0010f c0010f;
        InterfaceC0016l interfaceC0016l = this.interactionSource;
        if (interfaceC0016l != null && (c0010f = this.hoverInteraction) != null) {
            interfaceC0016l.mo17a(new C0011g(c0010f));
        }
        this.hoverInteraction = null;
        InterfaceC45873o0 interfaceC45873o0 = this.pointerInputNode;
        if (interfaceC45873o0 != null) {
            interfaceC45873o0.mo6710m0();
        }
    }

    @Override // androidx.compose.p019ui.Modifier.AbstractC3066a
    public final void onAttach() {
        if (!this.lazilyCreateIndication) {
            m6704W1();
        }
        if (this.enabled) {
            delegate(this.focusableInNonTouchMode);
            delegate(this.focusableNode);
        }
    }

    @Override // androidx.compose.p019ui.Modifier.AbstractC3066a
    public final void onDetach() {
        m6697Q1();
        if (this.userProvidedInteractionSource == null) {
            this.interactionSource = null;
        }
        InterfaceC59266g interfaceC59266g = this.indicationNode;
        if (interfaceC59266g != null) {
            undelegate(interfaceC59266g);
        }
        this.indicationNode = null;
    }

    @Override // androidx.compose.p019ui.focus.InterfaceC3115g
    public final void onFocusEvent(@NotNull InterfaceC3114f0 focusState) {
        if (focusState.mo12972a()) {
            m6704W1();
        }
        if (this.enabled) {
            this.focusableNode.onFocusEvent(focusState);
        }
    }

    public AbstractC1865a(InterfaceC0016l interfaceC0016l, InterfaceC2265p0 interfaceC2265p0, boolean z14, String str, C77024i c77024i, Function0<Unit> function0) {
        this.interactionSource = interfaceC0016l;
        this.indicationNodeFactory = interfaceC2265p0;
        this.onClickLabel = str;
        this.role = c77024i;
        this.enabled = z14;
        this.onClick = function0;
        this.focusableInNonTouchMode = new C1869b0();
        this.focusableNode = new C1875d0(this.interactionSource);
        this.currentKeyPressInteractions = new LinkedHashMap();
        this.centerOffset = C21061g.INSTANCE.m61908c();
        this.userProvidedInteractionSource = this.interactionSource;
        this.lazilyCreateIndication = m6706Y1();
        this.traverseKey = INSTANCE;
    }

    /* renamed from: N1 */
    public void mo6694N1(@NotNull InterfaceC77038w interfaceC77038w) {
    }
}
