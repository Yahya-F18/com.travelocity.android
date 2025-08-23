package bc3;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* compiled from: EGDSCalendarScroller.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u000e\b\u0081\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u000f\u001a\u00020\u00052\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\rR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0012\u001a\u0004\b\u0011\u0010\rR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0014\u0010\u0016¨\u0006\u0017"}, m122960d2 = {"Lbc3/a;", "", "", "targetIndex", "scrollOffset", "", "isAnimated", "<init>", "(IIZ)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "I", "b", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Z", "()Z", "core_travelocityRelease"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: bc3.a, reason: from toString */
/* loaded from: classes7.dex */
public final /* data */ class CalendarScrollRequest {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final int targetIndex;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final int scrollOffset;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final boolean isAnimated;

    public CalendarScrollRequest(int i14, int i15, boolean z14) {
        this.targetIndex = i14;
        this.scrollOffset = i15;
        this.isAnimated = z14;
    }

    /* renamed from: a, reason: from getter */
    public final int getScrollOffset() {
        return this.scrollOffset;
    }

    /* renamed from: b, reason: from getter */
    public final int getTargetIndex() {
        return this.targetIndex;
    }

    /* renamed from: c, reason: from getter */
    public final boolean getIsAnimated() {
        return this.isAnimated;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CalendarScrollRequest)) {
            return false;
        }
        CalendarScrollRequest calendarScrollRequest = (CalendarScrollRequest) other;
        return this.targetIndex == calendarScrollRequest.targetIndex && this.scrollOffset == calendarScrollRequest.scrollOffset && this.isAnimated == calendarScrollRequest.isAnimated;
    }

    public int hashCode() {
        return (((Integer.hashCode(this.targetIndex) * 31) + Integer.hashCode(this.scrollOffset)) * 31) + Boolean.hashCode(this.isAnimated);
    }

    @NotNull
    public String toString() {
        return "CalendarScrollRequest(targetIndex=" + this.targetIndex + ", scrollOffset=" + this.scrollOffset + ", isAnimated=" + this.isAnimated + ")";
    }

    public /* synthetic */ CalendarScrollRequest(int i14, int i15, boolean z14, int i16, DefaultConstructorMarker defaultConstructorMarker) {
        this(i14, (i16 & 2) != 0 ? 0 : i15, (i16 & 4) != 0 ? false : z14);
    }
}
