package y12;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LayoutGridItemElement;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: GridConfig.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u000bR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0011\u001a\u0004\b\u0010\u0010\u000b¨\u0006\u0013"}, m122960d2 = {"Ly12/y;", "", "", "numberOfItem", LayoutGridItemElement.JSON_PROPERTY_COL_SPAN, "<init>", "(II)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "I", "b", "fast-track_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: y12.y, reason: from toString */
/* loaded from: classes19.dex */
public final /* data */ class GridInfo {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final int numberOfItem;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final int colSpan;

    public GridInfo(int i14, int i15) {
        this.numberOfItem = i14;
        this.colSpan = i15;
    }

    /* renamed from: a, reason: from getter */
    public final int getColSpan() {
        return this.colSpan;
    }

    /* renamed from: b, reason: from getter */
    public final int getNumberOfItem() {
        return this.numberOfItem;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GridInfo)) {
            return false;
        }
        GridInfo gridInfo = (GridInfo) other;
        return this.numberOfItem == gridInfo.numberOfItem && this.colSpan == gridInfo.colSpan;
    }

    public int hashCode() {
        return (Integer.hashCode(this.numberOfItem) * 31) + Integer.hashCode(this.colSpan);
    }

    @NotNull
    public String toString() {
        return "GridInfo(numberOfItem=" + this.numberOfItem + ", colSpan=" + this.colSpan + ")";
    }
}
