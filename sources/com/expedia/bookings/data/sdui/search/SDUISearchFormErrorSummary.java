package com.expedia.bookings.data.sdui.search;

import com.expedia.bookings.data.sdui.SDUIImpressionEventTracking;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: SDUISearchFormElement.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B-\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0007HÆ\u0003J7\u0010\u0014\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018HÖ\u0003J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001J\t\u0010\u001b\u001a\u00020\u0003HÖ\u0001R\u0016\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001c"}, m122960d2 = {"Lcom/expedia/bookings/data/sdui/search/SDUISearchFormErrorSummary;", "Lcom/expedia/bookings/data/sdui/search/SDUISearchFormElement;", "id", "", "heading", "body", "impressionAnalyticsForErrorSummary", "Lcom/expedia/bookings/data/sdui/SDUIImpressionEventTracking;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/expedia/bookings/data/sdui/SDUIImpressionEventTracking;)V", "getId", "()Ljava/lang/String;", "getHeading", "getBody", "getImpressionAnalyticsForErrorSummary", "()Lcom/expedia/bookings/data/sdui/SDUIImpressionEventTracking;", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "", "hashCode", "", "toString", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class SDUISearchFormErrorSummary extends SDUISearchFormElement {
    private final String body;
    private final String heading;
    private final String id;

    @NotNull
    private final SDUIImpressionEventTracking impressionAnalyticsForErrorSummary;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SDUISearchFormErrorSummary(String str, String str2, String str3, @NotNull SDUIImpressionEventTracking impressionAnalyticsForErrorSummary) {
        super(null);
        Intrinsics.checkNotNullParameter(impressionAnalyticsForErrorSummary, "impressionAnalyticsForErrorSummary");
        this.id = str;
        this.heading = str2;
        this.body = str3;
        this.impressionAnalyticsForErrorSummary = impressionAnalyticsForErrorSummary;
    }

    public static /* synthetic */ SDUISearchFormErrorSummary copy$default(SDUISearchFormErrorSummary sDUISearchFormErrorSummary, String str, String str2, String str3, SDUIImpressionEventTracking sDUIImpressionEventTracking, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = sDUISearchFormErrorSummary.id;
        }
        if ((i14 & 2) != 0) {
            str2 = sDUISearchFormErrorSummary.heading;
        }
        if ((i14 & 4) != 0) {
            str3 = sDUISearchFormErrorSummary.body;
        }
        if ((i14 & 8) != 0) {
            sDUIImpressionEventTracking = sDUISearchFormErrorSummary.impressionAnalyticsForErrorSummary;
        }
        return sDUISearchFormErrorSummary.copy(str, str2, str3, sDUIImpressionEventTracking);
    }

    /* renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* renamed from: component2, reason: from getter */
    public final String getHeading() {
        return this.heading;
    }

    /* renamed from: component3, reason: from getter */
    public final String getBody() {
        return this.body;
    }

    @NotNull
    /* renamed from: component4, reason: from getter */
    public final SDUIImpressionEventTracking getImpressionAnalyticsForErrorSummary() {
        return this.impressionAnalyticsForErrorSummary;
    }

    @NotNull
    public final SDUISearchFormErrorSummary copy(String id4, String heading, String body, @NotNull SDUIImpressionEventTracking impressionAnalyticsForErrorSummary) {
        Intrinsics.checkNotNullParameter(impressionAnalyticsForErrorSummary, "impressionAnalyticsForErrorSummary");
        return new SDUISearchFormErrorSummary(id4, heading, body, impressionAnalyticsForErrorSummary);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SDUISearchFormErrorSummary)) {
            return false;
        }
        SDUISearchFormErrorSummary sDUISearchFormErrorSummary = (SDUISearchFormErrorSummary) other;
        return Intrinsics.m123810e(this.id, sDUISearchFormErrorSummary.id) && Intrinsics.m123810e(this.heading, sDUISearchFormErrorSummary.heading) && Intrinsics.m123810e(this.body, sDUISearchFormErrorSummary.body) && Intrinsics.m123810e(this.impressionAnalyticsForErrorSummary, sDUISearchFormErrorSummary.impressionAnalyticsForErrorSummary);
    }

    public final String getBody() {
        return this.body;
    }

    public final String getHeading() {
        return this.heading;
    }

    @Override // com.expedia.bookings.data.sdui.search.SDUISearchFormElement
    public String getId() {
        return this.id;
    }

    @NotNull
    public final SDUIImpressionEventTracking getImpressionAnalyticsForErrorSummary() {
        return this.impressionAnalyticsForErrorSummary;
    }

    public int hashCode() {
        String str = this.id;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.heading;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.body;
        return ((iHashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31) + this.impressionAnalyticsForErrorSummary.hashCode();
    }

    @NotNull
    public String toString() {
        return "SDUISearchFormErrorSummary(id=" + this.id + ", heading=" + this.heading + ", body=" + this.body + ", impressionAnalyticsForErrorSummary=" + this.impressionAnalyticsForErrorSummary + ")";
    }
}
