package ld3;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import p396l2.C42759h;

/* compiled from: GridContext.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\r\b\u0087\b\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0005¢\u0006\u0004\b\b\u0010\tJ;\u0010\n\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u0005HÆ\u0001ø\u0001\u0000¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\n\u0010\u0015\u001a\u0004\b\u0016\u0010\u0010R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0015\u001a\u0004\b\u0018\u0010\u0010R&\u0010\u0006\u001a\u00020\u00058\u0006X\u0087\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0012\n\u0004\b\u0019\u0010\u001a\u0012\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u0019\u0010\u001bR\u001d\u0010\u0007\u001a\u00020\u00058\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\u001e\u0010\u001a\u001a\u0004\b\u001e\u0010\u001b\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\u001f"}, m122960d2 = {"Lld3/e;", "", "", "baselineColumnCount", "columnCount", "Ll2/h;", "gutterSpacing", "maxHeight", "<init>", "(IIFFLkotlin/jvm/internal/DefaultConstructorMarker;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(IIFF)Lld3/e;", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "I", "getBaselineColumnCount", "b", "getColumnCount", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "F", "()F", "getGutterSpacing-D9Ej5fM$annotations", "()V", "d", "core_travelocityRelease"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: ld3.e, reason: from toString */
/* loaded from: classes7.dex */
public final /* data */ class GridContext {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final int baselineColumnCount;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final int columnCount;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final float gutterSpacing;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final float maxHeight;

    public /* synthetic */ GridContext(int i14, int i15, float f14, float f15, DefaultConstructorMarker defaultConstructorMarker) {
        this(i14, i15, f14, f15);
    }

    /* renamed from: b */
    public static /* synthetic */ GridContext m137069b(GridContext gridContext, int i14, int i15, float f14, float f15, int i16, Object obj) {
        if ((i16 & 1) != 0) {
            i14 = gridContext.baselineColumnCount;
        }
        if ((i16 & 2) != 0) {
            i15 = gridContext.columnCount;
        }
        if ((i16 & 4) != 0) {
            f14 = gridContext.gutterSpacing;
        }
        if ((i16 & 8) != 0) {
            f15 = gridContext.maxHeight;
        }
        return gridContext.m137070a(i14, i15, f14, f15);
    }

    @NotNull
    /* renamed from: a */
    public final GridContext m137070a(int baselineColumnCount, int columnCount, float gutterSpacing, float maxHeight) {
        return new GridContext(baselineColumnCount, columnCount, gutterSpacing, maxHeight, null);
    }

    /* renamed from: c, reason: from getter */
    public final float getGutterSpacing() {
        return this.gutterSpacing;
    }

    /* renamed from: d, reason: from getter */
    public final float getMaxHeight() {
        return this.maxHeight;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GridContext)) {
            return false;
        }
        GridContext gridContext = (GridContext) other;
        return this.baselineColumnCount == gridContext.baselineColumnCount && this.columnCount == gridContext.columnCount && C42759h.m134764r(this.gutterSpacing, gridContext.gutterSpacing) && C42759h.m134764r(this.maxHeight, gridContext.maxHeight);
    }

    public int hashCode() {
        return (((((Integer.hashCode(this.baselineColumnCount) * 31) + Integer.hashCode(this.columnCount)) * 31) + C42759h.m134765t(this.gutterSpacing)) * 31) + C42759h.m134765t(this.maxHeight);
    }

    @NotNull
    public String toString() {
        return "GridContext(baselineColumnCount=" + this.baselineColumnCount + ", columnCount=" + this.columnCount + ", gutterSpacing=" + C42759h.m134766u(this.gutterSpacing) + ", maxHeight=" + C42759h.m134766u(this.maxHeight) + ")";
    }

    public GridContext(int i14, int i15, float f14, float f15) {
        this.baselineColumnCount = i14;
        this.columnCount = i15;
        this.gutterSpacing = f14;
        this.maxHeight = f15;
    }

    public /* synthetic */ GridContext(int i14, int i15, float f14, float f15, int i16, DefaultConstructorMarker defaultConstructorMarker) {
        this(i14, (i16 & 2) != 0 ? i14 : i15, (i16 & 4) != 0 ? C42759h.INSTANCE.m134770a() : f14, (i16 & 8) != 0 ? C42759h.INSTANCE.m134770a() : f15, null);
    }
}
