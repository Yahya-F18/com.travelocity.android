package androidx.compose.foundation.pager;

import androidx.compose.foundation.gestures.InterfaceC1916h0;
import androidx.compose.foundation.gestures.InterfaceC1936r0;
import androidx.compose.foundation.gestures.InterfaceC1951z;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import ju3.C38171b;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

/* compiled from: LazyLayoutPager.kt */
@Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u000b\b\u0002\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001c\u0010\u000b\u001a\u00020\t*\u00020\b2\u0006\u0010\n\u001a\u00020\tH\u0096@¢\u0006\u0004\b\u000b\u0010\fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000b\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, m122960d2 = {"Landroidx/compose/foundation/pager/b0;", "Landroidx/compose/foundation/gestures/z;", "Landroidx/compose/foundation/gestures/r0;", "originalFlingBehavior", "Landroidx/compose/foundation/pager/PagerState;", "pagerState", "<init>", "(Landroidx/compose/foundation/gestures/r0;Landroidx/compose/foundation/pager/PagerState;)V", "Landroidx/compose/foundation/gestures/h0;", "", "initialVelocity", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/foundation/gestures/h0;FLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroidx/compose/foundation/gestures/r0;", "getOriginalFlingBehavior", "()Landroidx/compose/foundation/gestures/r0;", "b", "Landroidx/compose/foundation/pager/PagerState;", "d", "()Landroidx/compose/foundation/pager/PagerState;", "foundation_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: androidx.compose.foundation.pager.b0 */
/* loaded from: classes.dex */
public final class C2277b0 implements InterfaceC1951z {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC1936r0 originalFlingBehavior;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final PagerState pagerState;

    /* compiled from: LazyLayoutPager.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    @DebugMetadata(m123674c = "androidx.compose.foundation.pager.PagerWrapperFlingBehavior", m123675f = "LazyLayoutPager.kt", m123676l = {383}, m123677m = "performFling")
    /* renamed from: androidx.compose.foundation.pager.b0$a */
    public static final class a extends ContinuationImpl {

        /* renamed from: d */
        public /* synthetic */ Object f11427d;

        /* renamed from: f */
        public int f11429f;

        public a(Continuation<? super a> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f11427d = obj;
            this.f11429f |= Integer.MIN_VALUE;
            return C2277b0.this.mo6942a(null, 0.0f, this);
        }
    }

    /* compiled from: LazyLayoutPager.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"", "remainingScrollOffset", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(F)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.foundation.pager.b0$b */
    public static final class b extends Lambda implements Function1<Float, Unit> {

        /* renamed from: e */
        public final /* synthetic */ InterfaceC1916h0 f11431e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(InterfaceC1916h0 interfaceC1916h0) {
            super(1);
            this.f11431e = interfaceC1916h0;
        }

        /* renamed from: a */
        public final void m8543a(float f14) {
            C2277b0.this.getPagerState().updateTargetPage(this.f11431e, C38171b.m114355d(C2277b0.this.getPagerState().getPageSizeWithSpacing$foundation_release() != 0 ? f14 / C2277b0.this.getPagerState().getPageSizeWithSpacing$foundation_release() : 0.0f) + C2277b0.this.getPagerState().getCurrentPage());
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Float f14) {
            m8543a(f14.floatValue());
            return Unit.f159932a;
        }
    }

    public C2277b0(@NotNull InterfaceC1936r0 interfaceC1936r0, @NotNull PagerState pagerState) {
        this.originalFlingBehavior = interfaceC1936r0;
        this.pagerState = pagerState;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // androidx.compose.foundation.gestures.InterfaceC1951z
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object mo6942a(@org.jetbrains.annotations.NotNull androidx.compose.foundation.gestures.InterfaceC1916h0 r5, float r6, @org.jetbrains.annotations.NotNull kotlin.coroutines.Continuation<? super java.lang.Float> r7) {
        /*
            r4 = this;
            boolean r0 = r7 instanceof androidx.compose.foundation.pager.C2277b0.a
            if (r0 == 0) goto L13
            r0 = r7
            androidx.compose.foundation.pager.b0$a r0 = (androidx.compose.foundation.pager.C2277b0.a) r0
            int r1 = r0.f11429f
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f11429f = r1
            goto L18
        L13:
            androidx.compose.foundation.pager.b0$a r0 = new androidx.compose.foundation.pager.b0$a
            r0.<init>(r7)
        L18:
            java.lang.Object r7 = r0.f11427d
            java.lang.Object r1 = du3.C23268a.m68194g()
            int r2 = r0.f11429f
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            kotlin.ResultKt.m122984b(r7)
            goto L44
        L29:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L31:
            kotlin.ResultKt.m122984b(r7)
            androidx.compose.foundation.gestures.r0 r7 = r4.originalFlingBehavior
            androidx.compose.foundation.pager.b0$b r2 = new androidx.compose.foundation.pager.b0$b
            r2.<init>(r5)
            r0.f11429f = r3
            java.lang.Object r7 = r7.mo7073b(r5, r6, r2, r0)
            if (r7 != r1) goto L44
            return r1
        L44:
            java.lang.Number r7 = (java.lang.Number) r7
            float r4 = r7.floatValue()
            java.lang.Float r4 = kotlin.coroutines.jvm.internal.Boxing.m123671c(r4)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.pager.C2277b0.mo6942a(androidx.compose.foundation.gestures.h0, float, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final PagerState getPagerState() {
        return this.pagerState;
    }
}
