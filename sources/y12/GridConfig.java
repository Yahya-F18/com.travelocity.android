package y12;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LayoutFlexElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LayoutGridElement;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: GridConfig.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\n\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0013\u0010\u000eR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\fR\u001d\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0015\u0010\u0019¨\u0006\u001a"}, m122960d2 = {"Ly12/x;", "", "", LayoutGridElement.JSON_PROPERTY_COLUMNS, "", LayoutFlexElement.JSON_PROPERTY_SPACE, "", "Ly12/z;", "gridItem", "<init>", "(ILjava/lang/String;Ljava/util/List;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "I", "b", "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Ljava/util/List;", "()Ljava/util/List;", "fast-track_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: y12.x, reason: from toString */
/* loaded from: classes19.dex */
public final /* data */ class GridConfig {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final int columns;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final String space;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<GridItem> gridItem;

    public GridConfig(int i14, @NotNull String space, @NotNull List<GridItem> gridItem) {
        Intrinsics.checkNotNullParameter(space, "space");
        Intrinsics.checkNotNullParameter(gridItem, "gridItem");
        this.columns = i14;
        this.space = space;
        this.gridItem = gridItem;
    }

    /* renamed from: a, reason: from getter */
    public final int getColumns() {
        return this.columns;
    }

    @NotNull
    /* renamed from: b */
    public final List<GridItem> m266433b() {
        return this.gridItem;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final String getSpace() {
        return this.space;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GridConfig)) {
            return false;
        }
        GridConfig gridConfig = (GridConfig) other;
        return this.columns == gridConfig.columns && Intrinsics.m123810e(this.space, gridConfig.space) && Intrinsics.m123810e(this.gridItem, gridConfig.gridItem);
    }

    public int hashCode() {
        return (((Integer.hashCode(this.columns) * 31) + this.space.hashCode()) * 31) + this.gridItem.hashCode();
    }

    @NotNull
    public String toString() {
        return "GridConfig(columns=" + this.columns + ", space=" + this.space + ", gridItem=" + this.gridItem + ")";
    }
}
