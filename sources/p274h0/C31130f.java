package p274h0;

import androidx.compose.p019ui.input.nestedscroll.C3266f;
import androidx.compose.p019ui.input.nestedscroll.InterfaceC3261a;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import org.jetbrains.annotations.NotNull;
import p165d1.C21061g;
import p165d1.C21062h;

/* compiled from: PullRefresh.kt */
@Metadata(m122959d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\n\b\u0002\u0018\u00002\u00020\u0001Be\u0012!\u0010\u0007\u001a\u001d\u0012\u0013\u0012\u00110\u0003¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\u0006\u0012\u0004\u0012\u00020\u00030\u0002\u00121\u0010\f\u001a-\b\u0001\u0012\u0013\u0012\u00110\u0003¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\t\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\b\u0012\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010J\"\u0010\u0017\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u0013H\u0016ø\u0001\u0000¢\u0006\u0004\b\u0015\u0010\u0016J*\u0010\u001b\u001a\u00020\u00112\u0006\u0010\u0018\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u0013H\u0016ø\u0001\u0000¢\u0006\u0004\b\u0019\u0010\u001aJ\u001b\u0010\u001f\u001a\u00020\u001c2\u0006\u0010\u0012\u001a\u00020\u001cH\u0096@ø\u0001\u0000¢\u0006\u0004\b\u001d\u0010\u001eR/\u0010\u0007\u001a\u001d\u0012\u0013\u0012\u00110\u0003¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\u0006\u0012\u0004\u0012\u00020\u00030\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010!R?\u0010\f\u001a-\b\u0001\u0012\u0013\u0012\u00110\u0003¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\t\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010#R\u0014\u0010\u000e\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010%\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006&"}, m122960d2 = {"Lh0/f;", "Landroidx/compose/ui/input/nestedscroll/a;", "Lkotlin/Function1;", "", "Lkotlin/ParameterName;", "name", "pullDelta", "onPull", "Lkotlin/Function2;", "flingVelocity", "Lkotlin/coroutines/Continuation;", "", "onRelease", "", "enabled", "<init>", "(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;Z)V", "Ld1/g;", "available", "Landroidx/compose/ui/input/nestedscroll/f;", "source", "onPreScroll-OzD1aCk", "(JI)J", "onPreScroll", "consumed", "onPostScroll-DzOQY0M", "(JJI)J", "onPostScroll", "Ll2/y;", "onPreFling-QWom1Mo", "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "onPreFling", "d", "Lkotlin/jvm/functions/Function1;", "e", "Lkotlin/jvm/functions/Function2;", PhoneLaunchActivity.TAG, "Z", "material_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: h0.f */
/* loaded from: classes.dex */
public final class C31130f implements InterfaceC3261a {

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final Function1<Float, Float> onPull;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final Function2<Float, Continuation<? super Float>, Object> onRelease;

    /* renamed from: f, reason: from kotlin metadata */
    public final boolean enabled;

    /* compiled from: PullRefresh.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    @DebugMetadata(m123674c = "androidx.compose.material.pullrefresh.PullRefreshNestedScrollConnection", m123675f = "PullRefresh.kt", m123676l = {107}, m123677m = "onPreFling-QWom1Mo")
    /* renamed from: h0.f$a */
    public static final class a extends ContinuationImpl {

        /* renamed from: d */
        public float f116622d;

        /* renamed from: e */
        public /* synthetic */ Object f116623e;

        /* renamed from: g */
        public int f116625g;

        public a(Continuation<? super a> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f116623e = obj;
            this.f116625g |= Integer.MIN_VALUE;
            return C31130f.this.mo279761onPreFlingQWom1Mo(0L, this);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C31130f(@NotNull Function1<? super Float, Float> function1, @NotNull Function2<? super Float, ? super Continuation<? super Float>, ? extends Object> function2, boolean z14) {
        this.onPull = function1;
        this.onRelease = function2;
        this.enabled = z14;
    }

    @Override // androidx.compose.p019ui.input.nestedscroll.InterfaceC3261a
    /* renamed from: onPostScroll-DzOQY0M */
    public long mo279718onPostScrollDzOQY0M(long consumed, long available, int source) {
        return !this.enabled ? C21061g.INSTANCE.m61908c() : (!C3266f.m13866f(source, C3266f.INSTANCE.m13870d()) || C21061g.m61897n(available) <= 0.0f) ? C21061g.INSTANCE.m61908c() : C21062h.m61909a(0.0f, this.onPull.invoke(Float.valueOf(C21061g.m61897n(available))).floatValue());
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // androidx.compose.p019ui.input.nestedscroll.InterfaceC3261a
    /* renamed from: onPreFling-QWom1Mo */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object mo279761onPreFlingQWom1Mo(long r5, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super p396l2.C42776y> r7) {
        /*
            r4 = this;
            boolean r0 = r7 instanceof p274h0.C31130f.a
            if (r0 == 0) goto L13
            r0 = r7
            h0.f$a r0 = (p274h0.C31130f.a) r0
            int r1 = r0.f116625g
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f116625g = r1
            goto L18
        L13:
            h0.f$a r0 = new h0.f$a
            r0.<init>(r7)
        L18:
            java.lang.Object r7 = r0.f116623e
            java.lang.Object r1 = du3.C23268a.m68194g()
            int r2 = r0.f116625g
            r3 = 1
            if (r2 == 0) goto L33
            if (r2 != r3) goto L2b
            float r4 = r0.f116622d
            kotlin.ResultKt.m122984b(r7)
            goto L4d
        L2b:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L33:
            kotlin.ResultKt.m122984b(r7)
            kotlin.jvm.functions.Function2<java.lang.Float, kotlin.coroutines.Continuation<? super java.lang.Float>, java.lang.Object> r4 = r4.onRelease
            float r5 = p396l2.C42776y.m134901i(r5)
            java.lang.Float r5 = kotlin.coroutines.jvm.internal.Boxing.m123671c(r5)
            r6 = 0
            r0.f116622d = r6
            r0.f116625g = r3
            java.lang.Object r7 = r4.invoke(r5, r0)
            if (r7 != r1) goto L4c
            return r1
        L4c:
            r4 = r6
        L4d:
            java.lang.Number r7 = (java.lang.Number) r7
            float r5 = r7.floatValue()
            long r4 = p396l2.C42777z.m134909a(r4, r5)
            l2.y r4 = p396l2.C42776y.m134894b(r4)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: p274h0.C31130f.mo279761onPreFlingQWom1Mo(long, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // androidx.compose.p019ui.input.nestedscroll.InterfaceC3261a
    /* renamed from: onPreScroll-OzD1aCk */
    public long mo279749onPreScrollOzD1aCk(long available, int source) {
        return !this.enabled ? C21061g.INSTANCE.m61908c() : (!C3266f.m13866f(source, C3266f.INSTANCE.m13870d()) || C21061g.m61897n(available) >= 0.0f) ? C21061g.INSTANCE.m61908c() : C21062h.m61909a(0.0f, this.onPull.invoke(Float.valueOf(C21061g.m61897n(available))).floatValue());
    }
}
