package cd3;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import p396l2.C42759h;

/* compiled from: SheetPadding.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u001d\u0010\u0003\u001a\u00020\u00028\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u001d\u0010\u0004\u001a\u00020\u00028\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\u0017\u0010\u0014\u001a\u0004\b\u0018\u0010\u0016R\u001d\u0010\u0005\u001a\u00020\u00028\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\u0015\u0010\u0014\u001a\u0004\b\u0017\u0010\u0016R\u001d\u0010\u0006\u001a\u00020\u00028\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\u0018\u0010\u0014\u001a\u0004\b\u0013\u0010\u0016\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\u0019"}, m122960d2 = {"Lcd3/g;", "", "Ll2/h;", "start", "top", "end", "bottom", "<init>", "(FFFFLkotlin/jvm/internal/DefaultConstructorMarker;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "F", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()F", "b", "d", "core_travelocityRelease"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: cd3.g, reason: from toString */
/* loaded from: classes7.dex */
public final /* data */ class SheetPadding {

    /* renamed from: e */
    public static final int f41215e = 0;

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final float start;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final float top;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final float end;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final float bottom;

    public /* synthetic */ SheetPadding(float f14, float f15, float f16, float f17, DefaultConstructorMarker defaultConstructorMarker) {
        this(f14, f15, f16, f17);
    }

    /* renamed from: a, reason: from getter */
    public final float getBottom() {
        return this.bottom;
    }

    /* renamed from: b, reason: from getter */
    public final float getEnd() {
        return this.end;
    }

    /* renamed from: c, reason: from getter */
    public final float getStart() {
        return this.start;
    }

    /* renamed from: d, reason: from getter */
    public final float getTop() {
        return this.top;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SheetPadding)) {
            return false;
        }
        SheetPadding sheetPadding = (SheetPadding) other;
        return C42759h.m134764r(this.start, sheetPadding.start) && C42759h.m134764r(this.top, sheetPadding.top) && C42759h.m134764r(this.end, sheetPadding.end) && C42759h.m134764r(this.bottom, sheetPadding.bottom);
    }

    public int hashCode() {
        return (((((C42759h.m134765t(this.start) * 31) + C42759h.m134765t(this.top)) * 31) + C42759h.m134765t(this.end)) * 31) + C42759h.m134765t(this.bottom);
    }

    @NotNull
    public String toString() {
        return "SheetPadding(start=" + C42759h.m134766u(this.start) + ", top=" + C42759h.m134766u(this.top) + ", end=" + C42759h.m134766u(this.end) + ", bottom=" + C42759h.m134766u(this.bottom) + ")";
    }

    public SheetPadding(float f14, float f15, float f16, float f17) {
        this.start = f14;
        this.top = f15;
        this.end = f16;
        this.bottom = f17;
    }
}
