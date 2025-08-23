package p274h0;

import androidx.compose.foundation.C2659w0;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import du3.C23268a;
import io.ably.lib.transport.Defaults;
import kotlin.C53480p1;
import kotlin.C53493s2;
import kotlin.C53513x2;
import kotlin.C76954t1;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53429e1;
import kotlin.InterfaceC53449i1;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.C41123b;
import org.jetbrains.annotations.NotNull;
import xv3.C84086k;
import xv3.InterfaceC84046b2;
import xv3.InterfaceC84103o0;

/* compiled from: PullRefreshState.kt */
@Metadata(m122959d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u001f\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u0001B5\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0012\u0010\u0007\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u0004\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\n\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000e\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\bH\u0000¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0011\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\bH\u0000¢\u0006\u0004\b\u0011\u0010\u000fJ\u0017\u0010\u0014\u001a\u00020\u00062\u0006\u0010\u0013\u001a\u00020\u0012H\u0000¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0016\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\bH\u0000¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u0018\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0000¢\u0006\u0004\b\u0018\u0010\u0017J\u0017\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u0019\u001a\u00020\bH\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001d\u001a\u00020\bH\u0002¢\u0006\u0004\b\u001d\u0010\u001eR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 R \u0010\u0007\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\"R\u001b\u0010%\u001a\u00020\b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b#\u0010\"\u001a\u0004\b$\u0010\u001eR+\u0010,\u001a\u00020\u00122\u0006\u0010&\u001a\u00020\u00128B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*\"\u0004\b+\u0010\u0015R+\u00100\u001a\u00020\b2\u0006\u0010&\u001a\u00020\b8B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\b\u001b\u0010-\u001a\u0004\b.\u0010\u001e\"\u0004\b/\u0010\u0017R+\u00103\u001a\u00020\b2\u0006\u0010&\u001a\u00020\b8B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\b\u001d\u0010-\u001a\u0004\b1\u0010\u001e\"\u0004\b2\u0010\u0017R+\u00106\u001a\u00020\b2\u0006\u0010&\u001a\u00020\b8B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\b$\u0010-\u001a\u0004\b4\u0010\u001e\"\u0004\b5\u0010\u0017R+\u00109\u001a\u00020\b2\u0006\u0010&\u001a\u00020\b8B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\b1\u0010-\u001a\u0004\b7\u0010\u001e\"\u0004\b8\u0010\u0017R\u0014\u0010=\u001a\u00020:8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b;\u0010<R\u0011\u0010?\u001a\u00020\b8F¢\u0006\u0006\u001a\u0004\b>\u0010\u001eR\u0014\u0010\u0013\u001a\u00020\u00128@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b@\u0010*R\u0014\u0010A\u001a\u00020\b8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b;\u0010\u001eR\u0014\u0010\n\u001a\u00020\b8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\bB\u0010\u001e¨\u0006C"}, m122960d2 = {"Lh0/g;", "", "Lxv3/o0;", "animationScope", "Ln0/d3;", "Lkotlin/Function0;", "", "onRefreshState", "", "refreshingOffset", "threshold", "<init>", "(Lxv3/o0;Ln0/d3;FF)V", "pullDelta", "q", "(F)F", "velocity", "r", "", "refreshing", "t", "(Z)V", Defaults.ABLY_VERSION_PARAM, "(F)V", "u", "offset", "Lxv3/b2;", "e", "(F)Lxv3/b2;", PhoneLaunchActivity.TAG, "()F", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lxv3/o0;", "b", "Ln0/d3;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "g", "adjustedDistancePulled", "<set-?>", "d", "Ln0/i1;", "n", "()Z", "x", "_refreshing", "Ln0/e1;", "m", "w", "_position", "h", "s", "distancePulled", "p", "z", "_threshold", "o", "y", "_refreshingOffset", "Landroidx/compose/foundation/w0;", "i", "Landroidx/compose/foundation/w0;", "mutatorMutex", "j", "progress", "k", "position", "l", "material_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: h0.g */
/* loaded from: classes.dex */
public final class C31131g {

    /* renamed from: j */
    public static final int f116626j = 8;

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC84103o0 animationScope;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53426d3<Function0<Unit>> onRefreshState;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53429e1 _threshold;

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53429e1 _refreshingOffset;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53426d3 adjustedDistancePulled = C53493s2.m167617d(new a());

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53449i1 _refreshing = C53513x2.m167685f(Boolean.FALSE, null, 2, null);

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53429e1 _position = C53480p1.m167583a(0.0f);

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53429e1 distancePulled = C53480p1.m167583a(0.0f);

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final C2659w0 mutatorMutex = new C2659w0();

    /* compiled from: PullRefreshState.kt */
    @Metadata(m122959d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"<anonymous>", "", "invoke", "()Ljava/lang/Float;"}, m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: h0.g$a */
    public static final class a extends Lambda implements Function0<Float> {
        public a() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final Float invoke() {
            return Float.valueOf(C31131g.this.m92844h() * 0.5f);
        }
    }

    /* compiled from: PullRefreshState.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    @DebugMetadata(m123674c = "androidx.compose.material.pullrefresh.PullRefreshState$animateIndicatorTo$1", m123675f = "PullRefreshState.kt", m123676l = {187}, m123677m = "invokeSuspend")
    /* renamed from: h0.g$b */
    public static final class b extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f116637d;

        /* renamed from: f */
        public final /* synthetic */ float f116639f;

        /* compiled from: PullRefreshState.kt */
        @Metadata(m122959d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\u008a@"}, m122960d2 = {"<anonymous>", ""}, m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
        @DebugMetadata(m123674c = "androidx.compose.material.pullrefresh.PullRefreshState$animateIndicatorTo$1$1", m123675f = "PullRefreshState.kt", m123676l = {188}, m123677m = "invokeSuspend")
        /* renamed from: h0.g$b$a */
        public static final class a extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {

            /* renamed from: d */
            public int f116640d;

            /* renamed from: e */
            public final /* synthetic */ C31131g f116641e;

            /* renamed from: f */
            public final /* synthetic */ float f116642f;

            /* compiled from: PullRefreshState.kt */
            @Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"", "value", "<anonymous parameter 1>", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(FF)V"}, m122961k = 3, m122962mv = {1, 8, 0})
            /* renamed from: h0.g$b$a$a, reason: collision with other inner class name */
            public static final class C89739a extends Lambda implements Function2<Float, Float, Unit> {

                /* renamed from: d */
                public final /* synthetic */ C31131g f116643d;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C89739a(C31131g c31131g) {
                    super(2);
                    this.f116643d = c31131g;
                }

                /* renamed from: a */
                public final void m92863a(float f14, float f15) {
                    this.f116643d.m92859w(f14);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(Float f14, Float f15) {
                    m92863a(f14.floatValue(), f15.floatValue());
                    return Unit.f159932a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(C31131g c31131g, float f14, Continuation<? super a> continuation) {
                super(1, continuation);
                this.f116641e = c31131g;
                this.f116642f = f14;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            @NotNull
            public final Continuation<Unit> create(@NotNull Continuation<?> continuation) {
                return new a(this.f116641e, this.f116642f, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(@NotNull Object obj) {
                Object objM68194g = C23268a.m68194g();
                int i14 = this.f116640d;
                if (i14 == 0) {
                    ResultKt.m122984b(obj);
                    float fM92849m = this.f116641e.m92849m();
                    float f14 = this.f116642f;
                    C89739a c89739a = new C89739a(this.f116641e);
                    this.f116640d = 1;
                    if (C76954t1.m241108e(fM92849m, f14, 0.0f, null, c89739a, this, 12, null) == objM68194g) {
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

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Continuation<? super Unit> continuation) {
                return ((a) create(continuation)).invokeSuspend(Unit.f159932a);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(float f14, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f116639f = f14;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
            return C31131g.this.new b(this.f116639f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f116637d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                C2659w0 c2659w0 = C31131g.this.mutatorMutex;
                a aVar = new a(C31131g.this, this.f116639f, null);
                this.f116637d = 1;
                if (C2659w0.m10490e(c2659w0, null, aVar, this, 1, null) == objM68194g) {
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
            return ((b) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C31131g(@NotNull InterfaceC84103o0 interfaceC84103o0, @NotNull InterfaceC53426d3<? extends Function0<Unit>> interfaceC53426d3, float f14, float f15) {
        this.animationScope = interfaceC84103o0;
        this.onRefreshState = interfaceC53426d3;
        this._threshold = C53480p1.m167583a(f15);
        this._refreshingOffset = C53480p1.m167583a(f14);
    }

    /* renamed from: e */
    public final InterfaceC84046b2 m92841e(float offset) {
        return C84086k.m264625d(this.animationScope, null, null, new b(offset, null), 3, null);
    }

    /* renamed from: f */
    public final float m92842f() {
        if (m92843g() <= m92848l()) {
            return m92843g();
        }
        float fAbs = Math.abs(m92846j()) - 1.0f;
        if (fAbs < 0.0f) {
            fAbs = 0.0f;
        }
        if (fAbs > 2.0f) {
            fAbs = 2.0f;
        }
        return m92848l() + (m92848l() * (fAbs - (((float) Math.pow(fAbs, 2)) / 4)));
    }

    /* renamed from: g */
    public final float m92843g() {
        return ((Number) this.adjustedDistancePulled.getValue()).floatValue();
    }

    /* renamed from: h */
    public final float m92844h() {
        return this.distancePulled.mo12771a();
    }

    /* renamed from: i */
    public final float m92845i() {
        return m92849m();
    }

    /* renamed from: j */
    public final float m92846j() {
        return m92843g() / m92848l();
    }

    /* renamed from: k */
    public final boolean m92847k() {
        return m92850n();
    }

    /* renamed from: l */
    public final float m92848l() {
        return m92852p();
    }

    /* renamed from: m */
    public final float m92849m() {
        return this._position.mo12771a();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: n */
    public final boolean m92850n() {
        return ((Boolean) this._refreshing.getValue()).booleanValue();
    }

    /* renamed from: o */
    public final float m92851o() {
        return this._refreshingOffset.mo12771a();
    }

    /* renamed from: p */
    public final float m92852p() {
        return this._threshold.mo12771a();
    }

    /* renamed from: q */
    public final float m92853q(float pullDelta) {
        if (m92850n()) {
            return 0.0f;
        }
        float fM123968f = C41123b.m123968f(m92844h() + pullDelta, 0.0f);
        float fM92844h = fM123968f - m92844h();
        m92855s(fM123968f);
        m92859w(m92842f());
        return fM92844h;
    }

    /* renamed from: r */
    public final float m92854r(float velocity) {
        if (m92847k()) {
            return 0.0f;
        }
        if (m92843g() > m92848l()) {
            this.onRefreshState.getValue().invoke();
        }
        m92841e(0.0f);
        if (m92844h() == 0.0f || velocity < 0.0f) {
            velocity = 0.0f;
        }
        m92855s(0.0f);
        return velocity;
    }

    /* renamed from: s */
    public final void m92855s(float f14) {
        this.distancePulled.mo12772k(f14);
    }

    /* renamed from: t */
    public final void m92856t(boolean refreshing) {
        if (m92850n() != refreshing) {
            m92860x(refreshing);
            m92855s(0.0f);
            m92841e(refreshing ? m92851o() : 0.0f);
        }
    }

    /* renamed from: u */
    public final void m92857u(float refreshingOffset) {
        if (m92851o() == refreshingOffset) {
            return;
        }
        m92861y(refreshingOffset);
        if (m92847k()) {
            m92841e(refreshingOffset);
        }
    }

    /* renamed from: v */
    public final void m92858v(float threshold) {
        m92862z(threshold);
    }

    /* renamed from: w */
    public final void m92859w(float f14) {
        this._position.mo12772k(f14);
    }

    /* renamed from: x */
    public final void m92860x(boolean z14) {
        this._refreshing.setValue(Boolean.valueOf(z14));
    }

    /* renamed from: y */
    public final void m92861y(float f14) {
        this._refreshingOffset.mo12772k(f14);
    }

    /* renamed from: z */
    public final void m92862z(float f14) {
        this._threshold.mo12772k(f14);
    }
}
