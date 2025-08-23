package jd3;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: EGDSTableModels.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\rR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0013\u001a\u0004\b\u0016\u0010\rR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0013\u001a\u0004\b\u0015\u0010\rR\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0013\u001a\u0004\b\u0012\u0010\r¨\u0006\u0017"}, m122960d2 = {"Ljd3/b;", "", "", "rowIndex", "rowCount", "columnIndex", "columnCount", "<init>", "(IIII)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "I", "d", "b", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "core_travelocityRelease"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: jd3.b, reason: from toString */
/* loaded from: classes7.dex */
public final /* data */ class CellPosition {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final int rowIndex;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final int rowCount;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final int columnIndex;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final int columnCount;

    public CellPosition(int i14, int i15, int i16, int i17) {
        this.rowIndex = i14;
        this.rowCount = i15;
        this.columnIndex = i16;
        this.columnCount = i17;
    }

    /* renamed from: a, reason: from getter */
    public final int getColumnCount() {
        return this.columnCount;
    }

    /* renamed from: b, reason: from getter */
    public final int getColumnIndex() {
        return this.columnIndex;
    }

    /* renamed from: c, reason: from getter */
    public final int getRowCount() {
        return this.rowCount;
    }

    /* renamed from: d, reason: from getter */
    public final int getRowIndex() {
        return this.rowIndex;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CellPosition)) {
            return false;
        }
        CellPosition cellPosition = (CellPosition) other;
        return this.rowIndex == cellPosition.rowIndex && this.rowCount == cellPosition.rowCount && this.columnIndex == cellPosition.columnIndex && this.columnCount == cellPosition.columnCount;
    }

    public int hashCode() {
        return (((((Integer.hashCode(this.rowIndex) * 31) + Integer.hashCode(this.rowCount)) * 31) + Integer.hashCode(this.columnIndex)) * 31) + Integer.hashCode(this.columnCount);
    }

    @NotNull
    public String toString() {
        return "CellPosition(rowIndex=" + this.rowIndex + ", rowCount=" + this.rowCount + ", columnIndex=" + this.columnIndex + ", columnCount=" + this.columnCount + ")";
    }
}
