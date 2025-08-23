package androidx.compose.foundation.gestures;

import androidx.compose.p019ui.input.nestedscroll.InterfaceC3261a;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import p165d1.C21061g;

/* compiled from: Scrollable.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000e\b\u0002\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J*\u0010\u000f\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000bH\u0016ø\u0001\u0000¢\u0006\u0004\b\r\u0010\u000eJ#\u0010\u0013\u001a\u00020\u00102\u0006\u0010\t\u001a\u00020\u00102\u0006\u0010\n\u001a\u00020\u0010H\u0096@ø\u0001\u0000¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001d\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u001e"}, m122960d2 = {"Landroidx/compose/foundation/gestures/l0;", "Landroidx/compose/ui/input/nestedscroll/a;", "Landroidx/compose/foundation/gestures/p0;", "scrollingLogic", "", "enabled", "<init>", "(Landroidx/compose/foundation/gestures/p0;Z)V", "Ld1/g;", "consumed", "available", "Landroidx/compose/ui/input/nestedscroll/f;", "source", "onPostScroll-DzOQY0M", "(JJI)J", "onPostScroll", "Ll2/y;", "onPostFling-RZ2iAVY", "(JJLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "onPostFling", "d", "Landroidx/compose/foundation/gestures/p0;", "getScrollingLogic", "()Landroidx/compose/foundation/gestures/p0;", "e", "Z", "getEnabled", "()Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Z)V", "foundation_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: androidx.compose.foundation.gestures.l0 */
/* loaded from: classes.dex */
public final class C1924l0 implements InterfaceC3261a {

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final C1932p0 scrollingLogic;

    /* renamed from: e, reason: from kotlin metadata */
    public boolean enabled;

    /* compiled from: Scrollable.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    @DebugMetadata(m123674c = "androidx.compose.foundation.gestures.ScrollableNestedScrollConnection", m123675f = "Scrollable.kt", m123676l = {865}, m123677m = "onPostFling-RZ2iAVY")
    /* renamed from: androidx.compose.foundation.gestures.l0$a */
    public static final class a extends ContinuationImpl {

        /* renamed from: d */
        public long f9408d;

        /* renamed from: e */
        public /* synthetic */ Object f9409e;

        /* renamed from: g */
        public int f9411g;

        public a(Continuation<? super a> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f9409e = obj;
            this.f9411g |= Integer.MIN_VALUE;
            return C1924l0.this.mo279717onPostFlingRZ2iAVY(0L, 0L, this);
        }
    }

    public C1924l0(@NotNull C1932p0 c1932p0, boolean z14) {
        this.scrollingLogic = c1932p0;
        this.enabled = z14;
    }

    /* renamed from: a */
    public final void m6948a(boolean z14) {
        this.enabled = z14;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // androidx.compose.p019ui.input.nestedscroll.InterfaceC3261a
    /* renamed from: onPostFling-RZ2iAVY, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object mo279717onPostFlingRZ2iAVY(long r3, long r5, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super p396l2.C42776y> r7) {
        /*
            r2 = this;
            boolean r3 = r7 instanceof androidx.compose.foundation.gestures.C1924l0.a
            if (r3 == 0) goto L13
            r3 = r7
            androidx.compose.foundation.gestures.l0$a r3 = (androidx.compose.foundation.gestures.C1924l0.a) r3
            int r4 = r3.f9411g
            r0 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r4 & r0
            if (r1 == 0) goto L13
            int r4 = r4 - r0
            r3.f9411g = r4
            goto L18
        L13:
            androidx.compose.foundation.gestures.l0$a r3 = new androidx.compose.foundation.gestures.l0$a
            r3.<init>(r7)
        L18:
            java.lang.Object r4 = r3.f9409e
            java.lang.Object r7 = du3.C23268a.m68194g()
            int r0 = r3.f9411g
            r1 = 1
            if (r0 == 0) goto L33
            if (r0 != r1) goto L2b
            long r5 = r3.f9408d
            kotlin.ResultKt.m122984b(r4)
            goto L47
        L2b:
            java.lang.IllegalStateException r2 = new java.lang.IllegalStateException
            java.lang.String r3 = "call to 'resume' before 'invoke' with coroutine"
            r2.<init>(r3)
            throw r2
        L33:
            kotlin.ResultKt.m122984b(r4)
            boolean r4 = r2.enabled
            if (r4 == 0) goto L52
            androidx.compose.foundation.gestures.p0 r2 = r2.scrollingLogic
            r3.f9408d = r5
            r3.f9411g = r1
            java.lang.Object r4 = r2.m7020n(r5, r3)
            if (r4 != r7) goto L47
            return r7
        L47:
            l2.y r4 = (p396l2.C42776y) r4
            long r2 = r4.getPackedValue()
            long r2 = p396l2.C42776y.m134903k(r5, r2)
            goto L58
        L52:
            l2.y$a r2 = p396l2.C42776y.INSTANCE
            long r2 = r2.m134908a()
        L58:
            l2.y r2 = p396l2.C42776y.m134894b(r2)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.gestures.C1924l0.mo279717onPostFlingRZ2iAVY(long, long, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // androidx.compose.p019ui.input.nestedscroll.InterfaceC3261a
    /* renamed from: onPostScroll-DzOQY0M, reason: not valid java name */
    public long mo279718onPostScrollDzOQY0M(long consumed, long available, int source) {
        return this.enabled ? this.scrollingLogic.m7024r(available) : C21061g.INSTANCE.m61908c();
    }
}
