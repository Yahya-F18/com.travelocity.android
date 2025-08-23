package androidx.compose.p019ui.input.nestedscroll;

import androidx.compose.p019ui.Modifier;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;
import p165d1.C21061g;
import p501p1.C59286m1;
import p501p1.InterfaceC59283l1;
import xv3.InterfaceC84103o0;

/* compiled from: NestedScrollNode.kt */
@Metadata(m122959d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0012\n\u0002\u0010\u0000\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B\u0019\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\"\u0010\u000f\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000bH\u0016ø\u0001\u0000¢\u0006\u0004\b\r\u0010\u000eJ*\u0010\u0013\u001a\u00020\t2\u0006\u0010\u0010\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000bH\u0016ø\u0001\u0000¢\u0006\u0004\b\u0011\u0010\u0012J\u001b\u0010\u0017\u001a\u00020\u00142\u0006\u0010\n\u001a\u00020\u0014H\u0096@ø\u0001\u0000¢\u0006\u0004\b\u0015\u0010\u0016J#\u0010\u001a\u001a\u00020\u00142\u0006\u0010\u0010\u001a\u00020\u00142\u0006\u0010\n\u001a\u00020\u0014H\u0096@ø\u0001\u0000¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001c\u001a\u00020\u001bH\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001e\u001a\u00020\u001bH\u0016¢\u0006\u0004\b\u001e\u0010\u001dJ!\u0010\u001f\u001a\u00020\u001b2\u0006\u0010\u0004\u001a\u00020\u00022\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0000¢\u0006\u0004\b\u001f\u0010\bJ\u0019\u0010!\u001a\u00020\u001b2\b\u0010 \u001a\u0004\u0018\u00010\u0005H\u0002¢\u0006\u0004\b!\u0010\"J\u000f\u0010#\u001a\u00020\u001bH\u0002¢\u0006\u0004\b#\u0010\u001dJ\u000f\u0010$\u001a\u00020\u001bH\u0002¢\u0006\u0004\b$\u0010\u001dR\"\u0010\u0004\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*R\u0016\u0010-\u001a\u00020\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b+\u0010,R\u001a\u00103\u001a\u00020.8\u0016X\u0096D¢\u0006\f\n\u0004\b/\u00100\u001a\u0004\b1\u00102R\u0016\u00106\u001a\u0004\u0018\u00010\u00008@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b4\u00105R\u0016\u00108\u001a\u0004\u0018\u00010\u00028BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b7\u0010(R\u0014\u0010<\u001a\u0002098BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b:\u0010;\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006="}, m122960d2 = {"Landroidx/compose/ui/input/nestedscroll/d;", "Lp1/l1;", "Landroidx/compose/ui/input/nestedscroll/a;", "Landroidx/compose/ui/Modifier$a;", "connection", "Landroidx/compose/ui/input/nestedscroll/b;", "dispatcher", "<init>", "(Landroidx/compose/ui/input/nestedscroll/a;Landroidx/compose/ui/input/nestedscroll/b;)V", "Ld1/g;", "available", "Landroidx/compose/ui/input/nestedscroll/f;", "source", "onPreScroll-OzD1aCk", "(JI)J", "onPreScroll", "consumed", "onPostScroll-DzOQY0M", "(JJI)J", "onPostScroll", "Ll2/y;", "onPreFling-QWom1Mo", "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "onPreFling", "onPostFling-RZ2iAVY", "(JJLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "onPostFling", "", "onAttach", "()V", "onDetach", "O1", "newDispatcher", "M1", "(Landroidx/compose/ui/input/nestedscroll/b;)V", "N1", "L1", "d", "Landroidx/compose/ui/input/nestedscroll/a;", "getConnection", "()Landroidx/compose/ui/input/nestedscroll/a;", "setConnection", "(Landroidx/compose/ui/input/nestedscroll/a;)V", "e", "Landroidx/compose/ui/input/nestedscroll/b;", "resolvedDispatcher", "", PhoneLaunchActivity.TAG, "Ljava/lang/Object;", "B0", "()Ljava/lang/Object;", "traverseKey", "K1", "()Landroidx/compose/ui/input/nestedscroll/d;", "parentNestedScrollNode", "J1", "parentConnection", "Lxv3/o0;", "I1", "()Lxv3/o0;", "nestedCoroutineScope", "ui_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: androidx.compose.ui.input.nestedscroll.d */
/* loaded from: classes.dex */
public final class C3264d extends Modifier.AbstractC3066a implements InterfaceC59283l1, InterfaceC3261a {

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public InterfaceC3261a connection;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public C3262b resolvedDispatcher;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final Object traverseKey;

    /* compiled from: NestedScrollNode.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    @DebugMetadata(m123674c = "androidx.compose.ui.input.nestedscroll.NestedScrollNode", m123675f = "NestedScrollNode.kt", m123676l = {104, 105}, m123677m = "onPostFling-RZ2iAVY")
    /* renamed from: androidx.compose.ui.input.nestedscroll.d$a */
    public static final class a extends ContinuationImpl {

        /* renamed from: d */
        public Object f18670d;

        /* renamed from: e */
        public long f18671e;

        /* renamed from: f */
        public long f18672f;

        /* renamed from: g */
        public /* synthetic */ Object f18673g;

        /* renamed from: i */
        public int f18675i;

        public a(Continuation<? super a> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f18673g = obj;
            this.f18675i |= Integer.MIN_VALUE;
            return C3264d.this.mo279717onPostFlingRZ2iAVY(0L, 0L, this);
        }
    }

    /* compiled from: NestedScrollNode.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    @DebugMetadata(m123674c = "androidx.compose.ui.input.nestedscroll.NestedScrollNode", m123675f = "NestedScrollNode.kt", m123676l = {97, 98}, m123677m = "onPreFling-QWom1Mo")
    /* renamed from: androidx.compose.ui.input.nestedscroll.d$b */
    public static final class b extends ContinuationImpl {

        /* renamed from: d */
        public Object f18676d;

        /* renamed from: e */
        public long f18677e;

        /* renamed from: f */
        public /* synthetic */ Object f18678f;

        /* renamed from: h */
        public int f18680h;

        public b(Continuation<? super b> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f18678f = obj;
            this.f18680h |= Integer.MIN_VALUE;
            return C3264d.this.mo279761onPreFlingQWom1Mo(0L, this);
        }
    }

    /* compiled from: NestedScrollNode.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"Lxv3/o0;", "g", "()Lxv3/o0;"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.ui.input.nestedscroll.d$c */
    public static final class c extends Lambda implements Function0<InterfaceC84103o0> {
        public c() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        /* renamed from: g, reason: merged with bridge method [inline-methods] */
        public final InterfaceC84103o0 invoke() {
            return C3264d.this.m13852I1();
        }
    }

    public C3264d(@NotNull InterfaceC3261a interfaceC3261a, C3262b c3262b) {
        this.connection = interfaceC3261a;
        this.resolvedDispatcher = c3262b == null ? new C3262b() : c3262b;
        this.traverseKey = "androidx.compose.ui.input.nestedscroll.NestedScrollNode";
    }

    @Override // p501p1.InterfaceC59283l1
    @NotNull
    /* renamed from: B0, reason: from getter */
    public Object getTraverseKey() {
        return this.traverseKey;
    }

    /* renamed from: I1 */
    public final InterfaceC84103o0 m13852I1() {
        InterfaceC84103o0 interfaceC84103o0M13852I1;
        C3264d c3264dM13854K1 = m13854K1();
        if (c3264dM13854K1 != null && (interfaceC84103o0M13852I1 = c3264dM13854K1.m13852I1()) != null) {
            return interfaceC84103o0M13852I1;
        }
        InterfaceC84103o0 interfaceC84103o0M13844h = this.resolvedDispatcher.getScope();
        if (interfaceC84103o0M13844h != null) {
            return interfaceC84103o0M13844h;
        }
        throw new IllegalStateException("in order to access nested coroutine scope you need to attach dispatcher to the `Modifier.nestedScroll` first.");
    }

    /* renamed from: J1 */
    public final InterfaceC3261a m13853J1() {
        if (getIsAttached()) {
            return m13854K1();
        }
        return null;
    }

    /* renamed from: K1 */
    public final C3264d m13854K1() {
        if (getIsAttached()) {
            return (C3264d) C59286m1.m185367b(this);
        }
        return null;
    }

    /* renamed from: L1 */
    public final void m13855L1() {
        if (this.resolvedDispatcher.getNestedScrollNode() == this) {
            this.resolvedDispatcher.m13846j(null);
        }
    }

    /* renamed from: M1 */
    public final void m13856M1(C3262b newDispatcher) {
        m13855L1();
        if (newDispatcher == null) {
            this.resolvedDispatcher = new C3262b();
        } else if (!Intrinsics.m123810e(newDispatcher, this.resolvedDispatcher)) {
            this.resolvedDispatcher = newDispatcher;
        }
        if (getIsAttached()) {
            m13857N1();
        }
    }

    /* renamed from: N1 */
    public final void m13857N1() {
        this.resolvedDispatcher.m13846j(this);
        this.resolvedDispatcher.m13845i(new c());
        this.resolvedDispatcher.m13847k(getCoroutineScope());
    }

    /* renamed from: O1 */
    public final void m13858O1(@NotNull InterfaceC3261a connection, C3262b dispatcher) {
        this.connection = connection;
        m13856M1(dispatcher);
    }

    @Override // androidx.compose.p019ui.Modifier.AbstractC3066a
    public void onAttach() {
        m13857N1();
    }

    @Override // androidx.compose.p019ui.Modifier.AbstractC3066a
    public void onDetach() {
        m13855L1();
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0016  */
    @Override // androidx.compose.p019ui.input.nestedscroll.InterfaceC3261a
    /* renamed from: onPostFling-RZ2iAVY */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object mo279717onPostFlingRZ2iAVY(long r12, long r14, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super p396l2.C42776y> r16) {
        /*
            r11 = this;
            r0 = r16
            boolean r1 = r0 instanceof androidx.compose.p019ui.input.nestedscroll.C3264d.a
            if (r1 == 0) goto L16
            r1 = r0
            androidx.compose.ui.input.nestedscroll.d$a r1 = (androidx.compose.p019ui.input.nestedscroll.C3264d.a) r1
            int r2 = r1.f18675i
            r3 = -2147483648(0xffffffff80000000, float:-0.0)
            r4 = r2 & r3
            if (r4 == 0) goto L16
            int r2 = r2 - r3
            r1.f18675i = r2
        L14:
            r7 = r1
            goto L1c
        L16:
            androidx.compose.ui.input.nestedscroll.d$a r1 = new androidx.compose.ui.input.nestedscroll.d$a
            r1.<init>(r0)
            goto L14
        L1c:
            java.lang.Object r0 = r7.f18673g
            java.lang.Object r1 = du3.C23268a.m68194g()
            int r2 = r7.f18675i
            r8 = 2
            r3 = 1
            if (r2 == 0) goto L4a
            if (r2 == r3) goto L3a
            if (r2 != r8) goto L32
            long r11 = r7.f18671e
            kotlin.ResultKt.m122984b(r0)
            goto L87
        L32:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
            r11.<init>(r12)
            throw r11
        L3a:
            long r11 = r7.f18672f
            long r2 = r7.f18671e
            java.lang.Object r13 = r7.f18670d
            androidx.compose.ui.input.nestedscroll.d r13 = (androidx.compose.p019ui.input.nestedscroll.C3264d) r13
            kotlin.ResultKt.m122984b(r0)
            r9 = r11
            r11 = r13
            r12 = r2
            r2 = r9
            goto L61
        L4a:
            kotlin.ResultKt.m122984b(r0)
            androidx.compose.ui.input.nestedscroll.a r2 = r11.connection
            r7.f18670d = r11
            r7.f18671e = r12
            r7.f18672f = r14
            r7.f18675i = r3
            r3 = r12
            r5 = r14
            java.lang.Object r0 = r2.mo279717onPostFlingRZ2iAVY(r3, r5, r7)
            if (r0 != r1) goto L60
            goto L85
        L60:
            r2 = r14
        L61:
            l2.y r0 = (p396l2.C42776y) r0
            long r4 = r0.getPackedValue()
            androidx.compose.ui.input.nestedscroll.a r11 = r11.m13853J1()
            if (r11 == 0) goto L8f
            long r12 = p396l2.C42776y.m134904l(r12, r4)
            long r2 = p396l2.C42776y.m134903k(r2, r4)
            r0 = 0
            r7.f18670d = r0
            r7.f18671e = r4
            r7.f18675i = r8
            r14 = r2
            r16 = r7
            java.lang.Object r0 = r11.mo279717onPostFlingRZ2iAVY(r12, r14, r16)
            if (r0 != r1) goto L86
        L85:
            return r1
        L86:
            r11 = r4
        L87:
            l2.y r0 = (p396l2.C42776y) r0
            long r0 = r0.getPackedValue()
            r4 = r11
            goto L95
        L8f:
            l2.y$a r11 = p396l2.C42776y.INSTANCE
            long r0 = r11.m134908a()
        L95:
            long r11 = p396l2.C42776y.m134904l(r4, r0)
            l2.y r11 = p396l2.C42776y.m134894b(r11)
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.p019ui.input.nestedscroll.C3264d.mo279717onPostFlingRZ2iAVY(long, long, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // androidx.compose.p019ui.input.nestedscroll.InterfaceC3261a
    /* renamed from: onPostScroll-DzOQY0M */
    public long mo279718onPostScrollDzOQY0M(long consumed, long available, int source) {
        long jMo279718onPostScrollDzOQY0M = this.connection.mo279718onPostScrollDzOQY0M(consumed, available, source);
        InterfaceC3261a interfaceC3261aM13853J1 = m13853J1();
        return C21061g.m61901r(jMo279718onPostScrollDzOQY0M, interfaceC3261aM13853J1 != null ? interfaceC3261aM13853J1.mo279718onPostScrollDzOQY0M(C21061g.m61901r(consumed, jMo279718onPostScrollDzOQY0M), C21061g.m61900q(available, jMo279718onPostScrollDzOQY0M), source) : C21061g.INSTANCE.m61908c());
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x0053, code lost:
    
        if (r11 == r1) goto L26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0079, code lost:
    
        if (r11 != r1) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x007b, code lost:
    
        return r1;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // androidx.compose.p019ui.input.nestedscroll.InterfaceC3261a
    /* renamed from: onPreFling-QWom1Mo */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object mo279761onPreFlingQWom1Mo(long r9, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super p396l2.C42776y> r11) {
        /*
            r8 = this;
            boolean r0 = r11 instanceof androidx.compose.p019ui.input.nestedscroll.C3264d.b
            if (r0 == 0) goto L13
            r0 = r11
            androidx.compose.ui.input.nestedscroll.d$b r0 = (androidx.compose.p019ui.input.nestedscroll.C3264d.b) r0
            int r1 = r0.f18680h
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f18680h = r1
            goto L18
        L13:
            androidx.compose.ui.input.nestedscroll.d$b r0 = new androidx.compose.ui.input.nestedscroll.d$b
            r0.<init>(r11)
        L18:
            java.lang.Object r11 = r0.f18678f
            java.lang.Object r1 = du3.C23268a.m68194g()
            int r2 = r0.f18680h
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L40
            if (r2 == r4) goto L36
            if (r2 != r3) goto L2e
            long r8 = r0.f18677e
            kotlin.ResultKt.m122984b(r11)
            goto L7c
        L2e:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L36:
            long r9 = r0.f18677e
            java.lang.Object r8 = r0.f18676d
            androidx.compose.ui.input.nestedscroll.d r8 = (androidx.compose.p019ui.input.nestedscroll.C3264d) r8
            kotlin.ResultKt.m122984b(r11)
            goto L56
        L40:
            kotlin.ResultKt.m122984b(r11)
            androidx.compose.ui.input.nestedscroll.a r11 = r8.m13853J1()
            if (r11 == 0) goto L61
            r0.f18676d = r8
            r0.f18677e = r9
            r0.f18680h = r4
            java.lang.Object r11 = r11.mo279761onPreFlingQWom1Mo(r9, r0)
            if (r11 != r1) goto L56
            goto L7b
        L56:
            l2.y r11 = (p396l2.C42776y) r11
            long r4 = r11.getPackedValue()
        L5c:
            r6 = r9
            r10 = r8
            r8 = r4
            r4 = r6
            goto L68
        L61:
            l2.y$a r11 = p396l2.C42776y.INSTANCE
            long r4 = r11.m134908a()
            goto L5c
        L68:
            androidx.compose.ui.input.nestedscroll.a r10 = r10.connection
            long r4 = p396l2.C42776y.m134903k(r4, r8)
            r11 = 0
            r0.f18676d = r11
            r0.f18677e = r8
            r0.f18680h = r3
            java.lang.Object r11 = r10.mo279761onPreFlingQWom1Mo(r4, r0)
            if (r11 != r1) goto L7c
        L7b:
            return r1
        L7c:
            l2.y r11 = (p396l2.C42776y) r11
            long r10 = r11.getPackedValue()
            long r8 = p396l2.C42776y.m134904l(r8, r10)
            l2.y r8 = p396l2.C42776y.m134894b(r8)
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.p019ui.input.nestedscroll.C3264d.mo279761onPreFlingQWom1Mo(long, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // androidx.compose.p019ui.input.nestedscroll.InterfaceC3261a
    /* renamed from: onPreScroll-OzD1aCk */
    public long mo279749onPreScrollOzD1aCk(long available, int source) {
        InterfaceC3261a interfaceC3261aM13853J1 = m13853J1();
        long jMo279749onPreScrollOzD1aCk = interfaceC3261aM13853J1 != null ? interfaceC3261aM13853J1.mo279749onPreScrollOzD1aCk(available, source) : C21061g.INSTANCE.m61908c();
        return C21061g.m61901r(jMo279749onPreScrollOzD1aCk, this.connection.mo279749onPreScrollOzD1aCk(C21061g.m61900q(available, jMo279749onPreScrollOzD1aCk), source));
    }
}
