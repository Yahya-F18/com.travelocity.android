package androidx.compose.foundation.gestures;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import ju3.C38171b;
import kotlin.C76885b2;
import kotlin.C76926m;
import kotlin.InterfaceC76889c2;
import kotlin.InterfaceC76910i;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FloatCompanionObject;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: UpdatableAnimationState.kt */
@Metadata(m122959d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\f\b\u0000\u0018\u0000 (2\u00020\u0001:\u0001\u0013B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006JL\u0010\u000f\u001a\u00020\u000b2!\u0010\f\u001a\u001d\u0012\u0013\u0012\u00110\u0003¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\n\u0012\u0004\u0012\u00020\u000b0\u00072\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u000b0\rH\u0086@\u0082\u0002\b\n\u0006\b\u0001\u0012\u0002\u0010\u0001¢\u0006\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0016\u0010\u0019\u001a\u00020\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0016\u0010\u001c\u001a\u00020\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0016\u0010 \u001a\u00020\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\"\u0010'\u001a\u00020\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&¨\u0006)"}, m122960d2 = {"Landroidx/compose/foundation/gestures/b1;", "", "Lv/i;", "", "animationSpec", "<init>", "(Lv/i;)V", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "valueDelta", "", "beforeFrame", "Lkotlin/Function0;", "afterFrame", "h", "(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lv/c2;", "Lv/m;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lv/c2;", "vectorizedSpec", "", "b", "J", "lastFrameTime", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lv/m;", "lastVelocity", "", "d", "Z", "isRunning", "e", "F", "i", "()F", "j", "(F)V", "value", PhoneLaunchActivity.TAG, "foundation_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: androidx.compose.foundation.gestures.b1 */
/* loaded from: classes.dex */
public final class C1904b1 {

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: g */
    public static final int f9239g = 8;

    /* renamed from: h */
    @NotNull
    public static final C76926m f9240h = new C76926m(0.0f);

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC76889c2<C76926m> vectorizedSpec;

    /* renamed from: b, reason: from kotlin metadata */
    public long lastFrameTime = Long.MIN_VALUE;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public C76926m lastVelocity = f9240h;

    /* renamed from: d, reason: from kotlin metadata */
    public boolean isRunning;

    /* renamed from: e, reason: from kotlin metadata */
    public float value;

    /* compiled from: UpdatableAnimationState.kt */
    @Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0011\u0010\u0006\u001a\u00020\u0005*\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\fR\u0014\u0010\r\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m122960d2 = {"Landroidx/compose/foundation/gestures/b1$a;", "", "<init>", "()V", "", "", "b", "(F)Z", "Lv/m;", "ZeroVector", "Lv/m;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lv/m;", "VisibilityThreshold", "F", "foundation_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.foundation.gestures.b1$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final C76926m m6835a() {
            return C1904b1.f9240h;
        }

        /* renamed from: b */
        public final boolean m6836b(float f14) {
            return Math.abs(f14) < 0.01f;
        }

        public Companion() {
        }
    }

    /* compiled from: UpdatableAnimationState.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    @DebugMetadata(m123674c = "androidx.compose.foundation.gestures.UpdatableAnimationState", m123675f = "UpdatableAnimationState.kt", m123676l = {101, 147}, m123677m = "animateToZero")
    /* renamed from: androidx.compose.foundation.gestures.b1$b */
    public static final class b extends ContinuationImpl {

        /* renamed from: d */
        public Object f9246d;

        /* renamed from: e */
        public Object f9247e;

        /* renamed from: f */
        public Object f9248f;

        /* renamed from: g */
        public float f9249g;

        /* renamed from: h */
        public /* synthetic */ Object f9250h;

        /* renamed from: j */
        public int f9252j;

        public b(Continuation<? super b> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f9250h = obj;
            this.f9252j |= Integer.MIN_VALUE;
            return C1904b1.this.m6832h(null, null, this);
        }
    }

    /* compiled from: UpdatableAnimationState.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"", "frameTime", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(J)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.foundation.gestures.b1$c */
    public static final class c extends Lambda implements Function1<Long, Unit> {

        /* renamed from: e */
        public final /* synthetic */ float f9254e;

        /* renamed from: f */
        public final /* synthetic */ Function1<Float, Unit> f9255f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public c(float f14, Function1<? super Float, Unit> function1) {
            super(1);
            this.f9254e = f14;
            this.f9255f = function1;
        }

        /* renamed from: a */
        public final void m6837a(long j14) {
            if (C1904b1.this.lastFrameTime == Long.MIN_VALUE) {
                C1904b1.this.lastFrameTime = j14;
            }
            C76926m c76926m = new C76926m(C1904b1.this.getValue());
            long jMo240905b = this.f9254e == 0.0f ? C1904b1.this.vectorizedSpec.mo240905b(new C76926m(C1904b1.this.getValue()), C1904b1.INSTANCE.m6835a(), C1904b1.this.lastVelocity) : C38171b.m114357f((j14 - C1904b1.this.lastFrameTime) / this.f9254e);
            float value = ((C76926m) C1904b1.this.vectorizedSpec.mo240906c(jMo240905b, c76926m, C1904b1.INSTANCE.m6835a(), C1904b1.this.lastVelocity)).getValue();
            C1904b1 c1904b1 = C1904b1.this;
            c1904b1.lastVelocity = (C76926m) c1904b1.vectorizedSpec.mo240907d(jMo240905b, c76926m, C1904b1.INSTANCE.m6835a(), C1904b1.this.lastVelocity);
            C1904b1.this.lastFrameTime = j14;
            float value2 = C1904b1.this.getValue() - value;
            C1904b1.this.m6834j(value);
            this.f9255f.invoke(Float.valueOf(value2));
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Long l14) {
            m6837a(l14.longValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: UpdatableAnimationState.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"", "it", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(J)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.foundation.gestures.b1$d */
    public static final class d extends Lambda implements Function1<Long, Unit> {

        /* renamed from: e */
        public final /* synthetic */ Function1<Float, Unit> f9257e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public d(Function1<? super Float, Unit> function1) {
            super(1);
            this.f9257e = function1;
        }

        /* renamed from: a */
        public final void m6838a(long j14) {
            float value = C1904b1.this.getValue();
            C1904b1.this.m6834j(0.0f);
            this.f9257e.invoke(Float.valueOf(value));
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Long l14) {
            m6838a(l14.longValue());
            return Unit.f159932a;
        }
    }

    public C1904b1(@NotNull InterfaceC76910i<Float> interfaceC76910i) {
        this.vectorizedSpec = interfaceC76910i.mo240896a(C76885b2.m240862e(FloatCompanionObject.f160314a));
    }

    /* JADX WARN: Code restructure failed: missing block: B:46:0x00cb, code lost:
    
        if (kotlin.C53515y0.m167691c(r14, r0) == r1) goto L47;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:31:0x007d A[Catch: all -> 0x00a9, PHI: r11 r12 r13 r14
  0x007d: PHI (r11v6 'this' androidx.compose.foundation.gestures.b1) = 
  (r11v0 'this' androidx.compose.foundation.gestures.b1 A[IMMUTABLE_TYPE, THIS])
  (r11v7 'this' androidx.compose.foundation.gestures.b1)
 binds: [B:30:0x007b, B:38:0x00a2] A[DONT_GENERATE, DONT_INLINE]
  0x007d: PHI (r12v6 kotlin.jvm.functions.Function1) = (r12v24 kotlin.jvm.functions.Function1), (r12v25 kotlin.jvm.functions.Function1) binds: [B:30:0x007b, B:38:0x00a2] A[DONT_GENERATE, DONT_INLINE]
  0x007d: PHI (r13v6 kotlin.jvm.functions.Function0<kotlin.Unit>) = (r13v0 kotlin.jvm.functions.Function0<kotlin.Unit>), (r13v7 kotlin.jvm.functions.Function0<kotlin.Unit>) binds: [B:30:0x007b, B:38:0x00a2] A[DONT_GENERATE, DONT_INLINE]
  0x007d: PHI (r14v13 float) = (r14v7 float), (r14v14 float) binds: [B:30:0x007b, B:38:0x00a2] A[DONT_GENERATE, DONT_INLINE], TRY_ENTER, TryCatch #0 {all -> 0x00a9, blocks: (B:36:0x009d, B:31:0x007d, B:33:0x0087), top: B:55:0x009d }] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0087 A[Catch: all -> 0x00a9, TryCatch #0 {all -> 0x00a9, blocks: (B:36:0x009d, B:31:0x007d, B:33:0x0087), top: B:55:0x009d }] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00a4 A[PHI: r11 r12 r13
  0x00a4: PHI (r11v4 'this' androidx.compose.foundation.gestures.b1) = (r11v6 'this' androidx.compose.foundation.gestures.b1), (r11v7 'this' androidx.compose.foundation.gestures.b1) binds: [B:32:0x0085, B:38:0x00a2] A[DONT_GENERATE, DONT_INLINE]
  0x00a4: PHI (r12v4 kotlin.jvm.functions.Function1) = (r12v26 kotlin.jvm.functions.Function1), (r12v27 kotlin.jvm.functions.Function1) binds: [B:32:0x0085, B:38:0x00a2] A[DONT_GENERATE, DONT_INLINE]
  0x00a4: PHI (r13v2 kotlin.jvm.functions.Function0<kotlin.Unit>) = (r13v6 kotlin.jvm.functions.Function0<kotlin.Unit>), (r13v7 kotlin.jvm.functions.Function0<kotlin.Unit>) binds: [B:32:0x0085, B:38:0x00a2] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r12v11 */
    /* JADX WARN: Type inference failed for: r12v19 */
    /* JADX WARN: Type inference failed for: r12v20 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:34:0x009a -> B:55:0x009d). Please report as a decompilation issue!!! */
    /* renamed from: h */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object m6832h(@org.jetbrains.annotations.NotNull kotlin.jvm.functions.Function1<? super java.lang.Float, kotlin.Unit> r12, @org.jetbrains.annotations.NotNull kotlin.jvm.functions.Function0<kotlin.Unit> r13, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super kotlin.Unit> r14) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 237
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.gestures.C1904b1.m6832h(kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function0, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* renamed from: i, reason: from getter */
    public final float getValue() {
        return this.value;
    }

    /* renamed from: j */
    public final void m6834j(float f14) {
        this.value = f14;
    }
}
