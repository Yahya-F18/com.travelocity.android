package androidx.compose.foundation.gestures;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import io.ably.lib.transport.Defaults;
import iw3.C35705g;
import iw3.InterfaceC35699a;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import p396l2.InterfaceC42755d;

/* compiled from: TapGestureDetector.kt */
@Metadata(m122959d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\b\u0000\u0018\u00002\u00020\u00012\u00020\u0002B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\b\u001a\u00020\u0007*\u00020\u0006H\u0097\u0001ø\u0001\u0000¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\u000b\u001a\u00020\u0007*\u00020\nH\u0097\u0001ø\u0001\u0000¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\r\u001a\u00020\u0006*\u00020\nH\u0097\u0001ø\u0001\u0000¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0010\u001a\u00020\u0006*\u00020\u000fH\u0097\u0001ø\u0001\u0001ø\u0001\u0000¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0012\u001a\u00020\u0006*\u00020\u0007H\u0097\u0001ø\u0001\u0001ø\u0001\u0000¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0016\u001a\u00020\u0015*\u00020\u0014H\u0097\u0001ø\u0001\u0000¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u0018\u001a\u00020\u000f*\u00020\u0006H\u0097\u0001ø\u0001\u0000¢\u0006\u0004\b\u0018\u0010\u0011J\u0017\u0010\u0019\u001a\u00020\u000f*\u00020\nH\u0097\u0001ø\u0001\u0000¢\u0006\u0004\b\u0019\u0010\u000eJ\u0017\u0010\u001a\u001a\u00020\u0014*\u00020\u0015H\u0097\u0001ø\u0001\u0000¢\u0006\u0004\b\u001a\u0010\u0017J\u0017\u0010\u001b\u001a\u00020\n*\u00020\u0006H\u0097\u0001ø\u0001\u0000¢\u0006\u0004\b\u001b\u0010\u001cJ\u001a\u0010\u001d\u001a\u00020\n*\u00020\u000fH\u0097\u0001ø\u0001\u0001ø\u0001\u0000¢\u0006\u0004\b\u001d\u0010\u001cJ\r\u0010\u001f\u001a\u00020\u001e¢\u0006\u0004\b\u001f\u0010 J\r\u0010!\u001a\u00020\u001e¢\u0006\u0004\b!\u0010 J\u0010\u0010\"\u001a\u00020\u001eH\u0086@¢\u0006\u0004\b\"\u0010#J\u0010\u0010$\u001a\u00020\u001eH\u0096@¢\u0006\u0004\b$\u0010#J\u0010\u0010&\u001a\u00020%H\u0096@¢\u0006\u0004\b&\u0010#R\u0016\u0010)\u001a\u00020%8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b'\u0010(R\u0016\u0010+\u001a\u00020%8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b*\u0010(R\u0014\u0010/\u001a\u00020,8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010.R\u0014\u0010\u0003\u001a\u00020\u000f8\u0016X\u0097\u0005¢\u0006\u0006\u001a\u0004\b0\u00101R\u0014\u00103\u001a\u00020\u000f8\u0016X\u0097\u0005¢\u0006\u0006\u001a\u0004\b2\u00101\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u00064"}, m122960d2 = {"Landroidx/compose/foundation/gestures/e0;", "Landroidx/compose/foundation/gestures/d0;", "Ll2/d;", "density", "<init>", "(Ll2/d;)V", "Ll2/h;", "", "S0", "(F)I", "Ll2/v;", "B1", "(J)I", "o", "(J)F", "", "x", "(F)F", "w", "(I)F", "Ld1/m;", "Ll2/k;", "n", "(J)J", "w1", "X0", "A", "B", "(F)J", "q", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()V", "r", Defaults.ABLY_VERSION_PARAM, "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "k1", "", "U0", "e", "Z", "isReleased", PhoneLaunchActivity.TAG, "isCanceled", "Liw3/a;", "g", "Liw3/a;", "mutex", "getDensity", "()F", "t1", "fontScale", "foundation_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: androidx.compose.foundation.gestures.e0 */
/* loaded from: classes.dex */
public final class C1910e0 implements InterfaceC1908d0, InterfaceC42755d {

    /* renamed from: d */
    public final /* synthetic */ InterfaceC42755d f9283d;

    /* renamed from: e, reason: from kotlin metadata */
    public boolean isReleased;

    /* renamed from: f, reason: from kotlin metadata */
    public boolean isCanceled;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC35699a mutex = C35705g.m106816a(false);

    /* compiled from: TapGestureDetector.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    @DebugMetadata(m123674c = "androidx.compose.foundation.gestures.PressGestureScopeImpl", m123675f = "TapGestureDetector.kt", m123676l = {363}, m123677m = "awaitRelease")
    /* renamed from: androidx.compose.foundation.gestures.e0$a */
    public static final class a extends ContinuationImpl {

        /* renamed from: d */
        public /* synthetic */ Object f9287d;

        /* renamed from: f */
        public int f9289f;

        public a(Continuation<? super a> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f9287d = obj;
            this.f9289f |= Integer.MIN_VALUE;
            return C1910e0.this.mo6864k1(this);
        }
    }

    /* compiled from: TapGestureDetector.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    @DebugMetadata(m123674c = "androidx.compose.foundation.gestures.PressGestureScopeImpl", m123675f = "TapGestureDetector.kt", m123676l = {357}, m123677m = "reset")
    /* renamed from: androidx.compose.foundation.gestures.e0$b */
    public static final class b extends ContinuationImpl {

        /* renamed from: d */
        public Object f9290d;

        /* renamed from: e */
        public /* synthetic */ Object f9291e;

        /* renamed from: g */
        public int f9293g;

        public b(Continuation<? super b> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f9291e = obj;
            this.f9293g |= Integer.MIN_VALUE;
            return C1910e0.this.m6868v(this);
        }
    }

    /* compiled from: TapGestureDetector.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    @DebugMetadata(m123674c = "androidx.compose.foundation.gestures.PressGestureScopeImpl", m123675f = "TapGestureDetector.kt", m123676l = {370}, m123677m = "tryAwaitRelease")
    /* renamed from: androidx.compose.foundation.gestures.e0$c */
    public static final class c extends ContinuationImpl {

        /* renamed from: d */
        public Object f9294d;

        /* renamed from: e */
        public /* synthetic */ Object f9295e;

        /* renamed from: g */
        public int f9297g;

        public c(Continuation<? super c> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f9295e = obj;
            this.f9297g |= Integer.MIN_VALUE;
            return C1910e0.this.mo6863U0(this);
        }
    }

    public C1910e0(@NotNull InterfaceC42755d interfaceC42755d) {
        this.f9283d = interfaceC42755d;
    }

    @Override // p396l2.InterfaceC42755d
    /* renamed from: A */
    public long mo6753A(long j14) {
        return this.f9283d.mo6753A(j14);
    }

    @Override // p396l2.InterfaceC42763l
    /* renamed from: B */
    public long mo6754B(float f14) {
        return this.f9283d.mo6754B(f14);
    }

    @Override // p396l2.InterfaceC42755d
    /* renamed from: B1 */
    public int mo6755B1(long j14) {
        return this.f9283d.mo6755B1(j14);
    }

    @Override // p396l2.InterfaceC42755d
    /* renamed from: S0 */
    public int mo6757S0(float f14) {
        return this.f9283d.mo6757S0(f14);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // androidx.compose.foundation.gestures.InterfaceC1908d0
    /* renamed from: U0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object mo6863U0(@org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super java.lang.Boolean> r6) {
        /*
            r5 = this;
            boolean r0 = r6 instanceof androidx.compose.foundation.gestures.C1910e0.c
            if (r0 == 0) goto L13
            r0 = r6
            androidx.compose.foundation.gestures.e0$c r0 = (androidx.compose.foundation.gestures.C1910e0.c) r0
            int r1 = r0.f9297g
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f9297g = r1
            goto L18
        L13:
            androidx.compose.foundation.gestures.e0$c r0 = new androidx.compose.foundation.gestures.e0$c
            r0.<init>(r6)
        L18:
            java.lang.Object r6 = r0.f9295e
            java.lang.Object r1 = du3.C23268a.m68194g()
            int r2 = r0.f9297g
            r3 = 0
            r4 = 1
            if (r2 == 0) goto L36
            if (r2 != r4) goto L2e
            java.lang.Object r5 = r0.f9294d
            androidx.compose.foundation.gestures.e0 r5 = (androidx.compose.foundation.gestures.C1910e0) r5
            kotlin.ResultKt.m122984b(r6)
            goto L4e
        L2e:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L36:
            kotlin.ResultKt.m122984b(r6)
            boolean r6 = r5.isReleased
            if (r6 != 0) goto L53
            boolean r6 = r5.isCanceled
            if (r6 != 0) goto L53
            iw3.a r6 = r5.mutex
            r0.f9294d = r5
            r0.f9297g = r4
            java.lang.Object r6 = iw3.InterfaceC35699a.a.m106787a(r6, r3, r0, r4, r3)
            if (r6 != r1) goto L4e
            return r1
        L4e:
            iw3.a r6 = r5.mutex
            iw3.InterfaceC35699a.a.m106789c(r6, r3, r4, r3)
        L53:
            boolean r5 = r5.isReleased
            java.lang.Boolean r5 = kotlin.coroutines.jvm.internal.Boxing.m123669a(r5)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.gestures.C1910e0.mo6863U0(kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // p396l2.InterfaceC42755d
    /* renamed from: X0 */
    public float mo6758X0(long j14) {
        return this.f9283d.mo6758X0(j14);
    }

    /* renamed from: a */
    public final void m6866a() {
        this.isCanceled = true;
        InterfaceC35699a.a.m106789c(this.mutex, null, 1, null);
    }

    @Override // p396l2.InterfaceC42755d
    public float getDensity() {
        return this.f9283d.getDensity();
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // androidx.compose.foundation.gestures.InterfaceC1908d0
    /* renamed from: k1 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object mo6864k1(@org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super kotlin.Unit> r5) {
        /*
            r4 = this;
            boolean r0 = r5 instanceof androidx.compose.foundation.gestures.C1910e0.a
            if (r0 == 0) goto L13
            r0 = r5
            androidx.compose.foundation.gestures.e0$a r0 = (androidx.compose.foundation.gestures.C1910e0.a) r0
            int r1 = r0.f9289f
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f9289f = r1
            goto L18
        L13:
            androidx.compose.foundation.gestures.e0$a r0 = new androidx.compose.foundation.gestures.e0$a
            r0.<init>(r5)
        L18:
            java.lang.Object r5 = r0.f9287d
            java.lang.Object r1 = du3.C23268a.m68194g()
            int r2 = r0.f9289f
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            kotlin.ResultKt.m122984b(r5)
            goto L3d
        L29:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L31:
            kotlin.ResultKt.m122984b(r5)
            r0.f9289f = r3
            java.lang.Object r5 = r4.mo6863U0(r0)
            if (r5 != r1) goto L3d
            return r1
        L3d:
            java.lang.Boolean r5 = (java.lang.Boolean) r5
            boolean r4 = r5.booleanValue()
            if (r4 == 0) goto L48
            kotlin.Unit r4 = kotlin.Unit.f159932a
            return r4
        L48:
            androidx.compose.foundation.gestures.GestureCancellationException r4 = new androidx.compose.foundation.gestures.GestureCancellationException
            java.lang.String r5 = "The press gesture was canceled."
            r4.<init>(r5)
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.gestures.C1910e0.mo6864k1(kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // p396l2.InterfaceC42755d
    /* renamed from: n */
    public long mo6760n(long j14) {
        return this.f9283d.mo6760n(j14);
    }

    @Override // p396l2.InterfaceC42763l
    /* renamed from: o */
    public float mo6761o(long j14) {
        return this.f9283d.mo6761o(j14);
    }

    @Override // p396l2.InterfaceC42755d
    /* renamed from: q */
    public long mo6762q(float f14) {
        return this.f9283d.mo6762q(f14);
    }

    /* renamed from: r */
    public final void m6867r() {
        this.isReleased = true;
        InterfaceC35699a.a.m106789c(this.mutex, null, 1, null);
    }

    @Override // p396l2.InterfaceC42763l
    /* renamed from: t1 */
    public float getFontScale() {
        return this.f9283d.getFontScale();
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* renamed from: v */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object m6868v(@org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super kotlin.Unit> r5) {
        /*
            r4 = this;
            boolean r0 = r5 instanceof androidx.compose.foundation.gestures.C1910e0.b
            if (r0 == 0) goto L13
            r0 = r5
            androidx.compose.foundation.gestures.e0$b r0 = (androidx.compose.foundation.gestures.C1910e0.b) r0
            int r1 = r0.f9293g
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f9293g = r1
            goto L18
        L13:
            androidx.compose.foundation.gestures.e0$b r0 = new androidx.compose.foundation.gestures.e0$b
            r0.<init>(r5)
        L18:
            java.lang.Object r5 = r0.f9291e
            java.lang.Object r1 = du3.C23268a.m68194g()
            int r2 = r0.f9293g
            r3 = 1
            if (r2 == 0) goto L35
            if (r2 != r3) goto L2d
            java.lang.Object r4 = r0.f9290d
            androidx.compose.foundation.gestures.e0 r4 = (androidx.compose.foundation.gestures.C1910e0) r4
            kotlin.ResultKt.m122984b(r5)
            goto L46
        L2d:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L35:
            kotlin.ResultKt.m122984b(r5)
            iw3.a r5 = r4.mutex
            r0.f9290d = r4
            r0.f9293g = r3
            r2 = 0
            java.lang.Object r5 = iw3.InterfaceC35699a.a.m106787a(r5, r2, r0, r3, r2)
            if (r5 != r1) goto L46
            return r1
        L46:
            r5 = 0
            r4.isReleased = r5
            r4.isCanceled = r5
            kotlin.Unit r4 = kotlin.Unit.f159932a
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.gestures.C1910e0.m6868v(kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // p396l2.InterfaceC42755d
    /* renamed from: w */
    public float mo6764w(int i14) {
        return this.f9283d.mo6764w(i14);
    }

    @Override // p396l2.InterfaceC42755d
    /* renamed from: w1 */
    public float mo6765w1(float f14) {
        return this.f9283d.mo6765w1(f14);
    }

    @Override // p396l2.InterfaceC42755d
    /* renamed from: x */
    public float mo6766x(float f14) {
        return this.f9283d.mo6766x(f14);
    }
}
