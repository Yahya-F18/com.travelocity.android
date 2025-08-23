package cd2;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import ke.ClientSideAnalytics;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: LodgingPropertyListingData.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\f\b\u0087\b\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u000eR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0014\u001a\u0004\b\u0016\u0010\u000eR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u001a\u001a\u0004\b\u0013\u0010\u001b¨\u0006\u001c"}, m122960d2 = {"Lcd2/o;", "", "", "size", "startingIndex", "triggerAfterPosition", "Lke/l;", "analytics", "<init>", "(IILjava/lang/Integer;Lke/l;)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "I", "b", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Ljava/lang/Integer;", "d", "()Ljava/lang/Integer;", "Lke/l;", "()Lke/l;", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: cd2.o, reason: from toString */
/* loaded from: classes19.dex */
public final /* data */ class LodgingPaginationData {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final int size;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final int startingIndex;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final Integer triggerAfterPosition;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final ClientSideAnalytics analytics;

    public LodgingPaginationData(int i14, int i15, Integer num, ClientSideAnalytics clientSideAnalytics) {
        this.size = i14;
        this.startingIndex = i15;
        this.triggerAfterPosition = num;
        this.analytics = clientSideAnalytics;
    }

    /* renamed from: a, reason: from getter */
    public final ClientSideAnalytics getAnalytics() {
        return this.analytics;
    }

    /* renamed from: b, reason: from getter */
    public final int getSize() {
        return this.size;
    }

    /* renamed from: c, reason: from getter */
    public final int getStartingIndex() {
        return this.startingIndex;
    }

    /* renamed from: d, reason: from getter */
    public final Integer getTriggerAfterPosition() {
        return this.triggerAfterPosition;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LodgingPaginationData)) {
            return false;
        }
        LodgingPaginationData lodgingPaginationData = (LodgingPaginationData) other;
        return this.size == lodgingPaginationData.size && this.startingIndex == lodgingPaginationData.startingIndex && Intrinsics.m123810e(this.triggerAfterPosition, lodgingPaginationData.triggerAfterPosition) && Intrinsics.m123810e(this.analytics, lodgingPaginationData.analytics);
    }

    public int hashCode() {
        int iHashCode = ((Integer.hashCode(this.size) * 31) + Integer.hashCode(this.startingIndex)) * 31;
        Integer num = this.triggerAfterPosition;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        ClientSideAnalytics clientSideAnalytics = this.analytics;
        return iHashCode2 + (clientSideAnalytics != null ? clientSideAnalytics.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "LodgingPaginationData(size=" + this.size + ", startingIndex=" + this.startingIndex + ", triggerAfterPosition=" + this.triggerAfterPosition + ", analytics=" + this.analytics + ")";
    }
}
