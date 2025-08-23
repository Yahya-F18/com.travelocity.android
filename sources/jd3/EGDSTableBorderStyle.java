package jd3;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import jd3.EGDSTableAttributes;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: EGDSTableModels.kt */
@Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0087\b\u0018\u00002\u00020\u0001B#\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u0018\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u001d\u001a\u0004\b\u0014\u0010\u001e¨\u0006\u001f"}, m122960d2 = {"Ljd3/g;", "", "Ljd3/f$e;", "tableCornerRadius", "Ljd3/f$a;", "cellBorderType", "Ljd3/a;", "cellBorder", "<init>", "(Ljd3/f$e;Ljd3/f$a;Ljd3/a;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljd3/f$e;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Ljd3/f$e;", "b", "Ljd3/f$a;", "()Ljd3/f$a;", "setCellBorderType", "(Ljd3/f$a;)V", "Ljd3/a;", "()Ljd3/a;", "core_travelocityRelease"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: jd3.g, reason: from toString */
/* loaded from: classes7.dex */
public final /* data */ class EGDSTableBorderStyle {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final EGDSTableAttributes.e tableCornerRadius;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public EGDSTableAttributes.a cellBorderType;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final CellBorder cellBorder;

    public EGDSTableBorderStyle(@NotNull EGDSTableAttributes.e tableCornerRadius, @NotNull EGDSTableAttributes.a cellBorderType, @NotNull CellBorder cellBorder) {
        Intrinsics.checkNotNullParameter(tableCornerRadius, "tableCornerRadius");
        Intrinsics.checkNotNullParameter(cellBorderType, "cellBorderType");
        Intrinsics.checkNotNullParameter(cellBorder, "cellBorder");
        this.tableCornerRadius = tableCornerRadius;
        this.cellBorderType = cellBorderType;
        this.cellBorder = cellBorder;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final CellBorder getCellBorder() {
        return this.cellBorder;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final EGDSTableAttributes.a getCellBorderType() {
        return this.cellBorderType;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final EGDSTableAttributes.e getTableCornerRadius() {
        return this.tableCornerRadius;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EGDSTableBorderStyle)) {
            return false;
        }
        EGDSTableBorderStyle eGDSTableBorderStyle = (EGDSTableBorderStyle) other;
        return this.tableCornerRadius == eGDSTableBorderStyle.tableCornerRadius && this.cellBorderType == eGDSTableBorderStyle.cellBorderType && Intrinsics.m123810e(this.cellBorder, eGDSTableBorderStyle.cellBorder);
    }

    public int hashCode() {
        return (((this.tableCornerRadius.hashCode() * 31) + this.cellBorderType.hashCode()) * 31) + this.cellBorder.hashCode();
    }

    @NotNull
    public String toString() {
        return "EGDSTableBorderStyle(tableCornerRadius=" + this.tableCornerRadius + ", cellBorderType=" + this.cellBorderType + ", cellBorder=" + this.cellBorder + ")";
    }
}
