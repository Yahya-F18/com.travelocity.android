package androidx.compose.foundation.pager;

import androidx.compose.foundation.gestures.EnumC1906c0;
import androidx.compose.p019ui.input.nestedscroll.C3266f;
import androidx.compose.p019ui.input.nestedscroll.InterfaceC3261a;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ListElement;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.ranges.C41123b;
import org.jetbrains.annotations.NotNull;
import p165d1.C21061g;
import p396l2.C42776y;

/* compiled from: Pager.kt */
@Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u0007\n\u0002\b\u000b\b\u0002\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001c\u0010\t\u001a\u00020\b*\u00020\b2\u0006\u0010\u0005\u001a\u00020\u0004ø\u0001\u0000¢\u0006\u0004\b\t\u0010\nJ\"\u0010\u0011\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0016ø\u0001\u0000¢\u0006\u0004\b\u000f\u0010\u0010J*\u0010\u0015\u001a\u00020\u000b2\u0006\u0010\u0012\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0016ø\u0001\u0000¢\u0006\u0004\b\u0013\u0010\u0014J#\u0010\u0018\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\bH\u0096@ø\u0001\u0000¢\u0006\u0004\b\u0016\u0010\u0017J\u0016\u0010\u001a\u001a\u00020\u0019*\u00020\u000bH\u0002ø\u0001\u0000¢\u0006\u0004\b\u001a\u0010\u001bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006$"}, m122960d2 = {"Landroidx/compose/foundation/pager/a;", "Landroidx/compose/ui/input/nestedscroll/a;", "Landroidx/compose/foundation/pager/PagerState;", "state", "Landroidx/compose/foundation/gestures/c0;", ListElement.JSON_PROPERTY_ORIENTATION, "<init>", "(Landroidx/compose/foundation/pager/PagerState;Landroidx/compose/foundation/gestures/c0;)V", "Ll2/y;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(JLandroidx/compose/foundation/gestures/c0;)J", "Ld1/g;", "available", "Landroidx/compose/ui/input/nestedscroll/f;", "source", "onPreScroll-OzD1aCk", "(JI)J", "onPreScroll", "consumed", "onPostScroll-DzOQY0M", "(JJI)J", "onPostScroll", "onPostFling-RZ2iAVY", "(JJLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "onPostFling", "", "b", "(J)F", "d", "Landroidx/compose/foundation/pager/PagerState;", "getState", "()Landroidx/compose/foundation/pager/PagerState;", "e", "Landroidx/compose/foundation/gestures/c0;", "getOrientation", "()Landroidx/compose/foundation/gestures/c0;", "foundation_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: androidx.compose.foundation.pager.a */
/* loaded from: classes.dex */
public final class C2274a implements InterfaceC3261a {

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final PagerState state;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final EnumC1906c0 orientation;

    public C2274a(@NotNull PagerState pagerState, @NotNull EnumC1906c0 enumC1906c0) {
        this.state = pagerState;
        this.orientation = enumC1906c0;
    }

    /* renamed from: a */
    public final long m8520a(long j14, @NotNull EnumC1906c0 enumC1906c0) {
        return enumC1906c0 == EnumC1906c0.Vertical ? C42776y.m134897e(j14, 0.0f, 0.0f, 2, null) : C42776y.m134897e(j14, 0.0f, 0.0f, 1, null);
    }

    /* renamed from: b */
    public final float m8521b(long j14) {
        return this.orientation == EnumC1906c0.Horizontal ? C21061g.m61896m(j14) : C21061g.m61897n(j14);
    }

    @Override // androidx.compose.p019ui.input.nestedscroll.InterfaceC3261a
    /* renamed from: onPostFling-RZ2iAVY */
    public Object mo279717onPostFlingRZ2iAVY(long j14, long j15, @NotNull Continuation<? super C42776y> continuation) {
        return C42776y.m134894b(m8520a(j15, this.orientation));
    }

    @Override // androidx.compose.p019ui.input.nestedscroll.InterfaceC3261a
    /* renamed from: onPostScroll-DzOQY0M */
    public long mo279718onPostScrollDzOQY0M(long consumed, long available, int source) {
        if (!C3266f.m13866f(source, C3266f.INSTANCE.m13869c()) || m8521b(available) == 0.0f) {
            return C21061g.INSTANCE.m61908c();
        }
        throw new CancellationException("Scroll cancelled");
    }

    @Override // androidx.compose.p019ui.input.nestedscroll.InterfaceC3261a
    /* renamed from: onPreScroll-OzD1aCk, reason: not valid java name */
    public long mo279749onPreScrollOzD1aCk(long available, int source) {
        if (!C3266f.m13866f(source, C3266f.INSTANCE.m13870d()) || Math.abs(this.state.getCurrentPageOffsetFraction()) <= 1.0E-6d) {
            return C21061g.INSTANCE.m61908c();
        }
        float currentPageOffsetFraction = this.state.getCurrentPageOffsetFraction() * this.state.getPageSize$foundation_release();
        float pageSize = ((this.state.getLayoutInfo().getPageSize() + this.state.getLayoutInfo().getPageSpacing()) * (-Math.signum(this.state.getCurrentPageOffsetFraction()))) + currentPageOffsetFraction;
        if (this.state.getCurrentPageOffsetFraction() > 0.0f) {
            pageSize = currentPageOffsetFraction;
            currentPageOffsetFraction = pageSize;
        }
        EnumC1906c0 enumC1906c0 = this.orientation;
        EnumC1906c0 enumC1906c02 = EnumC1906c0.Horizontal;
        float fM61897n = -this.state.dispatchRawDelta(-C41123b.m123978p(enumC1906c0 == enumC1906c02 ? C21061g.m61896m(available) : C21061g.m61897n(available), currentPageOffsetFraction, pageSize));
        float fM61896m = this.orientation == enumC1906c02 ? fM61897n : C21061g.m61896m(available);
        if (this.orientation != EnumC1906c0.Vertical) {
            fM61897n = C21061g.m61897n(available);
        }
        return C21061g.m61889f(available, fM61896m, fM61897n);
    }
}
