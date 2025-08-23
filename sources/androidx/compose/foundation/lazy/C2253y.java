package androidx.compose.foundation.lazy;

import androidx.compose.foundation.lazy.layout.C2152b0;
import androidx.compose.foundation.lazy.layout.C2187t;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStatePropertyMutation;
import kotlin.C53473n2;
import kotlin.InterfaceC53434f1;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: LazyListScrollPosition.kt */
@Metadata(m122959d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B\u001b\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0015\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u0015\u0010\r\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u001d\u0010\u0010\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u0002¢\u0006\u0004\b\u0010\u0010\u0006J\u001f\u0010\u0013\u001a\u00020\u00022\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u000f\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\u0013\u0010\u0014J\u001f\u0010\u0015\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0015\u0010\u0006R+\u0010\u000f\u001a\u00020\u00022\u0006\u0010\u0016\u001a\u00020\u00028F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0017\u0010\u0019\"\u0004\b\u001a\u0010\u000eR+\u0010\f\u001a\u00020\u00022\u0006\u0010\u0016\u001a\u00020\u00028F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u001b\u0010\u0018\u001a\u0004\b\u001c\u0010\u0019\"\u0004\b\u001d\u0010\u000eR\u0016\u0010 \u001a\u00020\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010\u001fR\u0018\u0010\"\u001a\u0004\u0018\u00010\u00018\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0010\u0010!R\u0017\u0010&\u001a\u00020#8\u0006¢\u0006\f\n\u0004\b\u001a\u0010$\u001a\u0004\b\u001b\u0010%¨\u0006'"}, m122960d2 = {"Landroidx/compose/foundation/lazy/y;", "", "", "initialIndex", "initialScrollOffset", "<init>", "(II)V", "Landroidx/compose/foundation/lazy/LazyListMeasureResult;", "measureResult", "", "h", "(Landroidx/compose/foundation/lazy/LazyListMeasureResult;)V", "scrollOffset", "i", "(I)V", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "d", "Landroidx/compose/foundation/lazy/m;", "itemProvider", "j", "(Landroidx/compose/foundation/lazy/m;I)I", "g", "<set-?>", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ln0/f1;", "()I", "e", "b", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, PhoneLaunchActivity.TAG, "", "Z", "hadFirstNotEmptyLayout", "Ljava/lang/Object;", "lastKnownFirstItemKey", "Landroidx/compose/foundation/lazy/layout/b0;", "Landroidx/compose/foundation/lazy/layout/b0;", "()Landroidx/compose/foundation/lazy/layout/b0;", "nearestRangeState", "foundation_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: androidx.compose.foundation.lazy.y */
/* loaded from: classes.dex */
public final class C2253y {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53434f1 index;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53434f1 scrollOffset;

    /* renamed from: c, reason: from kotlin metadata */
    public boolean hadFirstNotEmptyLayout;

    /* renamed from: d, reason: from kotlin metadata */
    public Object lastKnownFirstItemKey;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final C2152b0 nearestRangeState;

    public C2253y(int i14, int i15) {
        this.index = C53473n2.m167575a(i14);
        this.scrollOffset = C53473n2.m167575a(i15);
        this.nearestRangeState = new C2152b0(i14, 30, 100);
    }

    /* renamed from: a */
    public final int m8449a() {
        return this.index.getIntValue();
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final C2152b0 getNearestRangeState() {
        return this.nearestRangeState;
    }

    /* renamed from: c */
    public final int m8451c() {
        return this.scrollOffset.getIntValue();
    }

    /* renamed from: d */
    public final void m8452d(int index, int scrollOffset) {
        m8455g(index, scrollOffset);
        this.lastKnownFirstItemKey = null;
    }

    /* renamed from: e */
    public final void m8453e(int i14) {
        this.index.setIntValue(i14);
    }

    /* renamed from: f */
    public final void m8454f(int i14) {
        this.scrollOffset.setIntValue(i14);
    }

    /* renamed from: g */
    public final void m8455g(int index, int scrollOffset) {
        if (index >= 0.0f) {
            m8453e(index);
            this.nearestRangeState.m8014s(index);
            m8454f(scrollOffset);
        } else {
            throw new IllegalArgumentException(("Index should be non-negative (" + index + ')').toString());
        }
    }

    /* renamed from: h */
    public final void m8456h(@NotNull LazyListMeasureResult measureResult) {
        C2206s firstVisibleItem = measureResult.getFirstVisibleItem();
        this.lastKnownFirstItemKey = firstVisibleItem != null ? firstVisibleItem.getCom.expediagroup.ui.platform.mojo.protocol.model.Element.JSON_PROPERTY_KEY java.lang.String() : null;
        if (this.hadFirstNotEmptyLayout || measureResult.getTotalItemsCount() > 0) {
            this.hadFirstNotEmptyLayout = true;
            int firstVisibleItemScrollOffset = measureResult.getFirstVisibleItemScrollOffset();
            if (firstVisibleItemScrollOffset >= 0.0f) {
                C2206s firstVisibleItem2 = measureResult.getFirstVisibleItem();
                m8455g(firstVisibleItem2 != null ? firstVisibleItem2.getIndex() : 0, firstVisibleItemScrollOffset);
            } else {
                throw new IllegalStateException(("scrollOffset should be non-negative (" + firstVisibleItemScrollOffset + ')').toString());
            }
        }
    }

    /* renamed from: i */
    public final void m8457i(int scrollOffset) {
        if (scrollOffset >= 0.0f) {
            m8454f(scrollOffset);
            return;
        }
        throw new IllegalStateException(("scrollOffset should be non-negative (" + scrollOffset + ')').toString());
    }

    /* renamed from: j */
    public final int m8458j(@NotNull InterfaceC2200m itemProvider, int index) {
        int iM8207a = C2187t.m8207a(itemProvider, this.lastKnownFirstItemKey, index);
        if (index != iM8207a) {
            m8453e(iM8207a);
            this.nearestRangeState.m8014s(index);
        }
        return iM8207a;
    }
}
