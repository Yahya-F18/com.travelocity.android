package androidx.compose.foundation.pager;

import androidx.compose.foundation.gestures.EnumC1906c0;
import androidx.compose.foundation.lazy.layout.InterfaceC2164h0;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import du3.C23268a;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import org.jetbrains.annotations.NotNull;
import p396l2.C42769r;
import p659v1.C77017b;

/* compiled from: LazyLayoutSemanticState.kt */
@Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u001f\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u0000¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m122960d2 = {"Landroidx/compose/foundation/pager/PagerState;", "state", "", "isVertical", "Landroidx/compose/foundation/lazy/layout/h0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/foundation/pager/PagerState;Z)Landroidx/compose/foundation/lazy/layout/h0;", "foundation_release"}, m122961k = 2, m122962mv = {1, 8, 0}, m122964xi = 48)
/* loaded from: classes.dex */
public final class LazyLayoutSemanticStateKt {
    @NotNull
    /* renamed from: a */
    public static final InterfaceC2164h0 m8503a(@NotNull final PagerState pagerState, final boolean z14) {
        return new InterfaceC2164h0() { // from class: androidx.compose.foundation.pager.LazyLayoutSemanticStateKt$LazyLayoutSemanticState$1
            @Override // androidx.compose.foundation.lazy.layout.InterfaceC2164h0
            /* renamed from: a */
            public int mo7757a() {
                return pagerState.getLayoutInfo().mo8577d() + pagerState.getLayoutInfo().getAfterContentPadding();
            }

            @Override // androidx.compose.foundation.lazy.layout.InterfaceC2164h0
            /* renamed from: b */
            public Object mo7758b(int i14, @NotNull Continuation<? super Unit> continuation) {
                Object objScrollToPage$default = PagerState.scrollToPage$default(pagerState, i14, 0.0f, continuation, 2, null);
                return objScrollToPage$default == C23268a.m68194g() ? objScrollToPage$default : Unit.f159932a;
            }

            @Override // androidx.compose.foundation.lazy.layout.InterfaceC2164h0
            /* renamed from: c */
            public float mo7759c() {
                return C2298w.m8614a(pagerState);
            }

            @Override // androidx.compose.foundation.lazy.layout.InterfaceC2164h0
            /* renamed from: d */
            public float mo7760d() {
                return C2275a0.m8528g(pagerState.getLayoutInfo(), pagerState.getPageCount());
            }

            @Override // androidx.compose.foundation.lazy.layout.InterfaceC2164h0
            @NotNull
            /* renamed from: e */
            public C77017b mo7761e() {
                return z14 ? new C77017b(pagerState.getPageCount(), 1) : new C77017b(1, pagerState.getPageCount());
            }

            @Override // androidx.compose.foundation.lazy.layout.InterfaceC2164h0
            public int getViewport() {
                return pagerState.getLayoutInfo().getOrientation() == EnumC1906c0.Vertical ? C42769r.m134845f(pagerState.getLayoutInfo().mo8575b()) : C42769r.m134846g(pagerState.getLayoutInfo().mo8575b());
            }
        };
    }
}
