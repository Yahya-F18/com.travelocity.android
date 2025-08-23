package s30;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;

/* compiled from: TripsContent.kt */
@Metadata(m122959d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0011\b\u0086\b\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0016\u0010\rR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#¨\u0006$"}, m122960d2 = {"Ls30/m5;", "Lma/m0;", "", "__typename", "Ls30/r5;", "tripsContentColumns", "Ls30/v5;", "tripsContentList", "Ls30/u9;", "tripsEmblemsInlineContent", "<init>", "(Ljava/lang/String;Ls30/r5;Ls30/v5;Ls30/u9;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ljava/lang/String;", "e", "Ls30/r5;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ls30/r5;", PhoneLaunchActivity.TAG, "Ls30/v5;", "b", "()Ls30/v5;", "g", "Ls30/u9;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Ls30/u9;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: s30.m5, reason: from toString */
/* loaded from: classes16.dex */
public final /* data */ class TripsContent implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final String __typename;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final TripsContentColumns tripsContentColumns;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final TripsContentList tripsContentList;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final TripsEmblemsInlineContent tripsEmblemsInlineContent;

    public TripsContent(@NotNull String __typename, TripsContentColumns tripsContentColumns, TripsContentList tripsContentList, TripsEmblemsInlineContent tripsEmblemsInlineContent) {
        Intrinsics.checkNotNullParameter(__typename, "__typename");
        this.__typename = __typename;
        this.tripsContentColumns = tripsContentColumns;
        this.tripsContentList = tripsContentList;
        this.tripsEmblemsInlineContent = tripsEmblemsInlineContent;
    }

    /* renamed from: a, reason: from getter */
    public final TripsContentColumns getTripsContentColumns() {
        return this.tripsContentColumns;
    }

    /* renamed from: b, reason: from getter */
    public final TripsContentList getTripsContentList() {
        return this.tripsContentList;
    }

    /* renamed from: c, reason: from getter */
    public final TripsEmblemsInlineContent getTripsEmblemsInlineContent() {
        return this.tripsEmblemsInlineContent;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final String get__typename() {
        return this.__typename;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TripsContent)) {
            return false;
        }
        TripsContent tripsContent = (TripsContent) other;
        return Intrinsics.m123810e(this.__typename, tripsContent.__typename) && Intrinsics.m123810e(this.tripsContentColumns, tripsContent.tripsContentColumns) && Intrinsics.m123810e(this.tripsContentList, tripsContent.tripsContentList) && Intrinsics.m123810e(this.tripsEmblemsInlineContent, tripsContent.tripsEmblemsInlineContent);
    }

    public int hashCode() {
        int iHashCode = this.__typename.hashCode() * 31;
        TripsContentColumns tripsContentColumns = this.tripsContentColumns;
        int iHashCode2 = (iHashCode + (tripsContentColumns == null ? 0 : tripsContentColumns.hashCode())) * 31;
        TripsContentList tripsContentList = this.tripsContentList;
        int iHashCode3 = (iHashCode2 + (tripsContentList == null ? 0 : tripsContentList.hashCode())) * 31;
        TripsEmblemsInlineContent tripsEmblemsInlineContent = this.tripsEmblemsInlineContent;
        return iHashCode3 + (tripsEmblemsInlineContent != null ? tripsEmblemsInlineContent.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "TripsContent(__typename=" + this.__typename + ", tripsContentColumns=" + this.tripsContentColumns + ", tripsContentList=" + this.tripsContentList + ", tripsEmblemsInlineContent=" + this.tripsEmblemsInlineContent + ")";
    }
}
