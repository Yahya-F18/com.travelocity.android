package androidx.compose.foundation.pager;

import androidx.compose.foundation.gestures.InterfaceC1915h;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.InterfaceC76910i;
import kotlin.Metadata;
import kotlin.ranges.C41123b;
import org.jetbrains.annotations.NotNull;

/* compiled from: LazyLayoutPager.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0002\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0001¢\u0006\u0004\b\u0005\u0010\u0006J'\u0010\u000b\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000e\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0004\u001a\u00020\u00018\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R \u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00168\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a¨\u0006\u001c"}, m122960d2 = {"Landroidx/compose/foundation/pager/i;", "Landroidx/compose/foundation/gestures/h;", "Landroidx/compose/foundation/pager/PagerState;", "pagerState", "defaultBringIntoViewSpec", "<init>", "(Landroidx/compose/foundation/pager/PagerState;Landroidx/compose/foundation/gestures/h;)V", "", "offset", "size", "containerSize", "b", "(FFF)F", "proposedOffsetMove", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(F)F", "Landroidx/compose/foundation/pager/PagerState;", "getPagerState", "()Landroidx/compose/foundation/pager/PagerState;", "Landroidx/compose/foundation/gestures/h;", "getDefaultBringIntoViewSpec", "()Landroidx/compose/foundation/gestures/h;", "Lv/i;", "d", "Lv/i;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lv/i;", "scrollAnimationSpec", "foundation_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: androidx.compose.foundation.pager.i */
/* loaded from: classes.dex */
public final class C2284i implements InterfaceC1915h {

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final PagerState pagerState;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC1915h defaultBringIntoViewSpec;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC76910i<Float> scrollAnimationSpec;

    public C2284i(@NotNull PagerState pagerState, @NotNull InterfaceC1915h interfaceC1915h) {
        this.pagerState = pagerState;
        this.defaultBringIntoViewSpec = interfaceC1915h;
        this.scrollAnimationSpec = interfaceC1915h.mo6883a();
    }

    @Override // androidx.compose.foundation.gestures.InterfaceC1915h
    @NotNull
    /* renamed from: a */
    public InterfaceC76910i<Float> mo6883a() {
        return this.scrollAnimationSpec;
    }

    @Override // androidx.compose.foundation.gestures.InterfaceC1915h
    /* renamed from: b */
    public float mo6884b(float offset, float size, float containerSize) {
        float fMo6884b = this.defaultBringIntoViewSpec.mo6884b(offset, size, containerSize);
        if (fMo6884b != 0.0f) {
            return m8561c(fMo6884b);
        }
        if (this.pagerState.getFirstVisiblePageOffset() == 0) {
            return 0.0f;
        }
        float firstVisiblePageOffset = this.pagerState.getFirstVisiblePageOffset() * (-1.0f);
        if (this.pagerState.getLastScrolledForward()) {
            firstVisiblePageOffset += this.pagerState.getPageSizeWithSpacing$foundation_release();
        }
        return C41123b.m123978p(firstVisiblePageOffset, -containerSize, containerSize);
    }

    /* renamed from: c */
    public final float m8561c(float proposedOffsetMove) {
        float firstVisiblePageOffset = this.pagerState.getFirstVisiblePageOffset() * (-1);
        while (proposedOffsetMove > 0.0f && firstVisiblePageOffset < proposedOffsetMove) {
            firstVisiblePageOffset += this.pagerState.getPageSizeWithSpacing$foundation_release();
        }
        while (proposedOffsetMove < 0.0f && firstVisiblePageOffset > proposedOffsetMove) {
            firstVisiblePageOffset -= this.pagerState.getPageSizeWithSpacing$foundation_release();
        }
        return firstVisiblePageOffset;
    }
}
