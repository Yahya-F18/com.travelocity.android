package jd3;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import jd3.EGDSTableAttributes;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: EGDSTableModels.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0007\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\fR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\r\u0010\n\u001a\u0004\b\t\u0010\fR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u000e\u001a\u0004\b\r\u0010\u000f¨\u0006\u0010"}, m122960d2 = {"Ljd3/e;", "", "", "stickyViewWeight", "scrollViewWeight", "Ljd3/f$d;", "stickyCellPosition", "<init>", "(FFLjd3/f$d;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "F", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()F", "b", "Ljd3/f$d;", "()Ljd3/f$d;", "core_travelocityRelease"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: jd3.e */
/* loaded from: classes7.dex */
public final class C36522e {

    /* renamed from: a, reason: from kotlin metadata */
    public final float stickyViewWeight;

    /* renamed from: b, reason: from kotlin metadata */
    public final float scrollViewWeight;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final EGDSTableAttributes.d stickyCellPosition;

    public C36522e(float f14, float f15, @NotNull EGDSTableAttributes.d stickyCellPosition) {
        Intrinsics.checkNotNullParameter(stickyCellPosition, "stickyCellPosition");
        this.stickyViewWeight = f14;
        this.scrollViewWeight = f15;
        this.stickyCellPosition = stickyCellPosition;
    }

    /* renamed from: a, reason: from getter */
    public final float getScrollViewWeight() {
        return this.scrollViewWeight;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final EGDSTableAttributes.d getStickyCellPosition() {
        return this.stickyCellPosition;
    }

    /* renamed from: c, reason: from getter */
    public final float getStickyViewWeight() {
        return this.stickyViewWeight;
    }
}
