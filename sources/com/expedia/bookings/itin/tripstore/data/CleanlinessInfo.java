package com.expedia.bookings.itin.tripstore.data;

import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ItinLx.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B!\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u000b\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0003J'\u0010\u000f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0019\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0017"}, m122960d2 = {"Lcom/expedia/bookings/itin/tripstore/data/CleanlinessInfo;", "", OTUXParamsKeys.OT_UX_SUMMARY, "Lcom/expedia/bookings/itin/tripstore/data/CleanlinessSummary;", "subSections", "", "Lcom/expedia/bookings/itin/tripstore/data/CleanlinessSubSections;", "<init>", "(Lcom/expedia/bookings/itin/tripstore/data/CleanlinessSummary;Ljava/util/List;)V", "getSummary", "()Lcom/expedia/bookings/itin/tripstore/data/CleanlinessSummary;", "getSubSections", "()Ljava/util/List;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class CleanlinessInfo {
    private final List<CleanlinessSubSections> subSections;
    private final CleanlinessSummary summary;

    public CleanlinessInfo(CleanlinessSummary cleanlinessSummary, List<CleanlinessSubSections> list) {
        this.summary = cleanlinessSummary;
        this.subSections = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ CleanlinessInfo copy$default(CleanlinessInfo cleanlinessInfo, CleanlinessSummary cleanlinessSummary, List list, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            cleanlinessSummary = cleanlinessInfo.summary;
        }
        if ((i14 & 2) != 0) {
            list = cleanlinessInfo.subSections;
        }
        return cleanlinessInfo.copy(cleanlinessSummary, list);
    }

    /* renamed from: component1, reason: from getter */
    public final CleanlinessSummary getSummary() {
        return this.summary;
    }

    public final List<CleanlinessSubSections> component2() {
        return this.subSections;
    }

    @NotNull
    public final CleanlinessInfo copy(CleanlinessSummary summary, List<CleanlinessSubSections> subSections) {
        return new CleanlinessInfo(summary, subSections);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CleanlinessInfo)) {
            return false;
        }
        CleanlinessInfo cleanlinessInfo = (CleanlinessInfo) other;
        return Intrinsics.m123810e(this.summary, cleanlinessInfo.summary) && Intrinsics.m123810e(this.subSections, cleanlinessInfo.subSections);
    }

    public final List<CleanlinessSubSections> getSubSections() {
        return this.subSections;
    }

    public final CleanlinessSummary getSummary() {
        return this.summary;
    }

    public int hashCode() {
        CleanlinessSummary cleanlinessSummary = this.summary;
        int iHashCode = (cleanlinessSummary == null ? 0 : cleanlinessSummary.hashCode()) * 31;
        List<CleanlinessSubSections> list = this.subSections;
        return iHashCode + (list != null ? list.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "CleanlinessInfo(summary=" + this.summary + ", subSections=" + this.subSections + ")";
    }
}
