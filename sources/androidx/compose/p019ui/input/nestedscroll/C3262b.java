package androidx.compose.p019ui.input.nestedscroll;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalState;
import com.onetrust.otpublishers.headless.Public.OTUIDisplayReason.OTUIDisplayReasonCode;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;
import p165d1.C21061g;
import xv3.InterfaceC84103o0;

/* compiled from: NestedScrollModifier.kt */
@Metadata(m122959d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J \u0010\b\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006ø\u0001\u0000¢\u0006\u0004\b\b\u0010\tJ(\u0010\u000b\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006ø\u0001\u0000¢\u0006\u0004\b\u000b\u0010\fJ\u001b\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\rH\u0086@ø\u0001\u0000¢\u0006\u0004\b\u000e\u0010\u000fJ#\u0010\u0010\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\rH\u0086@ø\u0001\u0000¢\u0006\u0004\b\u0010\u0010\u0011R$\u0010\u0018\u001a\u0004\u0018\u00010\u00128\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R*\u0010 \u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001a0\u00198\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR$\u0010&\u001a\u0004\u0018\u00010\u001a8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010!\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%R\u0011\u0010(\u001a\u00020\u001a8F¢\u0006\u0006\u001a\u0004\b'\u0010#R\u0016\u0010,\u001a\u0004\u0018\u00010)8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b*\u0010+\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006-"}, m122960d2 = {"Landroidx/compose/ui/input/nestedscroll/b;", "", "<init>", "()V", "Ld1/g;", "available", "Landroidx/compose/ui/input/nestedscroll/f;", "source", "d", "(JI)J", "consumed", "b", "(JJI)J", "Ll2/y;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(JJLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroidx/compose/ui/input/nestedscroll/d;", "Landroidx/compose/ui/input/nestedscroll/d;", PhoneLaunchActivity.TAG, "()Landroidx/compose/ui/input/nestedscroll/d;", "j", "(Landroidx/compose/ui/input/nestedscroll/d;)V", "nestedScrollNode", "Lkotlin/Function0;", "Lxv3/o0;", "Lkotlin/jvm/functions/Function0;", "getCalculateNestedScrollScope$ui_release", "()Lkotlin/jvm/functions/Function0;", "i", "(Lkotlin/jvm/functions/Function0;)V", "calculateNestedScrollScope", "Lxv3/o0;", "h", "()Lxv3/o0;", "k", "(Lxv3/o0;)V", "scope", "e", "coroutineScope", "Landroidx/compose/ui/input/nestedscroll/a;", "g", "()Landroidx/compose/ui/input/nestedscroll/a;", LocalState.JSON_PROPERTY_PARENT, "ui_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: androidx.compose.ui.input.nestedscroll.b */
/* loaded from: classes.dex */
public final class C3262b {

    /* renamed from: a, reason: from kotlin metadata */
    public C3264d nestedScrollNode;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public Function0<? extends InterfaceC84103o0> calculateNestedScrollScope = new a();

    /* renamed from: c, reason: from kotlin metadata */
    public InterfaceC84103o0 scope;

    /* compiled from: NestedScrollModifier.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"Lxv3/o0;", "g", "()Lxv3/o0;"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.ui.input.nestedscroll.b$a */
    public static final class a extends Lambda implements Function0<InterfaceC84103o0> {
        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* renamed from: g, reason: merged with bridge method [inline-methods] */
        public final InterfaceC84103o0 invoke() {
            return C3262b.this.getScope();
        }
    }

    /* compiled from: NestedScrollModifier.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    @DebugMetadata(m123674c = "androidx.compose.ui.input.nestedscroll.NestedScrollDispatcher", m123675f = "NestedScrollModifier.kt", m123676l = {218}, m123677m = "dispatchPostFling-RZ2iAVY")
    /* renamed from: androidx.compose.ui.input.nestedscroll.b$b */
    public static final class b extends ContinuationImpl {

        /* renamed from: d */
        public /* synthetic */ Object f18661d;

        /* renamed from: f */
        public int f18663f;

        public b(Continuation<? super b> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f18661d = obj;
            this.f18663f |= Integer.MIN_VALUE;
            return C3262b.this.m13837a(0L, 0L, this);
        }
    }

    /* compiled from: NestedScrollModifier.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    @DebugMetadata(m123674c = "androidx.compose.ui.input.nestedscroll.NestedScrollDispatcher", m123675f = "NestedScrollModifier.kt", m123676l = {OTUIDisplayReasonCode.UIShownCode.PC_SHOWN_RE_CONSENT_EXPIRED}, m123677m = "dispatchPreFling-QWom1Mo")
    /* renamed from: androidx.compose.ui.input.nestedscroll.b$c */
    public static final class c extends ContinuationImpl {

        /* renamed from: d */
        public /* synthetic */ Object f18664d;

        /* renamed from: f */
        public int f18666f;

        public c(Continuation<? super c> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f18664d = obj;
            this.f18666f |= Integer.MIN_VALUE;
            return C3262b.this.m13839c(0L, this);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object m13837a(long r5, long r7, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super p396l2.C42776y> r9) {
        /*
            r4 = this;
            boolean r0 = r9 instanceof androidx.compose.p019ui.input.nestedscroll.C3262b.b
            if (r0 == 0) goto L14
            r0 = r9
            androidx.compose.ui.input.nestedscroll.b$b r0 = (androidx.compose.p019ui.input.nestedscroll.C3262b.b) r0
            int r1 = r0.f18663f
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L14
            int r1 = r1 - r2
            r0.f18663f = r1
        L12:
            r9 = r0
            goto L1a
        L14:
            androidx.compose.ui.input.nestedscroll.b$b r0 = new androidx.compose.ui.input.nestedscroll.b$b
            r0.<init>(r9)
            goto L12
        L1a:
            java.lang.Object r0 = r9.f18661d
            java.lang.Object r1 = du3.C23268a.m68194g()
            int r2 = r9.f18663f
            r3 = 1
            if (r2 == 0) goto L33
            if (r2 != r3) goto L2b
            kotlin.ResultKt.m122984b(r0)
            goto L45
        L2b:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L33:
            kotlin.ResultKt.m122984b(r0)
            androidx.compose.ui.input.nestedscroll.a r4 = r4.m13843g()
            if (r4 == 0) goto L4c
            r9.f18663f = r3
            java.lang.Object r0 = r4.mo279717onPostFlingRZ2iAVY(r5, r7, r9)
            if (r0 != r1) goto L45
            return r1
        L45:
            l2.y r0 = (p396l2.C42776y) r0
            long r4 = r0.getPackedValue()
            goto L52
        L4c:
            l2.y$a r4 = p396l2.C42776y.INSTANCE
            long r4 = r4.m134908a()
        L52:
            l2.y r4 = p396l2.C42776y.m134894b(r4)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.p019ui.input.nestedscroll.C3262b.m13837a(long, long, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* renamed from: b */
    public final long m13838b(long consumed, long available, int source) {
        InterfaceC3261a interfaceC3261aM13843g = m13843g();
        return interfaceC3261aM13843g != null ? interfaceC3261aM13843g.mo279718onPostScrollDzOQY0M(consumed, available, source) : C21061g.INSTANCE.m61908c();
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object m13839c(long r5, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super p396l2.C42776y> r7) {
        /*
            r4 = this;
            boolean r0 = r7 instanceof androidx.compose.p019ui.input.nestedscroll.C3262b.c
            if (r0 == 0) goto L13
            r0 = r7
            androidx.compose.ui.input.nestedscroll.b$c r0 = (androidx.compose.p019ui.input.nestedscroll.C3262b.c) r0
            int r1 = r0.f18666f
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f18666f = r1
            goto L18
        L13:
            androidx.compose.ui.input.nestedscroll.b$c r0 = new androidx.compose.ui.input.nestedscroll.b$c
            r0.<init>(r7)
        L18:
            java.lang.Object r7 = r0.f18664d
            java.lang.Object r1 = du3.C23268a.m68194g()
            int r2 = r0.f18666f
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            kotlin.ResultKt.m122984b(r7)
            goto L43
        L29:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L31:
            kotlin.ResultKt.m122984b(r7)
            androidx.compose.ui.input.nestedscroll.a r4 = r4.m13843g()
            if (r4 == 0) goto L4a
            r0.f18666f = r3
            java.lang.Object r7 = r4.mo279761onPreFlingQWom1Mo(r5, r0)
            if (r7 != r1) goto L43
            return r1
        L43:
            l2.y r7 = (p396l2.C42776y) r7
            long r4 = r7.getPackedValue()
            goto L50
        L4a:
            l2.y$a r4 = p396l2.C42776y.INSTANCE
            long r4 = r4.m134908a()
        L50:
            l2.y r4 = p396l2.C42776y.m134894b(r4)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.p019ui.input.nestedscroll.C3262b.m13839c(long, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* renamed from: d */
    public final long m13840d(long available, int source) {
        InterfaceC3261a interfaceC3261aM13843g = m13843g();
        return interfaceC3261aM13843g != null ? interfaceC3261aM13843g.mo279749onPreScrollOzD1aCk(available, source) : C21061g.INSTANCE.m61908c();
    }

    @NotNull
    /* renamed from: e */
    public final InterfaceC84103o0 m13841e() {
        InterfaceC84103o0 interfaceC84103o0Invoke = this.calculateNestedScrollScope.invoke();
        if (interfaceC84103o0Invoke != null) {
            return interfaceC84103o0Invoke;
        }
        throw new IllegalStateException("in order to access nested coroutine scope you need to attach dispatcher to the `Modifier.nestedScroll` first.");
    }

    /* renamed from: f, reason: from getter */
    public final C3264d getNestedScrollNode() {
        return this.nestedScrollNode;
    }

    /* renamed from: g */
    public final InterfaceC3261a m13843g() {
        C3264d c3264d = this.nestedScrollNode;
        if (c3264d != null) {
            return c3264d.m13854K1();
        }
        return null;
    }

    /* renamed from: h, reason: from getter */
    public final InterfaceC84103o0 getScope() {
        return this.scope;
    }

    /* renamed from: i */
    public final void m13845i(@NotNull Function0<? extends InterfaceC84103o0> function0) {
        this.calculateNestedScrollScope = function0;
    }

    /* renamed from: j */
    public final void m13846j(C3264d c3264d) {
        this.nestedScrollNode = c3264d;
    }

    /* renamed from: k */
    public final void m13847k(InterfaceC84103o0 interfaceC84103o0) {
        this.scope = interfaceC84103o0;
    }
}
