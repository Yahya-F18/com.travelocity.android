package p628u1;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import du3.C23268a;
import ju3.C38171b;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.C41123b;
import org.jetbrains.annotations.NotNull;

/* compiled from: ComposeScrollCaptureCallback.android.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0016\b\u0002\u0018\u00002\u00020\u0001B3\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\"\u0010\u0007\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\u0005\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0004¢\u0006\u0004\b\b\u0010\tJ\r\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fJ \u0010\u000f\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\u0002H\u0086@¢\u0006\u0004\b\u000f\u0010\u0010J\u0015\u0010\u0012\u001a\u00020\u00022\u0006\u0010\u0011\u001a\u00020\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u0018\u0010\u0014\u001a\u00020\n2\u0006\u0010\u0011\u001a\u00020\u0005H\u0086@¢\u0006\u0004\b\u0014\u0010\u0015J\u0018\u0010\u0017\u001a\u00020\n2\u0006\u0010\u0016\u001a\u00020\u0005H\u0082@¢\u0006\u0004\b\u0017\u0010\u0015R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R0\u0010\u0007\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\u0005\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR$\u0010\u001f\u001a\u00020\u00052\u0006\u0010\u001c\u001a\u00020\u00058\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b\u0012\u0010\u001d\u001a\u0004\b\u001a\u0010\u001e¨\u0006 "}, m122960d2 = {"Lu1/g;", "", "", "viewportSize", "Lkotlin/Function2;", "", "Lkotlin/coroutines/Continuation;", "scrollBy", "<init>", "(ILkotlin/jvm/functions/Function2;)V", "", "d", "()V", "min", "max", PhoneLaunchActivity.TAG, "(IILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "offset", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(I)I", "g", "(FLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "delta", "e", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "I", "b", "Lkotlin/jvm/functions/Function2;", "<set-?>", "F", "()F", "scrollAmount", "ui_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: u1.g */
/* loaded from: classes.dex */
public final class C74636g {

    /* renamed from: a, reason: from kotlin metadata */
    public final int viewportSize;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final Function2<Float, Continuation<? super Float>, Object> scrollBy;

    /* renamed from: c, reason: from kotlin metadata */
    public float scrollAmount;

    /* compiled from: ComposeScrollCaptureCallback.android.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    @DebugMetadata(m123674c = "androidx.compose.ui.scrollcapture.RelativeScroller", m123675f = "ComposeScrollCaptureCallback.android.kt", m123676l = {306}, m123677m = "scrollBy")
    /* renamed from: u1.g$a */
    public static final class a extends ContinuationImpl {

        /* renamed from: d */
        public Object f301786d;

        /* renamed from: e */
        public /* synthetic */ Object f301787e;

        /* renamed from: g */
        public int f301789g;

        public a(Continuation<? super a> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f301787e = obj;
            this.f301789g |= Integer.MIN_VALUE;
            return C74636g.this.m234764e(0.0f, this);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C74636g(int i14, @NotNull Function2<? super Float, ? super Continuation<? super Float>, ? extends Object> function2) {
        this.viewportSize = i14;
        this.scrollBy = function2;
    }

    /* renamed from: b, reason: from getter */
    public final float getScrollAmount() {
        return this.scrollAmount;
    }

    /* renamed from: c */
    public final int m234762c(int offset) {
        return C41123b.m123979q(offset - C38171b.m114355d(this.scrollAmount), 0, this.viewportSize);
    }

    /* renamed from: d */
    public final void m234763d() {
        this.scrollAmount = 0.0f;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object m234764e(float r5, kotlin.coroutines.Continuation<? super kotlin.Unit> r6) {
        /*
            r4 = this;
            boolean r0 = r6 instanceof p628u1.C74636g.a
            if (r0 == 0) goto L13
            r0 = r6
            u1.g$a r0 = (p628u1.C74636g.a) r0
            int r1 = r0.f301789g
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f301789g = r1
            goto L18
        L13:
            u1.g$a r0 = new u1.g$a
            r0.<init>(r6)
        L18:
            java.lang.Object r6 = r0.f301787e
            java.lang.Object r1 = du3.C23268a.m68194g()
            int r2 = r0.f301789g
            r3 = 1
            if (r2 == 0) goto L35
            if (r2 != r3) goto L2d
            java.lang.Object r4 = r0.f301786d
            u1.g r4 = (p628u1.C74636g) r4
            kotlin.ResultKt.m122984b(r6)
            goto L49
        L2d:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L35:
            kotlin.ResultKt.m122984b(r6)
            kotlin.jvm.functions.Function2<java.lang.Float, kotlin.coroutines.Continuation<? super java.lang.Float>, java.lang.Object> r6 = r4.scrollBy
            java.lang.Float r5 = kotlin.coroutines.jvm.internal.Boxing.m123671c(r5)
            r0.f301786d = r4
            r0.f301789g = r3
            java.lang.Object r6 = r6.invoke(r5, r0)
            if (r6 != r1) goto L49
            return r1
        L49:
            java.lang.Number r6 = (java.lang.Number) r6
            float r5 = r6.floatValue()
            float r6 = r4.scrollAmount
            float r6 = r6 + r5
            r4.scrollAmount = r6
            kotlin.Unit r4 = kotlin.Unit.f159932a
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: p628u1.C74636g.m234764e(float, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* renamed from: f */
    public final Object m234765f(int i14, int i15, @NotNull Continuation<? super Unit> continuation) {
        if (i14 > i15) {
            throw new IllegalArgumentException(("Expected min=" + i14 + " ≤ max=" + i15).toString());
        }
        int i16 = i15 - i14;
        int i17 = this.viewportSize;
        if (i16 > i17) {
            throw new IllegalArgumentException(("Expected range (" + i16 + ") to be ≤ viewportSize=" + this.viewportSize).toString());
        }
        float f14 = i14;
        float f15 = this.scrollAmount;
        if (f14 >= f15 && i15 <= i17 + f15) {
            return Unit.f159932a;
        }
        if (f14 >= f15) {
            i14 = i15 - i17;
        }
        Object objM234766g = m234766g(i14, continuation);
        return objM234766g == C23268a.m68194g() ? objM234766g : Unit.f159932a;
    }

    /* renamed from: g */
    public final Object m234766g(float f14, @NotNull Continuation<? super Unit> continuation) {
        Object objM234764e = m234764e(f14 - this.scrollAmount, continuation);
        return objM234764e == C23268a.m68194g() ? objM234764e : Unit.f159932a;
    }
}
