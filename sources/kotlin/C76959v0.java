package kotlin;

import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.DialogElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.PillElement;
import com.onetrust.otpublishers.headless.Public.OTUIDisplayReason.OTUIDisplayReasonCode;
import du3.C23268a;
import io.ably.lib.transport.Defaults;
import kotlin.C53512x1;
import kotlin.C53513x2;
import kotlin.C90423g0;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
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
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p500p0.C59138b;
import xv3.InterfaceC84103o0;

/* compiled from: InfiniteTransition.kt */
@Metadata(m122959d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0010\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0012B\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J#\u0010\t\u001a\u00020\b2\u0012\u0010\u0007\u001a\u000e\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u0006R\u00020\u0000H\u0000¢\u0006\u0004\b\t\u0010\nJ#\u0010\u000b\u001a\u00020\b2\u0012\u0010\u0007\u001a\u000e\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u0006R\u00020\u0000H\u0000¢\u0006\u0004\b\u000b\u0010\nJ\u000f\u0010\f\u001a\u00020\bH\u0001¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0010\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R&\u0010\u0019\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u0006R\u00020\u00000\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R+\u0010\"\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001a8B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R\u0016\u0010%\u001a\u00020\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b#\u0010$R+\u0010)\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001a8B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\b&\u0010\u001d\u001a\u0004\b'\u0010\u001f\"\u0004\b(\u0010!¨\u0006*"}, m122960d2 = {"Lv/v0;", "", "", PillElement.JSON_PROPERTY_LABEL, "<init>", "(Ljava/lang/String;)V", "Lv/v0$a;", DialogElement.JSON_PROPERTY_ANIMATION, "", PhoneLaunchActivity.TAG, "(Lv/v0$a;)V", "j", "k", "(Landroidx/compose/runtime/a;I)V", "", "playTimeNanos", "i", "(J)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "getLabel", "()Ljava/lang/String;", "Lp0/b;", "b", "Lp0/b;", "_animations", "", "<set-?>", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Ln0/i1;", "g", "()Z", "l", "(Z)V", "refreshChildNeeded", "d", "J", "startTimeNanos", "e", "h", "m", "isRunning", "animation-core_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: v.v0 */
/* loaded from: classes.dex */
public final class C76959v0 {

    /* renamed from: f */
    public static final int f312392f = 8;

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final String label;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final C59138b<a<?, ?>> _animations = new C59138b<>(new a[16], 0);

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53449i1 refreshChildNeeded = C53513x2.m167685f(Boolean.FALSE, null, 2, null);

    /* renamed from: d, reason: from kotlin metadata */
    public long startTimeNanos = Long.MIN_VALUE;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53449i1 isRunning = C53513x2.m167685f(Boolean.TRUE, null, 2, null);

    /* compiled from: InfiniteTransition.kt */
    @Metadata(m122959d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b!\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0086\u0004\u0018\u0000*\u0004\b\u0000\u0010\u0001*\b\b\u0001\u0010\u0003*\u00020\u00022\b\u0012\u0004\u0012\u00028\u00000\u0004BC\b\u0000\u0012\u0006\u0010\u0005\u001a\u00028\u0000\u0012\u0006\u0010\u0006\u001a\u00028\u0000\u0012\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0007\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00028\u00000\t\u0012\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ-\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0005\u001a\u00028\u00002\u0006\u0010\u0006\u001a\u00028\u00002\f\u0010\n\u001a\b\u0012\u0004\u0012\u00028\u00000\tH\u0000¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0014\u001a\u00020\u000f2\u0006\u0010\u0013\u001a\u00020\u0012H\u0000¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u000fH\u0000¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\u000fH\u0000¢\u0006\u0004\b\u0018\u0010\u0017R\"\u0010\u0005\u001a\u00028\u00008\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR\"\u0010\u0006\u001a\u00028\u00008\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u001f\u0010\u001a\u001a\u0004\b \u0010\u001c\"\u0004\b!\u0010\u001eR#\u0010\b\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00078\u0006¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%R\u0017\u0010\f\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)R+\u0010/\u001a\u00028\u00002\u0006\u0010*\u001a\u00028\u00008V@PX\u0096\u008e\u0002¢\u0006\u0012\n\u0004\b+\u0010,\u001a\u0004\b-\u0010\u001c\"\u0004\b.\u0010\u001eR0\u0010\n\u001a\b\u0012\u0004\u0012\u00028\u00000\t2\f\u0010*\u001a\b\u0012\u0004\u0012\u00028\u00000\t8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b0\u00101\u001a\u0004\b2\u00103RB\u0010;\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001042\u0012\u0010*\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001048\u0006@@X\u0086\u000e¢\u0006\u0012\n\u0004\b5\u00106\u001a\u0004\b7\u00108\"\u0004\b9\u0010:R\"\u0010C\u001a\u00020<8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b=\u0010>\u001a\u0004\b?\u0010@\"\u0004\bA\u0010BR\u0016\u0010D\u001a\u00020<8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010>R\u0016\u0010F\u001a\u00020\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b \u0010E¨\u0006G"}, m122960d2 = {"Lv/v0$a;", "T", "Lv/q;", "V", "Ln0/d3;", "initialValue", "targetValue", "Lv/z1;", "typeConverter", "Lv/i;", "animationSpec", "", PillElement.JSON_PROPERTY_LABEL, "<init>", "(Lv/v0;Ljava/lang/Object;Ljava/lang/Object;Lv/z1;Lv/i;Ljava/lang/String;)V", "", "C", "(Ljava/lang/Object;Ljava/lang/Object;Lv/i;)V", "", "playTimeNanos", Defaults.ABLY_VERSION_PARAM, "(J)V", "B", "()V", "y", "d", "Ljava/lang/Object;", "l", "()Ljava/lang/Object;", "setInitialValue$animation_core_release", "(Ljava/lang/Object;)V", "e", "m", "setTargetValue$animation_core_release", PhoneLaunchActivity.TAG, "Lv/z1;", "getTypeConverter", "()Lv/z1;", "g", "Ljava/lang/String;", "getLabel", "()Ljava/lang/String;", "<set-?>", "h", "Ln0/i1;", "getValue", "A", "value", "i", "Lv/i;", "getAnimationSpec", "()Lv/i;", "Lv/u1;", "j", "Lv/u1;", "getAnimation", "()Lv/u1;", "setAnimation$animation_core_release", "(Lv/u1;)V", DialogElement.JSON_PROPERTY_ANIMATION, "", "k", "Z", "s", "()Z", "setFinished$animation_core_release", "(Z)V", "isFinished", "startOnTheNextFrame", "J", "playTimeNanosOffset", "animation-core_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: v.v0$a */
    public final class a<T, V extends AbstractC76942q> implements InterfaceC53426d3<T> {

        /* renamed from: d, reason: from kotlin metadata */
        public T initialValue;

        /* renamed from: e, reason: from kotlin metadata */
        public T targetValue;

        /* renamed from: f, reason: from kotlin metadata */
        @NotNull
        public final InterfaceC76972z1<T, V> typeConverter;

        /* renamed from: g, reason: from kotlin metadata */
        @NotNull
        public final String label;

        /* renamed from: h, reason: from kotlin metadata */
        @NotNull
        public final InterfaceC53449i1 value;

        /* renamed from: i, reason: from kotlin metadata */
        @NotNull
        public InterfaceC76910i<T> animationSpec;

        /* renamed from: j, reason: from kotlin metadata */
        @NotNull
        public C76957u1<T, V> animation;

        /* renamed from: k, reason: from kotlin metadata */
        public boolean isFinished;

        /* renamed from: l, reason: from kotlin metadata */
        public boolean startOnTheNextFrame;

        /* renamed from: m, reason: from kotlin metadata */
        public long playTimeNanosOffset;

        public a(T t14, T t15, @NotNull InterfaceC76972z1<T, V> interfaceC76972z1, @NotNull InterfaceC76910i<T> interfaceC76910i, @NotNull String str) {
            this.initialValue = t14;
            this.targetValue = t15;
            this.typeConverter = interfaceC76972z1;
            this.label = str;
            this.value = C53513x2.m167685f(t14, null, 2, null);
            this.animationSpec = interfaceC76910i;
            this.animation = new C76957u1<>(this.animationSpec, interfaceC76972z1, this.initialValue, this.targetValue, null, 16, null);
        }

        /* renamed from: A */
        public void m241167A(T t14) {
            this.value.setValue(t14);
        }

        /* renamed from: B */
        public final void m241168B() {
            m241167A(this.animation.mo240914f());
            this.startOnTheNextFrame = true;
        }

        /* renamed from: C */
        public final void m241169C(T initialValue, T targetValue, @NotNull InterfaceC76910i<T> animationSpec) {
            this.initialValue = initialValue;
            this.targetValue = targetValue;
            this.animationSpec = animationSpec;
            this.animation = new C76957u1<>(animationSpec, this.typeConverter, initialValue, targetValue, null, 16, null);
            C76959v0.this.m241165l(true);
            this.isFinished = false;
            this.startOnTheNextFrame = true;
        }

        @Override // kotlin.InterfaceC53426d3
        public T getValue() {
            return this.value.getValue();
        }

        /* renamed from: l */
        public final T m241170l() {
            return this.initialValue;
        }

        /* renamed from: m */
        public final T m241171m() {
            return this.targetValue;
        }

        /* renamed from: s, reason: from getter */
        public final boolean getIsFinished() {
            return this.isFinished;
        }

        /* renamed from: v */
        public final void m241173v(long playTimeNanos) {
            C76959v0.this.m241165l(false);
            if (this.startOnTheNextFrame) {
                this.startOnTheNextFrame = false;
                this.playTimeNanosOffset = playTimeNanos;
            }
            long j14 = playTimeNanos - this.playTimeNanosOffset;
            m241167A(this.animation.mo240913e(j14));
            this.isFinished = this.animation.m240910b(j14);
        }

        /* renamed from: y */
        public final void m241174y() {
            this.startOnTheNextFrame = true;
        }
    }

    /* compiled from: InfiniteTransition.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    @DebugMetadata(m123674c = "androidx.compose.animation.core.InfiniteTransition$run$1$1", m123675f = "InfiniteTransition.kt", m123676l = {181, OTUIDisplayReasonCode.UIShownCode.PC_SHOWN_CONSENT_EXPIRED}, m123677m = "invokeSuspend")
    /* renamed from: v.v0$b */
    public static final class b extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public Object f312409d;

        /* renamed from: e */
        public int f312410e;

        /* renamed from: f */
        public /* synthetic */ Object f312411f;

        /* renamed from: g */
        public final /* synthetic */ InterfaceC53449i1<InterfaceC53426d3<Long>> f312412g;

        /* renamed from: h */
        public final /* synthetic */ C76959v0 f312413h;

        /* compiled from: InfiniteTransition.kt */
        @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"", "it", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(J)V"}, m122961k = 3, m122962mv = {1, 8, 0})
        @SourceDebugExtension
        /* renamed from: v.v0$b$a */
        public static final class a extends Lambda implements Function1<Long, Unit> {

            /* renamed from: d */
            public final /* synthetic */ InterfaceC53449i1<InterfaceC53426d3<Long>> f312414d;

            /* renamed from: e */
            public final /* synthetic */ C76959v0 f312415e;

            /* renamed from: f */
            public final /* synthetic */ Ref.FloatRef f312416f;

            /* renamed from: g */
            public final /* synthetic */ InterfaceC84103o0 f312417g;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(InterfaceC53449i1<InterfaceC53426d3<Long>> interfaceC53449i1, C76959v0 c76959v0, Ref.FloatRef floatRef, InterfaceC84103o0 interfaceC84103o0) {
                super(1);
                this.f312414d = interfaceC53449i1;
                this.f312415e = c76959v0;
                this.f312416f = floatRef;
                this.f312417g = interfaceC84103o0;
            }

            /* renamed from: a */
            public final void m241175a(long j14) {
                InterfaceC53426d3<Long> value = this.f312414d.getValue();
                long jLongValue = value != null ? value.getValue().longValue() : j14;
                int i14 = 0;
                if (this.f312415e.startTimeNanos == Long.MIN_VALUE || this.f312416f.f160325d != C76954t1.m241117n(this.f312417g.getCoroutineContext())) {
                    this.f312415e.startTimeNanos = j14;
                    C59138b c59138b = this.f312415e._animations;
                    int size = c59138b.getSize();
                    if (size > 0) {
                        Object[] objArrM185078p = c59138b.m185078p();
                        int i15 = 0;
                        do {
                            ((a) objArrM185078p[i15]).m241174y();
                            i15++;
                        } while (i15 < size);
                    }
                    this.f312416f.f160325d = C76954t1.m241117n(this.f312417g.getCoroutineContext());
                }
                if (this.f312416f.f160325d != 0.0f) {
                    this.f312415e.m241162i((long) ((jLongValue - this.f312415e.startTimeNanos) / this.f312416f.f160325d));
                    return;
                }
                C59138b c59138b2 = this.f312415e._animations;
                int size2 = c59138b2.getSize();
                if (size2 > 0) {
                    Object[] objArrM185078p2 = c59138b2.m185078p();
                    do {
                        ((a) objArrM185078p2[i14]).m241168B();
                        i14++;
                    } while (i14 < size2);
                }
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Long l14) {
                m241175a(l14.longValue());
                return Unit.f159932a;
            }
        }

        /* compiled from: InfiniteTransition.kt */
        @Metadata(m122959d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"<anonymous>", "", "invoke", "()Ljava/lang/Float;"}, m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
        /* renamed from: v.v0$b$b, reason: collision with other inner class name */
        public static final class C90209b extends Lambda implements Function0<Float> {

            /* renamed from: d */
            public final /* synthetic */ InterfaceC84103o0 f312418d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C90209b(InterfaceC84103o0 interfaceC84103o0) {
                super(0);
                this.f312418d = interfaceC84103o0;
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final Float invoke() {
                return Float.valueOf(C76954t1.m241117n(this.f312418d.getCoroutineContext()));
            }
        }

        /* compiled from: InfiniteTransition.kt */
        @Metadata(m122959d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0007\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u008a@"}, m122960d2 = {"<anonymous>", "", "it", ""}, m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
        @DebugMetadata(m123674c = "androidx.compose.animation.core.InfiniteTransition$run$1$1$3", m123675f = "InfiniteTransition.kt", m123676l = {}, m123677m = "invokeSuspend")
        /* renamed from: v.v0$b$c */
        public static final class c extends SuspendLambda implements Function2<Float, Continuation<? super Boolean>, Object> {

            /* renamed from: d */
            public int f312419d;

            /* renamed from: e */
            public /* synthetic */ float f312420e;

            public c(Continuation<? super c> continuation) {
                super(2, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            @NotNull
            public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
                c cVar = new c(continuation);
                cVar.f312420e = ((Number) obj).floatValue();
                return cVar;
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Object invoke(Float f14, Continuation<? super Boolean> continuation) {
                return m241176m(f14.floatValue(), continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(@NotNull Object obj) {
                C23268a.m68194g();
                if (this.f312419d != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
                return Boxing.m123669a(this.f312420e > 0.0f);
            }

            /* renamed from: m */
            public final Object m241176m(float f14, Continuation<? super Boolean> continuation) {
                return ((c) create(Float.valueOf(f14), continuation)).invokeSuspend(Unit.f159932a);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(InterfaceC53449i1<InterfaceC53426d3<Long>> interfaceC53449i1, C76959v0 c76959v0, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f312412g = interfaceC53449i1;
            this.f312413h = c76959v0;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
            b bVar = new b(this.f312412g, this.f312413h, continuation);
            bVar.f312411f = obj;
            return bVar;
        }

        /* JADX WARN: Path cross not found for [B:11:0x0040, B:16:0x005d], limit reached: 18 */
        /* JADX WARN: Path cross not found for [B:16:0x005d, B:11:0x0040], limit reached: 18 */
        /* JADX WARN: Removed duplicated region for block: B:14:0x0056 A[PHI: r1 r8
  0x0056: PHI (r1v2 kotlin.jvm.internal.Ref$FloatRef) = (r1v3 kotlin.jvm.internal.Ref$FloatRef), (r1v5 kotlin.jvm.internal.Ref$FloatRef) binds: [B:12:0x0053, B:9:0x0023] A[DONT_GENERATE, DONT_INLINE]
  0x0056: PHI (r8v3 xv3.o0) = (r8v4 xv3.o0), (r8v5 xv3.o0) binds: [B:12:0x0053, B:9:0x0023] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Removed duplicated region for block: B:16:0x005d  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:15:0x005b -> B:11:0x0040). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:17:0x0076 -> B:11:0x0040). Please report as a decompilation issue!!! */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r8) {
            /*
                r7 = this;
                java.lang.Object r0 = du3.C23268a.m68194g()
                int r1 = r7.f312410e
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L30
                if (r1 == r3) goto L23
                if (r1 != r2) goto L1b
                java.lang.Object r1 = r7.f312409d
                kotlin.jvm.internal.Ref$FloatRef r1 = (kotlin.jvm.internal.Ref.FloatRef) r1
                java.lang.Object r4 = r7.f312411f
                xv3.o0 r4 = (xv3.InterfaceC84103o0) r4
                kotlin.ResultKt.m122984b(r8)
                r8 = r4
                goto L40
            L1b:
                java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
                r7.<init>(r8)
                throw r7
            L23:
                java.lang.Object r1 = r7.f312409d
                kotlin.jvm.internal.Ref$FloatRef r1 = (kotlin.jvm.internal.Ref.FloatRef) r1
                java.lang.Object r4 = r7.f312411f
                xv3.o0 r4 = (xv3.InterfaceC84103o0) r4
                kotlin.ResultKt.m122984b(r8)
                r8 = r4
                goto L56
            L30:
                kotlin.ResultKt.m122984b(r8)
                java.lang.Object r8 = r7.f312411f
                xv3.o0 r8 = (xv3.InterfaceC84103o0) r8
                kotlin.jvm.internal.Ref$FloatRef r1 = new kotlin.jvm.internal.Ref$FloatRef
                r1.<init>()
                r4 = 1065353216(0x3f800000, float:1.0)
                r1.f160325d = r4
            L40:
                v.v0$b$a r4 = new v.v0$b$a
                n0.i1<n0.d3<java.lang.Long>> r5 = r7.f312412g
                v.v0 r6 = r7.f312413h
                r4.<init>(r5, r6, r1, r8)
                r7.f312411f = r8
                r7.f312409d = r1
                r7.f312410e = r3
                java.lang.Object r4 = kotlin.C76953t0.m241103a(r4, r7)
                if (r4 != r0) goto L56
                goto L78
            L56:
                float r4 = r1.f160325d
                r5 = 0
                int r4 = (r4 > r5 ? 1 : (r4 == r5 ? 0 : -1))
                if (r4 != 0) goto L40
                v.v0$b$b r4 = new v.v0$b$b
                r4.<init>(r8)
                aw3.i r4 = kotlin.C53493s2.m167632s(r4)
                v.v0$b$c r5 = new v.v0$b$c
                r6 = 0
                r5.<init>(r6)
                r7.f312411f = r8
                r7.f312409d = r1
                r7.f312410e = r2
                java.lang.Object r4 = aw3.C5608k.m25654E(r4, r5, r7)
                if (r4 != r0) goto L40
            L78:
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: kotlin.C76959v0.b.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(@NotNull InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((b) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: InfiniteTransition.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: v.v0$c */
    public static final class c extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: e */
        public final /* synthetic */ int f312422e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(int i14) {
            super(2);
            this.f312422e = i14;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C76959v0.this.m241164k(interfaceC3048a, C53512x1.m167679a(this.f312422e | 1));
        }
    }

    public C76959v0(@NotNull String str) {
        this.label = str;
    }

    /* renamed from: f */
    public final void m241159f(@NotNull a<?, ?> animation) {
        this._animations.m185067c(animation);
        m241165l(true);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: g */
    public final boolean m241160g() {
        return ((Boolean) this.refreshChildNeeded.getValue()).booleanValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: h */
    public final boolean m241161h() {
        return ((Boolean) this.isRunning.getValue()).booleanValue();
    }

    /* renamed from: i */
    public final void m241162i(long playTimeNanos) {
        boolean z14;
        C59138b<a<?, ?>> c59138b = this._animations;
        int size = c59138b.getSize();
        if (size > 0) {
            a<?, ?>[] aVarArrM185078p = c59138b.m185078p();
            z14 = true;
            int i14 = 0;
            do {
                a<?, ?> aVar = aVarArrM185078p[i14];
                if (!aVar.getIsFinished()) {
                    aVar.m241173v(playTimeNanos);
                }
                if (!aVar.getIsFinished()) {
                    z14 = false;
                }
                i14++;
            } while (i14 < size);
        } else {
            z14 = true;
        }
        m241166m(!z14);
    }

    /* renamed from: j */
    public final void m241163j(@NotNull a<?, ?> animation) {
        this._animations.m185085w(animation);
    }

    /* renamed from: k */
    public final void m241164k(InterfaceC3048a interfaceC3048a, int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-318043801);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(this) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-318043801, i15, -1, "androidx.compose.animation.core.InfiniteTransition.run (InfiniteTransition.kt:171)");
            }
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion.m12453a()) {
                objMo12199O = C53513x2.m167685f(null, null, 2, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            InterfaceC53449i1 interfaceC53449i1 = (InterfaceC53449i1) objMo12199O;
            if (m241161h() || m241160g()) {
                interfaceC3048aMo12172C.mo12271u(1719915818);
                boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(this);
                Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
                if (zMo12203Q || objMo12199O2 == companion.m12453a()) {
                    objMo12199O2 = new b(interfaceC53449i1, this, null);
                    interfaceC3048aMo12172C.mo12187I(objMo12199O2);
                }
                C90423g0.m167427g(this, (Function2) objMo12199O2, interfaceC3048aMo12172C, i15 & 14);
                interfaceC3048aMo12172C.mo12262r();
            } else {
                interfaceC3048aMo12172C.mo12271u(1721436120);
                interfaceC3048aMo12172C.mo12262r();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new c(i14));
        }
    }

    /* renamed from: l */
    public final void m241165l(boolean z14) {
        this.refreshChildNeeded.setValue(Boolean.valueOf(z14));
    }

    /* renamed from: m */
    public final void m241166m(boolean z14) {
        this.isRunning.setValue(Boolean.valueOf(z14));
    }
}
