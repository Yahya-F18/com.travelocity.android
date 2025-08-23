package jd3;

import androidx.compose.foundation.ScrollState;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.salesforce.marketingcloud.storage.p158db.C20314k;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: EGDSTableModels.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0017\b\u0080\b\u0018\u00002\u00020\u0001B9\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\f\u001a\u00020\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0015\u001a\u00020\u00062\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u0013R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u0017\u0010\u001cR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001d\u001a\u0004\b\u001a\u0010\u001eR\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"R\u0017\u0010\u000b\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b\u001f\u0010%R\u0017\u0010\f\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b!\u0010\u0018\u001a\u0004\b#\u0010\u0013¨\u0006&"}, m122960d2 = {"Ljd3/d;", "", "", "rowIndex", "Ljd3/f;", C20314k.a.f69536h, "", "lastRow", "Ljd3/e;", "stickyTableMetaData", "Landroidx/compose/foundation/ScrollState;", "scrollState", "sourceListSize", "<init>", "(ILjd3/f;ZLjd3/e;Landroidx/compose/foundation/ScrollState;I)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "I", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "b", "Ljd3/f;", "()Ljd3/f;", "Z", "()Z", "d", "Ljd3/e;", PhoneLaunchActivity.TAG, "()Ljd3/e;", "e", "Landroidx/compose/foundation/ScrollState;", "()Landroidx/compose/foundation/ScrollState;", "core_travelocityRelease"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: jd3.d, reason: from toString */
/* loaded from: classes7.dex */
public final /* data */ class DataCellDependencySource {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final int rowIndex;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final EGDSTableAttributes attributes;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final boolean lastRow;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final C36522e stickyTableMetaData;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final ScrollState scrollState;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final int sourceListSize;

    public DataCellDependencySource(int i14, @NotNull EGDSTableAttributes attributes, boolean z14, C36522e c36522e, @NotNull ScrollState scrollState, int i15) {
        Intrinsics.checkNotNullParameter(attributes, "attributes");
        Intrinsics.checkNotNullParameter(scrollState, "scrollState");
        this.rowIndex = i14;
        this.attributes = attributes;
        this.lastRow = z14;
        this.stickyTableMetaData = c36522e;
        this.scrollState = scrollState;
        this.sourceListSize = i15;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final EGDSTableAttributes getAttributes() {
        return this.attributes;
    }

    /* renamed from: b, reason: from getter */
    public final boolean getLastRow() {
        return this.lastRow;
    }

    /* renamed from: c, reason: from getter */
    public final int getRowIndex() {
        return this.rowIndex;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final ScrollState getScrollState() {
        return this.scrollState;
    }

    /* renamed from: e, reason: from getter */
    public final int getSourceListSize() {
        return this.sourceListSize;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DataCellDependencySource)) {
            return false;
        }
        DataCellDependencySource dataCellDependencySource = (DataCellDependencySource) other;
        return this.rowIndex == dataCellDependencySource.rowIndex && Intrinsics.m123810e(this.attributes, dataCellDependencySource.attributes) && this.lastRow == dataCellDependencySource.lastRow && Intrinsics.m123810e(this.stickyTableMetaData, dataCellDependencySource.stickyTableMetaData) && Intrinsics.m123810e(this.scrollState, dataCellDependencySource.scrollState) && this.sourceListSize == dataCellDependencySource.sourceListSize;
    }

    /* renamed from: f, reason: from getter */
    public final C36522e getStickyTableMetaData() {
        return this.stickyTableMetaData;
    }

    public int hashCode() {
        int iHashCode = ((((Integer.hashCode(this.rowIndex) * 31) + this.attributes.hashCode()) * 31) + Boolean.hashCode(this.lastRow)) * 31;
        C36522e c36522e = this.stickyTableMetaData;
        return ((((iHashCode + (c36522e == null ? 0 : c36522e.hashCode())) * 31) + this.scrollState.hashCode()) * 31) + Integer.hashCode(this.sourceListSize);
    }

    @NotNull
    public String toString() {
        return "DataCellDependencySource(rowIndex=" + this.rowIndex + ", attributes=" + this.attributes + ", lastRow=" + this.lastRow + ", stickyTableMetaData=" + this.stickyTableMetaData + ", scrollState=" + this.scrollState + ", sourceListSize=" + this.sourceListSize + ")";
    }
}
