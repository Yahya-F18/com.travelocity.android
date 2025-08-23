package ik3;

import androidx.compose.p019ui.input.nestedscroll.C3266f;
import androidx.compose.p019ui.input.nestedscroll.InterfaceC3261a;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p165d1.C21061g;
import p396l2.C42776y;

/* compiled from: Pager.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\b\u0002\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ-\u0010\u0010\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\fH\u0016ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ)\u0010\u0014\u001a\u00020\u00112\u0006\u0010\n\u001a\u00020\u00112\u0006\u0010\u000b\u001a\u00020\u0011H\u0096@ø\u0001\u0000ø\u0001\u0001ø\u0001\u0001¢\u0006\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0004\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0016R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b\u0019¨\u0006\u001a"}, m122960d2 = {"Lik3/a;", "Landroidx/compose/ui/input/nestedscroll/a;", "", "consumeHorizontal", "consumeVertical", "Lik3/f;", "pagerState", "<init>", "(ZZLik3/f;)V", "Ld1/g;", "consumed", "available", "Landroidx/compose/ui/input/nestedscroll/f;", "source", "onPostScroll-DzOQY0M", "(JJI)J", "onPostScroll", "Ll2/y;", "onPostFling-RZ2iAVY", "(JJLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "onPostFling", "d", "Z", "e", PhoneLaunchActivity.TAG, "Lik3/f;", "pager_release"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: ik3.a */
/* loaded from: classes10.dex */
public final class C34868a implements InterfaceC3261a {

    /* renamed from: d, reason: from kotlin metadata */
    public final boolean consumeHorizontal;

    /* renamed from: e, reason: from kotlin metadata */
    public final boolean consumeVertical;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final PagerState pagerState;

    public C34868a(boolean z14, boolean z15, @NotNull PagerState pagerState) {
        Intrinsics.checkNotNullParameter(pagerState, "pagerState");
        this.consumeHorizontal = z14;
        this.consumeVertical = z15;
        this.pagerState = pagerState;
    }

    @Override // androidx.compose.p019ui.input.nestedscroll.InterfaceC3261a
    /* renamed from: onPostFling-RZ2iAVY */
    public Object mo279717onPostFlingRZ2iAVY(long j14, long j15, @NotNull Continuation<? super C42776y> continuation) {
        return C42776y.m134894b(this.pagerState.m104311h() == 0.0f ? C34869b.m104293g(j15, this.consumeHorizontal, this.consumeVertical) : C42776y.INSTANCE.m134908a());
    }

    @Override // androidx.compose.p019ui.input.nestedscroll.InterfaceC3261a
    /* renamed from: onPostScroll-DzOQY0M */
    public long mo279718onPostScrollDzOQY0M(long consumed, long available, int source) {
        return C3266f.m13866f(source, C3266f.INSTANCE.m13868b()) ? C34869b.m104292f(available, this.consumeHorizontal, this.consumeVertical) : C21061g.INSTANCE.m61908c();
    }
}
