package androidx.compose.foundation.pager;

import androidx.compose.foundation.lazy.layout.C2152b0;
import androidx.compose.foundation.lazy.layout.C2187t;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookings.launch.referral.ShortJourneyConstants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStatePropertyMutation;
import kotlin.C53473n2;
import kotlin.C53480p1;
import kotlin.InterfaceC53429e1;
import kotlin.InterfaceC53434f1;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: PagerScrollPosition.kt */
@Metadata(m122959d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B#\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0015\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000eJ\u001d\u0010\u0011\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u00022\u0006\u0010\u0010\u001a\u00020\u0004¢\u0006\u0004\b\u0011\u0010\u0012J\u001d\u0010\u0015\u001a\u00020\u00022\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u000f\u001a\u00020\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u0015\u0010\u0017\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u0004¢\u0006\u0004\b\u0017\u0010\u0018J\u0015\u0010\u001a\u001a\u00020\f2\u0006\u0010\u0019\u001a\u00020\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u001f\u0010\u001d\u001a\u00020\f2\u0006\u0010\u001c\u001a\u00020\u00022\u0006\u0010\u0010\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u001d\u0010\u0012R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001e\u001a\u0004\b\u001f\u0010 R+\u0010\u0003\u001a\u00020\u00022\u0006\u0010!\u001a\u00020\u00028F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%\"\u0004\b&\u0010\u001bR+\u0010\u0005\u001a\u00020\u00042\u0006\u0010!\u001a\u00020\u00048F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b$\u0010'\u001a\u0004\b(\u0010)\"\u0004\b*\u0010\u0018R\u0016\u0010-\u001a\u00020+8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b(\u0010,R\u0018\u00100\u001a\u0004\u0018\u00010\u00018\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b.\u0010/R\u0017\u00104\u001a\u0002018\u0006¢\u0006\f\n\u0004\b\u0015\u00102\u001a\u0004\b.\u00103¨\u00065"}, m122960d2 = {"Landroidx/compose/foundation/pager/PagerScrollPosition;", "", "", "currentPage", "", "currentPageOffsetFraction", "Landroidx/compose/foundation/pager/PagerState;", "state", "<init>", "(IFLandroidx/compose/foundation/pager/PagerState;)V", "Landroidx/compose/foundation/pager/t;", "measureResult", "", "k", "(Landroidx/compose/foundation/pager/t;)V", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "offsetFraction", PhoneLaunchActivity.TAG, "(IF)V", "Landroidx/compose/foundation/pager/q;", "itemProvider", "e", "(Landroidx/compose/foundation/pager/q;I)I", "j", "(F)V", "delta", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(I)V", ShortJourneyConstants.SHORT_JOURNEY_PAGE_TITLE, "i", "Landroidx/compose/foundation/pager/PagerState;", "getState", "()Landroidx/compose/foundation/pager/PagerState;", "<set-?>", "currentPage$delegate", "Ln0/f1;", "b", "()I", "g", "Ln0/e1;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()F", "h", "", "Z", "hadFirstNotEmptyLayout", "d", "Ljava/lang/Object;", "lastKnownCurrentPageKey", "Landroidx/compose/foundation/lazy/layout/b0;", "Landroidx/compose/foundation/lazy/layout/b0;", "()Landroidx/compose/foundation/lazy/layout/b0;", "nearestRangeState", "foundation_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes.dex */
public final class PagerScrollPosition {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final PagerState state;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53429e1 currentPageOffsetFraction;

    /* renamed from: c, reason: from kotlin metadata */
    public boolean hadFirstNotEmptyLayout;

    /* renamed from: currentPage$delegate, reason: from kotlin metadata */
    @NotNull
    private final InterfaceC53434f1 currentPage;

    /* renamed from: d, reason: from kotlin metadata */
    public Object lastKnownCurrentPageKey;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final C2152b0 nearestRangeState;

    public PagerScrollPosition(int i14, float f14, @NotNull PagerState pagerState) {
        this.state = pagerState;
        this.currentPage = C53473n2.m167575a(i14);
        this.currentPageOffsetFraction = C53480p1.m167583a(f14);
        this.nearestRangeState = new C2152b0(i14, 30, 100);
    }

    /* renamed from: a */
    public final void m8504a(int delta) {
        m8511h(m8506c() + (this.state.getPageSizeWithSpacing$foundation_release() == 0 ? 0.0f : delta / this.state.getPageSizeWithSpacing$foundation_release()));
    }

    /* renamed from: b */
    public final int m8505b() {
        return this.currentPage.getIntValue();
    }

    /* renamed from: c */
    public final float m8506c() {
        return this.currentPageOffsetFraction.mo12771a();
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final C2152b0 getNearestRangeState() {
        return this.nearestRangeState;
    }

    /* renamed from: e */
    public final int m8508e(@NotNull C2292q itemProvider, int index) {
        int iM8207a = C2187t.m8207a(itemProvider, this.lastKnownCurrentPageKey, index);
        if (index != iM8207a) {
            m8510g(iM8207a);
            this.nearestRangeState.m8014s(index);
        }
        return iM8207a;
    }

    /* renamed from: f */
    public final void m8509f(int index, float offsetFraction) {
        m8512i(index, offsetFraction);
        this.lastKnownCurrentPageKey = null;
    }

    /* renamed from: g */
    public final void m8510g(int i14) {
        this.currentPage.setIntValue(i14);
    }

    /* renamed from: h */
    public final void m8511h(float f14) {
        this.currentPageOffsetFraction.mo12772k(f14);
    }

    /* renamed from: i */
    public final void m8512i(int page, float offsetFraction) {
        m8510g(page);
        this.nearestRangeState.m8014s(page);
        m8511h(offsetFraction);
    }

    /* renamed from: j */
    public final void m8513j(float offsetFraction) {
        m8511h(offsetFraction);
    }

    /* renamed from: k */
    public final void m8514k(@NotNull C2295t measureResult) {
        C2279d c2279dM8609p = measureResult.getCurrentPage();
        this.lastKnownCurrentPageKey = c2279dM8609p != null ? c2279dM8609p.getCom.expediagroup.ui.platform.mojo.protocol.model.Element.JSON_PROPERTY_KEY java.lang.String() : null;
        if (this.hadFirstNotEmptyLayout || !measureResult.mo8583j().isEmpty()) {
            this.hadFirstNotEmptyLayout = true;
            C2279d c2279dM8609p2 = measureResult.getCurrentPage();
            m8512i(c2279dM8609p2 != null ? c2279dM8609p2.getIndex() : 0, measureResult.getCurrentPageOffsetFraction());
        }
    }
}
